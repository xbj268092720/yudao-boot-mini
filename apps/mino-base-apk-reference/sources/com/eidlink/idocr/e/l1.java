package com.eidlink.idocr.e;

/* compiled from: ASN1ParsingException.java */
/* loaded from: classes.dex */
public class l1 extends IllegalStateException {
    public Throwable V;

    public l1(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.V;
    }

    public l1(String str, Throwable th) {
        super(str);
        this.V = th;
    }
}
