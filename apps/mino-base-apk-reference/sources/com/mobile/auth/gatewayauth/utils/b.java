package com.mobile.auth.gatewayauth.utils;

import android.content.Context;
import android.graphics.Typeface;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.io.File;

/* loaded from: classes2.dex */
public class b {
    public static Typeface a(Context context, String str) {
        try {
            return str.contains("/storage/emulated/0/Android/data/") ? Typeface.createFromFile(new File(str)) : Typeface.createFromAsset(context.getAssets(), str);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
