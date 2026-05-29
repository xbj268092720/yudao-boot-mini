package com.eidlink.idocr.e;

import com.alibaba.sdk.android.oss.signer.SignParameters;
import java.io.IOException;
import java.security.PublicKey;

/* compiled from: BCMcElieceCCA2PublicKey.java */
/* loaded from: classes.dex */
public class ui implements h6, PublicKey {
    public dh V;

    public ui(dh dhVar) {
        this.V = dhVar;
    }

    public uj b() {
        return this.V.b();
    }

    public int c() {
        return this.V.c();
    }

    public int d() {
        return this.V.d();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ui)) {
            return false;
        }
        ui uiVar = (ui) obj;
        return this.V.c() == uiVar.c() && this.V.d() == uiVar.d() && this.V.b().equals(uiVar.b());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new p5(new l5(sg.d), new pg(this.V.c(), this.V.d(), this.V.b(), zi.a(this.V.a()))).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ((this.V.c() + (this.V.d() * 37)) * 37) + this.V.b().hashCode();
    }

    public String toString() {
        return (("McEliecePublicKey:\n length of the code         : " + this.V.c() + SignParameters.NEW_LINE) + " error correction capability: " + this.V.d() + SignParameters.NEW_LINE) + " generator matrix           : " + this.V.b().toString();
    }
}
