package com.eidlink.idocr.e;

import java.security.SecureRandom;

/* compiled from: TBCPadding.java */
/* loaded from: classes.dex */
public class z8 implements u8 {
    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr, int i) {
        int length = bArr.length - i;
        int i2 = 255;
        if (i <= 0 ? (bArr[bArr.length - 1] & 1) != 0 : (bArr[i - 1] & 1) != 0) {
            i2 = 0;
        }
        byte b = (byte) i2;
        while (i < bArr.length) {
            bArr[i] = b;
            i++;
        }
        return length;
    }

    @Override // com.eidlink.idocr.e.u8
    public void a(SecureRandom secureRandom) {
    }

    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr) {
        byte b = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        while (length > 0 && bArr[length - 1] == b) {
            length--;
        }
        return bArr.length - length;
    }
}
