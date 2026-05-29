package com.eidlink.idocr.e;

/* compiled from: SHAKEDigest.java */
/* loaded from: classes.dex */
public class m7 extends b7 implements x6 {
    public m7(int i) {
        super(c(i));
    }

    public static int c(int i) {
        if (i == 128 || i == 256) {
            return i;
        }
        throw new IllegalArgumentException("'bitLength' " + i + " not supported for SHAKE");
    }

    @Override // com.eidlink.idocr.e.x6
    public int b(byte[] bArr, int i, int i2) {
        int iD = d(bArr, i, i2);
        a();
        return iD;
    }

    public int d(byte[] bArr, int i, int i2) {
        if (!this.f) {
            a(15, 4);
        }
        a(bArr, i, i2 * 8);
        return i2;
    }

    @Override // com.eidlink.idocr.e.b7, com.eidlink.idocr.e.k6
    public int doFinal(byte[] bArr, int i) {
        return b(bArr, i, b());
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "SHAKE" + this.e;
    }
}
