package com.eidlink.idocr.e;

import android.content.Context;

/* compiled from: EidAppUtils.java */
/* loaded from: classes.dex */
public class u {
    public static synchronized String a(Context context) {
        try {
        } catch (Exception e) {
            b0.a(e);
            return null;
        }
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
    }
}
