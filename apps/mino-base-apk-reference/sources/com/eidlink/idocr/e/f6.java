package com.eidlink.idocr.e;

/* compiled from: BufferedBlockCipher.java */
/* loaded from: classes.dex */
public class f6 {
    public byte[] a;
    public int b;
    public boolean c;
    public e6 d;
    public boolean e;
    public boolean f;

    public f6() {
    }

    public void a(boolean z, h6 h6Var) {
        this.c = z;
        c();
        this.d.init(z, h6Var);
    }

    public e6 b() {
        return this.d;
    }

    public void c() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                this.b = 0;
                this.d.a();
                return;
            } else {
                bArr[i] = 0;
                i++;
            }
        }
    }

    public f6(e6 e6Var) {
        this.d = e6Var;
        this.a = new byte[e6Var.b()];
        boolean z = false;
        this.b = 0;
        String algorithmName = e6Var.getAlgorithmName();
        int iIndexOf = algorithmName.indexOf(47) + 1;
        boolean z2 = iIndexOf > 0 && algorithmName.startsWith("PGP", iIndexOf);
        this.f = z2;
        if (z2 || (e6Var instanceof v6)) {
            this.e = true;
            return;
        }
        if (iIndexOf > 0 && algorithmName.startsWith("OpenPGP", iIndexOf)) {
            z = true;
        }
        this.e = z;
    }

    public int b(int i) {
        int i2 = i + this.b;
        int length = (this.f && this.c) ? (i2 % this.a.length) - (this.d.b() + 2) : i2 % this.a.length;
        return i2 - length;
    }

    public int a() {
        return this.d.b();
    }

    public int a(int i) {
        return i + this.b;
    }

    public int a(byte b, byte[] bArr, int i) {
        byte[] bArr2 = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        bArr2[i2] = b;
        if (i3 != bArr2.length) {
            return 0;
        }
        int iA = this.d.a(bArr2, 0, bArr, i);
        this.b = 0;
        return iA;
    }

    public int a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int iA;
        if (i2 >= 0) {
            int iA2 = a();
            int iB = b(i2);
            if (iB > 0 && iB + i3 > bArr2.length) {
                throw new o6("output buffer too short");
            }
            byte[] bArr3 = this.a;
            int length = bArr3.length;
            int i4 = this.b;
            int i5 = length - i4;
            if (i2 > i5) {
                System.arraycopy(bArr, i, bArr3, i4, i5);
                iA = this.d.a(this.a, 0, bArr2, i3) + 0;
                this.b = 0;
                i2 -= i5;
                i += i5;
                while (i2 > this.a.length) {
                    iA += this.d.a(bArr, i, bArr2, i3 + iA);
                    i2 -= iA2;
                    i += iA2;
                }
            } else {
                iA = 0;
            }
            System.arraycopy(bArr, i, this.a, this.b, i2);
            int i6 = this.b + i2;
            this.b = i6;
            byte[] bArr4 = this.a;
            if (i6 != bArr4.length) {
                return iA;
            }
            int iA3 = iA + this.d.a(bArr4, 0, bArr2, i3 + iA);
            this.b = 0;
            return iA3;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }

    public int a(byte[] bArr, int i) {
        try {
            int i2 = this.b;
            if (i + i2 > bArr.length) {
                throw new o6("output buffer too short for doFinal()");
            }
            int i3 = 0;
            if (i2 != 0) {
                if (this.e) {
                    e6 e6Var = this.d;
                    byte[] bArr2 = this.a;
                    e6Var.a(bArr2, 0, bArr2, 0);
                    int i4 = this.b;
                    this.b = 0;
                    System.arraycopy(this.a, 0, bArr, i, i4);
                    i3 = i4;
                } else {
                    throw new j6("data not block size aligned");
                }
            }
            return i3;
        } finally {
            c();
        }
    }
}
