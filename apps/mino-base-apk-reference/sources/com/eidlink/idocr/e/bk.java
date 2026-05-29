package com.eidlink.idocr.e;

/* compiled from: Permutation.java */
/* loaded from: classes.dex */
public class bk {
    public int[] a;

    public bk(byte[] bArr) {
        if (bArr.length <= 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        int iA = zj.a(bArr, 0);
        int iA2 = yj.a(iA - 1);
        if (bArr.length != (iA * iA2) + 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        this.a = new int[iA];
        for (int i = 0; i < iA; i++) {
            this.a[i] = zj.a(bArr, (i * iA2) + 4, iA2);
        }
        if (!a(this.a)) {
            throw new IllegalArgumentException("invalid encoding");
        }
    }

    public byte[] a() {
        int length = this.a.length;
        int iA = yj.a(length - 1);
        byte[] bArr = new byte[(length * iA) + 4];
        zj.a(length, bArr, 0);
        for (int i = 0; i < length; i++) {
            zj.a(this.a[i], bArr, (i * iA) + 4, iA);
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof bk) {
            return xj.a(this.a, ((bk) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        String str = "[" + this.a[0];
        for (int i = 1; i < this.a.length; i++) {
            str = str + ", " + this.a[i];
        }
        return str + "]";
    }

    public final boolean a(int[] iArr) {
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i : iArr) {
            if (i < 0 || i >= length || zArr[i]) {
                return false;
            }
            zArr[i] = true;
        }
        return true;
    }
}
