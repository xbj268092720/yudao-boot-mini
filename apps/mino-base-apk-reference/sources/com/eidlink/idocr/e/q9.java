package com.eidlink.idocr.e;

/* compiled from: RC5Parameters.java */
/* loaded from: classes.dex */
public class q9 implements h6 {
    public byte[] V;

    public q9(byte[] bArr, int i) {
        if (bArr.length > 255) {
            throw new IllegalArgumentException("RC5 key length can be no greater than 255");
        }
        byte[] bArr2 = new byte[bArr.length];
        this.V = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }
}
