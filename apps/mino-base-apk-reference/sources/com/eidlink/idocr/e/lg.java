package com.eidlink.idocr.e;

/* compiled from: Nat512.java */
/* loaded from: classes.dex */
public abstract class lg {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        hg.c(iArr, iArr2, iArr3);
        hg.b(iArr, 8, iArr2, 8, iArr3, 16);
        int iA = hg.a(iArr3, 8, iArr3, 16);
        int iA2 = iA + hg.a(iArr3, 24, iArr3, 16, hg.a(iArr3, 0, iArr3, 8, 0) + iA);
        int[] iArrA = hg.a();
        int[] iArrA2 = hg.a();
        boolean z = hg.a(iArr, 8, iArr, 0, iArrA, 0) != hg.a(iArr2, 8, iArr2, 0, iArrA2, 0);
        int[] iArrC = hg.c();
        hg.c(iArrA, iArrA2, iArrC);
        ng.a(32, iA2 + (z ? ng.a(16, iArrC, 0, iArr3, 8) : ng.b(16, iArrC, 0, iArr3, 8)), iArr3, 24);
    }

    public static void a(int[] iArr, int[] iArr2) {
        hg.d(iArr, iArr2);
        hg.c(iArr, 8, iArr2, 16);
        int iA = hg.a(iArr2, 8, iArr2, 16);
        int iA2 = iA + hg.a(iArr2, 24, iArr2, 16, hg.a(iArr2, 0, iArr2, 8, 0) + iA);
        int[] iArrA = hg.a();
        hg.a(iArr, 8, iArr, 0, iArrA, 0);
        int[] iArrC = hg.c();
        hg.d(iArrA, iArrC);
        ng.a(32, iA2 + ng.b(16, iArrC, 0, iArr2, 8), iArr2, 24);
    }
}
