package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;
import java.util.Vector;
import net.sf.scuba.smartcards.ISO7816;

/* compiled from: OCBBlockCipher.java */
/* loaded from: classes.dex */
public class l8 implements c8 {
    public e6 a;
    public e6 b;
    public boolean c;
    public int d;
    public byte[] e;
    public Vector f;
    public byte[] g;
    public byte[] h;
    public byte[] l;
    public byte[] m;
    public int n;
    public int o;
    public long p;
    public long q;
    public byte[] r;
    public byte[] s;
    public byte[] u;
    public byte[] v;
    public byte[] i = null;
    public byte[] j = new byte[24];
    public byte[] k = new byte[16];
    public byte[] t = new byte[16];

    public l8(e6 e6Var, e6 e6Var2) {
        if (e6Var == null) {
            throw new IllegalArgumentException("'hashCipher' cannot be null");
        }
        if (e6Var.b() != 16) {
            throw new IllegalArgumentException("'hashCipher' must have a block size of 16");
        }
        if (e6Var2 == null) {
            throw new IllegalArgumentException("'mainCipher' cannot be null");
        }
        if (e6Var2.b() != 16) {
            throw new IllegalArgumentException("'mainCipher' must have a block size of 16");
        }
        if (!e6Var.getAlgorithmName().equals(e6Var2.getAlgorithmName())) {
            throw new IllegalArgumentException("'hashCipher' and 'mainCipher' must be the same algorithm");
        }
        this.a = e6Var;
        this.b = e6Var2;
    }

    public static int a(long j) {
        if (j == 0) {
            return 64;
        }
        int i = 0;
        while ((1 & j) == 0) {
            i++;
            j >>>= 1;
        }
        return i;
    }

    @Override // com.eidlink.idocr.e.c8
    public byte[] a() {
        byte[] bArr = this.v;
        return bArr == null ? new byte[this.d] : fk.a(bArr);
    }

    public void c(byte[] bArr) {
        b(this.r, bArr);
        b(this.l, this.r);
        e6 e6Var = this.a;
        byte[] bArr2 = this.l;
        e6Var.a(bArr2, 0, bArr2, 0);
        b(this.s, this.l);
    }

    @Override // com.eidlink.idocr.e.c8
    public int doFinal(byte[] bArr, int i) throws m6 {
        byte[] bArr2;
        if (this.c) {
            bArr2 = null;
        } else {
            int i2 = this.o;
            int i3 = this.d;
            if (i2 < i3) {
                throw new m6("data too short");
            }
            int i4 = i2 - i3;
            this.o = i4;
            bArr2 = new byte[i3];
            System.arraycopy(this.m, i4, bArr2, 0, i3);
        }
        int i5 = this.n;
        if (i5 > 0) {
            b(this.l, i5);
            c(this.g);
        }
        int i6 = this.o;
        if (i6 > 0) {
            if (this.c) {
                b(this.m, i6);
                b(this.u, this.m);
            }
            b(this.t, this.g);
            byte[] bArr3 = new byte[16];
            this.a.a(this.t, 0, bArr3, 0);
            b(this.m, bArr3);
            int length = bArr.length;
            int i7 = this.o;
            if (length < i + i7) {
                throw new o6("Output buffer too short");
            }
            System.arraycopy(this.m, 0, bArr, i, i7);
            if (!this.c) {
                b(this.m, this.o);
                b(this.u, this.m);
            }
        }
        b(this.u, this.t);
        b(this.u, this.h);
        e6 e6Var = this.a;
        byte[] bArr4 = this.u;
        e6Var.a(bArr4, 0, bArr4, 0);
        b(this.u, this.s);
        int i8 = this.d;
        byte[] bArr5 = new byte[i8];
        this.v = bArr5;
        System.arraycopy(this.u, 0, bArr5, 0, i8);
        int i9 = this.o;
        if (this.c) {
            int length2 = bArr.length;
            int i10 = i + i9;
            int i11 = this.d;
            if (length2 < i10 + i11) {
                throw new o6("Output buffer too short");
            }
            System.arraycopy(this.v, 0, bArr, i10, i11);
            i9 += this.d;
        } else if (!fk.c(this.v, bArr2)) {
            throw new m6("mac check in OCB failed");
        }
        a(false);
        return i9;
    }

