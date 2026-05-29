package com.eidlink.idocr.e;

/* compiled from: DERPrintableString.java */
/* loaded from: classes.dex */
public class y2 extends m1 implements s1 {
    public final byte[] V;

    public y2(byte[] bArr) {
        this.V = bArr;
    }

    public static y2 a(Object obj) {
        if (obj == null || (obj instanceof y2)) {
            return (y2) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (y2) m1.a((byte[]) obj);
        } catch (Exception e) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
        }
    }

    public static boolean b(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            char cCharAt = str.charAt(length);
            if (cCharAt > 127) {
                return false;
            }
            if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && (('0' > cCharAt || cCharAt > '9') && cCharAt != ' ' && cCharAt != ':' && cCharAt != '=' && cCharAt != '?'))) {
                switch (cCharAt) {
                    case '\'':
                    case '(':
                    case ')':
                        continue;
                    default:
                        switch (cCharAt) {
                            case '+':
                            case ',':
                            case '-':
                            case '.':
                            case '/':
                                break;
                            default:
                                return false;
                        }
                }
            }
        }
        return true;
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

    public y2(String str) {
        this(str, false);
    }

    public y2(String str, boolean z) {
        if (z && !b(str)) {
            throw new IllegalArgumentException("string contains illegal characters");
        }
        this.V = nk.a(str);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(19, this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var instanceof y2) {
            return fk.a(this.V, ((y2) m1Var).V);
        }
        return false;
    }
}
