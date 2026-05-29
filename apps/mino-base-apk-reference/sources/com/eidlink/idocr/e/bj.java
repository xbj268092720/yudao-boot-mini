package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: BCNHPublicKey.java */
/* loaded from: classes.dex */
public class bj implements pi {
    public final jh V;

    public bj(p5 p5Var) {
        this.V = new jh(p5Var.g().j());
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof bj)) {
            return false;
        }
        return fk.a(this.V.a(), ((bj) obj).V.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new p5(new l5(sg.f), this.V.a()).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return fk.b(this.V.a());
    }
}
