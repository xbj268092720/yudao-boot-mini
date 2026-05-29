package com.eidlink.idocr.e;

import androidx.core.view.MotionEventCompat;
import com.google.common.primitives.UnsignedBytes;
import java.lang.reflect.Array;

/* compiled from: GOST3411Digest.java */
/* loaded from: classes.dex */
public class z6 implements l6, kk {
    public static final byte[] s = {0, -1, 0, -1, 0, -1, 0, -1, -1, 0, -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, -1, 0, 0, -1, -1, 0, 0, 0, -1, -1, 0, -1};
    public byte[] a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public byte[][] e;
    public byte[] f;
    public int g;
    public long h;
    public e6 i;
    public byte[] j;
    public byte[] k;
    public byte[] l;
    public short[] m;
    public short[] n;
    public byte[] o;
    public byte[] p;
    public byte[] q;
    public byte[] r;

    public z6() {
        this.a = new byte[32];
        this.b = new byte[32];
        this.c = new byte[32];
        this.d = new byte[32];
        this.e = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.f = new byte[32];
        this.i = new q7();
        this.k = new byte[32];
        this.l = new byte[8];
        this.m = new short[16];
        this.n = new short[16];
        this.o = new byte[32];
        this.p = new byte[32];
        this.q = new byte[32];
        this.r = new byte[32];
        this.j = q7.a("D-A");
        this.i.init(true, new n9(null, this.j));
        a();
    }

    @Override // com.eidlink.idocr.e.k6
    public void a(byte b) {
        byte[] bArr = this.f;
        int i = this.g;
        int i2 = i + 1;
        this.g = i2;
        bArr[i] = b;
        if (i2 == bArr.length) {
            d(bArr);
            a(this.f, 0);
            this.g = 0;
        }
        this.h++;
    }

    @Override // com.eidlink.idocr.e.k6
    public int b() {
        return 32;
    }

    public final byte[] b(byte[] bArr) {
        for (int i = 0; i < 8; i++) {
            byte[] bArr2 = this.k;
            int i2 = i * 4;
            bArr2[i2] = bArr[i];
            bArr2[i2 + 1] = bArr[i + 8];
            bArr2[i2 + 2] = bArr[i + 16];
            bArr2[i2 + 3] = bArr[i + 24];
        }
        return this.k;
    }

    @Override // com.eidlink.idocr.e.l6
    public int c() {
        return 32;
    }

    public final void c(byte[] bArr) {
        a(bArr, this.m);
        short[] sArr = this.n;
        short[] sArr2 = this.m;
        sArr[15] = (short) (((((sArr2[0] ^ sArr2[1]) ^ sArr2[2]) ^ sArr2[3]) ^ sArr2[12]) ^ sArr2[15]);
        System.arraycopy(sArr2, 1, sArr, 0, 15);
        a(this.n, bArr);
    }

