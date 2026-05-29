package com.eidlink.idocr.e;

import com.google.common.primitives.SignedBytes;
import java.io.ByteArrayOutputStream;

/* compiled from: CCMBlockCipher.java */
/* loaded from: classes.dex */
public class e8 implements c8 {
    public e6 a;
    public int b;
    public boolean c;
    public byte[] d;
    public byte[] e;
    public int f;
    public h6 g;
    public byte[] h;
    public a i = new a(this);
    public a j = new a(this);

    /* compiled from: CCMBlockCipher.java */
    public class a extends ByteArrayOutputStream {
        public a(e8 e8Var) {
        }

        public byte[] a() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public e8(e6 e6Var) {
        this.a = e6Var;
        int iB = e6Var.b();
        this.b = iB;
        this.h = new byte[iB];
        if (iB != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
    }

    @Override // com.eidlink.idocr.e.c8
    public void a(byte[] bArr, int i, int i2) {
        this.i.write(bArr, i, i2);
    }

    public final int b() {
        int size = this.i.size();
        byte[] bArr = this.e;
        return size + (bArr == null ? 0 : bArr.length);
    }

    public final boolean c() {
        return b() > 0;
    }

    public final void d() {
        this.a.a();
        this.i.reset();
        this.j.reset();
    }

    @Override // com.eidlink.idocr.e.c8
    public int doFinal(byte[] bArr, int i) throws m6 {
        int iA = a(this.j.a(), 0, this.j.size(), bArr, i);
        d();
        return iA;
    }

    @Override // com.eidlink.idocr.e.c8
    public int getOutputSize(int i) {
        int size = i + this.j.size();
        if (this.c) {
            return size + this.f;
        }
        int i2 = this.f;
        if (size < i2) {
            return 0;
        }
        return size - i2;
    }

    @Override // com.eidlink.idocr.e.c8
    public e6 getUnderlyingCipher() {
        return this.a;
    }

    @Override // com.eidlink.idocr.e.c8
    public int getUpdateOutputSize(int i) {
        return 0;
    }

    @Override // com.eidlink.idocr.e.c8
    public void init(boolean z, h6 h6Var) {
        h6 h6VarB;
        this.c = z;
        if (h6Var instanceof c9) {
            c9 c9Var = (c9) h6Var;
            this.d = c9Var.d();
            this.e = c9Var.a();
            this.f = c9Var.c() / 8;
            h6VarB = c9Var.b();
        } else {
            if (!(h6Var instanceof l9)) {
                throw new IllegalArgumentException("invalid parameters passed to CCM: " + h6Var.getClass().getName());
            }
            l9 l9Var = (l9) h6Var;
            this.d = l9Var.a();
            this.e = null;
            this.f = this.h.length / 2;
            h6VarB = l9Var.b();
        }
        if (h6VarB != null) {
            this.g = h6VarB;
        }
        byte[] bArr = this.d;
        if (bArr == null || bArr.length < 7 || bArr.length > 13) {
            throw new IllegalArgumentException("nonce must have length from 7 to 13 octets");
        }
        d();
    }

    @Override // com.eidlink.idocr.e.c8
    public int processByte(byte b, byte[] bArr, int i) {
        this.j.write(b);
        return 0;
    }

    @Override // com.eidlink.idocr.e.c8
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (bArr.length < i + i2) {
            throw new j6("Input buffer too short");
        }
        this.j.write(bArr, i, i2);
        return 0;
    }

    @Override // com.eidlink.idocr.e.c8
    public byte[] a() {
        int i = this.f;
        byte[] bArr = new byte[i];
        System.arraycopy(this.h, 0, bArr, 0, i);
        return bArr;
    }

