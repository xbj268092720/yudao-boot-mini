package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: Layer.java */
/* loaded from: classes.dex */
public class kh {
    public int a;
    public int b;
    public int c;
    public short[][][] d;
    public short[][][] e;
    public short[][] f;
    public short[] g;

    public kh(byte b, byte b2, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i = b & UnsignedBytes.MAX_VALUE;
        this.a = i;
        int i2 = b2 & UnsignedBytes.MAX_VALUE;
        this.b = i2;
        this.c = i2 - i;
        this.d = sArr;
        this.e = sArr2;
        this.f = sArr3;
        this.g = sArr4;
    }

    public short[][][] a() {
        return this.d;
    }

    public short[][][] b() {
        return this.e;
    }

    public short[] c() {
        return this.g;
    }

    public short[][] d() {
        return this.f;
    }

    public int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof kh)) {
            return false;
        }
        kh khVar = (kh) obj;
        return this.a == khVar.f() && this.b == khVar.g() && this.c == khVar.e() && lh.a(this.d, khVar.a()) && lh.a(this.e, khVar.b()) && lh.a(this.f, khVar.d()) && lh.a(this.g, khVar.c());
    }

    public int f() {
        return this.a;
    }

    public int g() {
        return this.b;
    }

    public int hashCode() {
        return (((((((((((this.a * 37) + this.b) * 37) + this.c) * 37) + fk.a(this.d)) * 37) + fk.a(this.e)) * 37) + fk.a(this.f)) * 37) + fk.b(this.g);
    }
}
