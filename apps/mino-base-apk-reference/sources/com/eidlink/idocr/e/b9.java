package com.eidlink.idocr.e;

import java.security.SecureRandom;

/* compiled from: ZeroBytePadding.java */
/* loaded from: classes.dex */
public class b9 implements u8 {
    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr, int i) {
        int length = bArr.length - i;
        while (i < bArr.length) {
            bArr[i] = 0;
            i++;
        }
        return length;
    }

    @Override // com.eidlink.idocr.e.u8
    public void a(SecureRandom secureRandom) {
    }

    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr) {
        int length = bArr.length;
        while (length > 0 && bArr[length - 1] == 0) {
            length--;
        }
        return bArr.length - length;
    }
}
