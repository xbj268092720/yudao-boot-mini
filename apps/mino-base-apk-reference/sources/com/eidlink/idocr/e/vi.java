package com.eidlink.idocr.e;

import java.io.IOException;
import java.security.PrivateKey;

/* compiled from: BCMcEliecePrivateKey.java */
/* loaded from: classes.dex */
public class vi implements h6, PrivateKey {
    public gh V;

    public vi(gh ghVar) {
        this.V = ghVar;
    }

    public vj a() {
        return this.V.a();
    }

    public ck b() {
        return this.V.b();
    }

    public int c() {
        return this.V.c();
    }

    public int d() {
        return this.V.d();
    }

    public bk e() {
        return this.V.e();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof vi)) {
            return false;
        }
        vi viVar = (vi) obj;
        return d() == viVar.d() && c() == viVar.c() && a().equals(viVar.a()) && b().equals(viVar.b()) && g().equals(viVar.g()) && e().equals(viVar.e()) && f().equals(viVar.f());
    }

    public bk f() {
        return this.V.f();
    }

    public uj g() {
        return this.V.g();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new v4(new l5(sg.c), new qg(this.V.d(), this.V.c(), this.V.a(), this.V.b(), this.V.e(), this.V.f(), this.V.g())).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return (((((((((((this.V.c() * 37) + this.V.d()) * 37) + this.V.a().hashCode()) * 37) + this.V.b().hashCode()) * 37) + this.V.e().hashCode()) * 37) + this.V.f().hashCode()) * 37) + this.V.g().hashCode();
    }
}
