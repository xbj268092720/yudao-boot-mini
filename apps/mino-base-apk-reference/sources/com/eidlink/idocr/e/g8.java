package com.eidlink.idocr.e;

/* compiled from: CTSBlockCipher.java */
/* loaded from: classes.dex */
public class g8 extends f6 {
    public int g;

    public g8(e6 e6Var) {
        if (e6Var instanceof u6) {
            throw new IllegalArgumentException("CTSBlockCipher can only accept ECB, or CBC ciphers");
        }
        this.d = e6Var;
        int iB = e6Var.b();
        this.g = iB;
        this.a = new byte[iB * 2];
        this.b = 0;
    }

    @Override // com.eidlink.idocr.e.f6
    public int a(int i) {
        return i + this.b;
    }

    @Override // com.eidlink.idocr.e.f6
    public int b(int i) {
        int i2 = i + this.b;
        byte[] bArr = this.a;
        int length = i2 % bArr.length;
        return length == 0 ? i2 - bArr.length : i2 - length;
    }

    @Override // com.eidlink.idocr.e.f6
    public int a(byte b, byte[] bArr, int i) {
        int i2 = this.b;
        byte[] bArr2 = this.a;
        int i3 = 0;
        if (i2 == bArr2.length) {
            int iA = this.d.a(bArr2, 0, bArr, i);
            byte[] bArr3 = this.a;
            int i4 = this.g;
            System.arraycopy(bArr3, i4, bArr3, 0, i4);
            this.b = this.g;
            i3 = iA;
        }
        byte[] bArr4 = this.a;
        int i5 = this.b;
        this.b = i5 + 1;
        bArr4[i5] = b;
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
            int i6 = 0;
            if (i2 > i5) {
                System.arraycopy(bArr, i, bArr3, i4, i5);
                int iA2 = this.d.a(this.a, 0, bArr2, i3) + 0;
                byte[] bArr4 = this.a;
                System.arraycopy(bArr4, iA, bArr4, 0, iA);
                this.b = iA;
                i2 -= i5;
                i += i5;
                while (i2 > iA) {
                    System.arraycopy(bArr, i, this.a, this.b, iA);
                    iA2 += this.d.a(this.a, 0, bArr2, i3 + iA2);
                    byte[] bArr5 = this.a;
                    System.arraycopy(bArr5, iA, bArr5, 0, iA);
                    i2 -= iA;
                    i += iA;
                }
                i6 = iA2;
            }
            System.arraycopy(bArr, i, this.a, this.b, i2);
            this.b += i2;
            return i6;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }

    @Override // com.eidlink.idocr.e.f6
    public int a(byte[] bArr, int i) {
        if (this.b + i <= bArr.length) {
            int iB = this.d.b();
            int i2 = this.b;
            int i3 = i2 - iB;
            byte[] bArr2 = new byte[iB];
            if (this.c) {
                if (i2 >= iB) {
                    this.d.a(this.a, 0, bArr2, 0);
                    int i4 = this.b;
                    if (i4 > iB) {
                        while (true) {
                            byte[] bArr3 = this.a;
                            if (i4 == bArr3.length) {
                                break;
                            }
                            bArr3[i4] = bArr2[i4 - iB];
                            i4++;
                        }
                        for (int i5 = iB; i5 != this.b; i5++) {
                            byte[] bArr4 = this.a;
                            bArr4[i5] = (byte) (bArr4[i5] ^ bArr2[i5 - iB]);
                        }
                        e6 e6Var = this.d;
                        if (e6Var instanceof d8) {
                            ((d8) e6Var).c().a(this.a, iB, bArr, i);
                        } else {
                            e6Var.a(this.a, iB, bArr, i);
                        }
                        System.arraycopy(bArr2, 0, bArr, i + iB, i3);
                    } else {
                        System.arraycopy(bArr2, 0, bArr, i, iB);
                    }
                } else {
                    throw new j6("need at least one block of input for CTS");
                }
            } else if (i2 >= iB) {
                byte[] bArr5 = new byte[iB];
                if (i2 > iB) {
                    e6 e6Var2 = this.d;
                    if (e6Var2 instanceof d8) {
                        ((d8) e6Var2).c().a(this.a, 0, bArr2, 0);
                    } else {
                        e6Var2.a(this.a, 0, bArr2, 0);
                    }
                    for (int i6 = iB; i6 != this.b; i6++) {
                        int i7 = i6 - iB;
                        bArr5[i7] = (byte) (bArr2[i7] ^ this.a[i6]);
                    }
                    System.arraycopy(this.a, iB, bArr2, 0, i3);
                    this.d.a(bArr2, 0, bArr, i);
                    System.arraycopy(bArr5, 0, bArr, i + iB, i3);
                } else {
                    this.d.a(this.a, 0, bArr2, 0);
                    System.arraycopy(bArr2, 0, bArr, i, iB);
                }
            } else {
                throw new j6("need at least one block of input for CTS");
            }
            int i8 = this.b;
            c();
            return i8;
        }
        throw new o6("output buffer to small in doFinal");
    }
}
