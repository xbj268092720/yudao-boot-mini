package com.eidlink.idocr.e;

/* compiled from: CBCBlockCipher.java */
/* loaded from: classes.dex */
public class d8 implements e6 {
    public byte[] a;
    public byte[] b;
    public byte[] c;
    public int d;
    public e6 e;
    public boolean f;

    public d8(e6 e6Var) {
        this.e = e6Var;
        int iB = e6Var.b();
        this.d = iB;
        this.a = new byte[iB];
        this.b = new byte[iB];
        this.c = new byte[iB];
    }

    @Override // com.eidlink.idocr.e.e6
    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        return this.f ? c(bArr, i, bArr2, i2) : b(bArr, i, bArr2, i2);
    }

    @Override // com.eidlink.idocr.e.e6
    public int b() {
        return this.e.b();
    }

    public e6 c() {
        return this.e;
    }

    @Override // com.eidlink.idocr.e.e6
    public String getAlgorithmName() {
        return this.e.getAlgorithmName() + "/CBC";
    }

    @Override // com.eidlink.idocr.e.e6
    public void init(boolean z, h6 h6Var) {
        boolean z2 = this.f;
        this.f = z;
        if (!(h6Var instanceof l9)) {
            a();
            if (h6Var != null) {
                this.e.init(z, h6Var);
                return;
            } else {
                if (z2 != z) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                }
                return;
            }
        }
        l9 l9Var = (l9) h6Var;
        byte[] bArrA = l9Var.a();
        if (bArrA.length != this.d) {
            throw new IllegalArgumentException("initialisation vector must be the same length as block size");
        }
        System.arraycopy(bArrA, 0, this.a, 0, bArrA.length);
        a();
        if (l9Var.b() != null) {
            this.e.init(z, l9Var.b());
        } else if (z2 != z) {
            throw new IllegalArgumentException("cannot change encrypting state without providing key.");
        }
    }

    @Override // com.eidlink.idocr.e.e6
    public void a() {
        byte[] bArr = this.a;
        System.arraycopy(bArr, 0, this.b, 0, bArr.length);
        fk.a(this.c, (byte) 0);
        this.e.a();
    }

    public final int b(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = this.d;
        if (i + i3 > bArr.length) {
            throw new j6("input buffer too short");
        }
        System.arraycopy(bArr, i, this.c, 0, i3);
        int iA = this.e.a(bArr, i, bArr2, i2);
        for (int i4 = 0; i4 < this.d; i4++) {
            int i5 = i2 + i4;
            bArr2[i5] = (byte) (bArr2[i5] ^ this.b[i4]);
        }
        byte[] bArr3 = this.b;
        this.b = this.c;
        this.c = bArr3;
        return iA;
    }

    public final int c(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (this.d + i > bArr.length) {
            throw new j6("input buffer too short");
        }
        for (int i3 = 0; i3 < this.d; i3++) {
            byte[] bArr3 = this.b;
            bArr3[i3] = (byte) (bArr3[i3] ^ bArr[i + i3]);
        }
        int iA = this.e.a(this.b, 0, bArr2, i2);
        byte[] bArr4 = this.b;
        System.arraycopy(bArr2, i2, bArr4, 0, bArr4.length);
        return iA;
    }
}
