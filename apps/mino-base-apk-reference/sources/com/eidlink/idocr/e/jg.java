package com.eidlink.idocr.e;

/* compiled from: Nat384.java */
/* loaded from: classes.dex */
public abstract class jg {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        fg.c(iArr, iArr2, iArr3);
        fg.b(iArr, 6, iArr2, 6, iArr3, 12);
        int iA = fg.a(iArr3, 6, iArr3, 12);
        int iA2 = iA + fg.a(iArr3, 18, iArr3, 12, fg.a(iArr3, 0, iArr3, 6, 0) + iA);
        int[] iArrA = fg.a();
        int[] iArrA2 = fg.a();
        boolean z = fg.a(iArr, 6, iArr, 0, iArrA, 0) != fg.a(iArr2, 6, iArr2, 0, iArrA2, 0);
        int[] iArrC = fg.c();
        fg.c(iArrA, iArrA2, iArrC);
        ng.a(24, iA2 + (z ? ng.a(12, iArrC, 0, iArr3, 6) : ng.b(12, iArrC, 0, iArr3, 6)), iArr3, 18);
    }

    public static void a(int[] iArr, int[] iArr2) {
        fg.c(iArr, iArr2);
        fg.c(iArr, 6, iArr2, 12);
        int iA = fg.a(iArr2, 6, iArr2, 12);
        int iA2 = iA + fg.a(iArr2, 18, iArr2, 12, fg.a(iArr2, 0, iArr2, 6, 0) + iA);
        int[] iArrA = fg.a();
        fg.a(iArr, 6, iArr, 0, iArrA, 0);
        int[] iArrC = fg.c();
        fg.c(iArrA, iArrC);
        ng.a(24, iA2 + ng.b(12, iArrC, 0, iArr2, 6), iArr2, 18);
    }
}
