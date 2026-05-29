package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;

/* compiled from: CommonService.java */
/* loaded from: classes.dex */
public class b0 {
    public static b0 a;
    public Context b;
    public String c;
    public String d;
    public g0 e = new m0();
    public d0 f = new h0();
    public f0 g = new k0();
    public e0 h = new i0();
    public l0 i = new l0();
    public c0 j = new j0();

    public static b0 b() {
        if (a == null) {
            synchronized (b0.class) {
                if (a == null) {
                    a = new b0();
                }
            }
        }
        return a;
    }

    public Context a() {
        return this.b;
    }

    public boolean c() {
        return this.b != null;
    }
}
