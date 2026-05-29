package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ki;
import java.io.IOException;
import java.security.PublicKey;

/* compiled from: BCXMSSPublicKey.java */
/* loaded from: classes.dex */
public class nj implements PublicKey, ri {
    public final ki V;
    public final h1 W;

    public nj(p5 p5Var) {
        wg wgVarA = wg.a(p5Var.f().g());
        h1 h1VarF = wgVarA.g().f();
        this.W = h1VarF;
        ah ahVarA = ah.a(p5Var.h());
        this.V = new ki.b(new ii(wgVarA.f(), oj.a(h1VarF))).a(ahVarA.f()).b(ahVarA.g()).a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nj)) {
            return false;
        }
        nj njVar = (nj) obj;
        return this.W.equals(njVar.W) && fk.a(this.V.d(), njVar.V.d());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new p5(new l5(sg.g, new wg(this.V.a().d(), new l5(this.W))), new ah(this.V.b(), this.V.c())).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.W.hashCode() + (fk.b(this.V.d()) * 37);
    }
}
