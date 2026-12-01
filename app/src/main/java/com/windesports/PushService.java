package com.windesports;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.CookieManager;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/**
 * Receives push messages. The server sends "data" messages, so this code always runs (app open, in background or closed)
 * and draws the notification itself: right channel, big picture, tap link and delivery / open tracking.
 */
public class PushService extends FirebaseMessagingService {

    @Override
    public void onNewToken(final String token) {
        PushApi.saveToken(this, token);
        // read the login cookie on the main thread, then tell the server
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                String cookie = CookieManager.getInstance().getCookie(AppConfig.siteUrl(PushService.this));
                if (cookie != null && cookie.length() > 0) PushApi.register(PushService.this, token, cookie);
            }
        });
    }

    @Override
    public void onMessageReceived(RemoteMessage msg) {
        Map<String, String> d = msg.getData();
        String title = d.get("title");
        String body = d.get("body");
        if ((title == null || title.length() == 0) && msg.getNotification() != null) {   // plain Firebase-console message
            title = msg.getNotification().getTitle();
            body = msg.getNotification().getBody();
        }
        if (title == null && body == null) return;
        if (!NotificationManagerCompat.from(this).areNotificationsEnabled()) return;

        Channels.ensure(this);
        boolean silent = "0".equals(d.get("snd"));
        String channel = silent ? "m7s_silent" : Channels.safe(d.get("ch"));
        String mid = d.get("mid");
        String url = d.get("url");
        String tag = d.get("tag");

        Intent open = new Intent(this, MainActivity.class);
        open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        if (url != null) open.putExtra("url", url);
        if (mid != null) open.putExtra("mid", mid);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT | (Build.VERSION.SDK_INT >= 23 ? PendingIntent.FLAG_IMMUTABLE : 0);
        int id = (tag != null && tag.length() > 0) ? tag.hashCode() : (int) (System.currentTimeMillis() & 0x7fffffff);
        PendingIntent pi = PendingIntent.getActivity(this, id, open, flags);

        NotificationCompat.Builder b = new NotificationCompat.Builder(this, channel)
                .setSmallIcon(R.drawable.ic_stat)
                .setColor(getResources().getColor(R.color.theme_color))
                .setContentTitle(title == null ? getString(R.string.app_name) : title)
                .setContentText(body == null ? "" : body)
                .setAutoCancel(true)
                .setContentIntent(pi)
                .setPriority(silent ? NotificationCompat.PRIORITY_LOW : ("m7s_promo".equals(channel) ? NotificationCompat.PRIORITY_DEFAULT : NotificationCompat.PRIORITY_HIGH))
                .setCategory(NotificationCompat.CATEGORY_MESSAGE);
        if (silent) {
            b.setSound(null);
            b.setVibrate(null);
        } else {
            b.setDefaults(NotificationCompat.DEFAULT_ALL);
        }

        // up to two action buttons (text + page to open)
        for (int i = 1; i <= 2; i++) {
            String bt = d.get("a" + i + "_t");
            String bu = d.get("a" + i + "_u");
            if (bt == null || bt.length() == 0 || bu == null || bu.length() == 0) continue;
            Intent ai = new Intent(this, MainActivity.class);
            ai.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            ai.putExtra("url", bu);
            if (mid != null) ai.putExtra("mid", mid);
            ai.setAction("m7s.action." + i + "." + id);
            b.addAction(0, bt, PendingIntent.getActivity(this, id + i, ai, flags));
        }

        Bitmap pic = fetchBitmap(d.get("image"));
        if (pic != null) {
            b.setLargeIcon(pic);
            b.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(pic).bigLargeIcon((Bitmap) null).setSummaryText(body));
        } else {
            b.setStyle(new NotificationCompat.BigTextStyle().bigText(body));
        }

        try {
            NotificationManagerCompat.from(this).notify(id, b.build());
            PushApi.event(this, mid, "delivered");
        } catch (Exception ignored) {
        }
    }

    /** https images only, max 3 MB, scaled down. Returns null on any problem (the text notification still shows). */
    private Bitmap fetchBitmap(String u) {
        if (u == null || !u.startsWith("https://")) return null;
        HttpURLConnection c = null;
        try {
            c = (HttpURLConnection) new URL(u).openConnection();
            c.setConnectTimeout(6000);
            c.setReadTimeout(8000);
            InputStream in = c.getInputStream();
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) > 0) {
                bo.write(buf, 0, n);
                if (bo.size() > 3 * 1024 * 1024) return null;
            }
            in.close();
            byte[] data = bo.toByteArray();
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(data, 0, data.length, o);
            int sample = 1;
            while (o.outWidth / sample > 1024) sample *= 2;
            o = new BitmapFactory.Options();
            o.inSampleSize = sample;
            return BitmapFactory.decodeByteArray(data, 0, data.length, o);
        } catch (Exception e) {
            return null;
        } finally {
            if (c != null) c.disconnect();
        }
    }
}
// Developed By M7S | Telegram: @M7S_7M
