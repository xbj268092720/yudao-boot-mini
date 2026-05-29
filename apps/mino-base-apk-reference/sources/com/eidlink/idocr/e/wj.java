package com.eidlink.idocr.e;

import java.lang.reflect.Array;

/* compiled from: GoppaCode.java */
/* loaded from: classes.dex */
public final class wj {
    public static uj a(vj vjVar, ck ckVar) {
        int iA = vjVar.a();
        int i = 1 << iA;
        int iB = ckVar.b();
        int i2 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iB, i);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iB, i);
        for (int i3 = 0; i3 < i; i3++) {
            iArr2[0][i3] = vjVar.b(ckVar.a(i3));
        }
        for (int i4 = 1; i4 < iB; i4++) {
            for (int i5 = 0; i5 < i; i5++) {
                iArr2[i4][i5] = vjVar.c(iArr2[i4 - 1][i5], i5);
            }
        }
        int i6 = 0;
        while (i6 < iB) {
            int i7 = i2;
            while (i7 < i) {
                for (int i8 = i2; i8 <= i6; i8++) {
                    int[] iArr3 = iArr[i6];
                    iArr3[i7] = vjVar.a(iArr3[i7], vjVar.c(iArr2[i8][i7], ckVar.b((iB + i8) - i6)));
                }
                i7++;
                i2 = 0;
            }
            i6++;
            i2 = 0;
        }
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iB * iA, (i + 31) >>> 5);
        for (int i9 = 0; i9 < i; i9++) {
            int i10 = i9 >>> 5;
            int i11 = 1 << (i9 & 31);
            for (int i12 = 0; i12 < iB; i12++) {
                int i13 = iArr[i12][i9];
                for (int i14 = 0; i14 < iA; i14++) {
                    if (((i13 >>> i14) & 1) != 0) {
                        int[] iArr5 = iArr4[(((i12 + 1) * iA) - i14) - 1];
                        iArr5[i10] = iArr5[i10] ^ i11;
                    }
                }
            }
        }
        return new uj(i, iArr4);
    }
}
