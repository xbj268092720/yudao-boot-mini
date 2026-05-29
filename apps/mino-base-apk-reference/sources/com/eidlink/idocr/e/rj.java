package com.eidlink.idocr.e;

import java.security.spec.KeySpec;

/* compiled from: RainbowPrivateKeySpec.java */
/* loaded from: classes.dex */
public class rj implements KeySpec {
    public short[][] V;
    public short[] W;
    public short[][] X;
    public short[] Y;
    public int[] Z;
    public kh[] a0;

    public rj(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, kh[] khVarArr) {
        this.V = sArr;
        this.W = sArr2;
        this.X = sArr3;
        this.Y = sArr4;
        this.Z = iArr;
        this.a0 = khVarArr;
    }

    public short[] a() {
        return this.W;
    }

    public short[] b() {
        return this.Y;
    }

    public short[][] c() {
        return this.V;
    }

    public short[][] d() {
        return this.X;
    }

    public kh[] e() {
        return this.a0;
    }

    public int[] f() {
        return this.Z;
    }
}
