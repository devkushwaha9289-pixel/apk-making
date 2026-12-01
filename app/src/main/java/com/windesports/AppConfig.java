package com.windesports;

import android.content.Context;
import android.net.Uri;

/** Reads the values from res/values/app_config.xml. */
public class AppConfig {

    public static boolean pullToRefresh(Context c) { return c.getResources().getBoolean(R.bool.pull_to_refresh); }

    public static boolean lockPortrait(Context c) { return c.getResources().getBoolean(R.bool.lock_portrait); }

    public static boolean secureScreens(Context c) { return c.getResources().getBoolean(R.bool.secure_screens); }

    public static int splashMinMs(Context c) { return c.getResources().getInteger(R.integer.splash_min_ms); }

    public static String siteUrl(Context c) {
        String u = c.getString(R.string.site_url).trim();
        if (!u.endsWith("/")) u = u + "/";
        return u;
    }

    public static String siteHost(Context c) {
        try {
            String h = Uri.parse(siteUrl(c)).getHost();
            return h == null ? "" : h.toLowerCase();
        } catch (Exception e) {
            return "";
        }
    }

    /** The website itself or one of the extra hosts (payment pages) from app_config.xml. */
    public static boolean isTrustedHost(Context c, String host) {
        if (host == null) return false;
        host = host.toLowerCase();
        String site = siteHost(c);
        if (site.length() > 0 && (host.equals(site) || host.endsWith("." + site))) return true;
        String[] extra = c.getString(R.string.allowed_hosts).split(",");
        for (int i = 0; i < extra.length; i++) {
            String h = extra[i].trim().toLowerCase();
            if (h.length() > 0 && (host.equals(h) || host.endsWith("." + h))) return true;
        }
        return false;
    }

    /** Only the website's own pages (never other hosts) may be opened from a notification. */
    public static boolean isSiteHost(Context c, String host) {
        if (host == null) return false;
        String site = siteHost(c);
        host = host.toLowerCase();
        return site.length() > 0 && (host.equals(site) || host.endsWith("." + site));
    }
}
// Developed By M7S | Telegram: @M7S_7M
