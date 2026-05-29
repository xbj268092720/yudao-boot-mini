package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ei;
import java.io.IOException;
import java.security.PublicKey;

/* compiled from: BCXMSSMTPublicKey.java */
/* loaded from: classes.dex */
public class lj implements PublicKey, si {
    public final h1 V;
    public final ei W;

    public lj(p5 p5Var) {
        xg xgVarA = xg.a(p5Var.f().g());
        h1 h1VarF = xgVarA.h().f();
        this.V = h1VarF;
        ah ahVarA = ah.a(p5Var.h());
        this.W = new ei.b(new ci(xgVarA.f(), xgVarA.g(), oj.a(h1VarF))).a(ahVarA.f()).b(ahVarA.g()).a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lj)) {
            return false;
        }
        lj ljVar = (lj) obj;
        return this.V.equals(ljVar.V) && fk.a(this.W.d(), ljVar.W.d());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new p5(new l5(sg.h, new xg(this.W.a().c(), this.W.a().d(), new l5(this.V))), new ah(this.W.b(), this.W.c())).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.V.hashCode() + (fk.b(this.W.d()) * 37);
    }
}
