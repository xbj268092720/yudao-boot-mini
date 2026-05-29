package com.eidlink.idocr.e;

/* compiled from: XMSSParameters.java */
/* loaded from: classes.dex */
public final class ii {
    public final xh a;
    public final int b;
    public final int c;

    public ii(int i, k6 k6Var) {
        if (i < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (k6Var == null) {
            throw new NullPointerException("digest == null");
        }
        xh xhVar = new xh(new zh(k6Var));
        this.a = xhVar;
        this.b = i;
        this.c = a();
        sh.b(b().getAlgorithmName(), c(), g(), xhVar.b().c(), i);
    }

    public final int a() {
        int i = 2;
        while (true) {
            int i2 = this.b;
            if (i > i2) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i2 - i) % 2 == 0) {
                return i;
            }
            i++;
        }
    }

    public k6 b() {
        return this.a.b().a();
    }

    public int c() {
        return this.a.b().b();
    }

    public int d() {
        return this.b;
    }

    public int e() {
        return this.c;
    }

    public xh f() {
        return this.a;
    }

    public int g() {
        return this.a.b().d();
    }
}
