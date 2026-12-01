package com.windesports;

import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;

/** The web app: your website inside a hardened WebView with pull-to-refresh, file upload, downloads, UPI links and push. */
public class MainActivity extends AppCompatActivity {

    private static final int REQ_FILE = 41;
    private static final int REQ_NOTIF = 42;

    private WebView web;
    private SwipeRefreshLayout swipe;
    private ProgressBar progress;
    private View offline;
    private ValueCallback<Uri[]> filePathCb;
    private View customView;
    private WebChromeClient.CustomViewCallback customCb;
    private Chrome chrome;
    private FrameLayout fullscreenHost;
    private long backAt = 0;
    private long lastSync = 0;
    private volatile String currentHost = "";

    @Override
    protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        if (AppConfig.lockPortrait(this)) setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        if (AppConfig.secureScreens(this)) getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_main);
        web = (WebView) findViewById(R.id.web);
        swipe = (SwipeRefreshLayout) findViewById(R.id.swipe);
        progress = (ProgressBar) findViewById(R.id.progress);
        offline = findViewById(R.id.offline);

        setupWebView();
        swipe.setEnabled(AppConfig.pullToRefresh(this));
        swipe.setColorSchemeResources(R.color.theme_color);
        swipe.setProgressBackgroundColorSchemeResource(R.color.splash_bg);
        swipe.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                web.reload();
            }
        });
        swipe.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() {
            @Override
            public boolean canChildScrollUp(SwipeRefreshLayout parent, View child) {
                return web.getScrollY() > 0;
            }
        });
        findViewById(R.id.offlineRetry).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                retryLoad();
            }
        });

        Channels.ensure(this);
        askNotificationPermission();

        if (saved != null) {
            web.restoreState(saved);
        } else {
            handleIntent(getIntent());
        }
    }

    // ------------------------------------------------------------------ WebView

    @SuppressWarnings("deprecation")
    private void setupWebView() {
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setAllowFileAccessFromFileURLs(false);
        s.setAllowUniversalAccessFromFileURLs(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        s.setJavaScriptCanOpenWindowsAutomatically(false);
        s.setSupportMultipleWindows(false);
        s.setMediaPlaybackRequiresUserGesture(true);
        s.setUseWideViewPort(true);
        s.setLoadWithOverviewMode(true);
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        s.setUserAgentString(s.getUserAgentString() + " M7SApp/" + PushApi.versionName(this));
        if (Build.VERSION.SDK_INT >= 26) s.setSafeBrowsingEnabled(true);
        WebView.setWebContentsDebuggingEnabled(false);

        CookieManager cm = CookieManager.getInstance();
        cm.setAcceptCookie(true);
        cm.setAcceptThirdPartyCookies(web, true);

        web.addJavascriptInterface(new Bridge(), "AndroidApp");
        web.setWebViewClient(new Client());
        chrome = new Chrome();
        web.setWebChromeClient(chrome);
        web.setDownloadListener(new DownloadListener() {
            @Override
            public void onDownloadStart(String url, String ua, String cd, String mime, long len) {
                startDownload(url, ua, cd, mime);
            }
        });
    }

    private class Client extends WebViewClient {
        @Override
        public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
            return handleUrl(r.getUrl().toString());
        }

        @SuppressWarnings("deprecation")
        @Override
        public boolean shouldOverrideUrlLoading(WebView v, String url) {      // Android 5 and 6
            return handleUrl(url);
        }

        @Override
        public void onPageStarted(WebView v, String url, Bitmap f) {
            progress.setVisibility(View.VISIBLE);
            try {
                currentHost = Uri.parse(url).getHost() == null ? "" : Uri.parse(url).getHost();
            } catch (Exception e) {
                currentHost = "";
            }
        }

        @Override
        public void onPageFinished(WebView v, String url) {
            progress.setVisibility(View.GONE);
            swipe.setRefreshing(false);
            CookieManager.getInstance().flush();
            if (!"about:blank".equals(url) && offline.getVisibility() != View.VISIBLE) syncPush();
        }

        @Override
        public void onReceivedError(WebView v, WebResourceRequest r, WebResourceError e) {
            if (r.isForMainFrame()) showOffline("No connection", "Check your internet and try again.");
        }

        @SuppressWarnings("deprecation")
        @Override
        public void onReceivedError(WebView v, int code, String desc, String failingUrl) {   // Android 5
            if (Build.VERSION.SDK_INT < 23) showOffline("No connection", "Check your internet and try again.");
        }

        @Override
        public void onReceivedSslError(WebView v, SslErrorHandler h, SslError e) {
            h.cancel();                          // never continue on a bad certificate
            showOffline("Connection not secure", "The secure connection to the server failed. Please try again later.");
        }

        @Override
        public boolean onRenderProcessGone(WebView v, RenderProcessGoneDetail d) {
            recreate();                          // the web engine crashed: restart the screen instead of closing the app
            return true;
        }
    }

    private class Chrome extends WebChromeClient {
        @Override
        public void onProgressChanged(WebView v, int p) {
            progress.setProgress(p);
            if (p >= 100) progress.setVisibility(View.GONE);
        }

        @Override
        public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
            if (filePathCb != null) filePathCb.onReceiveValue(null);
            filePathCb = cb;
            try {
                startActivityForResult(p.createIntent(), REQ_FILE);
            } catch (Exception e) {
                filePathCb = null;
                return false;
            }
            return true;
        }

        @Override
        public void onShowCustomView(View view, CustomViewCallback cb) {
            if (customView != null) {
                cb.onCustomViewHidden();
                return;
            }
            customView = view;
            customCb = cb;
            fullscreenHost = new FrameLayout(MainActivity.this);
            fullscreenHost.setBackgroundColor(0xFF000000);
            fullscreenHost.addView(view, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            ((ViewGroup) getWindow().getDecorView()).addView(fullscreenHost);
        }

        @Override
        public void onHideCustomView() {
            if (customView == null) return;
            ((ViewGroup) getWindow().getDecorView()).removeView(fullscreenHost);
            fullscreenHost = null;
            customView = null;
            if (customCb != null) customCb.onCustomViewHidden();
            customCb = null;
        }
    }

    /** true = we handled it (blocked or opened elsewhere); false = let the WebView load it. */
    private boolean handleUrl(String url) {
        if (url == null) return true;
        Uri u = Uri.parse(url);
        String sch = u.getScheme() == null ? "" : u.getScheme().toLowerCase();

        if (sch.equals("https") || sch.equals("about")) return false;
        if (sch.equals("http")) {                          // plain http is never loaded: upgrade to https
            web.loadUrl("https" + url.substring(4));
            return true;
        }
        if (sch.equals("javascript") || sch.equals("data") || sch.equals("file") || sch.equals("content") || sch.equals("blob")) return true;

        if (sch.equals("intent")) {
            openIntentUrl(url);
            return true;
        }
        // phone, mail, chat and UPI payment apps
        if (sch.equals("tel") || sch.equals("mailto") || sch.equals("sms") || sch.equals("geo") || sch.equals("whatsapp") || sch.equals("tg")
                || sch.equals("upi") || sch.equals("phonepe") || sch.equals("paytmmp") || sch.equals("tez") || sch.equals("gpay") || sch.equals("bhim") || sch.equals("market")) {
            try {
                Intent i = new Intent(Intent.ACTION_VIEW, u);
                i.addCategory(Intent.CATEGORY_BROWSABLE);
                startActivity(i);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No app found to open this link", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
        return true;                                        // every other scheme is blocked
    }

    private void openIntentUrl(String url) {
        Intent it = null;
        try {
            it = Intent.parseUri(url, Intent.URI_INTENT_SCHEME);
            it.addCategory(Intent.CATEGORY_BROWSABLE);
            it.setComponent(null);                          // cannot target a private component
            it.setSelector(null);
            if (it.getPackage() == null && it.getData() == null) return;
            startActivity(it);
        } catch (ActivityNotFoundException e) {
            String fb = it == null ? null : it.getStringExtra("browser_fallback_url");
            if (fb != null && fb.startsWith("https://")) web.loadUrl(fb);
            else Toast.makeText(this, "App not installed", Toast.LENGTH_SHORT).show();
        } catch (Exception ignored) {
        }
    }

    @SuppressWarnings("deprecation")
    private void startDownload(String url, String ua, String cd, String mime) {
        if (url == null || !url.startsWith("https://")) return;
        try {
            DownloadManager.Request r = new DownloadManager.Request(Uri.parse(url));
            r.setMimeType(mime);
            String ck = CookieManager.getInstance().getCookie(url);
            if (ck != null) r.addRequestHeader("Cookie", ck);
            r.addRequestHeader("User-Agent", ua);
            r.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
            r.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName(url, cd, mime));
            ((DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE)).enqueue(r);
            Toast.makeText(this, "Downloading...", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Download failed", Toast.LENGTH_SHORT).show();
        }
    }

    // ------------------------------------------------------------------ offline screen

    private void showOffline(String title, String text) {
        ((android.widget.TextView) findViewById(R.id.offlineTitle)).setText(title);
        ((android.widget.TextView) findViewById(R.id.offlineText)).setText(text);
        offline.setVisibility(View.VISIBLE);
        progress.setVisibility(View.GONE);
        swipe.setRefreshing(false);
    }

    private void retryLoad() {
        offline.setVisibility(View.GONE);
        String u = web.getUrl();
        if (u == null || u.equals("about:blank") || u.length() == 0) web.loadUrl(AppConfig.siteUrl(this));
        else web.reload();
    }

    // ------------------------------------------------------------------ opening links from notifications

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent(intent);
    }

    private void handleIntent(Intent intent) {
        String target = AppConfig.siteUrl(this);
        if (intent != null) {
            PushApi.event(this, intent.getStringExtra("mid"), "opened");
            String url = intent.getStringExtra("url");
            if (url != null && url.length() > 0) {
                String full = url.startsWith("https://") ? url : AppConfig.siteUrl(this) + (url.startsWith("/") ? url.substring(1) : url);
                try {
                    if (AppConfig.isSiteHost(this, Uri.parse(full).getHost())) target = full;   // notifications may only open your own site
                } catch (Exception ignored) {
                }
            }
        }
        offline.setVisibility(View.GONE);
        web.loadUrl(target);
    }

    // ------------------------------------------------------------------ push registration

    private void syncPush() {
        long now = System.currentTimeMillis();
        if (now - lastSync < 60000 || !PushApi.firebaseConfigured(this)) return;
        lastSync = now;
        try {
            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener<String>() {
                @Override
                public void onComplete(Task<String> t) {
                    if (!t.isSuccessful() || t.getResult() == null) return;
                    String tok = t.getResult();
                    PushApi.saveToken(MainActivity.this, tok);
                    String ck = CookieManager.getInstance().getCookie(AppConfig.siteUrl(MainActivity.this));
                    if (ck != null && ck.length() > 0) PushApi.register(MainActivity.this, tok, ck);
                }
            });
        } catch (Throwable ignored) {
        }
    }

    private void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33 && getApplicationInfo().targetSdkVersion >= 33
                && ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, REQ_NOTIF);
        }
    }

    private void remindNotificationsOff() {
        SharedPreferences p = getSharedPreferences("m7s_ui", MODE_PRIVATE);
        long last = p.getLong("notif_ask", 0);
        if (NotificationManagerCompat.from(this).areNotificationsEnabled() || System.currentTimeMillis() - last < 3L * 86400000L) return;
        p.edit().putLong("notif_ask", System.currentTimeMillis()).apply();
        new AlertDialog.Builder(this).setTitle("Turn on notifications")
                .setMessage("Get match reminders, room details, wallet updates and offers instantly.")
                .setPositiveButton("Open settings", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int w) {
                        openNotificationSettings();
                    }
                }).setNegativeButton("Not now", null).show();
    }

    private void openNotificationSettings() {
        try {
            Intent i = new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
            i.putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName());
            startActivity(i);
        } catch (Exception e) {
            startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + getPackageName())));
        }
    }

    // ------------------------------------------------------------------ small JavaScript bridge (only your own site may use it)

    private class Bridge {
        private boolean trusted() {
            return AppConfig.isSiteHost(MainActivity.this, currentHost);
        }

        @JavascriptInterface
        public String appVersion() {
            return trusted() ? PushApi.versionName(MainActivity.this) : "";
        }

        @JavascriptInterface
        public boolean notificationsEnabled() {
            return trusted() && NotificationManagerCompat.from(MainActivity.this).areNotificationsEnabled();
        }

        @JavascriptInterface
        public void openNotificationSettings() {
            if (!trusted()) return;
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    MainActivity.this.openNotificationSettings();
                }
            });
        }

        @JavascriptInterface
        public void share(final String text) {
            if (!trusted() || text == null) return;
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Intent i = new Intent(Intent.ACTION_SEND);
                    i.setType("text/plain");
                    i.putExtra(Intent.EXTRA_TEXT, text.length() > 2000 ? text.substring(0, 2000) : text);
                    startActivity(Intent.createChooser(i, "Share"));
                }
            });
        }

        @JavascriptInterface
        public void retry() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    retryLoad();
                }
            });
        }
    }

    // ------------------------------------------------------------------ lifecycle

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        if (req == REQ_FILE && filePathCb != null) {
            filePathCb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(res, data));
            filePathCb = null;
            return;
        }
        super.onActivityResult(req, res, data);
    }

    @Override
    protected void onResume() {
        super.onResume();
        web.onResume();
        remindNotificationsOff();
    }

    @Override
    protected void onPause() {
        web.onPause();
        CookieManager.getInstance().flush();       // keeps the login even if the system kills the app
        super.onPause();
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    @Override
    protected void onDestroy() {
        try {
            web.stopLoading();
            ((ViewGroup) web.getParent()).removeView(web);
            web.destroy();
        } catch (Exception ignored) {
        }
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        if (customView != null) {
            chrome.onHideCustomView();
            return;
        }
        if (offline.getVisibility() == View.VISIBLE) {
            offline.setVisibility(View.GONE);
            if (web.canGoBack()) {
                web.goBack();
                return;
            }
        }
        if (web.canGoBack()) {
            web.goBack();
            return;
        }
        if (System.currentTimeMillis() - backAt < 2000) {
            super.onBackPressed();
        } else {
            backAt = System.currentTimeMillis();
            Toast.makeText(this, "Press back again to exit", Toast.LENGTH_SHORT).show();
        }
    }
}
// Developed By M7S | Telegram: @M7S_7M
