package com.alipay.alipaysecuritysdk.modules.x;

/* compiled from: JSONException.java */
/* loaded from: classes.dex */
public class i1 extends Exception {
    public Throwable a;

    public i1(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.a;
    }

    public i1(Throwable th) {
        super(th.getMessage());
        this.a = th;
    }
}
