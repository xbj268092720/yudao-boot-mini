package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: GCMBlockCipher.java */
/* loaded from: classes.dex */
public class j8 implements c8 {
    public e6 a;
    public r8 b;
    public q8 c;
    public boolean d;
    public boolean e;
    public int f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public byte[] j;
    public byte[] k;
    public byte[] l;
    public byte[] m;
    public byte[] n;
    public byte[] o;
    public byte[] p;
    public byte[] q;
    public int r;
    public int s;
    public long t;
    public byte[] u;
    public int v;
    public long w;
    public long x;

    public j8(e6 e6Var) {
        this(e6Var, null);
    }

    @Override // com.eidlink.idocr.e.c8
    public byte[] a() {
        byte[] bArr = this.m;
        return bArr == null ? new byte[this.f] : fk.a(bArr);
    }

    public final void b(byte[] bArr, byte[] bArr2, int i) {
        s8.a(bArr, bArr2, i);
        this.b.b(bArr);
    }

    public final void c() {
        if (this.w > 0) {
            System.arraycopy(this.o, 0, this.p, 0, 16);
            this.x = this.w;
        }
        int i = this.v;
        if (i > 0) {
            a(this.p, this.u, 0, i);
            this.x += this.v;
        }
        if (this.x > 0) {
            System.arraycopy(this.p, 0, this.n, 0, 16);
        }
    }

    @Override // com.eidlink.idocr.e.c8
    public int doFinal(byte[] bArr, int i) throws m6 {
        b();
        if (this.t == 0) {
            c();
        }
        int i2 = this.s;
        if (!this.d) {
            int i3 = this.f;
            if (i2 < i3) {
                throw new m6("data too short");
            }
            i2 -= i3;
            if (bArr.length - i < i2) {
                throw new o6("Output buffer too short");
            }
        } else if (bArr.length - i < this.f + i2) {
            throw new o6("Output buffer too short");
        }
        if (i2 > 0) {
            a(this.l, 0, i2, bArr, i);
        }
        long j = this.w;
        int i4 = this.v;
        long j2 = j + i4;
        this.w = j2;
        if (j2 > this.x) {
            if (i4 > 0) {
                a(this.o, this.u, 0, i4);
            }
            if (this.x > 0) {
                s8.b(this.o, this.p);
            }
            long j3 = ((this.t * 8) + 127) >>> 7;
            byte[] bArr2 = new byte[16];
            q8 q8Var = this.c;
            if (q8Var == null) {
                q8Var.a(this.j);
            }
            this.c.a(j3, bArr2);
            s8.a(this.o, bArr2);
            s8.b(this.n, this.o);
        }
        byte[] bArr3 = new byte[16];
        lk.a(this.w * 8, bArr3, 0);
        lk.a(this.t * 8, bArr3, 8);
        a(this.n, bArr3);
        byte[] bArr4 = new byte[16];
        this.a.a(this.k, 0, bArr4, 0);
        s8.b(bArr4, this.n);
        int i5 = this.f;
        byte[] bArr5 = new byte[i5];
        this.m = bArr5;
        System.arraycopy(bArr4, 0, bArr5, 0, i5);
        if (this.d) {
            System.arraycopy(this.m, 0, bArr, i + this.s, this.f);
            i2 += this.f;
        } else {
            int i6 = this.f;
            byte[] bArr6 = new byte[i6];
            System.arraycopy(this.l, i2, bArr6, 0, i6);
            if (!fk.c(this.m, bArr6)) {
                throw new m6("mac check in GCM failed");
            }
        }
        a(false);
        return i2;
    }

    @Override // com.eidlink.idocr.e.c8
    public int getOutputSize(int i) {
        int i2 = i + this.s;
        if (this.d) {
            return i2 + this.f;
        }
        int i3 = this.f;
        if (i2 < i3) {
            return 0;
        }
        return i2 - i3;
    }

    @Override // com.eidlink.idocr.e.c8
    public e6 getUnderlyingCipher() {
        return this.a;
    }

    @Override // com.eidlink.idocr.e.c8
    public int getUpdateOutputSize(int i) {
        int i2 = i + this.s;
        if (!this.d) {
            int i3 = this.f;
            if (i2 < i3) {
                return 0;
            }
            i2 -= i3;
        }
        return i2 - (i2 % 16);
    }

