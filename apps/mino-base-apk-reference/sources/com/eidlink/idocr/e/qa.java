package com.eidlink.idocr.e;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* compiled from: ECParameterSpec.java */
/* loaded from: classes.dex */
public class qa implements AlgorithmParameterSpec {
    public ua a;
    public byte[] b;
    public xa c;
    public BigInteger d;
    public BigInteger e;

    public qa(ua uaVar, xa xaVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.a = uaVar;
        this.c = xaVar.p();
        this.d = bigInteger;
        this.e = bigInteger2;
        this.b = bArr;
    }

    public ua a() {
        return this.a;
    }

    public xa b() {
        return this.c;
    }

    public BigInteger c() {
        return this.e;
    }

    public BigInteger d() {
        return this.d;
    }

    public byte[] e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof qa)) {
            return false;
        }
        qa qaVar = (qa) obj;
        return a().a(qaVar.a()) && b().b(qaVar.b());
    }

    public int hashCode() {
        return a().hashCode() ^ b().hashCode();
    }
}
