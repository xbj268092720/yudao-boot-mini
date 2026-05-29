package com.eidlink.idocr.e;

import java.io.IOException;
import java.security.PrivateKey;

/* compiled from: BCSphincs256PrivateKey.java */
/* loaded from: classes.dex */
public class gj implements PrivateKey, qi {
    public final h1 V;
    public final mh W;

    public gj(v4 v4Var) {
        this.V = vg.a(v4Var.f().g()).f().f();
        this.W = new mh(i1.a(v4Var.g()).j());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gj)) {
            return false;
        }
        gj gjVar = (gj) obj;
        return this.V.equals(gjVar.V) && fk.a(this.W.a(), gjVar.W.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new v4(new l5(sg.e, new vg(new l5(this.V))), new v2(this.W.a())).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.V.hashCode() + (fk.b(this.W.a()) * 37);
    }
}
