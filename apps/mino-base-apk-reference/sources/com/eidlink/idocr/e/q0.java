package com.eidlink.idocr.e;

import com.google.common.base.Ascii;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.jmrtd.lds.CVCAFile;

/* compiled from: SM3.java */
/* loaded from: classes.dex */
public class q0 {
    public static final byte[] a = {115, Byte.MIN_VALUE, Ascii.SYN, ISOFileInfo.FCI_BYTE, 73, Ascii.DC4, -78, -71, Ascii.ETB, ISO7816.INS_CHANGE_CHV, CVCAFile.CAR_TAG, -41, ISO7816.INS_PUT_DATA, ISOFileInfo.LCS_BYTE, 6, 0, -87, ISOFileInfo.FCI_BYTE, ISO7816.INS_DECREASE, -68, Ascii.SYN, 49, 56, -86, -29, ISOFileInfo.ENV_TEMP_EF, -18, 77, ISO7816.INS_READ_BINARY, -5, 14, 78};
    public static int[] b = new int[64];

    static {
        int i;
        int i2 = 0;
        while (true) {
            if (i2 >= 16) {
                break;
            }
            b[i2] = 2043430169;
            i2++;
        }
        for (i = 16; i < 64; i++) {
            b[i] = 2055708042;
        }
    }

    public static int a(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        return a(a(c(bArr), c(bArr2)));
    }

    public static int b(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    public static int c(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    public static int[] c(byte[] bArr) {
        int[] iArr = new int[bArr.length / 4];
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < bArr.length; i += 4) {
            System.arraycopy(bArr, i, bArr2, 0, 4);
            iArr[i / 4] = b(bArr2);
        }
        return iArr;
    }

    public static int d(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    public static byte[] a(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 4];
        for (int i = 0; i < iArr.length; i++) {
            System.arraycopy(c(iArr[i]), 0, bArr, i * 4, 4);
        }
        return bArr;
    }

    public static int[][] b(int[] iArr) {
        int[] iArr2 = new int[68];
        int[] iArr3 = new int[64];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = iArr[i];
        }
        for (int i2 = 16; i2 < 68; i2++) {
            iArr2[i2] = (b((iArr2[i2 - 16] ^ iArr2[i2 - 9]) ^ a(iArr2[i2 - 3], 15)) ^ a(iArr2[i2 - 13], 7)) ^ iArr2[i2 - 6];
        }
        for (int i3 = 0; i3 < 64; i3++) {
            iArr3[i3] = iArr2[i3] ^ iArr2[i3 + 4];
        }
        return new int[][]{iArr2, iArr3};
    }

    public static byte[] c(int i) {
        return a(s0.a(i));
    }

    public static byte[] c(byte[] bArr, int i) {
        int length = 448 - (((bArr.length * 8) + 1) % 512);
        if (length < 0) {
            length = 960 - (((bArr.length * 8) + 1) % 512);
        }
        int i2 = (length + 1) / 8;
        byte[] bArr2 = new byte[i2];
        bArr2[0] = Byte.MIN_VALUE;
        long length2 = (bArr.length * 8) + (i * 512);
        byte[] bArr3 = new byte[bArr.length + i2 + 8];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        int length3 = bArr.length + 0;
        System.arraycopy(bArr2, 0, bArr3, length3, i2);
        int i3 = length3 + i2;
        byte[] bArrA = a(s0.a(length2));
        System.arraycopy(bArrA, 0, bArr3, i3, bArrA.length);
        return bArr3;
    }

    public static int[] a(int[] iArr, int[] iArr2) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int iA = iArr[4];
        int i5 = iArr[5];
        int i6 = iArr[6];
        int i7 = iArr[7];
        int[][] iArrB = b(iArr2);
        int[] iArr3 = iArrB[0];
        int[] iArr4 = iArrB[1];
        int i8 = 0;
        while (i8 < 64) {
            int iA2 = a(a(i, 12) + iA + a(b[i8], i8), 7);
            int iA3 = a(i, i2, i3, i8) + i4 + (a(i, 12) ^ iA2) + iArr4[i8];
            int iB = b(iA, i5, i6, i8) + i7 + iA2 + iArr3[i8];
            int iA4 = a(i2, 9);
            int iA5 = a(i5, 19);
            i8++;
            i5 = iA;
            iA = a(iB);
            i7 = i6;
            i6 = iA5;
            i2 = i;
            i = iA3;
            i4 = i3;
            i3 = iA4;
        }
        return new int[]{i ^ iArr[0], iArr[1] ^ i2, iArr[2] ^ i3, iArr[3] ^ i4, iArr[4] ^ iA, iArr[5] ^ i5, iArr[6] ^ i6, iArr[7] ^ i7};
    }

    public static int b(byte[] bArr) {
        return s0.a(a(bArr));
    }

    public static int b(int i, int i2, int i3, int i4) {
        if (i4 >= 0 && i4 <= 15) {
            return c(i, i2, i3);
        }
        return d(i, i2, i3);
    }

    public static int b(int i) {
        return a(i, 23) ^ (a(i, 15) ^ i);
    }

    public static byte[] b(byte[] bArr, int i) {
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, i, bArr2, 0, bArr.length - i);
        System.arraycopy(bArr, 0, bArr2, bArr.length - i, i);
        return bArr2;
    }

    public static int a(int i, int i2, int i3, int i4) {
        if (i4 >= 0 && i4 <= 15) {
            return a(i, i2, i3);
        }
        return b(i, i2, i3);
    }

    public static int a(int i) {
        int iA = a(i, 9);
        return (i ^ iA) ^ a(i, 17);
    }

    public static byte[] a(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr2[i] = bArr[(length - i) - 1];
        }
        return bArr2;
    }

    public static int a(int i, int i2) {
        int i3 = i2 % 32;
        byte[] bArrC = c(i);
        int i4 = i3 / 8;
        int i5 = i3 % 8;
        if (i4 > 0) {
            bArrC = b(bArrC, i4);
        }
        if (i5 > 0) {
            bArrC = a(bArrC, i5);
        }
        return b(bArrC);
    }

    public static byte[] a(byte[] bArr, int i) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr2[i2] = (byte) (((byte) ((bArr[i2] & 255) << i)) | ((byte) ((bArr[r4 % length] & 255) >> (8 - i))));
        }
        return bArr2;
    }
}
