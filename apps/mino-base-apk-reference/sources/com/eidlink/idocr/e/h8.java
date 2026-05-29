package com.eidlink.idocr.e;

/* compiled from: EAXBlockCipher.java */
/* loaded from: classes.dex */
public class h8 implements c8 {
    public p8 a;
    public boolean b;
    public int c;
    public n6 d;
    public byte[] e;
    public byte[] f;
    public byte[] g;
    public int h;
    public byte[] i;
    public int j;
    public boolean k;
    public byte[] l;

    public h8(e6 e6Var) {
        this.c = e6Var.b();
        y7 y7Var = new y7(e6Var);
        this.d = y7Var;
        this.g = new byte[this.c];
        this.f = new byte[y7Var.b()];
        this.e = new byte[this.d.b()];
        this.a = new p8(e6Var);
    }

    public final void a(boolean z) {
        this.a.a();
        this.d.a();
        this.j = 0;
        fk.a(this.i, (byte) 0);
        if (z) {
            fk.a(this.g, (byte) 0);
        }
        int i = this.c;
        byte[] bArr = new byte[i];
        bArr[i - 1] = 1;
        this.d.a(bArr, 0, i);
        this.k = false;
        byte[] bArr2 = this.l;
        if (bArr2 != null) {
            a(bArr2, 0, bArr2.length);
        }
    }

    public final void b() {
        byte[] bArr = new byte[this.c];
        int i = 0;
        this.d.doFinal(bArr, 0);
        while (true) {
            byte[] bArr2 = this.g;
            if (i >= bArr2.length) {
                return;
            }
            bArr2[i] = (byte) ((this.e[i] ^ this.f[i]) ^ bArr[i]);
            i++;
        }
    }

    public final void c() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.d.doFinal(this.f, 0);
        int i = this.c;
        byte[] bArr = new byte[i];
        bArr[i - 1] = 2;
        this.d.a(bArr, 0, i);
    }

    public final void d() {
        a(true);
    }

    @Override // com.eidlink.idocr.e.c8
    public int doFinal(byte[] bArr, int i) throws m6 {
        c();
        int i2 = this.j;
        byte[] bArr2 = this.i;
        byte[] bArr3 = new byte[bArr2.length];
        this.j = 0;
        if (this.b) {
            int i3 = i + i2;
            if (bArr.length < this.h + i3) {
                throw new o6("Output buffer too short");
            }
            this.a.a(bArr2, 0, bArr3, 0);
            System.arraycopy(bArr3, 0, bArr, i, i2);
            this.d.a(bArr3, 0, i2);
            b();
            System.arraycopy(this.g, 0, bArr, i3, this.h);
            a(false);
            return i2 + this.h;
        }
        int i4 = this.h;
        if (i2 < i4) {
            throw new m6("data too short");
        }
        if (bArr.length < (i + i2) - i4) {
            throw new o6("Output buffer too short");
        }
        if (i2 > i4) {
            this.d.a(bArr2, 0, i2 - i4);
            this.a.a(this.i, 0, bArr3, 0);
            System.arraycopy(bArr3, 0, bArr, i, i2 - this.h);
        }
        b();
        if (!a(this.i, i2 - this.h)) {
            throw new m6("mac check in EAX failed");
        }
        a(false);
        return i2 - this.h;
    }

    @Override // com.eidlink.idocr.e.c8
    public int getOutputSize(int i) {
        int i2 = i + this.j;
        if (this.b) {
            return i2 + this.h;
        }
        int i3 = this.h;
        if (i2 < i3) {
            return 0;
        }
        return i2 - i3;
    }

    @Override // com.eidlink.idocr.e.c8
    public e6 getUnderlyingCipher() {
        return this.a.c();
    }

    @Override // com.eidlink.idocr.e.c8
    public int getUpdateOutputSize(int i) {
        int i2 = i + this.j;
        if (!this.b) {
            int i3 = this.h;
            if (i2 < i3) {
                return 0;
            }
            i2 -= i3;
        }
        return i2 - (i2 % this.c);
    }

    @Override // com.eidlink.idocr.e.c8
    public void init(boolean z, h6 h6Var) {
        byte[] bArrA;
        h6 h6VarB;
        this.b = z;
        if (h6Var instanceof c9) {
            c9 c9Var = (c9) h6Var;
            bArrA = c9Var.d();
            this.l = c9Var.a();
            this.h = c9Var.c() / 8;
            h6VarB = c9Var.b();
        } else {
            if (!(h6Var instanceof l9)) {
                throw new IllegalArgumentException("invalid parameters passed to EAX");
            }
            l9 l9Var = (l9) h6Var;
            bArrA = l9Var.a();
            this.l = null;
            this.h = this.d.b() / 2;
            h6VarB = l9Var.b();
        }
        this.i = new byte[z ? this.c : this.c + this.h];
        byte[] bArr = new byte[this.c];
        this.d.a(h6VarB);
        int i = this.c;
        bArr[i - 1] = 0;
        this.d.a(bArr, 0, i);
        this.d.a(bArrA, 0, bArrA.length);
        this.d.doFinal(this.e, 0);
        this.a.init(true, new l9(null, this.e));
        d();
    }

    @Override // com.eidlink.idocr.e.c8
    public int processByte(byte b, byte[] bArr, int i) {
        c();
        return a(b, bArr, i);
    }

    @Override // com.eidlink.idocr.e.c8
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        c();
        if (bArr.length < i + i2) {
            throw new j6("Input buffer too short");
        }
        int iA = 0;
        for (int i4 = 0; i4 != i2; i4++) {
            iA += a(bArr[i + i4], bArr2, i3 + iA);
        }
        return iA;
    }

    @Override // com.eidlink.idocr.e.c8
    public void a(byte[] bArr, int i, int i2) {
        if (!this.k) {
            this.d.a(bArr, i, i2);
            return;
        }
        throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
    }

    @Override // com.eidlink.idocr.e.c8
    public byte[] a() {
        int i = this.h;
        byte[] bArr = new byte[i];
        System.arraycopy(this.g, 0, bArr, 0, i);
        return bArr;
    }

    public final int a(byte b, byte[] bArr, int i) {
        int iA;
        byte[] bArr2 = this.i;
        int i2 = this.j;
        int i3 = i2 + 1;
        this.j = i3;
        bArr2[i2] = b;
        if (i3 != bArr2.length) {
            return 0;
        }
        int length = bArr.length;
        int i4 = this.c;
        if (length >= i + i4) {
            if (this.b) {
                iA = this.a.a(bArr2, 0, bArr, i);
                this.d.a(bArr, i, this.c);
            } else {
                this.d.a(bArr2, 0, i4);
                iA = this.a.a(this.i, 0, bArr, i);
            }
            this.j = 0;
            if (!this.b) {
                byte[] bArr3 = this.i;
                System.arraycopy(bArr3, this.c, bArr3, 0, this.h);
                this.j = this.h;
            }
            return iA;
        }
        throw new o6("Output buffer is too short");
    }

    public final boolean a(byte[] bArr, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < this.h; i3++) {
            i2 |= this.g[i3] ^ bArr[i + i3];
        }
        return i2 == 0;
    }
}
