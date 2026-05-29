package com.eidlink.idocr.e;

import java.io.IOException;
import java.security.PublicKey;

/* compiled from: BCSphincs256PublicKey.java */
/* loaded from: classes.dex */
public class hj implements PublicKey, qi {
    public final h1 V;
    public final nh W;

    public hj(p5 p5Var) {
        this.V = vg.a(p5Var.f().g()).f().f();
        this.W = new nh(p5Var.g().j());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hj)) {
            return false;
        }
        hj hjVar = (hj) obj;
        return this.V.equals(hjVar.V) && fk.a(this.W.a(), hjVar.W.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new p5(new l5(sg.e, new vg(new l5(this.V))), this.W.a()).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.V.hashCode() + (fk.b(this.W.a()) * 37);
    }
}
