package com.eidlink.idocr.e;

/* compiled from: CBCBlockCipherMac.java */
/* loaded from: classes.dex */
public class w7 implements n6 {
    public byte[] a;
    public byte[] b;
    public int c;
    public e6 d;
    public u8 e;
    public int f;

    public w7(e6 e6Var) {
        this(e6Var, (e6Var.b() * 8) / 2, null);
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(h6 h6Var) {
        a();
        this.d.init(true, h6Var);
    }

    @Override // com.eidlink.idocr.e.n6
    public int b() {
        return this.f;
    }

    @Override // com.eidlink.idocr.e.n6
    public int doFinal(byte[] bArr, int i) {
        int iB = this.d.b();
        if (this.e == null) {
            while (true) {
                int i2 = this.c;
                if (i2 >= iB) {
                    break;
                }
                this.b[i2] = 0;
                this.c = i2 + 1;
            }
        } else {
            if (this.c == iB) {
                this.d.a(this.b, 0, this.a, 0);
                this.c = 0;
            }
            this.e.a(this.b, this.c);
        }
        this.d.a(this.b, 0, this.a, 0);
        System.arraycopy(this.a, 0, bArr, i, this.f);
        a();
        return this.f;
    }

    public w7(e6 e6Var, int i) {
        this(e6Var, i, null);
    }

    public w7(e6 e6Var, int i, u8 u8Var) {
        if (i % 8 == 0) {
            this.d = new d8(e6Var);
            this.e = u8Var;
            this.f = i / 8;
            this.a = new byte[e6Var.b()];
            this.b = new byte[e6Var.b()];
            this.c = 0;
            return;
        }
        throw new IllegalArgumentException("MAC size must be multiple of 8");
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
            int iB = this.d.b();
            int i3 = this.c;
            int i4 = iB - i3;
            if (i2 > i4) {
                System.arraycopy(bArr, i, this.b, i3, i4);
                this.d.a(this.b, 0, this.a, 0);
                this.c = 0;
                i2 -= i4;
                i += i4;
                while (i2 > iB) {
                    this.d.a(bArr, i, this.a, 0);
                    i2 -= iB;
                    i += iB;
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
                this.d.a();
                return;
            }
        }
    }
}
