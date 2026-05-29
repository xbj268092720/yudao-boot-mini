package com.eidlink.idocr.e;

/* compiled from: OFBBlockCipher.java */
/* loaded from: classes.dex */
public class m8 extends u6 {
    public int b;
    public byte[] c;
    public byte[] d;
    public byte[] e;
    public final int f;
    public final e6 g;

    public m8(e6 e6Var, int i) {
        super(e6Var);
        this.g = e6Var;
        this.f = i / 8;
        this.c = new byte[e6Var.b()];
        this.d = new byte[e6Var.b()];
        this.e = new byte[e6Var.b()];
    }

    @Override // com.eidlink.idocr.e.e6
    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        a(bArr, i, this.f, bArr2, i2);
        return this.f;
    }

    @Override // com.eidlink.idocr.e.e6
    public int b() {
        return this.f;
    }

    @Override // com.eidlink.idocr.e.e6
    public String getAlgorithmName() {
        return this.g.getAlgorithmName() + "/OFB" + (this.f * 8);
    }

    @Override // com.eidlink.idocr.e.e6
    public void init(boolean z, h6 h6Var) {
        if (!(h6Var instanceof l9)) {
            a();
            if (h6Var != null) {
                this.g.init(true, h6Var);
                return;
            }
            return;
        }
        l9 l9Var = (l9) h6Var;
        byte[] bArrA = l9Var.a();
        int length = bArrA.length;
        byte[] bArr = this.c;
        if (length < bArr.length) {
            System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
            int i = 0;
            while (true) {
                byte[] bArr2 = this.c;
                if (i >= bArr2.length - bArrA.length) {
                    break;
                }
                bArr2[i] = 0;
                i++;
            }
        } else {
            System.arraycopy(bArrA, 0, bArr, 0, bArr.length);
        }
        a();
        if (l9Var.b() != null) {
            this.g.init(true, l9Var.b());
        }
    }

    @Override // com.eidlink.idocr.e.e6
    public void a() {
        byte[] bArr = this.c;
        System.arraycopy(bArr, 0, this.d, 0, bArr.length);
        this.b = 0;
        this.g.a();
    }

    @Override // com.eidlink.idocr.e.u6
    public byte a(byte b) {
        if (this.b == 0) {
            this.g.a(this.d, 0, this.e, 0);
        }
        byte[] bArr = this.e;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        byte b2 = (byte) (b ^ bArr[i]);
        int i3 = this.f;
        if (i2 == i3) {
            this.b = 0;
            byte[] bArr2 = this.d;
            System.arraycopy(bArr2, i3, bArr2, 0, bArr2.length - i3);
            byte[] bArr3 = this.e;
            byte[] bArr4 = this.d;
            int length = bArr4.length;
            int i4 = this.f;
            System.arraycopy(bArr3, 0, bArr4, length - i4, i4);
        }
        return b2;
    }
}
