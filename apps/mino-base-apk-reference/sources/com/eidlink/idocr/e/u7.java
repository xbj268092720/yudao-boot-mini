package com.eidlink.idocr.e;

/* compiled from: PKCS5S1ParametersGenerator.java */
/* loaded from: classes.dex */
public class u7 extends p6 {
    public k6 d;

    public u7(k6 k6Var) {
        this.d = k6Var;
    }

    public final byte[] a() {
        int iB = this.d.b();
        byte[] bArr = new byte[iB];
        k6 k6Var = this.d;
        byte[] bArr2 = this.a;
        k6Var.a(bArr2, 0, bArr2.length);
        k6 k6Var2 = this.d;
        byte[] bArr3 = this.b;
        k6Var2.a(bArr3, 0, bArr3.length);
        this.d.doFinal(bArr, 0);
        for (int i = 1; i < this.c; i++) {
            this.d.a(bArr, 0, iB);
            this.d.doFinal(bArr, 0);
        }
        return bArr;
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 b(int i) {
        int i2 = i / 8;
        if (i2 <= this.d.b()) {
            return new k9(a(), 0, i2);
        }
        throw new IllegalArgumentException("Can't generate a derived key " + i2 + " bytes long.");
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 a(int i, int i2) {
        int i3 = i / 8;
        int i4 = i2 / 8;
        int i5 = i3 + i4;
        if (i5 <= this.d.b()) {
            byte[] bArrA = a();
            return new l9(new k9(bArrA, 0, i3), bArrA, i3, i4);
        }
        throw new IllegalArgumentException("Can't generate a derived key " + i5 + " bytes long.");
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 a(int i) {
        return b(i);
    }
}