    @Override // com.eidlink.idocr.e.c8
    public void init(boolean z, h6 h6Var) {
        byte[] bArrA;
        k9 k9VarB;
        byte[] bArr;
        this.d = z;
        this.m = null;
        this.e = true;
        if (h6Var instanceof c9) {
            c9 c9Var = (c9) h6Var;
            bArrA = c9Var.d();
            this.i = c9Var.a();
            int iC = c9Var.c();
            if (iC < 32 || iC > 128 || iC % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + iC);
            }
            this.f = iC / 8;
            k9VarB = c9Var.b();
        } else {
            if (!(h6Var instanceof l9)) {
                throw new IllegalArgumentException("invalid parameters passed to GCM");
            }
            l9 l9Var = (l9) h6Var;
            bArrA = l9Var.a();
            this.i = null;
            this.f = 16;
            k9VarB = (k9) l9Var.b();
        }
        this.l = new byte[z ? 16 : this.f + 16];
        if (bArrA == null || bArrA.length < 1) {
            throw new IllegalArgumentException("IV must be at least 1 byte");
        }
        if (z && (bArr = this.h) != null && fk.a(bArr, bArrA)) {
            if (k9VarB == null) {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
            byte[] bArr2 = this.g;
            if (bArr2 != null && fk.a(bArr2, k9VarB.a())) {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
        }
        this.h = bArrA;
        if (k9VarB != null) {
            this.g = k9VarB.a();
        }
        if (k9VarB != null) {
            this.a.init(true, k9VarB);
            byte[] bArr3 = new byte[16];
            this.j = bArr3;
            this.a.a(bArr3, 0, bArr3, 0);
            this.b.a(this.j);
            this.c = null;
        } else if (this.j == null) {
            throw new IllegalArgumentException("Key must be specified in initial init");
        }
        byte[] bArr4 = new byte[16];
        this.k = bArr4;
        byte[] bArr5 = this.h;
        if (bArr5.length == 12) {
            System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            this.k[15] = 1;
        } else {
            a(bArr4, bArr5, bArr5.length);
            byte[] bArr6 = new byte[16];
            lk.a(this.h.length * 8, bArr6, 8);
            a(this.k, bArr6);
        }
        this.n = new byte[16];
        this.o = new byte[16];
        this.p = new byte[16];
        this.u = new byte[16];
        this.v = 0;
        this.w = 0L;
        this.x = 0L;
        this.q = fk.a(this.k);
        this.r = -2;
        this.s = 0;
        this.t = 0L;
        byte[] bArr7 = this.i;
        if (bArr7 != null) {
            a(bArr7, 0, bArr7.length);
        }
    }

    @Override // com.eidlink.idocr.e.c8
    public int processByte(byte b, byte[] bArr, int i) {
        b();
        byte[] bArr2 = this.l;
        int i2 = this.s;
        bArr2[i2] = b;
        int i3 = i2 + 1;
        this.s = i3;
        if (i3 != bArr2.length) {
            return 0;
        }
        a(bArr2, 0, bArr, i);
        if (this.d) {
            this.s = 0;
        } else {
            byte[] bArr3 = this.l;
            System.arraycopy(bArr3, 16, bArr3, 0, this.f);
            this.s = this.f;
        }
        return 16;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033 A[LOOP:1: B:14:0x0031->B:15:0x0033, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @Override // com.eidlink.idocr.e.c8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4;
        b();
        if (bArr.length - i < i2) {
            throw new j6("Input buffer too short");
        }
        if (!this.d) {
            i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                byte[] bArr3 = this.l;
                int i6 = this.s;
                bArr3[i6] = bArr[i + i5];
                int i7 = i6 + 1;
                this.s = i7;
                if (i7 == bArr3.length) {
                    a(bArr3, 0, bArr2, i3 + i4);
                    byte[] bArr4 = this.l;
                    System.arraycopy(bArr4, 16, bArr4, 0, this.f);
                    this.s = this.f;
                    i4 += 16;
                }
            }
        } else if (this.s != 0) {
            while (i2 > 0) {
                i2--;
                byte[] bArr5 = this.l;
                int i8 = this.s;
                int i9 = i + 1;
                bArr5[i8] = bArr[i];
                int i10 = i8 + 1;
                this.s = i10;
                if (i10 == 16) {
                    a(bArr5, 0, bArr2, i3);
                    this.s = 0;
                    i4 = 16;
                    i = i9;
                    break;
                }
                i = i9;
            }
            i4 = 0;
            while (i2 >= 16) {
                a(bArr, i, bArr2, i3 + i4);
                i += 16;
                i2 -= 16;
                i4 += 16;
            }
            if (i2 > 0) {
                System.arraycopy(bArr, i, this.l, 0, i2);
                this.s = i2;
            }
        } else {
            i4 = 0;
            while (i2 >= 16) {
            }
            if (i2 > 0) {
            }
        }
        return i4;
    }

    public j8(e6 e6Var, r8 r8Var) {
        if (e6Var.b() != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
        r8Var = r8Var == null ? new t8() : r8Var;
        this.a = e6Var;
        this.b = r8Var;
    }

    public final void b() {
        if (this.e) {
            return;
        }
        if (this.d) {
            throw new IllegalStateException("GCM cipher cannot be reused for encryption");
        }
        throw new IllegalStateException("GCM cipher needs to be initialised");
    }

    @Override // com.eidlink.idocr.e.c8
    public void a(byte[] bArr, int i, int i2) {
        b();
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.u;
            int i4 = this.v;
            bArr2[i4] = bArr[i + i3];
            int i5 = i4 + 1;
            this.v = i5;
            if (i5 == 16) {
                a(this.o, bArr2);
                this.v = 0;
                this.w += 16;
            }
        }
    }

    public final void a(boolean z) {
        this.a.a();
        this.n = new byte[16];
        this.o = new byte[16];
        this.p = new byte[16];
        this.u = new byte[16];
        this.v = 0;
        this.w = 0L;
        this.x = 0L;
        this.q = fk.a(this.k);
        this.r = -2;
        this.s = 0;
        this.t = 0L;
        byte[] bArr = this.l;
        if (bArr != null) {
            fk.a(bArr, (byte) 0);
        }
        if (z) {
            this.m = null;
        }
        if (this.d) {
            this.e = false;
            return;
        }
        byte[] bArr2 = this.i;
        if (bArr2 != null) {
            a(bArr2, 0, bArr2.length);
        }
    }

    public final void a(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (bArr2.length - i2 >= 16) {
            if (this.t == 0) {
                c();
            }
            byte[] bArr3 = new byte[16];
            a(bArr3);
            if (this.d) {
                s8.a(bArr3, bArr, i);
                a(this.n, bArr3);
                System.arraycopy(bArr3, 0, bArr2, i2, 16);
            } else {
                b(this.n, bArr, i);
                s8.a(bArr3, 0, bArr, i, bArr2, i2);
            }
            this.t += 16;
            return;
        }
        throw new o6("Output buffer too short");
    }

    public final void a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        byte[] bArr3 = new byte[16];
        a(bArr3);
        if (this.d) {
            s8.a(bArr, i, bArr3, 0, i2);
            a(this.n, bArr, i, i2);
        } else {
            a(this.n, bArr, i, i2);
            s8.a(bArr, i, bArr3, 0, i2);
        }
        System.arraycopy(bArr, i, bArr2, i3, i2);
        this.t += i2;
    }

