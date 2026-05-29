package com.eidlink.idocr.e;

import com.eidlink.idocr.e.wh;
import java.io.IOException;

/* compiled from: XMSSPrivateKeyParameters.java */
/* loaded from: classes.dex */
public final class ji extends d9 implements li {
    public final ii V;
    public final byte[] W;
    public final byte[] X;
    public final byte[] Y;
    public final byte[] Z;
    public final oh a0;

    /* compiled from: XMSSPrivateKeyParameters.java */
    public static class b {
        public final ii a;
        public int b = 0;
        public byte[] c = null;
        public byte[] d = null;
        public byte[] e = null;
        public byte[] f = null;
        public oh g = null;
        public byte[] h = null;
        public ii i = null;

        public b(ii iiVar) {
            this.a = iiVar;
        }

        public b a(int i) {
            this.b = i;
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

        public b a(oh ohVar) {
            this.g = ohVar;
            return this;
        }

        public ji a() {
            return new ji(this);
        }
    }

    public ii a() {
        return this.V;
    }

    public byte[] b() {
        int iC = this.V.c();
        int i = iC + 4;
        int i2 = i + iC;
        int i3 = i2 + iC;
        byte[] bArr = new byte[iC + i3];
        lk.a(this.a0.c(), bArr, 0);
        mi.a(bArr, this.W, 4);
        mi.a(bArr, this.X, i);
        mi.a(bArr, this.Y, i2);
        mi.a(bArr, this.Z, i3);
        try {
            return fk.b(bArr, mi.a(this.a0));
        } catch (IOException e) {
            throw new RuntimeException("error serializing bds state: " + e.getMessage());
        }
    }

    public ji(b bVar) {
        oh ohVar;
        super(true);
        ii iiVar = bVar.a;
        this.V = iiVar;
        if (iiVar == null) {
            throw new NullPointerException("params == null");
        }
        int iC = iiVar.c();
        byte[] bArr = bVar.h;
        if (bArr != null) {
            if (bVar.i == null) {
                throw new NullPointerException("xmss == null");
            }
            int iD = iiVar.d();
            int iA = lk.a(bArr, 0);
            if (!mi.a(iD, iA)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.W = mi.b(bArr, 4, iC);
            int i = iC + 4;
            this.X = mi.b(bArr, i, iC);
            int i2 = i + iC;
            this.Y = mi.b(bArr, i2, iC);
            int i3 = i2 + iC;
            this.Z = mi.b(bArr, i3, iC);
            int i4 = i3 + iC;
            try {
                ohVar = (oh) mi.b(mi.b(bArr, i4, bArr.length - i4));
            } catch (IOException | ClassNotFoundException unused) {
                ohVar = null;
            }
            ohVar.a(bVar.i);
            ohVar.d();
            if (ohVar.c() != iA) {
                throw new IllegalStateException("serialized BDS has wrong index");
            }
            this.a0 = ohVar;
            return;
        }
        byte[] bArr2 = bVar.c;
        if (bArr2 == null) {
            this.W = new byte[iC];
        } else {
            if (bArr2.length != iC) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.W = bArr2;
        }
        byte[] bArr3 = bVar.d;
        if (bArr3 == null) {
            this.X = new byte[iC];
        } else {
            if (bArr3.length != iC) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.X = bArr3;
        }
        byte[] bArr4 = bVar.e;
        if (bArr4 == null) {
            this.Y = new byte[iC];
        } else {
            if (bArr4.length != iC) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.Y = bArr4;
        }
        byte[] bArr5 = bVar.f;
        if (bArr5 == null) {
            this.Z = new byte[iC];
        } else {
            if (bArr5.length != iC) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.Z = bArr5;
        }
        oh ohVar2 = bVar.g;
        if (ohVar2 != null) {
            this.a0 = ohVar2;
        } else if (bVar.b >= (1 << iiVar.d()) - 2 || bArr4 == null || bArr2 == null) {
            this.a0 = new oh(iiVar, bVar.b);
        } else {
            this.a0 = new oh(iiVar, bArr4, bArr2, (wh) new wh.b().b(), bVar.b);
        }
    }
}
