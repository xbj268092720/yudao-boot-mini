package com.cmic.sso.sdk.view;

/* loaded from: classes.dex */
public class b {
    private static b a;
    private a b;

    public interface a {
        void a();
    }

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    public a b() {
        return this.b;
    }
}
