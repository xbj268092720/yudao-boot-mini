package com.eidlink.idocr.e;

/* compiled from: AEADParameters.java */
/* loaded from: classes.dex */
public class c9 implements h6 {
    public byte[] V;
    public byte[] W;
    public k9 X;
    public int Y;

    public c9(k9 k9Var, int i, byte[] bArr) {
        this(k9Var, i, bArr, null);
    }

    public byte[] a() {
        return this.V;
    }

    public k9 b() {
        return this.X;
    }

    public int c() {
        return this.Y;
    }

    public byte[] d() {
        return this.W;
    }

    public c9(k9 k9Var, int i, byte[] bArr, byte[] bArr2) {
        this.X = k9Var;
        this.W = bArr;
        this.Y = i;
        this.V = bArr2;
    }
}
