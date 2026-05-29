package com.eidlink.idocr.e;

/* compiled from: CFBBlockCipherMac.java */
/* loaded from: classes.dex */
public class x7 implements n6 {
    public byte[] a;
    public byte[] b;
    public int c;
    public b8 d;
    public u8 e;
    public int f;

    public x7(e6 e6Var) {
        this(e6Var, 8, (e6Var.b() * 8) / 2, null);
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(h6 h6Var) {
        a();
        this.d.a(h6Var);
    }

    @Override // com.eidlink.idocr.e.n6
    public int b() {
        return this.f;
    }

    @Override // com.eidlink.idocr.e.n6
    public int doFinal(byte[] bArr, int i) {
        int iA = this.d.a();
        u8 u8Var = this.e;
        if (u8Var == null) {
            while (true) {
                int i2 = this.c;
                if (i2 >= iA) {
                    break;
                }
                this.b[i2] = 0;
                this.c = i2 + 1;
            }
        } else {
            u8Var.a(this.b, this.c);
        }
        this.d.a(this.b, 0, this.a, 0);
        this.d.a(this.a);
        System.arraycopy(this.a, 0, bArr, i, this.f);
        a();
        return this.f;
    }

    public x7(e6 e6Var, int i, int i2, u8 u8Var) {
        this.e = null;
        if (i2 % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        this.a = new byte[e6Var.b()];
        b8 b8Var = new b8(e6Var, i);
        this.d = b8Var;
        this.e = u8Var;
        this.f = i2 / 8;
        this.b = new byte[b8Var.a()];
        this.c = 0;
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(byte b) {
        int i = this.c;
        byte[] bArr = this.b;
        if (i == bArr.length) {
            this.d.a(bArr, 0, this.a, 0);
            this.c = 0;
        }
        byte[] bArr2 = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        bArr2[i2] = b;
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(byte[] bArr, int i, int i2) {
        if (i2 >= 0) {
            int iA = this.d.a();
            int i3 = this.c;
            int i4 = iA - i3;
            if (i2 > i4) {
                System.arraycopy(bArr, i, this.b, i3, i4);
                this.d.a(this.b, 0, this.a, 0);
                this.c = 0;
                i2 -= i4;
                i += i4;
                while (i2 > iA) {
                    this.d.a(bArr, i, this.a, 0);
                    i2 -= iA;
                    i += iA;
                }
            }
            System.arraycopy(bArr, i, this.b, this.c, i2);
            this.c += i2;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }

    @Override // com.eidlink.idocr.e.n6
    public void a() {
        int i = 0;
        while (true) {
            byte[] bArr = this.b;
            if (i < bArr.length) {
                bArr[i] = 0;
                i++;
            } else {
                this.c = 0;
                this.d.b();
                return;
            }
        }
    }
}
