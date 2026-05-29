package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: X9IntegerConverter.java */
/* loaded from: classes.dex */
public class c6 {
    public int a(va vaVar) {
        return (vaVar.d() + 7) / 8;
    }

    public byte[] a(BigInteger bigInteger, int i) {
        byte[] byteArray = bigInteger.toByteArray();
        if (i < byteArray.length) {
            byte[] bArr = new byte[i];
            System.arraycopy(byteArray, byteArray.length - i, bArr, 0, i);
            return bArr;
        }
        if (i <= byteArray.length) {
            return byteArray;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(byteArray, 0, bArr2, i - byteArray.length, byteArray.length);
        return bArr2;
    }
}
