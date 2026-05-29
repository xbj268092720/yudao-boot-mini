package com.eidlink.idocr.e;

/* compiled from: EncoderException.java */
/* loaded from: classes.dex */
public class qk extends IllegalStateException {
    public Throwable V;

    public qk(String str, Throwable th) {
        super(str);
        this.V = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.V;
    }
}
