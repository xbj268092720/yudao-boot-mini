package com.alipay.sdk.m.d;

import android.content.Context;

/* loaded from: classes.dex */
public class d implements com.alipay.sdk.m.c.b {
    @Override // com.alipay.sdk.m.c.b
    public String a(Context context) throws NoSuchMethodException, SecurityException {
        if (context == null) {
            return null;
        }
        boolean zA = com.alipay.sdk.m.n0.b.a();
        com.alipay.sdk.m.e.a.b("getOAID", "isSupported", Boolean.valueOf(zA));
        if (zA) {
            return com.alipay.sdk.m.n0.b.b(context);
        }
        return null;
    }
}
