package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: XMSSMTPrivateKeyParameters.java */
/* loaded from: classes.dex */
public final class di extends d9 implements li {
    public final ci V;
    public final long W;
    public final byte[] X;
    public final byte[] Y;
    public final byte[] Z;
    public final byte[] a0;
    public final ph b0;

    /* compiled from: XMSSMTPrivateKeyParameters.java */
    public static class b {
        public final ci a;
        public long b = 0;
        public byte[] c = null;
        public byte[] d = null;
        public byte[] e = null;
        public byte[] f = null;
        public ph g = null;
        public byte[] h = null;
        public ii i = null;

        public b(ci ciVar) {
            this.a = ciVar;
        }

        public b a(long j) {
            this.b = j;
            return this;
        }

        public b b(byte[] bArr) {
            this.f = mi.a(bArr);
            return this;
        }

        public b c(byte[] bArr) {
            this.d = mi.a(bArr);
            return this;
        }

        public b d(byte[] bArr) {
            this.c = mi.a(bArr);
            return this;
        }

        public b a(byte[] bArr) {
            this.e = mi.a(bArr);
            return this;
        }

        public b a(ph phVar) {
            this.g = phVar;
            return this;
        }

        public di a() {
            return new di(this);
        }
    }

    public ci a() {
        return this.V;
    }

    public byte[] b() {
        int iB = this.V.b();
        int iC = (this.V.c() + 7) / 8;
        byte[] bArr = new byte[iC + iB + iB + iB + iB];
        mi.a(bArr, mi.c(this.W, iC), 0);
        int i = iC + 0;
        mi.a(bArr, this.X, i);
        int i2 = i + iB;
        mi.a(bArr, this.Y, i2);
        int i3 = i2 + iB;
        mi.a(bArr, this.Z, i3);
        mi.a(bArr, this.a0, i3 + iB);
        try {
            return fk.b(bArr, mi.a(this.b0));
        } catch (IOException unused) {
            throw new RuntimeException("error serializing bds state");
        }
    }

    public di(b bVar) {
        ph phVar;
        super(true);
        ci ciVar = bVar.a;
        this.V = ciVar;
        if (ciVar == null) {
            throw new NullPointerException("params == null");
        }
        int iB = ciVar.b();
        byte[] bArr = bVar.h;
        if (bArr != null) {
            if (bVar.i == null) {
                throw new NullPointerException("xmss == null");
            }
            int iC = ciVar.c();
            int i = (iC + 7) / 8;
            long jA = mi.a(bArr, 0, i);
            this.W = jA;
            if (!mi.a(iC, jA)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            int i2 = i + 0;
            this.X = mi.b(bArr, i2, iB);
            int i3 = i2 + iB;
            this.Y = mi.b(bArr, i3, iB);
            int i4 = i3 + iB;
            this.Z = mi.b(bArr, i4, iB);
            int i5 = i4 + iB;
            this.a0 = mi.b(bArr, i5, iB);
            int i6 = i5 + iB;
            try {
                phVar = (ph) mi.b(mi.b(bArr, i6, bArr.length - i6));
            } catch (IOException | ClassNotFoundException unused) {
                phVar = null;
            }
            phVar.a(bVar.i);
            this.b0 = phVar;
            return;
        }
        this.W = bVar.b;
        byte[] bArr2 = bVar.c;
        if (bArr2 == null) {
            this.X = new byte[iB];
        } else {
            if (bArr2.length != iB) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.X = bArr2;
        }
        byte[] bArr3 = bVar.d;
        if (bArr3 == null) {
            this.Y = new byte[iB];
        } else {
            if (bArr3.length != iB) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.Y = bArr3;
        }
        byte[] bArr4 = bVar.e;
        if (bArr4 == null) {
            this.Z = new byte[iB];
        } else {
            if (bArr4.length != iB) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.Z = bArr4;
        }
        byte[] bArr5 = bVar.f;
        if (bArr5 == null) {
            this.a0 = new byte[iB];
        } else {
            if (bArr5.length != iB) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.a0 = bArr5;
        }
        ph phVar2 = bVar.g;
        if (phVar2 != null) {
            this.b0 = phVar2;
            return;
        }
        if (!mi.a(ciVar.c(), bVar.b) || bArr4 == null || bArr2 == null) {
            this.b0 = new ph();
        } else {
            this.b0 = new ph(ciVar, bVar.b, bArr4, bArr2);
        }
    }
}
