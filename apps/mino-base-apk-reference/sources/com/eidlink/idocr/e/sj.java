package com.eidlink.idocr.e;

import java.security.spec.KeySpec;

/* compiled from: RainbowPublicKeySpec.java */
/* loaded from: classes.dex */
public class sj implements KeySpec {
    public short[][] V;
    public short[][] W;
    public short[] X;
    public int Y;

    public sj(int i, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.Y = i;
        this.V = sArr;
        this.W = sArr2;
        this.X = sArr3;
    }

    public short[][] a() {
        return this.V;
    }

    public short[] b() {
        return this.X;
    }

    public short[][] c() {
        return this.W;
    }

    public int d() {
        return this.Y;
    }
}
