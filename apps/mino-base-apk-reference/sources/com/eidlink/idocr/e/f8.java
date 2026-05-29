package com.eidlink.idocr.e;

/* compiled from: CFBBlockCipher.java */
/* loaded from: classes.dex */
public class f8 extends u6 {
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public byte[] e;
    public int f;
    public e6 g;
    public boolean h;
    public int i;

    public f8(e6 e6Var, int i) {
        super(e6Var);
        this.g = e6Var;
        this.f = i / 8;
        this.b = new byte[e6Var.b()];
        this.c = new byte[e6Var.b()];
        this.d = new byte[e6Var.b()];
        this.e = new byte[this.f];
    }

    @Override // com.eidlink.idocr.e.u6
    public byte a(byte b) {
        return this.h ? c(b) : b(b);
    }

    public final byte b(byte b) {
        if (this.i == 0) {
            this.g.a(this.c, 0, this.d, 0);
        }
        byte[] bArr = this.e;
        int i = this.i;
        bArr[i] = b;
        byte[] bArr2 = this.d;
        int i2 = i + 1;
        this.i = i2;
        byte b2 = (byte) (b ^ bArr2[i]);
        int i3 = this.f;
        if (i2 == i3) {
            this.i = 0;
            byte[] bArr3 = this.c;
            System.arraycopy(bArr3, i3, bArr3, 0, bArr3.length - i3);
            byte[] bArr4 = this.e;
            byte[] bArr5 = this.c;
            int length = bArr5.length;
            int i4 = this.f;
            System.arraycopy(bArr4, 0, bArr5, length - i4, i4);
        }
        return b2;
    }

    public final byte c(byte b) {
        if (this.i == 0) {
            this.g.a(this.c, 0, this.d, 0);
        }
        byte[] bArr = this.d;
        int i = this.i;
        byte b2 = (byte) (b ^ bArr[i]);
        byte[] bArr2 = this.e;
        int i2 = i + 1;
        this.i = i2;
        bArr2[i] = b2;
        int i3 = this.f;
        if (i2 == i3) {
            this.i = 0;
            byte[] bArr3 = this.c;
            System.arraycopy(bArr3, i3, bArr3, 0, bArr3.length - i3);
            byte[] bArr4 = this.e;
            byte[] bArr5 = this.c;
            int length = bArr5.length;
            int i4 = this.f;
            System.arraycopy(bArr4, 0, bArr5, length - i4, i4);
        }
        return b2;
    }

    public byte[] d() {
        return fk.a(this.c);
    }

    @Override // com.eidlink.idocr.e.e6
    public String getAlgorithmName() {
        return this.g.getAlgorithmName() + "/CFB" + (this.f * 8);
    }

    @Override // com.eidlink.idocr.e.e6
    public void init(boolean z, h6 h6Var) {
        this.h = z;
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
        byte[] bArr = this.b;
        if (length < bArr.length) {
            System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
            int i = 0;
            while (true) {
                byte[] bArr2 = this.b;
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
    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        a(bArr, i, this.f, bArr2, i2);
        return this.f;
    }

    @Override // com.eidlink.idocr.e.e6
    public void a() {
        byte[] bArr = this.b;
        System.arraycopy(bArr, 0, this.c, 0, bArr.length);
        fk.a(this.e, (byte) 0);
        this.i = 0;
        this.g.a();
    }

    @Override // com.eidlink.idocr.e.e6
    public int b() {
        return this.f;
    }
}
