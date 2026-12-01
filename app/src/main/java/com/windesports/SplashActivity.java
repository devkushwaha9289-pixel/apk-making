package com.windesports;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Splash screen: logo animation while the app asks your server (api/app_config.php) whether the site is in maintenance
 * or a newer app version is required. Then it opens the web app. Total delay is as short as the network allows.
 */
public class SplashActivity extends AppCompatActivity {

    private final Handler ui = new Handler(Looper.getMainLooper());
    private long started;
    private boolean finished = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (AppConfig.lockPortrait(this)) setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_splash);
        started = SystemClock.elapsedRealtime();

        TextView ver = (TextView) findViewById(R.id.splashVersion);
        ver.setText("v" + PushApi.versionName(this));

        android.view.View logo = findViewById(R.id.splashLogo);
        logo.setAlpha(0f);
        logo.setScaleX(0.82f);
        logo.setScaleY(0.82f);
        logo.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(480).start();
        findViewById(R.id.splashTitle).setAlpha(0f);
        findViewById(R.id.splashTitle).animate().alpha(1f).setStartDelay(160).setDuration(420).start();
        findViewById(R.id.splashTagline).setAlpha(0f);
        findViewById(R.id.splashTagline).animate().alpha(1f).setStartDelay(260).setDuration(420).start();

        begin();
    }

    private boolean online() {
        try {
            ConnectivityManager cm = (ConnectivityManager) getSystemService(CONNECTIVITY_SERVICE);
            NetworkInfo ni = cm == null ? null : cm.getActiveNetworkInfo();
            return ni != null && ni.isConnected();
        } catch (Exception e) {
            return true;
        }
    }

    private void begin() {
        if (!online()) {
            dialog("No internet", "Please connect to the internet and try again.", "Retry", new Runnable() {
                @Override
                public void run() {
                    begin();
                }
            }, "Exit");
            return;
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                final JSONObject cfg = fetchConfig();
                long wait = Math.max(0, AppConfig.splashMinMs(SplashActivity.this) - (SystemClock.elapsedRealtime() - started));
                ui.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        decide(cfg);
                    }
                }, wait);
            }
        }).start();
    }

    private JSONObject fetchConfig() {
        HttpURLConnection c = null;
        try {
            String u = AppConfig.siteUrl(this) + "api/app_config.php?vc=" + PushApi.versionCode(this);
            if (!u.startsWith("https://")) return null;
            c = (HttpURLConnection) new URL(u).openConnection();
            c.setConnectTimeout(5000);
            c.setReadTimeout(5000);
            c.setRequestProperty("X-App-Client", "android");
            InputStream in = c.getInputStream();
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            byte[] buf = new byte[2048];
            int n;
            while ((n = in.read(buf)) > 0 && bo.size() < 20000) bo.write(buf, 0, n);
            in.close();
            return new JSONObject(bo.toString("UTF-8"));
        } catch (Exception e) {
            return null;       // server slow or unreachable: do not block the player, just open the app
        } finally {
            if (c != null) c.disconnect();
        }
    }

    private void decide(JSONObject cfg) {
        if (isFinishing()) return;
        if (cfg != null) {
            if (cfg.optBoolean("maintenance", false)) {
                dialog("Under maintenance", cfg.optString("message", "We will be back shortly."), "Retry", new Runnable() {
                    @Override
                    public void run() {
                        begin();
                    }
                }, "Exit");
                return;
            }
            final String apk = cfg.optString("apk_url", "");
            if (cfg.optBoolean("force_update", false)) {
                dialogNoCancel("Update required", cfg.optString("update_message", "Please update the app to continue."), apk.length() > 0 ? "Update now" : "OK", new Runnable() {
                    @Override
                    public void run() {
                        if (apk.length() > 0) openLink(apk);
                        finish();
                    }
                });
                return;
            }
            if (cfg.optBoolean("update_available", false) && apk.length() > 0) {
                dialog("New version available", cfg.optString("update_message", "A new version is available."), "Update", new Runnable() {
                    @Override
                    public void run() {
                        openLink(apk);
                        finish();
                    }
                }, "Later", new Runnable() {
                    @Override
                    public void run() {
                        openMain();
                    }
                });
                return;
            }
        }
        openMain();
    }

    private void openLink(String url) {
        try {
            if (url.startsWith("https://")) startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (ActivityNotFoundException ignored) {
        }
    }

    private void openMain() {
        if (finished) return;
        finished = true;
        Intent i = new Intent(this, MainActivity.class);
        if (getIntent() != null && getIntent().getExtras() != null) i.putExtras(getIntent().getExtras());
        startActivity(i);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }

    private void dialogNoCancel(String title, String msg, String ok, final Runnable onOk) {
        new AlertDialog.Builder(this).setTitle(title).setMessage(msg).setCancelable(false)
                .setPositiveButton(ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int w) {
                        onOk.run();
                    }
                }).show();
    }

    private void dialog(String title, String msg, String ok, final Runnable onOk, String cancel) {
        dialog(title, msg, ok, onOk, cancel, new Runnable() {
            @Override
            public void run() {
                finish();
            }
        });
    }

    private void dialog(String title, String msg, String ok, final Runnable onOk, String cancel, final Runnable onCancel) {
        new AlertDialog.Builder(this).setTitle(title).setMessage(msg).setCancelable(false)
                .setPositiveButton(ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int w) {
                        onOk.run();
                    }
                })
                .setNegativeButton(cancel, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int w) {
                        onCancel.run();
                    }
                }).show();
    }
}
// Developed By M7S | Telegram: @M7S_7M
