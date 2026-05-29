package com.eidlink.idocr.e;

import java.security.PublicKey;

/* compiled from: BCRainbowPublicKey.java */
/* loaded from: classes.dex */
public class ej implements PublicKey {
    public short[][] V;
    public short[][] W;
    public short[] X;
    public int Y;

    public ej(int i, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.Y = i;
        this.V = sArr;
        this.W = sArr2;
        this.X = sArr3;
    }

    public short[][] b() {
        return this.V;
    }

    public short[] c() {
        return fk.a(this.X);
    }

    public short[][] d() {
        short[][] sArr = new short[this.W.length][];
        int i = 0;
        while (true) {
            short[][] sArr2 = this.W;
            if (i == sArr2.length) {
                return sArr;
            }
            sArr[i] = fk.a(sArr2[i]);
            i++;
        }
    }

    public int e() {
        return this.Y;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ej)) {
            return false;
        }
        ej ejVar = (ej) obj;
        return this.Y == ejVar.e() && lh.a(this.V, ejVar.b()) && lh.a(this.W, ejVar.d()) && lh.a(this.X, ejVar.c());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return jj.a(new l5(sg.a, t2.V), new ug(this.Y, this.V, this.W, this.X));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return (((((this.Y * 37) + fk.a(this.V)) * 37) + fk.a(this.W)) * 37) + fk.b(this.X);
    }

    public ej(sj sjVar) {
        this(sjVar.d(), sjVar.a(), sjVar.c(), sjVar.b());
    }
}