    public int a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws m6 {
        int i4;
        if (this.g != null) {
            byte[] bArr3 = this.d;
            int length = 15 - bArr3.length;
            if (length < 4 && i2 >= (1 << (length * 8))) {
                throw new IllegalStateException("CCM packet too large for choice of q.");
            }
            byte[] bArr4 = new byte[this.b];
            bArr4[0] = (byte) ((length - 1) & 7);
            System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
            p8 p8Var = new p8(this.a);
            p8Var.init(this.c, new l9(this.g, bArr4));
            if (this.c) {
                int i5 = this.f + i2;
                if (bArr2.length >= i5 + i3) {
                    a(bArr, i, i2, this.h);
                    byte[] bArr5 = new byte[this.b];
                    p8Var.a(this.h, 0, bArr5, 0);
                    int i6 = i;
                    int i7 = i3;
                    while (true) {
                        int i8 = i + i2;
                        int i9 = this.b;
                        if (i6 < i8 - i9) {
                            p8Var.a(bArr, i6, bArr2, i7);
                            int i10 = this.b;
                            i7 += i10;
                            i6 += i10;
                        } else {
                            byte[] bArr6 = new byte[i9];
                            int i11 = i8 - i6;
                            System.arraycopy(bArr, i6, bArr6, 0, i11);
                            p8Var.a(bArr6, 0, bArr6, 0);
                            System.arraycopy(bArr6, 0, bArr2, i7, i11);
                            System.arraycopy(bArr5, 0, bArr2, i3 + i2, this.f);
                            return i5;
                        }
                    }
                } else {
                    throw new o6("Output buffer too short.");
                }
            } else {
                int i12 = this.f;
                if (i2 >= i12) {
                    int i13 = i2 - i12;
                    if (bArr2.length >= i13 + i3) {
                        int i14 = i + i13;
                        System.arraycopy(bArr, i14, this.h, 0, i12);
                        byte[] bArr7 = this.h;
                        p8Var.a(bArr7, 0, bArr7, 0);
                        int i15 = this.f;
                        while (true) {
                            byte[] bArr8 = this.h;
                            if (i15 == bArr8.length) {
                                break;
                            }
                            bArr8[i15] = 0;
                            i15++;
                        }
                        int i16 = i;
                        int i17 = i3;
                        while (true) {
                            i4 = this.b;
                            if (i16 >= i14 - i4) {
                                break;
                            }
                            p8Var.a(bArr, i16, bArr2, i17);
                            int i18 = this.b;
                            i17 += i18;
                            i16 += i18;
                        }
                        byte[] bArr9 = new byte[i4];
                        int i19 = i13 - (i16 - i);
                        System.arraycopy(bArr, i16, bArr9, 0, i19);
                        p8Var.a(bArr9, 0, bArr9, 0);
                        System.arraycopy(bArr9, 0, bArr2, i17, i19);
                        byte[] bArr10 = new byte[this.b];
                        a(bArr2, i3, i13, bArr10);
                        if (fk.c(this.h, bArr10)) {
                            return i13;
                        }
                        throw new m6("mac check in CCM failed");
                    }
                    throw new o6("Output buffer too short.");
                }
                throw new m6("data too short");
            }
        } else {
            throw new IllegalStateException("CCM cipher unitialized.");
        }
    }

    public final int a(byte[] bArr, int i, int i2, byte[] bArr2) {
        w7 w7Var = new w7(this.a, this.f * 8);
        w7Var.a(this.g);
        byte[] bArr3 = new byte[16];
        if (c()) {
            bArr3[0] = (byte) (bArr3[0] | SignedBytes.MAX_POWER_OF_TWO);
        }
        int i3 = 2;
        byte b = (byte) (bArr3[0] | ((((w7Var.b() - 2) / 2) & 7) << 3));
        bArr3[0] = b;
        byte[] bArr4 = this.d;
        bArr3[0] = (byte) (b | (((15 - bArr4.length) - 1) & 7));
        System.arraycopy(bArr4, 0, bArr3, 1, bArr4.length);
        int i4 = i2;
        int i5 = 1;
        while (i4 > 0) {
            bArr3[16 - i5] = (byte) (i4 & 255);
            i4 >>>= 8;
            i5++;
        }
        w7Var.a(bArr3, 0, 16);
        if (c()) {
            int iB = b();
            if (iB < 65280) {
                w7Var.a((byte) (iB >> 8));
                w7Var.a((byte) iB);
            } else {
                w7Var.a((byte) -1);
                w7Var.a((byte) -2);
                w7Var.a((byte) (iB >> 24));
                w7Var.a((byte) (iB >> 16));
                w7Var.a((byte) (iB >> 8));
                w7Var.a((byte) iB);
                i3 = 6;
            }
            byte[] bArr5 = this.e;
            if (bArr5 != null) {
                w7Var.a(bArr5, 0, bArr5.length);
            }
            if (this.i.size() > 0) {
                w7Var.a(this.i.a(), 0, this.i.size());
            }
            int i6 = (i3 + iB) % 16;
            if (i6 != 0) {
                while (i6 != 16) {
                    w7Var.a((byte) 0);
                    i6++;
                }
            }
        }
        w7Var.a(bArr, i, i2);
        return w7Var.doFinal(bArr2, 0);
    }
}
