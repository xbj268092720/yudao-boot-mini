package com.eidlink.idocr.e;

import java.security.SecureRandom;

/* compiled from: RFC3211WrapEngine.java */
/* loaded from: classes.dex */
public class r7 implements w6 {
    public d8 a;
    public l9 b;
    public boolean c;
    public SecureRandom d;

    public r7(e6 e6Var) {
        this.a = new d8(e6Var);
    }

    @Override // com.eidlink.idocr.e.w6
    public byte[] a(byte[] bArr, int i, int i2) {
        if (!this.c) {
            throw new IllegalStateException("not set for wrapping");
        }
        this.a.init(true, this.b);
        int iB = this.a.b();
        int i3 = i2 + 4;
        int i4 = iB * 2;
        byte[] bArr2 = i3 < i4 ? new byte[i4] : new byte[i3 % iB == 0 ? i3 : ((i3 / iB) + 1) * iB];
        bArr2[0] = (byte) i2;
        bArr2[1] = (byte) (~bArr[i]);
        bArr2[2] = (byte) (~bArr[i + 1]);
        bArr2[3] = (byte) (~bArr[i + 2]);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        int length = bArr2.length - i3;
        byte[] bArr3 = new byte[length];
        this.d.nextBytes(bArr3);
        System.arraycopy(bArr3, 0, bArr2, i3, length);
        for (int i5 = 0; i5 < bArr2.length; i5 += iB) {
            this.a.a(bArr2, i5, bArr2, i5);
        }
        for (int i6 = 0; i6 < bArr2.length; i6 += iB) {
            this.a.a(bArr2, i6, bArr2, i6);
        }
        return bArr2;
    }

    @Override // com.eidlink.idocr.e.w6
    public byte[] b(byte[] bArr, int i, int i2) throws m6 {
        if (this.c) {
            throw new IllegalStateException("not set for unwrapping");
        }
        int iB = this.a.b();
        if (i2 < iB * 2) {
            throw new m6("input too short");
        }
        byte[] bArr2 = new byte[i2];
        byte[] bArr3 = new byte[iB];
        int i3 = 0;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        System.arraycopy(bArr, i, bArr3, 0, iB);
        this.a.init(false, new l9(this.b.b(), bArr3));
        for (int i4 = iB; i4 < i2; i4 += iB) {
            this.a.a(bArr2, i4, bArr2, i4);
        }
        System.arraycopy(bArr2, i2 - iB, bArr3, 0, iB);
        this.a.init(false, new l9(this.b.b(), bArr3));
        this.a.a(bArr2, 0, bArr2, 0);
        this.a.init(false, this.b);
        for (int i5 = 0; i5 < i2; i5 += iB) {
            this.a.a(bArr2, i5, bArr2, i5);
        }
        int i6 = bArr2[0];
        if ((i6 & 255) > i2 - 4) {
            throw new m6("wrapped key corrupted");
        }
        byte[] bArr4 = new byte[i6 & 255];
        System.arraycopy(bArr2, 4, bArr4, 0, i6);
        int i7 = 0;
        while (i3 != 3) {
            int i8 = i3 + 1;
            i7 |= ((byte) (~bArr2[i8])) ^ bArr4[i3];
            i3 = i8;
        }
        if (i7 == 0) {
            return bArr4;
        }
        throw new m6("wrapped key fails checksum");
    }

    @Override // com.eidlink.idocr.e.w6
    public String getAlgorithmName() {
        return this.a.c().getAlgorithmName() + "/RFC3211Wrap";
    }

    @Override // com.eidlink.idocr.e.w6
    public void init(boolean z, h6 h6Var) {
        this.c = z;
        if (h6Var instanceof m9) {
            m9 m9Var = (m9) h6Var;
            this.d = m9Var.b();
            this.b = (l9) m9Var.a();
        } else {
            if (z) {
                this.d = new SecureRandom();
            }
            this.b = (l9) h6Var;
        }
    }
}