    public final void d(byte[] bArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr2 = this.d;
            if (i == bArr2.length) {
                return;
            }
            int i3 = (bArr2[i] & UnsignedBytes.MAX_VALUE) + (bArr[i] & UnsignedBytes.MAX_VALUE) + i2;
            bArr2[i] = (byte) i3;
            i2 = i3 >>> 8;
            i++;
        }
    }

    @Override // com.eidlink.idocr.e.k6
    public int doFinal(byte[] bArr, int i) {
        e();
        byte[] bArr2 = this.a;
        System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
        a();
        return 32;
    }

    public final void e() {
        lk.b(this.h * 8, this.b, 0);
        while (this.g != 0) {
            a((byte) 0);
        }
        a(this.b, 0);
        a(this.d, 0);
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "GOST3411";
    }

    @Override // com.eidlink.idocr.e.kk
    public kk d() {
        return new z6(this);
    }

    @Override // com.eidlink.idocr.e.k6
    public void a(byte[] bArr, int i, int i2) {
        while (this.g != 0 && i2 > 0) {
            a(bArr[i]);
            i++;
            i2--;
        }
        while (true) {
            byte[] bArr2 = this.f;
            if (i2 <= bArr2.length) {
                break;
            }
            System.arraycopy(bArr, i, bArr2, 0, bArr2.length);
            d(this.f);
            a(this.f, 0);
            byte[] bArr3 = this.f;
            i += bArr3.length;
            i2 -= bArr3.length;
            this.h += bArr3.length;
        }
        while (i2 > 0) {
            a(bArr[i]);
            i++;
            i2--;
        }
    }

    public final byte[] a(byte[] bArr) {
        for (int i = 0; i < 8; i++) {
            this.l[i] = (byte) (bArr[i] ^ bArr[i + 8]);
        }
        System.arraycopy(bArr, 8, bArr, 0, 24);
        System.arraycopy(this.l, 0, bArr, 24, 8);
        return bArr;
    }

    public final void a(byte[] bArr, byte[] bArr2, int i, byte[] bArr3, int i2) {
        this.i.init(true, new k9(bArr));
        this.i.a(bArr3, i2, bArr2, i);
    }

    public void a(byte[] bArr, int i) {
        System.arraycopy(bArr, i, this.c, 0, 32);
        System.arraycopy(this.a, 0, this.p, 0, 32);
        System.arraycopy(this.c, 0, this.q, 0, 32);
        for (int i2 = 0; i2 < 32; i2++) {
            this.r[i2] = (byte) (this.p[i2] ^ this.q[i2]);
        }
        a(b(this.r), this.o, 0, this.a, 0);
        for (int i3 = 1; i3 < 4; i3++) {
            byte[] bArrA = a(this.p);
            for (int i4 = 0; i4 < 32; i4++) {
                this.p[i4] = (byte) (bArrA[i4] ^ this.e[i3][i4]);
            }
            this.q = a(a(this.q));
            for (int i5 = 0; i5 < 32; i5++) {
                this.r[i5] = (byte) (this.p[i5] ^ this.q[i5]);
            }
            int i6 = i3 * 8;
            a(b(this.r), this.o, i6, this.a, i6);
        }
        for (int i7 = 0; i7 < 12; i7++) {
            c(this.o);
        }
        for (int i8 = 0; i8 < 32; i8++) {
            byte[] bArr2 = this.o;
            bArr2[i8] = (byte) (bArr2[i8] ^ this.c[i8]);
        }
        c(this.o);
        for (int i9 = 0; i9 < 32; i9++) {
            byte[] bArr3 = this.o;
            bArr3[i9] = (byte) (this.a[i9] ^ bArr3[i9]);
        }
        for (int i10 = 0; i10 < 61; i10++) {
            c(this.o);
        }
        byte[] bArr4 = this.o;
        byte[] bArr5 = this.a;
        System.arraycopy(bArr4, 0, bArr5, 0, bArr5.length);
    }

    @Override // com.eidlink.idocr.e.k6
    public void a() {
        this.h = 0L;
        this.g = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                break;
            }
            bArr[i] = 0;
            i++;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = this.b;
            if (i2 >= bArr2.length) {
                break;
            }
            bArr2[i2] = 0;
            i2++;
        }
        int i3 = 0;
        while (true) {
            byte[] bArr3 = this.c;
            if (i3 >= bArr3.length) {
                break;
            }
            bArr3[i3] = 0;
            i3++;
        }
        int i4 = 0;
        while (true) {
            byte[] bArr4 = this.e[1];
            if (i4 >= bArr4.length) {
                break;
            }
            bArr4[i4] = 0;
            i4++;
        }
        int i5 = 0;
        while (true) {
            byte[] bArr5 = this.e[3];
            if (i5 >= bArr5.length) {
                break;
            }
            bArr5[i5] = 0;
            i5++;
        }
        int i6 = 0;
        while (true) {
            byte[] bArr6 = this.d;
            if (i6 >= bArr6.length) {
                break;
            }
            bArr6[i6] = 0;
            i6++;
        }
        int i7 = 0;
        while (true) {
            byte[] bArr7 = this.f;
            if (i7 < bArr7.length) {
                bArr7[i7] = 0;
                i7++;
            } else {
                byte[] bArr8 = s;
                System.arraycopy(bArr8, 0, this.e[2], 0, bArr8.length);
                return;
            }
        }
    }

    public final void a(byte[] bArr, short[] sArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            int i2 = i * 2;
            sArr[i] = (short) ((bArr[i2] & UnsignedBytes.MAX_VALUE) | ((bArr[i2 + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK));
        }
    }

    public final void a(short[] sArr, byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            int i2 = i * 2;
            short s2 = sArr[i];
            bArr[i2 + 1] = (byte) (s2 >> 8);
            bArr[i2] = (byte) s2;
        }
    }

    @Override // com.eidlink.idocr.e.kk
    public void a(kk kkVar) {
        z6 z6Var = (z6) kkVar;
        this.j = z6Var.j;
        this.i.init(true, new n9(null, this.j));
        a();
        byte[] bArr = z6Var.a;
        System.arraycopy(bArr, 0, this.a, 0, bArr.length);
        byte[] bArr2 = z6Var.b;
        System.arraycopy(bArr2, 0, this.b, 0, bArr2.length);
        byte[] bArr3 = z6Var.c;
        System.arraycopy(bArr3, 0, this.c, 0, bArr3.length);
        byte[] bArr4 = z6Var.d;
        System.arraycopy(bArr4, 0, this.d, 0, bArr4.length);
        byte[] bArr5 = z6Var.e[1];
        System.arraycopy(bArr5, 0, this.e[1], 0, bArr5.length);
        byte[] bArr6 = z6Var.e[2];
        System.arraycopy(bArr6, 0, this.e[2], 0, bArr6.length);
        byte[] bArr7 = z6Var.e[3];
        System.arraycopy(bArr7, 0, this.e[3], 0, bArr7.length);
        byte[] bArr8 = z6Var.f;
        System.arraycopy(bArr8, 0, this.f, 0, bArr8.length);
        this.g = z6Var.g;
        this.h = z6Var.h;
    }

    public z6(z6 z6Var) {
        this.a = new byte[32];
        this.b = new byte[32];
        this.c = new byte[32];
        this.d = new byte[32];
        this.e = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.f = new byte[32];
        this.i = new q7();
        this.k = new byte[32];
        this.l = new byte[8];
        this.m = new short[16];
        this.n = new short[16];
        this.o = new byte[32];
        this.p = new byte[32];
        this.q = new byte[32];
        this.r = new byte[32];
        a(z6Var);
    }
}
