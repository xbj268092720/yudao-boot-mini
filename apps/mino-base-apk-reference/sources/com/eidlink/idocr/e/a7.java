package com.eidlink.idocr.e;

/* compiled from: GeneralDigest.java */
/* loaded from: classes.dex */
public abstract class a7 implements l6, kk {
    public final byte[] a;
    public int b;
    public long c;

    public a7() {
        this.a = new byte[4];
        this.b = 0;
    }

    public abstract void a(long j);

    public void a(a7 a7Var) {
        byte[] bArr = a7Var.a;
        System.arraycopy(bArr, 0, this.a, 0, bArr.length);
        this.b = a7Var.b;
        this.c = a7Var.c;
    }

    public abstract void a(byte[] bArr, int i);

    @Override // com.eidlink.idocr.e.l6
    public int c() {
        return 64;
    }

    public void e() {
        long j = this.c << 3;
        a(Byte.MIN_VALUE);
        while (this.b != 0) {
            a((byte) 0);
        }
        a(j);
        f();
    }

    public abstract void f();

    @Override // com.eidlink.idocr.e.k6
    public void a(byte b) {
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        bArr[i] = b;
        if (i2 == bArr.length) {
            a(bArr, 0);
            this.b = 0;
        }
        this.c++;
    }

    public a7(a7 a7Var) {
        this.a = new byte[4];
        a(a7Var);
    }

    @Override // com.eidlink.idocr.e.k6
    public void a(byte[] bArr, int i, int i2) {
        int i3 = 0;
        int iMax = Math.max(0, i2);
        if (this.b != 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= iMax) {
                    i3 = i4;
                    break;
                }
                byte[] bArr2 = this.a;
                int i5 = this.b;
                int i6 = i5 + 1;
                this.b = i6;
                int i7 = i4 + 1;
                bArr2[i5] = bArr[i4 + i];
                if (i6 == 4) {
                    a(bArr2, 0);
                    this.b = 0;
                    i3 = i7;
                    break;
                }
                i4 = i7;
            }
        }
        int i8 = ((iMax - i3) & (-4)) + i3;
        while (i3 < i8) {
            a(bArr, i + i3);
            i3 += 4;
        }
        while (i3 < iMax) {
            byte[] bArr3 = this.a;
            int i9 = this.b;
            this.b = i9 + 1;
            bArr3[i9] = bArr[i3 + i];
            i3++;
        }
        this.c += iMax;
    }

    @Override // com.eidlink.idocr.e.k6
    public void a() {
        this.c = 0L;
        this.b = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return;
            }
            bArr[i] = 0;
            i++;
        }
    }
}
