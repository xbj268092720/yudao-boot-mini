package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;
import java.lang.reflect.Array;

/* compiled from: GF2Matrix.java */
/* loaded from: classes.dex */
public class uj extends ak {
    public int[][] c;
    public int d;

    public uj(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.a = zj.a(bArr, 0);
        this.b = zj.a(bArr, 4);
        int i = this.b;
        int i2 = this.a;
        int i3 = ((i + 7) >>> 3) * i2;
        if (i2 > 0) {
            int i4 = 8;
            if (i3 == bArr.length - 8) {
                int i5 = (i + 31) >>> 5;
                this.d = i5;
                this.c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i5);
                int i6 = i >> 5;
                int i7 = i & 31;
                for (int i8 = 0; i8 < this.a; i8++) {
                    int i9 = 0;
                    while (i9 < i6) {
                        this.c[i8][i9] = zj.a(bArr, i4);
                        i9++;
                        i4 += 4;
                    }
                    int i10 = 0;
                    while (i10 < i7) {
                        int[] iArr = this.c[i8];
                        iArr[i6] = ((bArr[i4] & UnsignedBytes.MAX_VALUE) << i10) ^ iArr[i6];
                        i10 += 8;
                        i4++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }

    public byte[] c() {
        int i = (this.b + 7) >>> 3;
        int i2 = this.a;
        int i3 = 8;
        byte[] bArr = new byte[(i * i2) + 8];
        zj.a(i2, bArr, 0);
        zj.a(this.b, bArr, 4);
        int i4 = this.b;
        int i5 = i4 >>> 5;
        int i6 = i4 & 31;
        for (int i7 = 0; i7 < this.a; i7++) {
            int i8 = 0;
            while (i8 < i5) {
                zj.a(this.c[i7][i8], bArr, i3);
                i8++;
                i3 += 4;
            }
            int i9 = 0;
            while (i9 < i6) {
                bArr[i3] = (byte) ((this.c[i7][i5] >>> i9) & 255);
                i9 += 8;
                i3++;
            }
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof uj)) {
            return false;
        }
        uj ujVar = (uj) obj;
        if (this.a != ujVar.a || this.b != ujVar.b || this.d != ujVar.d) {
            return false;
        }
        for (int i = 0; i < this.a; i++) {
            if (!xj.a(this.c[i], ujVar.c[i])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = (((this.a * 31) + this.b) * 31) + this.d;
        for (int i = 0; i < this.a; i++) {
            iHashCode = (iHashCode * 31) + this.c[i].hashCode();
        }
        return iHashCode;
    }

    public String toString() {
        int i = this.b & 31;
        int i2 = i == 0 ? this.d : this.d - 1;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < this.a; i3++) {
            stringBuffer.append(i3 + ": ");
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = this.c[i3][i4];
                for (int i6 = 0; i6 < 32; i6++) {
                    if (((i5 >>> i6) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i7 = this.c[i3][this.d - 1];
            for (int i8 = 0; i8 < i; i8++) {
                if (((i7 >>> i8) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public uj(int i, int[][] iArr) {
        if (iArr[0].length == ((i + 31) >> 5)) {
            this.b = i;
            this.a = iArr.length;
            this.d = iArr[0].length;
            int i2 = i & 31;
            int i3 = i2 == 0 ? -1 : (1 << i2) - 1;
            for (int i4 = 0; i4 < this.a; i4++) {
                int[] iArr2 = iArr[i4];
                int i5 = this.d - 1;
                iArr2[i5] = iArr2[i5] & i3;
            }
            this.c = iArr;
            return;
        }
        throw new ArithmeticException("Int array does not match given number of columns.");
    }

    public uj(uj ujVar) {
        this.b = ujVar.a();
        this.a = ujVar.b();
        this.d = ujVar.d;
        this.c = new int[ujVar.c.length][];
        int i = 0;
        while (true) {
            int[][] iArr = this.c;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = xj.a(ujVar.c[i]);
            i++;
        }
    }
}
