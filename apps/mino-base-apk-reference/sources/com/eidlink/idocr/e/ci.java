package com.eidlink.idocr.e;

/* compiled from: XMSSMTParameters.java */
/* loaded from: classes.dex */
public final class ci {
    public final ii a;
    public final int b;
    public final int c;

    public ci(int i, int i2, k6 k6Var) {
        this.b = i;
        this.c = i2;
        this.a = new ii(a(i, i2), k6Var);
        rh.b(a().getAlgorithmName(), b(), f(), e(), c(), i2);
    }

    public static int a(int i, int i2) {
        if (i < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i % i2 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i3 = i / i2;
        if (i3 != 1) {
            return i3;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    public int b() {
        return this.a.c();
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.a.f().b().c();
    }

    public int f() {
        return this.a.g();
    }

    public ii g() {
        return this.a;
    }

    public k6 a() {
        return this.a.b();
    }
}
