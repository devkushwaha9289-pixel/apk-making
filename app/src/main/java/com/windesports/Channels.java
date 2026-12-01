package com.windesports;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

/** Notification channels - the player can change sound / importance of each one in Android settings. */
public class Channels {

    public static void ensure(Context c) {
        if (Build.VERSION.SDK_INT < 26) return;
        NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;
        make(nm, "m7s_alerts", "Important alerts", "Account and security messages", NotificationManager.IMPORTANCE_HIGH);
        make(nm, "m7s_matches", "Match updates", "Match reminders, room details and results", NotificationManager.IMPORTANCE_HIGH);
        make(nm, "m7s_wallet", "Wallet & payments", "Deposits, withdrawals and rewards", NotificationManager.IMPORTANCE_HIGH);
        make(nm, "m7s_promo", "Offers & news", "Offers, bonuses and announcements", NotificationManager.IMPORTANCE_DEFAULT);
        make(nm, "m7s_silent", "Silent", "Messages without sound", NotificationManager.IMPORTANCE_LOW);
    }

    private static void make(NotificationManager nm, String id, String name, String desc, int importance) {
        if (nm.getNotificationChannel(id) != null) return;
        NotificationChannel ch = new NotificationChannel(id, name, importance);
        ch.setDescription(desc);
        nm.createNotificationChannel(ch);
    }

    public static String safe(String id) {
        if ("m7s_matches".equals(id) || "m7s_wallet".equals(id) || "m7s_promo".equals(id) || "m7s_silent".equals(id)) return id;
        return "m7s_alerts";
    }
}
// Developed By M7S | Telegram: @M7S_7M
