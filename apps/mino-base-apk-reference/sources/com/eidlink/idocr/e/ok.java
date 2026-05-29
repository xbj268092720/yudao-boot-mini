package com.eidlink.idocr.e;

/* compiled from: DecoderException.java */
/* loaded from: classes.dex */
public class ok extends IllegalStateException {
    public Throwable V;

    public ok(String str, Throwable th) {
        super(str);
        this.V = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.V;
    }
}
