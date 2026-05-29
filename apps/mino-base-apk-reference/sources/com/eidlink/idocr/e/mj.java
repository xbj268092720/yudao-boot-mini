package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ji;
import java.io.IOException;
import java.security.PrivateKey;

/* compiled from: BCXMSSPrivateKey.java */
/* loaded from: classes.dex */
public class mj implements PrivateKey, ri {
    public final ji V;
    public final h1 W;

    public mj(v4 v4Var) throws IOException {
        wg wgVarA = wg.a(v4Var.f().g());
        h1 h1VarF = wgVarA.g().f();
        this.W = h1VarF;
        zg zgVarA = zg.a(v4Var.g());
        try {
            ji.b bVarB = new ji.b(new ii(wgVarA.f(), oj.a(h1VarF))).a(zgVarA.g()).d(zgVarA.k()).c(zgVarA.j()).a(zgVarA.h()).b(zgVarA.i());
            if (zgVarA.f() != null) {
                bVarB.a((oh) mi.b(zgVarA.f()));
            }
            this.V = bVarB.a();
        } catch (ClassNotFoundException e) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e.getMessage());
        }
    }

    public final zg a() {
        byte[] bArrB = this.V.b();
        int iC = this.V.a().c();
        int iD = this.V.a().d();
        int iA = (int) mi.a(bArrB, 0, 4);
        if (!mi.a(iD, iA)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrB2 = mi.b(bArrB, 4, iC);
        int i = iC + 4;
        byte[] bArrB3 = mi.b(bArrB, i, iC);
        int i2 = i + iC;
        byte[] bArrB4 = mi.b(bArrB, i2, iC);
        int i3 = i2 + iC;
        byte[] bArrB5 = mi.b(bArrB, i3, iC);
        int i4 = i3 + iC;
        return new zg(iA, bArrB2, bArrB3, bArrB4, bArrB5, mi.b(bArrB, i4, bArrB.length - i4));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mj)) {
            return false;
        }
        mj mjVar = (mj) obj;
        return this.W.equals(mjVar.W) && fk.a(this.V.b(), mjVar.V.b());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new v4(new l5(sg.g, new wg(this.V.a().d(), new l5(this.W))), a()).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.W.hashCode() + (fk.b(this.V.b()) * 37);
    }
}
