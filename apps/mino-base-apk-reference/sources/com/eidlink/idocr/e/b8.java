package com.eidlink.idocr.e;

/* compiled from: CFBBlockCipherMac.java */
/* loaded from: classes.dex */
public class b8 {
    public byte[] a;
    public byte[] b;
    public byte[] c;
    public int d;
    public e6 e;

    public b8(e6 e6Var, int i) {
        this.e = e6Var;
        this.d = i / 8;
        this.a = new byte[e6Var.b()];
        this.b = new byte[e6Var.b()];
        this.c = new byte[e6Var.b()];
    }

    public void a(h6 h6Var) {
        if (!(h6Var instanceof l9)) {
            b();
            this.e.init(true, h6Var);
            return;
        }
        l9 l9Var = (l9) h6Var;
        byte[] bArrA = l9Var.a();
        int length = bArrA.length;
        byte[] bArr = this.a;
        if (length < bArr.length) {
            System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
        } else {
            System.arraycopy(bArrA, 0, bArr, 0, bArr.length);
        }
        b();
        this.e.init(true, l9Var.b());
    }

    public void b() {
        byte[] bArr = this.a;
        System.arraycopy(bArr, 0, this.b, 0, bArr.length);
        this.e.a();
    }

    public int a() {
        return this.d;
    }

    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = this.d;
        if (i + i3 <= bArr.length) {
            if (i3 + i2 <= bArr2.length) {
                this.e.a(this.b, 0, this.c, 0);
                int i4 = 0;
                while (true) {
                    int i5 = this.d;
                    if (i4 < i5) {
                        bArr2[i2 + i4] = (byte) (this.c[i4] ^ bArr[i + i4]);
                        i4++;
                    } else {
                        byte[] bArr3 = this.b;
                        System.arraycopy(bArr3, i5, bArr3, 0, bArr3.length - i5);
                        byte[] bArr4 = this.b;
                        int length = bArr4.length;
                        int i6 = this.d;
                        System.arraycopy(bArr2, i2, bArr4, length - i6, i6);
                        return this.d;
                    }
                }
            } else {
                throw new o6("output buffer too short");
            }
        } else {
            throw new j6("input buffer too short");
        }
    }

    public void a(byte[] bArr) {
        this.e.a(this.b, 0, bArr, 0);
    }
}
