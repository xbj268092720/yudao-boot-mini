package com.eidlink.idocr.e;

import java.io.IOException;
import java.security.PrivateKey;

/* compiled from: BCMcElieceCCA2PrivateKey.java */
/* loaded from: classes.dex */
public class ti implements PrivateKey {
    public ch V;

    public ti(ch chVar) {
        this.V = chVar;
    }

    public vj a() {
        return this.V.b();
    }

    public ck b() {
        return this.V.c();
    }

    public uj c() {
        return this.V.d();
    }

    public int d() {
        return this.V.e();
    }

    public int e() {
        return this.V.f();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ti)) {
            return false;
        }
        ti tiVar = (ti) obj;
        return e() == tiVar.e() && d() == tiVar.d() && a().equals(tiVar.a()) && b().equals(tiVar.b()) && f().equals(tiVar.f()) && c().equals(tiVar.c());
    }

    public bk f() {
        return this.V.g();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new v4(new l5(sg.d), new og(e(), d(), a(), b(), f(), zi.a(this.V.a()))).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return (((((((((this.V.e() * 37) + this.V.f()) * 37) + this.V.b().hashCode()) * 37) + this.V.c().hashCode()) * 37) + this.V.g().hashCode()) * 37) + this.V.d().hashCode();
    }
}
