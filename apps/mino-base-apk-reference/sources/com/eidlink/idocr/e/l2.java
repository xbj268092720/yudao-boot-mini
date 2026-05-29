package com.eidlink.idocr.e;

/* compiled from: DERBitString.java */
/* loaded from: classes.dex */
public class l2 extends v0 {
    public l2(byte[] bArr, int i) {
        super(bArr, i);
    }

    public static l2 a(Object obj) {
        if (obj == null || (obj instanceof l2)) {
            return (l2) obj;
        }
        if (obj instanceof j3) {
            j3 j3Var = (j3) obj;
            return new l2(j3Var.V, j3Var.W);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (l2) m1.a((byte[]) obj);
        } catch (Exception e) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
        }
    }

    public static l2 b(byte[] bArr) {
        if (bArr.length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        byte b = bArr[0];
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        if (length != 0) {
            System.arraycopy(bArr, 1, bArr2, 0, bArr.length - 1);
        }
        return new l2(bArr2, b);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return v3.a(this.V.length + 1) + 1 + this.V.length + 1;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    public l2(byte[] bArr) {
        this(bArr, 0);
    }

    public l2(y0 y0Var) {
        super(y0Var.b().a("DER"), 0);
    }

    public static l2 a(t1 t1Var, boolean z) {
        m1 m1VarJ = t1Var.j();
        if (!z && !(m1VarJ instanceof l2)) {
            return b(((i1) m1VarJ).j());
        }
        return a((Object) m1VarJ);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        byte[] bArrA = v0.a(this.V, this.W);
        int length = bArrA.length + 1;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) l();
        System.arraycopy(bArrA, 0, bArr, 1, length - 1);
        k1Var.a(3, bArr);
    }
}
