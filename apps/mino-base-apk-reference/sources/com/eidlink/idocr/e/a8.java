package com.eidlink.idocr.e;

/* compiled from: ISO9797Alg3Mac.java */
/* loaded from: classes.dex */
public class a8 implements n6 {
    public byte[] a;
    public byte[] b;
    public int c;
    public e6 d;
    public u8 e;
    public int f;
    public k9 g;
    public k9 h;

    public a8(e6 e6Var) {
        this(e6Var, e6Var.b() * 8, null);
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(h6 h6Var) {
        k9 k9Var;
        a();
        boolean z = h6Var instanceof k9;
        if (!z && !(h6Var instanceof l9)) {
            throw new IllegalArgumentException("params must be an instance of KeyParameter or ParametersWithIV");
        }
        byte[] bArrA = (z ? (k9) h6Var : (k9) ((l9) h6Var).b()).a();
        if (bArrA.length == 16) {
            k9Var = new k9(bArrA, 0, 8);
            this.g = new k9(bArrA, 8, 8);
            this.h = k9Var;
        } else {
            if (bArrA.length != 24) {
                throw new IllegalArgumentException("Key must be either 112 or 168 bit long");
            }
            k9Var = new k9(bArrA, 0, 8);
            this.g = new k9(bArrA, 8, 8);
            this.h = new k9(bArrA, 16, 8);
        }
        if (h6Var instanceof l9) {
            this.d.init(true, new l9(k9Var, ((l9) h6Var).a()));
        } else {
            this.d.init(true, k9Var);
        }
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
        p7 p7Var = new p7();
        p7Var.init(false, this.g);
        byte[] bArr2 = this.a;
        p7Var.a(bArr2, 0, bArr2, 0);
        p7Var.init(true, this.h);
        byte[] bArr3 = this.a;
        p7Var.a(bArr3, 0, bArr3, 0);
        System.arraycopy(this.a, 0, bArr, i, this.f);
        a();
        return this.f;
    }

    public a8(e6 e6Var, u8 u8Var) {
        this(e6Var, e6Var.b() * 8, u8Var);
    }

    public a8(e6 e6Var, int i, u8 u8Var) {
        if (i % 8 == 0) {
            if (e6Var instanceof p7) {
                this.d = new d8(e6Var);
                this.e = u8Var;
                this.f = i / 8;
                this.a = new byte[e6Var.b()];
                this.b = new byte[e6Var.b()];
                this.c = 0;
                return;
            }
            throw new IllegalArgumentException("cipher must be instance of DESEngine");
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
