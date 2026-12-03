package com.gaming.freefireesports;

import android.content.Context;
import android.widget.Toast;

/** Chhota replacement for the TastyToast library (Sketchware export me library nahi thi). */
public class TastyToast {
    public static final int LENGTH_SHORT = 0;
    public static final int LENGTH_LONG = 1;
    public static final int SUCCESS = 1;
    public static final int WARNING = 2;
    public static final int ERROR = 3;
    public static final int INFO = 4;
    public static final int DEFAULT = 5;
    public static final int CONFUSING = 6;

    public static Toast makeText(Context context, CharSequence msg, int length, int type) {
        Toast t = Toast.makeText(context, msg, length == LENGTH_LONG ? Toast.LENGTH_LONG : Toast.LENGTH_SHORT);
        t.show();
        return t;
    }
}
