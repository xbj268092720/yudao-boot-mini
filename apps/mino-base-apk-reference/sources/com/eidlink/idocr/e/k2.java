package com.eidlink.idocr.e;

/* compiled from: DERBMPString.java */
/* loaded from: classes.dex */
public class k2 extends m1 implements s1 {
    public final char[] V;

    public k2(char[] cArr) {
        this.V = cArr;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var instanceof k2) {
            return fk.a(this.V, ((k2) m1Var).V);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.s1
    public String d() {
        return new String(this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return v3.a(this.V.length * 2) + 1 + (this.V.length * 2);
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return fk.a(this.V);
    }

    public String toString() {
        return d();
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(30);
        k1Var.b(this.V.length * 2);
        int i = 0;
        while (true) {
            char[] cArr = this.V;
            if (i == cArr.length) {
                return;
            }
            char c = cArr[i];
            k1Var.a((byte) (c >> '\b'));
            k1Var.a((byte) c);
            i++;
        }
    }
}
