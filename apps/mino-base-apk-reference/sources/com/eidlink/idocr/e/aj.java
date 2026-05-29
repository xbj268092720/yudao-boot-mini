package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: BCNHPrivateKey.java */
/* loaded from: classes.dex */
public class aj implements oi {
    public final ih V;

    public aj(v4 v4Var) {
        this.V = new ih(a(i1.a(v4Var.g()).j()));
    }

    public static short[] a(byte[] bArr) {
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i = 0; i != length; i++) {
            sArr[i] = lk.e(bArr, i * 2);
        }
        return sArr;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof aj)) {
            return false;
        }
        return fk.a(this.V.a(), ((aj) obj).V.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            l5 l5Var = new l5(sg.f);
            short[] sArrA = this.V.a();
            byte[] bArr = new byte[sArrA.length * 2];
            for (int i = 0; i != sArrA.length; i++) {
                lk.a(sArrA[i], bArr, i * 2);
            }
            return new v4(l5Var, new v2(bArr)).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return fk.b(this.V.a());
    }
}
