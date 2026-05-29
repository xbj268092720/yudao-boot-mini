package com.eidlink.idocr.e;

/* compiled from: XMSSPublicKeyParameters.java */
/* loaded from: classes.dex */
public final class ki extends d9 implements li {
    public final ii V;
    public final byte[] W;
    public final byte[] X;

    /* compiled from: XMSSPublicKeyParameters.java */
    public static class b {
        public final ii a;
        public byte[] b = null;
        public byte[] c = null;
        public byte[] d = null;

        public b(ii iiVar) {
            this.a = iiVar;
        }

        public b a(byte[] bArr) {
            this.c = mi.a(bArr);
            return this;
        }

        public b b(byte[] bArr) {
            this.b = mi.a(bArr);
            return this;
        }

        public ki a() {
            return new ki(this);
        }
    }

    public ii a() {
        return this.V;
    }

    public byte[] b() {
        return mi.a(this.X);
    }

    public byte[] c() {
        return mi.a(this.W);
    }

    public byte[] d() {
        int iC = this.V.c();
        byte[] bArr = new byte[iC + iC];
        mi.a(bArr, this.W, 0);
        mi.a(bArr, this.X, iC + 0);
        return bArr;
    }

    public ki(b bVar) {
        super(false);
        ii iiVar = bVar.a;
        this.V = iiVar;
        if (iiVar == null) {
            throw new NullPointerException("params == null");
        }
        int iC = iiVar.c();
        byte[] bArr = bVar.d;
        if (bArr != null) {
            if (bArr.length != iC + iC) {
                throw new IllegalArgumentException("public key has wrong size");
            }
            this.W = mi.b(bArr, 0, iC);
            this.X = mi.b(bArr, iC + 0, iC);
            return;
        }
        byte[] bArr2 = bVar.b;
        if (bArr2 == null) {
            this.W = new byte[iC];
        } else {
            if (bArr2.length != iC) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.W = bArr2;
        }
        byte[] bArr3 = bVar.c;
        if (bArr3 == null) {
            this.X = new byte[iC];
        } else {
            if (bArr3.length != iC) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.X = bArr3;
        }
    }
}
