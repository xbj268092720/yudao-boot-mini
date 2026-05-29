package com.eidlink.idocr.e;

/* compiled from: SICBlockCipher.java */
/* loaded from: classes.dex */
public class p8 extends u6 implements t6 {
    public final e6 b;
    public final int c;
    public byte[] d;
    public byte[] e;
    public byte[] f;
    public int g;

    public p8(e6 e6Var) {
        super(e6Var);
        this.b = e6Var;
        int iB = e6Var.b();
        this.c = iB;
        this.d = new byte[iB];
        this.e = new byte[iB];
        this.f = new byte[iB];
        this.g = 0;
    }

    @Override // com.eidlink.idocr.e.e6
    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        a(bArr, i, this.c, bArr2, i2);
        return this.c;
    }

    @Override // com.eidlink.idocr.e.e6
    public int b() {
        return this.b.b();
    }

    public final void d() {
        if (this.d.length >= this.c) {
            return;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.d;
            if (i == bArr.length) {
                return;
            }
            if (this.e[i] != bArr[i]) {
                throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
            }
            i++;
        }
    }

    @Override // com.eidlink.idocr.e.e6
    public String getAlgorithmName() {
        return this.b.getAlgorithmName() + "/SIC";
    }

    @Override // com.eidlink.idocr.e.e6
    public void init(boolean z, h6 h6Var) {
        if (!(h6Var instanceof l9)) {
            throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
        }
        l9 l9Var = (l9) h6Var;
        byte[] bArrA = fk.a(l9Var.a());
        this.d = bArrA;
        int i = this.c;
        if (i < bArrA.length) {
            throw new IllegalArgumentException("CTR/SIC mode requires IV no greater than: " + this.c + " bytes.");
        }
        int i2 = i / 2;
        if (8 <= i2) {
            i2 = 8;
        }
        if (i - bArrA.length > i2) {
            throw new IllegalArgumentException("CTR/SIC mode requires IV of at least: " + (this.c - i2) + " bytes.");
        }
        if (l9Var.b() != null) {
            this.b.init(true, l9Var.b());
        }
        a();
    }

    @Override // com.eidlink.idocr.e.u6
    public byte a(byte b) {
        int i = this.g;
        if (i == 0) {
            this.b.a(this.e, 0, this.f, 0);
            byte[] bArr = this.f;
            int i2 = this.g;
            this.g = i2 + 1;
            return (byte) (b ^ bArr[i2]);
        }
        byte[] bArr2 = this.f;
        int i3 = i + 1;
        this.g = i3;
        byte b2 = (byte) (b ^ bArr2[i]);
        if (i3 == this.e.length) {
            this.g = 0;
            a(0);
            d();
        }
        return b2;
    }

    public final void a(int i) {
        byte b;
        int length = this.e.length - i;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.e;
            b = (byte) (bArr[length] + 1);
            bArr[length] = b;
        } while (b == 0);
    }

    @Override // com.eidlink.idocr.e.e6
    public void a() {
        fk.a(this.e, (byte) 0);
        byte[] bArr = this.d;
        System.arraycopy(bArr, 0, this.e, 0, bArr.length);
        this.b.a();
        this.g = 0;
    }
}
