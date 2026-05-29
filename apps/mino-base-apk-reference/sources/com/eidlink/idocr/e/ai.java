package com.eidlink.idocr.e;

/* compiled from: WOTSPlusPublicKeyParameters.java */
/* loaded from: classes.dex */
public final class ai {
    public final byte[][] a;

    public ai(zh zhVar, byte[][] bArr) {
        if (zhVar == null) {
            throw new NullPointerException("params == null");
        }
        if (bArr == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (mi.b(bArr)) {
            throw new NullPointerException("publicKey byte array == null");
        }
        if (bArr.length != zhVar.c()) {
            throw new IllegalArgumentException("wrong publicKey size");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2.length != zhVar.b()) {
                throw new IllegalArgumentException("wrong publicKey format");
            }
        }
        this.a = mi.a(bArr);
    }

    public byte[][] a() {
        return mi.a(this.a);
    }
}
