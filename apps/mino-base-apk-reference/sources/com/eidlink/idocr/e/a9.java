package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;
import java.security.SecureRandom;

/* compiled from: X923Padding.java */
/* loaded from: classes.dex */
public class a9 implements u8 {
    public SecureRandom a = null;

    @Override // com.eidlink.idocr.e.u8
    public void a(SecureRandom secureRandom) {
        this.a = secureRandom;
    }

    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr, int i) {
        byte length = (byte) (bArr.length - i);
        while (i < bArr.length - 1) {
            SecureRandom secureRandom = this.a;
            if (secureRandom == null) {
                bArr[i] = 0;
            } else {
                bArr[i] = (byte) secureRandom.nextInt();
            }
            i++;
        }
        bArr[i] = length;
        return length;
    }

    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr) throws m6 {
        int i = bArr[bArr.length - 1] & UnsignedBytes.MAX_VALUE;
        if (i <= bArr.length) {
            return i;
        }
        throw new m6("pad block corrupted");
    }
}
