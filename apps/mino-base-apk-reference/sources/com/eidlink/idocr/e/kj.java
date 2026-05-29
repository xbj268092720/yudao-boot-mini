package com.eidlink.idocr.e;

import com.eidlink.idocr.e.di;
import java.io.IOException;
import java.security.PrivateKey;

/* compiled from: BCXMSSMTPrivateKey.java */
/* loaded from: classes.dex */
public class kj implements PrivateKey, si {
    public final h1 V;
    public final di W;

    public kj(v4 v4Var) throws IOException {
        xg xgVarA = xg.a(v4Var.f().g());
        h1 h1VarF = xgVarA.h().f();
        this.V = h1VarF;
        zg zgVarA = zg.a(v4Var.g());
        try {
            di.b bVarB = new di.b(new ci(xgVarA.f(), xgVarA.g(), oj.a(h1VarF))).a(zgVarA.g()).d(zgVarA.k()).c(zgVarA.j()).a(zgVarA.h()).b(zgVarA.i());
            if (zgVarA.f() != null) {
                bVarB.a((ph) mi.b(zgVarA.f()));
            }
            this.W = bVarB.a();
        } catch (ClassNotFoundException e) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e.getMessage());
        }
    }

    public final yg a() {
        byte[] bArrB = this.W.b();
        int iB = this.W.a().b();
        int iC = this.W.a().c();
        int i = (iC + 7) / 8;
        int iA = (int) mi.a(bArrB, 0, i);
        if (!mi.a(iC, iA)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        int i2 = i + 0;
        byte[] bArrB2 = mi.b(bArrB, i2, iB);
        int i3 = i2 + iB;
        byte[] bArrB3 = mi.b(bArrB, i3, iB);
        int i4 = i3 + iB;
        byte[] bArrB4 = mi.b(bArrB, i4, iB);
        int i5 = i4 + iB;
        byte[] bArrB5 = mi.b(bArrB, i5, iB);
        int i6 = i5 + iB;
        return new yg(iA, bArrB2, bArrB3, bArrB4, bArrB5, mi.b(bArrB, i6, bArrB.length - i6));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kj)) {
            return false;
        }
        kj kjVar = (kj) obj;
        return this.V.equals(kjVar.V) && fk.a(this.W.b(), kjVar.W.b());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new v4(new l5(sg.h, new xg(this.W.a().c(), this.W.a().d(), new l5(this.V))), a()).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.V.hashCode() + (fk.b(this.W.b()) * 37);
    }
}