    public final void a(byte[] bArr, byte[] bArr2, int i) {
        for (int i2 = 0; i2 < i; i2 += 16) {
            a(bArr, bArr2, i2, Math.min(i - i2, 16));
        }
    }

    public final void a(byte[] bArr, byte[] bArr2) {
        s8.b(bArr, bArr2);
        this.b.b(bArr);
    }

    public final void a(byte[] bArr, byte[] bArr2, int i, int i2) {
        s8.a(bArr, bArr2, i, i2);
        this.b.b(bArr);
    }

    public final void a(byte[] bArr) {
        int i = this.r;
        if (i != 0) {
            this.r = i - 1;
            byte[] bArr2 = this.q;
            int i2 = (bArr2[15] & UnsignedBytes.MAX_VALUE) + 1;
            bArr2[15] = (byte) i2;
            int i3 = (i2 >>> 8) + (bArr2[14] & UnsignedBytes.MAX_VALUE);
            bArr2[14] = (byte) i3;
            int i4 = (i3 >>> 8) + (bArr2[13] & UnsignedBytes.MAX_VALUE);
            bArr2[13] = (byte) i4;
            bArr2[12] = (byte) ((i4 >>> 8) + (bArr2[12] & UnsignedBytes.MAX_VALUE));
            this.a.a(bArr2, 0, bArr, 0);
            return;
        }
        throw new IllegalStateException("Attempt to process too many blocks");
    }
}
