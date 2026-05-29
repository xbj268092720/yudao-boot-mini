package com.eidlink.idocr.e;

import java.security.SecureRandom;

/* compiled from: ISO7816d4Padding.java */
/* loaded from: classes.dex */
public class w8 implements u8 {
    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr, int i) {
        int length = bArr.length - i;
        bArr[i] = Byte.MIN_VALUE;
        while (true) {
            i++;
            if (i >= bArr.length) {
                return length;
            }
            bArr[i] = 0;
        }
    }

    @Override // com.eidlink.idocr.e.u8
    public void a(SecureRandom secureRandom) {
    }

    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr) throws m6 {
        int length = bArr.length - 1;
        while (length > 0 && bArr[length] == 0) {
            length--;
        }
        if (bArr[length] == Byte.MIN_VALUE) {
            return bArr.length - length;
        }
        throw new m6("pad block corrupted");
    }
}
