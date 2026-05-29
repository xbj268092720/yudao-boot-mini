package com.eidlink.idocr.e;

/* compiled from: DERGeneralizedTime.java */
/* loaded from: classes.dex */
public class q2 extends c1 {
    public q2(byte[] bArr) {
        super(bArr);
    }

    @Override // com.eidlink.idocr.e.c1, com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(24, p());
    }

    @Override // com.eidlink.idocr.e.c1, com.eidlink.idocr.e.m1
    public int f() {
        int length = p().length;
        return v3.a(length) + 1 + length;
    }

    public final byte[] p() {
        byte[] bArr = this.V;
        if (bArr[bArr.length - 1] != 90) {
            return bArr;
        }
        if (!n()) {
            byte[] bArr2 = this.V;
            byte[] bArr3 = new byte[bArr2.length + 4];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
            System.arraycopy(nk.a("0000Z"), 0, bArr3, this.V.length - 1, 5);
            return bArr3;
        }
        if (!o()) {
            byte[] bArr4 = this.V;
            byte[] bArr5 = new byte[bArr4.length + 2];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
            System.arraycopy(nk.a("00Z"), 0, bArr5, this.V.length - 1, 3);
            return bArr5;
        }
        if (!m()) {
            return this.V;
        }
        int length = this.V.length - 2;
        while (length > 0 && this.V[length] == 48) {
            length--;
        }
        byte[] bArr6 = this.V;
        if (bArr6[length] == 46) {
            byte[] bArr7 = new byte[length + 1];
            System.arraycopy(bArr6, 0, bArr7, 0, length);
            bArr7[length] = 90;
            return bArr7;
        }
        byte[] bArr8 = new byte[length + 2];
        int i = length + 1;
        System.arraycopy(bArr6, 0, bArr8, 0, i);
        bArr8[i] = 90;
        return bArr8;
    }
}
