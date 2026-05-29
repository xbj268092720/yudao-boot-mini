package com.eidlink.idocr.e;

/* compiled from: ASN1UTCTime.java */
/* loaded from: classes.dex */
public class v1 extends m1 {
    public byte[] V;

    public v1(byte[] bArr) {
        this.V = bArr;
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(23);
        int length = this.V.length;
        k1Var.b(length);
        for (int i = 0; i != length; i++) {
            k1Var.a(this.V[i]);
        }
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        int length = this.V.length;
        return v3.a(length) + 1 + length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return fk.b(this.V);
    }

    public String j() {
        String strK = k();
        return strK.charAt(0) < '5' ? "20" + strK : "19" + strK;
    }

    public String k() {
        String strB = nk.b(this.V);
        if (strB.indexOf(45) < 0 && strB.indexOf(43) < 0) {
            return strB.length() == 11 ? strB.substring(0, 10) + "00GMT+00:00" : strB.substring(0, 12) + "GMT+00:00";
        }
        int iIndexOf = strB.indexOf(45);
        if (iIndexOf < 0) {
            iIndexOf = strB.indexOf(43);
        }
        if (iIndexOf == strB.length() - 3) {
            strB = strB + "00";
        }
        return iIndexOf == 10 ? strB.substring(0, 10) + "00GMT" + strB.substring(10, 13) + ":" + strB.substring(13, 15) : strB.substring(0, 12) + "GMT" + strB.substring(12, 15) + ":" + strB.substring(15, 17);
    }

    public String toString() {
        return nk.b(this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var instanceof v1) {
            return fk.a(this.V, ((v1) m1Var).V);
        }
        return false;
    }
}
