package com.windesports;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Log;

import androidx.core.app.NotificationManagerCompat;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Locale;

/** Firebase start-up + talking to your server (register phone, report delivered / opened). */
public class PushApi {

    private static final String PREFS = "m7s_push";

    private static boolean ok(String v) {
        return v != null && v.trim().length() > 4 && !v.trim().startsWith("PASTE");
    }

    public static boolean firebaseConfigured(Context c) {
        return ok(c.getString(R.string.fb_api_key)) && ok(c.getString(R.string.fb_app_id))
                && ok(c.getString(R.string.fb_project_id)) && ok(c.getString(R.string.fb_sender_id));
    }

    public static void initFirebase(Context c) {
        try {
            if (!firebaseConfigured(c)) return;
            if (FirebaseApp.getApps(c).isEmpty()) {
                FirebaseOptions o = new FirebaseOptions.Builder()
                        .setApiKey(c.getString(R.string.fb_api_key).trim())
                        .setApplicationId(c.getString(R.string.fb_app_id).trim())
                        .setProjectId(c.getString(R.string.fb_project_id).trim())
                        .setGcmSenderId(c.getString(R.string.fb_sender_id).trim())
                        .build();
                FirebaseApp.initializeApp(c, o);
            }
        } catch (Throwable t) {
            Log.w("M7S", "Firebase init failed: " + t);
        }
    }

    public static void saveToken(Context c, String token) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString("token", token).apply();
    }

    public static String savedToken(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("token", "");
    }

    private static String enc(String s) {
        try {
            return URLEncoder.encode(s == null ? "" : s, "UTF-8");
        } catch (Exception e) {
            return "";
        }
    }

    public static String versionName(Context c) {
        try {
            PackageInfo pi = c.getPackageManager().getPackageInfo(c.getPackageName(), 0);
            return pi.versionName == null ? "1.0.0" : pi.versionName;
        } catch (Exception e) {
            return "1.0.0";
        }
    }

    @SuppressWarnings("deprecation")
    public static int versionCode(Context c) {
        try {
            PackageInfo pi = c.getPackageManager().getPackageInfo(c.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? (int) pi.getLongVersionCode() : pi.versionCode;
        } catch (Exception e) {
            return 1;
        }
    }

    /** POST (https only). Returns the response text or null. Never call on the main thread. */
    static String post(String url, String body, String cookie) {
        HttpURLConnection c = null;
        try {
            if (!url.startsWith("https://")) return null;
            c = (HttpURLConnection) new URL(url).openConnection();
            c.setRequestMethod("POST");
            c.setConnectTimeout(10000);
            c.setReadTimeout(12000);
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            c.setRequestProperty("X-App-Client", "android");
            if (cookie != null && cookie.length() > 0) c.setRequestProperty("Cookie", cookie);
            OutputStream os = c.getOutputStream();
            os.write(body.getBytes("UTF-8"));
            os.close();
            int code = c.getResponseCode();
            InputStream is = code >= 400 ? c.getErrorStream() : c.getInputStream();
            if (is == null) return "";
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            byte[] buf = new byte[2048];
            int n;
            while ((n = is.read(buf)) > 0 && bo.size() < 20000) bo.write(buf, 0, n);
            is.close();
            return bo.toString("UTF-8");
        } catch (Exception e) {
            return null;
        } finally {
            if (c != null) c.disconnect();
        }
    }

    /** Tell the server about this phone (needs the player to be logged in: the WebView cookie is sent). */
    public static void register(final Context ctx, final String token, final String cookie) {
        final Context app = ctx.getApplicationContext();
        new Thread(new Runnable() {
            @Override
            public void run() {
                String body = "action=register&token=" + enc(token)
                        + "&app_version=" + enc(versionName(app))
                        + "&app_vc=" + versionCode(app)
                        + "&model=" + enc(Build.MANUFACTURER + " " + Build.MODEL)
                        + "&os=" + enc(Build.VERSION.RELEASE)
                        + "&locale=" + enc(Locale.getDefault().toString())
                        + "&enabled=" + (NotificationManagerCompat.from(app).areNotificationsEnabled() ? "1" : "0");
                post(AppConfig.siteUrl(app) + "api/push_register.php", body, cookie);
            }
        }).start();
    }

    /** event = "delivered" or "opened". */
    public static void event(final Context ctx, final String mid, final String event) {
        if (mid == null || mid.length() == 0) return;
        final Context app = ctx.getApplicationContext();
        final String token = savedToken(app);
        if (token.length() == 0) return;
        new Thread(new Runnable() {
            @Override
            public void run() {
                post(AppConfig.siteUrl(app) + "api/push_event.php", "mid=" + enc(mid) + "&token=" + enc(token) + "&event=" + enc(event), null);
            }
        }).start();
    }
}
// Developed By M7S | Telegram: @M7S_7M
