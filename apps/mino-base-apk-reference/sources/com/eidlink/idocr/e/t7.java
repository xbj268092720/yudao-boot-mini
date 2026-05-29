package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: PKCS12ParametersGenerator.java */
/* loaded from: classes.dex */
public class t7 extends p6 {
    public k6 d;
    public int e;
    public int f;

    public t7(k6 k6Var) {
        this.d = k6Var;
        if (!(k6Var instanceof l6)) {
            throw new IllegalArgumentException("Digest " + k6Var.getAlgorithmName() + " unsupported");
        }
        this.e = k6Var.b();
        this.f = ((l6) k6Var).c();
    }

    public final void a(byte[] bArr, int i, byte[] bArr2) {
        int i2 = (bArr2[bArr2.length - 1] & UnsignedBytes.MAX_VALUE) + (bArr[(bArr2.length + i) - 1] & UnsignedBytes.MAX_VALUE) + 1;
        bArr[(bArr2.length + i) - 1] = (byte) i2;
        int i3 = i2 >>> 8;
        for (int length = bArr2.length - 2; length >= 0; length--) {
            int i4 = i + length;
            int i5 = i3 + (bArr2[length] & UnsignedBytes.MAX_VALUE) + (bArr[i4] & UnsignedBytes.MAX_VALUE);
            bArr[i4] = (byte) i5;
            i3 = i5 >>> 8;
        }
    }

    public final byte[] b(int i, int i2) {
        byte[] bArr;
        byte[] bArr2;
        int i3;
        int i4 = this.f;
        byte[] bArr3 = new byte[i4];
        byte[] bArr4 = new byte[i2];
        int i5 = 0;
        for (int i6 = 0; i6 != i4; i6++) {
            bArr3[i6] = (byte) i;
        }
        byte[] bArr5 = this.b;
        int i7 = 1;
        if (bArr5 == null || bArr5.length == 0) {
            bArr = new byte[0];
        } else {
            int i8 = this.f;
            int length = i8 * (((bArr5.length + i8) - 1) / i8);
            bArr = new byte[length];
            for (int i9 = 0; i9 != length; i9++) {
                byte[] bArr6 = this.b;
                bArr[i9] = bArr6[i9 % bArr6.length];
            }
        }
        byte[] bArr7 = this.a;
        if (bArr7 == null || bArr7.length == 0) {
            bArr2 = new byte[0];
        } else {
            int i10 = this.f;
            int length2 = i10 * (((bArr7.length + i10) - 1) / i10);
            bArr2 = new byte[length2];
            for (int i11 = 0; i11 != length2; i11++) {
                byte[] bArr8 = this.a;
                bArr2[i11] = bArr8[i11 % bArr8.length];
            }
        }
        int length3 = bArr.length + bArr2.length;
        byte[] bArr9 = new byte[length3];
        System.arraycopy(bArr, 0, bArr9, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr9, bArr.length, bArr2.length);
        int i12 = this.f;
        byte[] bArr10 = new byte[i12];
        int i13 = this.e;
        int i14 = ((i2 + i13) - 1) / i13;
        byte[] bArr11 = new byte[i13];
        int i15 = 1;
        while (i15 <= i14) {
            this.d.a(bArr3, i5, i4);
            this.d.a(bArr9, i5, length3);
            this.d.doFinal(bArr11, i5);
            for (int i16 = i7; i16 < this.c; i16++) {
                this.d.a(bArr11, i5, i13);
                this.d.doFinal(bArr11, i5);
            }
            for (int i17 = i5; i17 != i12; i17++) {
                bArr10[i17] = bArr11[i17 % i13];
            }
            int i18 = i5;
            while (true) {
                int i19 = this.f;
                if (i18 == length3 / i19) {
                    break;
                }
                a(bArr9, i19 * i18, bArr10);
                i18++;
            }
            if (i15 == i14) {
                int i20 = (i15 - 1) * this.e;
                i3 = 0;
                System.arraycopy(bArr11, 0, bArr4, i20, i2 - i20);
            } else {
                i3 = 0;
                System.arraycopy(bArr11, 0, bArr4, (i15 - 1) * this.e, i13);
            }
            i15++;
            i5 = i3;
            i7 = 1;
        }
        return bArr4;
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 a(int i, int i2) {
        int i3 = i / 8;
        int i4 = i2 / 8;
        byte[] bArrB = b(1, i3);
        return new l9(new k9(bArrB, 0, i3), b(2, i4), 0, i4);
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 a(int i) {
        int i2 = i / 8;
        return new k9(b(3, i2), 0, i2);
    }

    @Override // com.eidlink.idocr.e.p6
    public h6 b(int i) {
        int i2 = i / 8;
        return new k9(b(1, i2), 0, i2);
    }
}