    @Override // com.eidlink.idocr.e.c8
    public int getOutputSize(int i) {
        int i2 = i + this.o;
        if (this.c) {
            return i2 + this.d;
        }
        int i3 = this.d;
        if (i2 < i3) {
            return 0;
        }
        return i2 - i3;
    }

    @Override // com.eidlink.idocr.e.c8
    public e6 getUnderlyingCipher() {
        return this.b;
    }

    @Override // com.eidlink.idocr.e.c8
    public int getUpdateOutputSize(int i) {
        int i2 = i + this.o;
        if (!this.c) {
            int i3 = this.d;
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
        boolean z2 = this.c;
        this.c = z;
        this.v = null;
        if (h6Var instanceof c9) {
            c9 c9Var = (c9) h6Var;
            bArrA = c9Var.d();
            this.e = c9Var.a();
            int iC = c9Var.c();
            if (iC < 64 || iC > 128 || iC % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + iC);
            }
            this.d = iC / 8;
            k9VarB = c9Var.b();
        } else {
            if (!(h6Var instanceof l9)) {
                throw new IllegalArgumentException("invalid parameters passed to OCB");
            }
            l9 l9Var = (l9) h6Var;
            bArrA = l9Var.a();
            this.e = null;
            this.d = 16;
            k9VarB = (k9) l9Var.b();
        }
        this.l = new byte[16];
        this.m = new byte[z ? 16 : this.d + 16];
        if (bArrA == null) {
            bArrA = new byte[0];
        }
        if (bArrA.length > 15) {
            throw new IllegalArgumentException("IV must be no more than 15 bytes");
        }
        if (k9VarB != null) {
            this.a.init(true, k9VarB);
            this.b.init(z, k9VarB);
            this.i = null;
        } else if (z2 != z) {
            throw new IllegalArgumentException("cannot change encrypting state without providing key.");
        }
        byte[] bArr = new byte[16];
        this.g = bArr;
        this.a.a(bArr, 0, bArr, 0);
        this.h = d(this.g);
        Vector vector = new Vector();
        this.f = vector;
        vector.addElement(d(this.h));
        int iB = b(bArrA);
        int i = iB % 8;
        int i2 = iB / 8;
        if (i == 0) {
            System.arraycopy(this.j, i2, this.k, 0, 16);
        } else {
            for (int i3 = 0; i3 < 16; i3++) {
                byte[] bArr2 = this.j;
                int i4 = bArr2[i2] & UnsignedBytes.MAX_VALUE;
                i2++;
                this.k[i3] = (byte) (((bArr2[i2] & UnsignedBytes.MAX_VALUE) >>> (8 - i)) | (i4 << i));
            }
        }
        this.n = 0;
        this.o = 0;
        this.p = 0L;
        this.q = 0L;
        this.r = new byte[16];
        this.s = new byte[16];
        System.arraycopy(this.k, 0, this.t, 0, 16);
        this.u = new byte[16];
        byte[] bArr3 = this.e;
        if (bArr3 != null) {
            a(bArr3, 0, bArr3.length);
        }
    }

    @Override // com.eidlink.idocr.e.c8
    public int processByte(byte b, byte[] bArr, int i) {
        byte[] bArr2 = this.m;
        int i2 = this.o;
        bArr2[i2] = b;
        int i3 = i2 + 1;
        this.o = i3;
        if (i3 != bArr2.length) {
            return 0;
        }
        a(bArr, i);
        return 16;
    }

