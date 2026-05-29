package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: ECDomainParameters.java */
/* loaded from: classes.dex */
public class g9 implements ta {
    public ua f;
    public byte[] g;
    public xa h;
    public BigInteger i;
    public BigInteger j;

    public g9(ua uaVar, xa xaVar, BigInteger bigInteger) {
        this(uaVar, xaVar, bigInteger, ta.b, null);
    }

    public ua a() {
        return this.f;
    }

    public xa b() {
        return this.h;
    }

    public BigInteger c() {
        return this.j;
    }

    public BigInteger d() {
        return this.i;
    }

    public byte[] e() {
        return fk.a(this.g);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g9)) {
            return false;
        }
        g9 g9Var = (g9) obj;
        return this.f.a(g9Var.f) && this.h.b(g9Var.h) && this.i.equals(g9Var.i) && this.j.equals(g9Var.j);
    }

    public int hashCode() {
        return (((((this.f.hashCode() * 37) ^ this.h.hashCode()) * 37) ^ this.i.hashCode()) * 37) ^ this.j.hashCode();
    }

    public g9(ua uaVar, xa xaVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f = uaVar;
        this.h = xaVar.p();
        this.i = bigInteger;
        this.j = bigInteger2;
        this.g = bArr;
    }
}
