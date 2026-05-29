package com.eidlink.idocr.e;

/* compiled from: OpenPGPCFBBlockCipher.java */
/* loaded from: classes.dex */
public class n8 implements e6 {
    public byte[] a;
    public byte[] b;
    public byte[] c;
    public e6 d;
    public int e;
    public int f;
    public boolean g;

    public n8(e6 e6Var) {
        this.d = e6Var;
        int iB = e6Var.b();
        this.f = iB;
        this.a = new byte[iB];
        this.b = new byte[iB];
        this.c = new byte[iB];
    }

    @Override // com.eidlink.idocr.e.e6
    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        return this.g ? c(bArr, i, bArr2, i2) : b(bArr, i, bArr2, i2);
    }

    @Override // com.eidlink.idocr.e.e6
    public int b() {
        return this.d.b();
    }

    public final int c(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3;
        int i4;
        int i5 = this.f;
        if (i + i5 > bArr.length) {
            throw new j6("input buffer too short");
        }
        if (i2 + i5 > bArr2.length) {
            throw new o6("output buffer too short");
        }
        int i6 = this.e;
        int i7 = 2;
        int i8 = 0;
        if (i6 > i5) {
            byte[] bArr3 = this.b;
            int i9 = i5 - 2;
            byte bA = a(bArr[i], i9);
            bArr2[i2] = bA;
            bArr3[i9] = bA;
            byte[] bArr4 = this.b;
            int i10 = this.f - 1;
            byte bA2 = a(bArr[i + 1], i10);
            bArr2[i2 + 1] = bA2;
            bArr4[i10] = bA2;
            this.d.a(this.b, 0, this.c, 0);
            while (i7 < this.f) {
                byte[] bArr5 = this.b;
                int i11 = i7 - 2;
                byte bA3 = a(bArr[i + i7], i11);
                bArr2[i2 + i7] = bA3;
                bArr5[i11] = bA3;
                i7++;
            }
        } else if (i6 == 0) {
            this.d.a(this.b, 0, this.c, 0);
            while (true) {
                i4 = this.f;
                if (i8 >= i4) {
                    break;
                }
                byte[] bArr6 = this.b;
                byte bA4 = a(bArr[i + i8], i8);
                bArr2[i2 + i8] = bA4;
                bArr6[i8] = bA4;
                i8++;
            }
            this.e += i4;
        } else if (i6 == i5) {
            this.d.a(this.b, 0, this.c, 0);
            bArr2[i2] = a(bArr[i], 0);
            bArr2[i2 + 1] = a(bArr[i + 1], 1);
            byte[] bArr7 = this.b;
            System.arraycopy(bArr7, 2, bArr7, 0, this.f - 2);
            System.arraycopy(bArr2, i2, this.b, this.f - 2, 2);
            this.d.a(this.b, 0, this.c, 0);
            while (true) {
                i3 = this.f;
                if (i7 >= i3) {
                    break;
                }
                byte[] bArr8 = this.b;
                int i12 = i7 - 2;
                byte bA5 = a(bArr[i + i7], i12);
                bArr2[i2 + i7] = bA5;
                bArr8[i12] = bA5;
                i7++;
            }
            this.e += i3;
        }
        return this.f;
    }

    @Override // com.eidlink.idocr.e.e6
    public String getAlgorithmName() {
        return this.d.getAlgorithmName() + "/OpenPGPCFB";
    }

    @Override // com.eidlink.idocr.e.e6
    public void init(boolean z, h6 h6Var) {
        this.g = z;
        a();
        this.d.init(true, h6Var);
    }

    @Override // com.eidlink.idocr.e.e6
    public void a() {
        this.e = 0;
        byte[] bArr = this.a;
        byte[] bArr2 = this.b;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.d.a();
    }

    public final int b(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3;
        int i4;
        int i5 = this.f;
        if (i + i5 > bArr.length) {
            throw new j6("input buffer too short");
        }
        if (i2 + i5 > bArr2.length) {
            throw new o6("output buffer too short");
        }
        int i6 = this.e;
        int i7 = 2;
        int i8 = 0;
        if (i6 > i5) {
            byte b = bArr[i];
            int i9 = i5 - 2;
            this.b[i9] = b;
            bArr2[i2] = a(b, i9);
            byte b2 = bArr[i + 1];
            byte[] bArr3 = this.b;
            int i10 = this.f - 1;
            bArr3[i10] = b2;
            bArr2[i2 + 1] = a(b2, i10);
            this.d.a(this.b, 0, this.c, 0);
            while (i7 < this.f) {
                byte b3 = bArr[i + i7];
                int i11 = i7 - 2;
                this.b[i11] = b3;
                bArr2[i2 + i7] = a(b3, i11);
                i7++;
            }
        } else if (i6 == 0) {
            this.d.a(this.b, 0, this.c, 0);
            while (true) {
                i4 = this.f;
                if (i8 >= i4) {
                    break;
                }
                int i12 = i + i8;
                this.b[i8] = bArr[i12];
                bArr2[i8] = a(bArr[i12], i8);
                i8++;
            }
            this.e += i4;
        } else if (i6 == i5) {
            this.d.a(this.b, 0, this.c, 0);
            byte b4 = bArr[i];
            byte b5 = bArr[i + 1];
            bArr2[i2] = a(b4, 0);
            bArr2[i2 + 1] = a(b5, 1);
            byte[] bArr4 = this.b;
            System.arraycopy(bArr4, 2, bArr4, 0, this.f - 2);
            byte[] bArr5 = this.b;
            int i13 = this.f;
            bArr5[i13 - 2] = b4;
            bArr5[i13 - 1] = b5;
            this.d.a(bArr5, 0, this.c, 0);
            while (true) {
                i3 = this.f;
                if (i7 >= i3) {
                    break;
                }
                byte b6 = bArr[i + i7];
                int i14 = i7 - 2;
                this.b[i14] = b6;
                bArr2[i2 + i7] = a(b6, i14);
                i7++;
            }
            this.e += i3;
        }
        return this.f;
    }

    public final byte a(byte b, int i) {
        return (byte) (b ^ this.c[i]);
    }
}
