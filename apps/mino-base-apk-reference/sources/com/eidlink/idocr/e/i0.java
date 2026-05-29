package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: TeID2rdIDCard.java */
/* loaded from: classes.dex */
public class i0 {
    public static String b(byte[] bArr) {
        int length = bArr.length / 2;
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            byte b = bArr[i2 + 0];
            byte b2 = bArr[i2 + 1];
            if (b != 32 || b2 != 0) {
                cArr[i] = (char) (((b2 & UnsignedBytes.MAX_VALUE) << 8) | (b & UnsignedBytes.MAX_VALUE));
            }
        }
        return new String(cArr).trim();
    }

    public h0 a(byte[] bArr) {
        int i;
        byte[] bArr2;
        byte[] bArr3 = new byte[30];
        byte[] bArr4 = new byte[2];
        byte[] bArr5 = new byte[4];
        byte[] bArr6 = new byte[16];
        byte[] bArr7 = new byte[70];
        byte[] bArr8 = new byte[36];
        byte[] bArr9 = new byte[30];
        byte[] bArr10 = new byte[16];
        byte[] bArr11 = new byte[16];
        byte[] bArr12 = new byte[1024];
        byte b = bArr[bArr.length - 1];
        byte b2 = bArr[0];
        for (int i2 = 1; i2 < bArr.length - 1; i2++) {
            b2 = (byte) (b2 ^ bArr[i2]);
        }
        byte[] bArr13 = null;
        if (b2 != b) {
            System.out.println("CheckCode Error!\r\n");
            return null;
        }
        int i3 = (bArr[0] << 8) + bArr[1];
        int i4 = bArr[6] + (bArr[5] << 8);
        int i5 = bArr[8] + (bArr[7] << 8);
        int i6 = bArr[10];
        int i7 = i6 + (i6 << 8);
        int i8 = bArr[12] + (bArr[11] << 8);
        if (i3 != i4 + 11 + i5 + i7 + i8 + 1 + 2) {
            return null;
        }
        if (i4 == 256) {
            bArr13 = new byte[i4];
            i = 0;
            System.arraycopy(bArr, 13, bArr13, 0, i4);
        } else {
            i = 0;
        }
        if (i5 == 1024) {
            System.arraycopy(bArr, i4 + 13, bArr12, i, i5);
        }
        if (i8 != 0) {
            System.arraycopy(bArr, i4 + 13 + i5, new byte[i8], i, i8);
        }
        if (bArr13 != null) {
            System.arraycopy(bArr13, i, bArr3, i, 30);
            System.arraycopy(bArr13, 30, bArr4, i, 2);
            System.arraycopy(bArr13, 32, bArr5, i, 4);
            System.arraycopy(bArr13, 36, bArr6, i, 16);
            System.arraycopy(bArr13, 52, bArr7, i, 70);
            System.arraycopy(bArr13, 122, bArr8, i, 36);
            System.arraycopy(bArr13, 158, bArr9, i, 30);
            System.arraycopy(bArr13, 188, bArr10, i, 16);
            bArr2 = bArr11;
            System.arraycopy(bArr13, 204, bArr2, i, 16);
        } else {
            bArr2 = bArr11;
        }
        h0 h0Var = new h0();
        h0Var.a = b(bArr3);
        h0Var.b = b(bArr4);
        h0Var.c = b(bArr5);
        h0Var.d = b(bArr6);
        h0Var.f = b(bArr8);
        h0Var.e = b(bArr7);
        h0Var.g = b(bArr9);
        h0Var.h = b(bArr10);
        h0Var.i = b(bArr2);
        h0Var.j = bArr12;
        return h0Var;
    }
}
