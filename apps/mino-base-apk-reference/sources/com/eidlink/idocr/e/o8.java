package com.eidlink.idocr.e;

/* compiled from: PGPCFBBlockCipher.java */
/* loaded from: classes.dex */
public class o8 implements e6 {
    public byte[] a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public e6 e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;

    public o8(e6 e6Var, boolean z) {
        this.e = e6Var;
        this.i = z;
        int iB = e6Var.b();
        this.g = iB;
        this.a = new byte[iB];
        this.b = new byte[iB];
        this.c = new byte[iB];
        this.d = new byte[iB];
    }

    @Override // com.eidlink.idocr.e.e6
    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        return this.i ? this.h ? e(bArr, i, bArr2, i2) : c(bArr, i, bArr2, i2) : this.h ? d(bArr, i, bArr2, i2) : b(bArr, i, bArr2, i2);
    }

    @Override // com.eidlink.idocr.e.e6
    public int b() {
        return this.e.b();
    }

    public final int c(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3;
        int i4 = this.g;
        if (i + i4 > bArr.length) {
            throw new j6("input buffer too short");
        }
        if (i2 + i4 > bArr2.length) {
            throw new o6("output buffer too short");
        }
        int i5 = this.f;
        if (i5 == 0) {
            for (int i6 = 0; i6 < this.g; i6++) {
                this.b[i6] = bArr[i + i6];
            }
            this.e.a(this.b, 0, this.c, 0);
            this.f += this.g;
            return 0;
        }
        if (i5 != i4) {
            if (i5 >= i4 + 2) {
                System.arraycopy(bArr, i, this.d, 0, i4);
                bArr2[i2 + 0] = a(this.d[0], this.g - 2);
                bArr2[i2 + 1] = a(this.d[1], this.g - 1);
                System.arraycopy(this.d, 0, this.b, this.g - 2, 2);
                this.e.a(this.b, 0, this.c, 0);
                int i7 = 0;
                while (true) {
                    i3 = this.g - 2;
                    if (i7 >= i3) {
                        break;
                    }
                    bArr2[i2 + i7 + 2] = a(this.d[i7 + 2], i7);
                    i7++;
                }
                System.arraycopy(this.d, 2, this.b, 0, i3);
            }
            return this.g;
        }
        System.arraycopy(bArr, i, this.d, 0, i4);
        byte[] bArr3 = this.b;
        System.arraycopy(bArr3, 2, bArr3, 0, this.g - 2);
        byte[] bArr4 = this.b;
        int i8 = this.g;
        byte[] bArr5 = this.d;
        bArr4[i8 - 2] = bArr5[0];
        bArr4[i8 - 1] = bArr5[1];
        this.e.a(bArr4, 0, this.c, 0);
        int i9 = 0;
        while (true) {
            int i10 = this.g - 2;
            if (i9 >= i10) {
                System.arraycopy(this.d, 2, this.b, 0, i10);
                this.f += 2;
                return this.g - 2;
            }
            bArr2[i2 + i9] = a(this.d[i9 + 2], i9);
            i9++;
        }
    }

    public final int d(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = this.g;
        if (i + i3 > bArr.length) {
            throw new j6("input buffer too short");
        }
        if (i3 + i2 > bArr2.length) {
            throw new o6("output buffer too short");
        }
        int i4 = 0;
        this.e.a(this.b, 0, this.c, 0);
        for (int i5 = 0; i5 < this.g; i5++) {
            bArr2[i2 + i5] = a(bArr[i + i5], i5);
        }
        while (true) {
            int i6 = this.g;
            if (i4 >= i6) {
                return i6;
            }
            this.b[i4] = bArr2[i2 + i4];
            i4++;
        }
    }

    public final int e(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3;
        int i4;
        int i5 = this.g;
        if (i + i5 > bArr.length) {
            throw new j6("input buffer too short");
        }
        int i6 = this.f;
        if (i6 != 0) {
            if (i6 >= i5 + 2) {
                if (i5 + i2 > bArr2.length) {
                    throw new o6("output buffer too short");
                }
                this.e.a(this.b, 0, this.c, 0);
                int i7 = 0;
                while (true) {
                    i3 = this.g;
                    if (i7 >= i3) {
                        break;
                    }
                    bArr2[i2 + i7] = a(bArr[i + i7], i7);
                    i7++;
                }
                System.arraycopy(bArr2, i2, this.b, 0, i3);
            }
            return this.g;
        }
        if ((i5 * 2) + i2 + 2 > bArr2.length) {
            throw new o6("output buffer too short");
        }
        this.e.a(this.b, 0, this.c, 0);
        int i8 = 0;
        while (true) {
            i4 = this.g;
            if (i8 >= i4) {
                break;
            }
            bArr2[i2 + i8] = a(this.a[i8], i8);
            i8++;
        }
        System.arraycopy(bArr2, i2, this.b, 0, i4);
        this.e.a(this.b, 0, this.c, 0);
        int i9 = this.g;
        bArr2[i2 + i9] = a(this.a[i9 - 2], 0);
        int i10 = this.g;
        bArr2[i2 + i10 + 1] = a(this.a[i10 - 1], 1);
        System.arraycopy(bArr2, i2 + 2, this.b, 0, this.g);
        this.e.a(this.b, 0, this.c, 0);
        int i11 = 0;
        while (true) {
            int i12 = this.g;
            if (i11 >= i12) {
                System.arraycopy(bArr2, i2 + i12 + 2, this.b, 0, i12);
                int i13 = this.f;
                int i14 = (this.g * 2) + 2;
                this.f = i13 + i14;
                return i14;
            }
            bArr2[i12 + i2 + 2 + i11] = a(bArr[i + i11], i11);
            i11++;
        }
    }

    @Override // com.eidlink.idocr.e.e6
    public String getAlgorithmName() {
        return this.i ? this.e.getAlgorithmName() + "/PGPCFBwithIV" : this.e.getAlgorithmName() + "/PGPCFB";
    }

    @Override // com.eidlink.idocr.e.e6
    public void init(boolean z, h6 h6Var) {
        this.h = z;
        if (!(h6Var instanceof l9)) {
            a();
            this.e.init(true, h6Var);
            return;
        }
        l9 l9Var = (l9) h6Var;
        byte[] bArrA = l9Var.a();
        int length = bArrA.length;
        byte[] bArr = this.a;
        if (length < bArr.length) {
            System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
            int i = 0;
            while (true) {
                byte[] bArr2 = this.a;
                if (i >= bArr2.length - bArrA.length) {
                    break;
                }
                bArr2[i] = 0;
                i++;
            }
        } else {
            System.arraycopy(bArrA, 0, bArr, 0, bArr.length);
        }
        a();
        this.e.init(true, l9Var.b());
    }

    public final int b(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = this.g;
        if (i + i3 > bArr.length) {
            throw new j6("input buffer too short");
        }
        if (i3 + i2 > bArr2.length) {
            throw new o6("output buffer too short");
        }
        int i4 = 0;
        this.e.a(this.b, 0, this.c, 0);
        for (int i5 = 0; i5 < this.g; i5++) {
            bArr2[i2 + i5] = a(bArr[i + i5], i5);
        }
        while (true) {
            int i6 = this.g;
            if (i4 >= i6) {
                return i6;
            }
            this.b[i4] = bArr[i + i4];
            i4++;
        }
    }

    @Override // com.eidlink.idocr.e.e6
    public void a() {
        this.f = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.b;
            if (i != bArr.length) {
                if (this.i) {
                    bArr[i] = 0;
                } else {
                    bArr[i] = this.a[i];
                }
                i++;
            } else {
                this.e.a();
                return;
            }
        }
    }

    public final byte a(byte b, int i) {
        return (byte) (b ^ this.c[i]);
    }
}