    @Override // com.eidlink.idocr.e.c8
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (bArr.length < i + i2) {
            throw new j6("Input buffer too short");
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            byte[] bArr3 = this.m;
            int i6 = this.o;
            bArr3[i6] = bArr[i + i5];
            int i7 = i6 + 1;
            this.o = i7;
            if (i7 == bArr3.length) {
                a(bArr2, i3 + i4);
                i4 += 16;
            }
        }
        return i4;
    }

    public static byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) ((135 >>> ((1 - a(bArr, bArr2)) << 3)) ^ bArr2[15]);
        return bArr2;
    }

    public int b(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i = 0;
        System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
        bArr2[0] = (byte) (this.d << 4);
        int length = 15 - bArr.length;
        bArr2[length] = (byte) (bArr2[length] | 1);
        byte b = bArr2[15];
        int i2 = b & 63;
        bArr2[15] = (byte) (b & ISO7816.INS_GET_RESPONSE);
        byte[] bArr3 = this.i;
        if (bArr3 == null || !fk.a(bArr2, bArr3)) {
            byte[] bArr4 = new byte[16];
            this.i = bArr2;
            this.a.a(bArr2, 0, bArr4, 0);
            System.arraycopy(bArr4, 0, this.j, 0, 16);
            while (i < 8) {
                byte[] bArr5 = this.j;
                int i3 = i + 16;
                byte b2 = bArr4[i];
                i++;
                bArr5[i3] = (byte) (b2 ^ bArr4[i]);
            }
        }
        return i2;
    }

    @Override // com.eidlink.idocr.e.c8
    public void a(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.l;
            int i4 = this.n;
            bArr2[i4] = bArr[i + i3];
            int i5 = i4 + 1;
            this.n = i5;
            if (i5 == bArr2.length) {
                b();
            }
        }
    }

    public void a(byte[] bArr) {
        if (bArr != null) {
            fk.a(bArr, (byte) 0);
        }
    }

    public byte[] a(int i) {
        while (i >= this.f.size()) {
            Vector vector = this.f;
            vector.addElement(d((byte[]) vector.lastElement()));
        }
        return (byte[]) this.f.elementAt(i);
    }

    public void a(byte[] bArr, int i) {
        if (bArr.length >= i + 16) {
            if (this.c) {
                b(this.u, this.m);
                this.o = 0;
            }
            byte[] bArr2 = this.t;
            long j = this.q + 1;
            this.q = j;
            b(bArr2, a(a(j)));
            b(this.m, this.t);
            e6 e6Var = this.b;
            byte[] bArr3 = this.m;
            e6Var.a(bArr3, 0, bArr3, 0);
            b(this.m, this.t);
            System.arraycopy(this.m, 0, bArr, i, 16);
            if (this.c) {
                return;
            }
            b(this.u, this.m);
            byte[] bArr4 = this.m;
            System.arraycopy(bArr4, 16, bArr4, 0, this.d);
            this.o = this.d;
            return;
        }
        throw new o6("Output buffer too short");
    }

    public void b() {
        long j = this.p + 1;
        this.p = j;
        c(a(a(j)));
        this.n = 0;
    }

    public static void b(byte[] bArr, int i) {
        bArr[i] = Byte.MIN_VALUE;
        while (true) {
            i++;
            if (i >= 16) {
                return;
            } else {
                bArr[i] = 0;
            }
        }
    }

    public static void b(byte[] bArr, byte[] bArr2) {
        for (int i = 15; i >= 0; i--) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
    }

    public void a(boolean z) {
        this.a.a();
        this.b.a();
        a(this.l);
        a(this.m);
        this.n = 0;
        this.o = 0;
        this.p = 0L;
        this.q = 0L;
        a(this.r);
        a(this.s);
        System.arraycopy(this.k, 0, this.t, 0, 16);
        a(this.u);
        if (z) {
            this.v = null;
        }
        byte[] bArr = this.e;
        if (bArr != null) {
            a(bArr, 0, bArr.length);
        }
    }

    public static int a(byte[] bArr, byte[] bArr2) {
        int i = 16;
        int i2 = 0;
        while (true) {
            i--;
            if (i < 0) {
                return i2;
            }
            int i3 = bArr[i] & UnsignedBytes.MAX_VALUE;
            bArr2[i] = (byte) (i2 | (i3 << 1));
            i2 = (i3 >>> 7) & 1;
        }
    }
}
