package com.eidlink.idocr.e;

/* compiled from: PBKDF1Key.java */
/* loaded from: classes.dex */
public class t9 implements v9 {
    public final char[] V;
    public final g6 W;

    public t9(char[] cArr, g6 g6Var) {
        char[] cArr2 = new char[cArr.length];
        this.V = cArr2;
        this.W = g6Var;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "PBKDF1";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return this.W.a(this.V);
    }

    @Override // java.security.Key
    public String getFormat() {
        return this.W.getType();
    }

    public char[] getPassword() {
        return this.V;
    }
}
