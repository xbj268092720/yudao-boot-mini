package com.eidlink.idocr.e;

/* compiled from: OpenSSLPBEParametersGenerator.java */
/* loaded from: classes.dex */
public class s7 extends p6 {
    public k6 d = s9.a();

    @Override // com.eidlink.idocr.e.p6
    public h6 a(int i, int i2) {
        int i3 = i / 8;
        int i4 = i2 / 8;
        byte[] bArrC = c(i3 + i4);
        return new l9(new k9(bArrC, 0, i3), bArrC, i3, i4);
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 b(int i) {
        int i2 = i / 8;
        return new k9(c(i2), 0, i2);
    }

    public final byte[] c(int i) {
        int iB = this.d.b();
        byte[] bArr = new byte[iB];
        byte[] bArr2 = new byte[i];
        int i2 = 0;
        while (true) {
            k6 k6Var = this.d;
            byte[] bArr3 = this.a;
            k6Var.a(bArr3, 0, bArr3.length);
            k6 k6Var2 = this.d;
            byte[] bArr4 = this.b;
            k6Var2.a(bArr4, 0, bArr4.length);
            this.d.doFinal(bArr, 0);
            int i3 = i > iB ? iB : i;
            System.arraycopy(bArr, 0, bArr2, i2, i3);
            i2 += i3;
            i -= i3;
            if (i == 0) {
                return bArr2;
            }
            this.d.a();
            this.d.a(bArr, 0, iB);
        }
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 a(int i) {
        return b(i);
    }
}
