package com.eidlink.idocr.e;

/* compiled from: PKCS5S2ParametersGenerator.java */
/* loaded from: classes.dex */
public class v7 extends p6 {
    public n6 d;
    public byte[] e;

    public v7(k6 k6Var) {
        z7 z7Var = new z7(k6Var);
        this.d = z7Var;
        this.e = new byte[z7Var.b()];
    }

    public final void a(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2) {
        if (i == 0) {
            throw new IllegalArgumentException("iteration count must be at least 1.");
        }
        if (bArr != null) {
            this.d.a(bArr, 0, bArr.length);
        }
        this.d.a(bArr2, 0, bArr2.length);
        this.d.doFinal(this.e, 0);
        byte[] bArr4 = this.e;
        System.arraycopy(bArr4, 0, bArr3, i2, bArr4.length);
        for (int i3 = 1; i3 < i; i3++) {
            n6 n6Var = this.d;
            byte[] bArr5 = this.e;
            n6Var.a(bArr5, 0, bArr5.length);
            this.d.doFinal(this.e, 0);
            int i4 = 0;
            while (true) {
                byte[] bArr6 = this.e;
                if (i4 != bArr6.length) {
                    int i5 = i2 + i4;
                    bArr3[i5] = (byte) (bArr6[i4] ^ bArr3[i5]);
                    i4++;
                }
            }
        }
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 b(int i) {
        int i2 = i / 8;
        return new k9(fk.a(c(i2), 0, i2), 0, i2);
    }

    public final byte[] c(int i) {
        int i2;
        int iB = this.d.b();
        int i3 = ((i + iB) - 1) / iB;
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[i3 * iB];
        this.d.a(new k9(this.a));
        int i4 = 0;
        for (int i5 = 1; i5 <= i3; i5++) {
            while (true) {
                byte b = (byte) (bArr[i2] + 1);
                bArr[i2] = b;
                i2 = b == 0 ? i2 - 1 : 3;
            }
            a(this.b, this.c, bArr, bArr2, i4);
            i4 += iB;
        }
        return bArr2;
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 a(int i, int i2) {
        int i3 = i / 8;
        int i4 = i2 / 8;
        byte[] bArrC = c(i3 + i4);
        return new l9(new k9(bArrC, 0, i3), bArrC, i3, i4);
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 a(int i) {
        return b(i);
    }
}
