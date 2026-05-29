package com.eidlink.idocr.e;

import java.security.SecureRandom;

/* compiled from: PaddedBufferedBlockCipher.java */
/* loaded from: classes.dex */
public class y8 extends f6 {
    public u8 g;

    public y8(e6 e6Var, u8 u8Var) {
        this.d = e6Var;
        this.g = u8Var;
        this.a = new byte[e6Var.b()];
        this.b = 0;
    }

    @Override // com.eidlink.idocr.e.f6
    public void a(boolean z, h6 h6Var) {
        this.c = z;
        c();
        if (!(h6Var instanceof m9)) {
            this.g.a((SecureRandom) null);
            this.d.init(z, h6Var);
        } else {
            m9 m9Var = (m9) h6Var;
            this.g.a(m9Var.b());
            this.d.init(z, m9Var.a());
        }
    }

    @Override // com.eidlink.idocr.e.f6
    public int b(int i) {
        int i2 = i + this.b;
        byte[] bArr = this.a;
        int length = i2 % bArr.length;
        return length == 0 ? Math.max(0, i2 - bArr.length) : i2 - length;
    }

    public y8(e6 e6Var) {
        this(e6Var, new x8());
    }

    @Override // com.eidlink.idocr.e.f6
    public int a(int i) {
        int length;
        int i2 = i + this.b;
        byte[] bArr = this.a;
        int length2 = i2 % bArr.length;
        if (length2 == 0) {
            if (!this.c) {
                return i2;
            }
            length = bArr.length;
        } else {
            i2 -= length2;
            length = bArr.length;
        }
        return i2 + length;
    }

    @Override // com.eidlink.idocr.e.f6
    public int a(byte b, byte[] bArr, int i) {
        int i2 = this.b;
        byte[] bArr2 = this.a;
        int i3 = 0;
        if (i2 == bArr2.length) {
            int iA = this.d.a(bArr2, 0, bArr, i);
            this.b = 0;
            i3 = iA;
        }
        byte[] bArr3 = this.a;
        int i4 = this.b;
        this.b = i4 + 1;
        bArr3[i4] = b;
        return i3;
    }

    @Override // com.eidlink.idocr.e.f6
    public int a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (i2 >= 0) {
            int iA = a();
            int iB = b(i2);
            if (iB > 0 && iB + i3 > bArr2.length) {
                throw new o6("output buffer too short");
            }
            byte[] bArr3 = this.a;
            int length = bArr3.length;
            int i4 = this.b;
            int i5 = length - i4;
            int iA2 = 0;
            if (i2 > i5) {
                System.arraycopy(bArr, i, bArr3, i4, i5);
                int iA3 = this.d.a(this.a, 0, bArr2, i3) + 0;
                this.b = 0;
                i2 -= i5;
                i += i5;
                iA2 = iA3;
                while (i2 > this.a.length) {
                    iA2 += this.d.a(bArr, i, bArr2, i3 + iA2);
                    i2 -= iA;
                    i += iA;
                }
            }
            System.arraycopy(bArr, i, this.a, this.b, i2);
            this.b += i2;
            return iA2;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }

    @Override // com.eidlink.idocr.e.f6
    public int a(byte[] bArr, int i) {
        int iA;
        int iB = this.d.b();
        if (this.c) {
            if (this.b != iB) {
                iA = 0;
            } else if ((iB * 2) + i <= bArr.length) {
                iA = this.d.a(this.a, 0, bArr, i);
                this.b = 0;
            } else {
                c();
                throw new o6("output buffer too short");
            }
            this.g.a(this.a, this.b);
            return iA + this.d.a(this.a, 0, bArr, i + iA);
        }
        if (this.b == iB) {
            e6 e6Var = this.d;
            byte[] bArr2 = this.a;
            int iA2 = e6Var.a(bArr2, 0, bArr2, 0);
            this.b = 0;
            try {
                int iA3 = iA2 - this.g.a(this.a);
                System.arraycopy(this.a, 0, bArr, i, iA3);
                return iA3;
            } finally {
                c();
            }
        }
        c();
        throw new j6("last block incomplete in decryption");
    }
}
