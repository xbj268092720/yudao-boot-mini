package com.eidlink.idocr.e;

/* compiled from: NHPublicKeyParameters.java */
/* loaded from: classes.dex */
public class jh extends d9 {
    public final byte[] V;

    public jh(byte[] bArr) {
        super(false);
        this.V = fk.a(bArr);
    }

    public byte[] a() {
        return fk.a(this.V);
    }
}
