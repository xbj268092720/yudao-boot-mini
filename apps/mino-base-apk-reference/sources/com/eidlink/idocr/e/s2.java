package com.eidlink.idocr.e;

/* compiled from: DERIA5String.java */
/* loaded from: classes.dex */
public class s2 extends m1 implements s1 {
    public final byte[] V;

    public s2(byte[] bArr) {
        this.V = bArr;
    }

    public static boolean b(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) > 127) {
                return false;
            }
        }
        return true;
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(22, this.V);
    }

    @Override // com.eidlink.idocr.e.s1
    public String d() {
        return nk.b(this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return v3.a(this.V.length) + 1 + this.V.length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return fk.b(this.V);
    }

    public String toString() {
        return d();
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var instanceof s2) {
            return fk.a(this.V, ((s2) m1Var).V);
        }
        return false;
    }

    public s2(String str) {
        this(str, false);
    }

    public s2(String str, boolean z) {
        if (str != null) {
            if (z && !b(str)) {
                throw new IllegalArgumentException("string contains illegal characters");
            }
            this.V = nk.a(str);
            return;
        }
        throw new NullPointerException("string cannot be null");
    }
}
