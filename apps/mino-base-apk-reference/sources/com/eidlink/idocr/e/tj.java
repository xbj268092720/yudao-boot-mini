package com.eidlink.idocr.e;

/* compiled from: ByteUtils.java */
/* loaded from: classes.dex */
public final class tj {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        String str = "";
        for (int i = 0; i < bArr.length; i++) {
            StringBuilder sbAppend = new StringBuilder().append(str);
            char[] cArr = a;
            str = sbAppend.append(cArr[(bArr[i] >>> 4) & 15]).toString() + cArr[bArr[i] & 15];
        }
        return str;
    }
}
