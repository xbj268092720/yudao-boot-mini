package com.eidlink.idocr.e;

/* compiled from: DLBitString.java */
/* loaded from: classes.dex */
public class j3 extends v0 {
    public j3(byte[] bArr, int i) {
        super(bArr, i);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        byte[] bArr = this.V;
        int length = bArr.length + 1;
        byte[] bArr2 = new byte[length];
        bArr2[0] = (byte) l();
        System.arraycopy(bArr, 0, bArr2, 1, length - 1);
        k1Var.a(3, bArr2);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return v3.a(this.V.length + 1) + 1 + this.V.length + 1;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }
}
