package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: PolynomialGF2mSmallM.java */
/* loaded from: classes.dex */
public class ck {
    public vj a;
    public int b;
    public int[] c;

    public ck(vj vjVar, int i) {
        this.a = vjVar;
        this.b = i;
        int[] iArr = new int[i + 1];
        this.c = iArr;
        iArr[i] = 1;
    }

    public int a(int i) {
        int[] iArr = this.c;
        int i2 = this.b;
        int iC = iArr[i2];
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            iC = this.a.c(iC, i) ^ this.c[i3];
        }
        return iC;
    }

    public int b() {
        int[] iArr = this.c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    public byte[] c() {
        int i = 8;
        int i2 = 1;
        while (this.a.a() > i) {
            i2++;
            i += 8;
        }
        byte[] bArr = new byte[this.c.length * i2];
        int i3 = 0;
        for (int i4 = 0; i4 < this.c.length; i4++) {
            int i5 = 0;
            while (i5 < i) {
                bArr[i3] = (byte) (this.c[i4] >>> i5);
                i5 += 8;
                i3++;
            }
        }
        return bArr;
    }

    public ck d(int i) {
        if (!this.a.c(i)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        return new ck(this.a, a(this.c, i));
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ck)) {
            ck ckVar = (ck) obj;
            if (this.a.equals(ckVar.a) && this.b == ckVar.b && c(this.c, ckVar.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode();
        int i = 0;
        while (true) {
            int[] iArr = this.c;
            if (i >= iArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + iArr[i];
            i++;
        }
    }

    public String toString() {
        String str = " Polynomial over " + this.a.toString() + ": \n";
        for (int i = 0; i < this.c.length; i++) {
            str = str + this.a.a(this.c[i]) + "Y^" + i + "+";
        }
        return str + com.alipay.sdk.m.y.l.b;
    }

    public static int b(int[] iArr) {
        int iA = a(iArr);
        if (iA == -1) {
            return 0;
        }
        return iArr[iA];
    }

    public void a(ck ckVar) {
        this.c = a(this.c, ckVar.c);
        a();
    }

    public ck(vj vjVar, int[] iArr) {
        this.a = vjVar;
        this.c = c(iArr);
        a();
    }

    public final int[] a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr3[length] = this.a.a(iArr3[length], iArr[length]);
        }
        return iArr3;
    }

    public int b(int i) {
        if (i < 0 || i > this.b) {
            return 0;
        }
        return this.c[i];
    }

    public ck(vj vjVar, byte[] bArr) {
        this.a = vjVar;
        int i = 8;
        int i2 = 1;
        while (vjVar.a() > i) {
            i2++;
            i += 8;
        }
        if (bArr.length % i2 == 0) {
            this.c = new int[bArr.length / i2];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                int[] iArr = this.c;
                if (i3 < iArr.length) {
                    int i5 = 0;
                    while (i5 < i) {
                        int[] iArr2 = this.c;
                        iArr2[i3] = ((bArr[i4] & UnsignedBytes.MAX_VALUE) << i5) ^ iArr2[i3];
                        i5 += 8;
                        i4++;
                    }
                    if (!this.a.c(this.c[i3])) {
                        throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                    }
                    i3++;
                } else {
                    if (iArr.length != 1 && iArr[iArr.length - 1] == 0) {
                        throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                    }
                    a();
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
    }

    public static int[] b(int[] iArr, int i) {
        int iA = a(iArr);
        if (iA == -1) {
            return new int[1];
        }
        int[] iArr2 = new int[iA + i + 1];
        System.arraycopy(iArr, 0, iArr2, i, iA + 1);
        return iArr2;
    }

    public void c(int i) {
        if (this.a.c(i)) {
            this.c = a(this.c, i);
            a();
            return;
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    public ck b(ck ckVar) {
        return new ck(this.a, b(this.c, ckVar.c));
    }

    public static boolean c(int[] iArr, int[] iArr2) {
        int iA = a(iArr);
        if (iA != a(iArr2)) {
            return false;
        }
        for (int i = 0; i <= iA; i++) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public final int[] a(int[] iArr, int i) {
        int iA = a(iArr);
        if (iA == -1 || i == 0) {
            return new int[1];
        }
        if (i == 1) {
            return xj.a(iArr);
        }
        int[] iArr2 = new int[iA + 1];
        while (iA >= 0) {
            iArr2[iA] = this.a.c(iArr[iA], i);
            iA--;
        }
        return iArr2;
    }

    public final int[] b(int[] iArr, int[] iArr2) {
        int iA = a(iArr2);
        if (iA != -1) {
            int length = iArr.length;
            int[] iArrA = new int[length];
            int iB = this.a.b(b(iArr2));
            System.arraycopy(iArr, 0, iArrA, 0, length);
            while (iA <= a(iArrA)) {
                iArrA = a(a(b(iArr2, a(iArrA) - iA), this.a.c(b(iArrA), iB)), iArrA);
            }
            return iArrA;
        }
        throw new ArithmeticException("Division by zero");
    }

    public static int[] c(int[] iArr) {
        int iA = a(iArr);
        if (iA == -1) {
            return new int[1];
        }
        int i = iA + 1;
        if (iArr.length == i) {
            return xj.a(iArr);
        }
        int[] iArr2 = new int[i];
        System.arraycopy(iArr, 0, iArr2, 0, i);
        return iArr2;
    }

    public final void a() {
        this.b = this.c.length - 1;
        while (true) {
            int i = this.b;
            if (i < 0 || this.c[i] != 0) {
                return;
            } else {
                this.b = i - 1;
            }
        }
    }

    public static int a(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    public ck(ck ckVar) {
        this.a = ckVar.a;
        this.b = ckVar.b;
        this.c = xj.a(ckVar.c);
    }
}
