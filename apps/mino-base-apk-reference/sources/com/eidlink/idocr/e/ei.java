package com.eidlink.idocr.e;

/* compiled from: XMSSMTPublicKeyParameters.java */
/* loaded from: classes.dex */
public final class ei extends d9 implements li {
    public final ci V;
    public final byte[] W;
    public final byte[] X;

    /* compiled from: XMSSMTPublicKeyParameters.java */
    public static class b {
        public final ci a;
        public byte[] b = null;
        public byte[] c = null;
        public byte[] d = null;

        public b(ci ciVar) {
            this.a = ciVar;
        }

        public b a(byte[] bArr) {
            this.c = mi.a(bArr);
            return this;
        }

        public b b(byte[] bArr) {
            this.b = mi.a(bArr);
            return this;
        }

        public ei a() {
            return new ei(this);
        }
    }

    public ci a() {
        return this.V;
    }

    public byte[] b() {
        return mi.a(this.X);
    }

    public byte[] c() {
        return mi.a(this.W);
    }

    public byte[] d() {
        int iB = this.V.b();
        byte[] bArr = new byte[iB + iB];
        mi.a(bArr, this.W, 0);
        mi.a(bArr, this.X, iB + 0);
        return bArr;
    }

    public ei(b bVar) {
        super(false);
        ci ciVar = bVar.a;
        this.V = ciVar;
        if (ciVar == null) {
            throw new NullPointerException("params == null");
        }
        int iB = ciVar.b();
        byte[] bArr = bVar.d;
        if (bArr != null) {
            if (bArr.length != iB + iB) {
                throw new IllegalArgumentException("public key has wrong size");
            }
            this.W = mi.b(bArr, 0, iB);
            this.X = mi.b(bArr, iB + 0, iB);
            return;
        }
        byte[] bArr2 = bVar.b;
        if (bArr2 == null) {
            this.W = new byte[iB];
        } else {
            if (bArr2.length != iB) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.W = bArr2;
        }
        byte[] bArr3 = bVar.c;
        if (bArr3 == null) {
            this.X = new byte[iB];
        } else {
            if (bArr3.length != iB) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.X = bArr3;
        }
    }
}
