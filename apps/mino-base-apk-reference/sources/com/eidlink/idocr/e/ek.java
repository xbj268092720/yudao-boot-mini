package com.eidlink.idocr.e;

/* compiled from: PolynomialRingGF2m.java */
/* loaded from: classes.dex */
public class ek {
    public vj a;
    public ck b;
    public ck[] c;
    public ck[] d;

    public ek(vj vjVar, ck ckVar) {
        this.a = vjVar;
        this.b = ckVar;
        b();
        a();
    }

    public final void a() {
        int iB;
        int iB2 = this.b.b();
        ck[] ckVarArr = new ck[iB2];
        int i = iB2 - 1;
        for (int i2 = i; i2 >= 0; i2--) {
            ckVarArr[i2] = new ck(this.c[i2]);
        }
        this.d = new ck[iB2];
        while (i >= 0) {
            this.d[i] = new ck(this.a, i);
            i--;
        }
        for (int i3 = 0; i3 < iB2; i3++) {
            if (ckVarArr[i3].b(i3) == 0) {
                int i4 = i3 + 1;
                boolean z = false;
                while (i4 < iB2) {
                    if (ckVarArr[i4].b(i3) != 0) {
                        a(ckVarArr, i3, i4);
                        a(this.d, i3, i4);
                        i4 = iB2;
                        z = true;
                    }
                    i4++;
                }
                if (!z) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int iB3 = this.a.b(ckVarArr[i3].b(i3));
            ckVarArr[i3].c(iB3);
            this.d[i3].c(iB3);
            for (int i5 = 0; i5 < iB2; i5++) {
                if (i5 != i3 && (iB = ckVarArr[i5].b(i3)) != 0) {
                    ck ckVarD = ckVarArr[i3].d(iB);
                    ck ckVarD2 = this.d[i3].d(iB);
                    ckVarArr[i5].a(ckVarD);
                    this.d[i5].a(ckVarD2);
                }
            }
        }
    }

    public final void b() {
        int i;
        int iB = this.b.b();
        this.c = new ck[iB];
        int i2 = 0;
        while (true) {
            i = iB >> 1;
            if (i2 >= i) {
                break;
            }
            int i3 = i2 << 1;
            int[] iArr = new int[i3 + 1];
            iArr[i3] = 1;
            this.c[i2] = new ck(this.a, iArr);
            i2++;
        }
        while (i < iB) {
            int i4 = i << 1;
            int[] iArr2 = new int[i4 + 1];
            iArr2[i4] = 1;
            this.c[i] = new ck(this.a, iArr2).b(this.b);
            i++;
        }
    }

    public ck[] c() {
        return this.d;
    }

    public static void a(ck[] ckVarArr, int i, int i2) {
        ck ckVar = ckVarArr[i];
        ckVarArr[i] = ckVarArr[i2];
        ckVarArr[i2] = ckVar;
    }
}
