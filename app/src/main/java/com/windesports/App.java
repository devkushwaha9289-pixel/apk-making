package com.windesports;

import android.app.Application;

/** Starts Firebase from the values in res/values/firebase_config.xml (no google-services plugin needed - works in AIDE). */
public class App extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        PushApi.initFirebase(this);
        Channels.ensure(this);
    }
}
// Developed By M7S | Telegram: @M7S_7M
