package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;
import java.security.SecureRandom;

/* compiled from: ISO10126d2Padding.java */
/* loaded from: classes.dex */
public class v8 implements u8 {
    public SecureRandom a;

    @Override // com.eidlink.idocr.e.u8
    public void a(SecureRandom secureRandom) {
        if (secureRandom != null) {
            this.a = secureRandom;
        } else {
            this.a = new SecureRandom();
        }
    }

    @Override // com.eidlink.idocr.e.u8
    public int a(byte[] bArr, int i) {
        byte length = (byte) (bArr.length - i);
        while (i < bArr.length - 1) {
            bArr[i] = (byte) this.a.nextInt();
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
