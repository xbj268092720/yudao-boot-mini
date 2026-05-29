package com.eidlink.idocr.e;

import com.eidlink.idocr.e.fk;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* compiled from: ASN1Set.java */
/* loaded from: classes.dex */
public abstract class p1 extends m1 implements jk<y0> {
    public Vector V;
    public boolean W;

    public p1() {
        this.V = new Vector();
        this.W = false;
    }

    public static p1 a(Object obj) {
        if (obj == null || (obj instanceof p1)) {
            return (p1) obj;
        }
        if (obj instanceof q1) {
            return a((Object) ((q1) obj).b());
        }
        if (obj instanceof byte[]) {
            try {
                return a((Object) m1.a((byte[]) obj));
            } catch (IOException e) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + e.getMessage());
            }
        }
        if (obj instanceof y0) {
            m1 m1VarB = ((y0) obj).b();
            if (m1VarB instanceof p1) {
                return (p1) m1VarB;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return true;
    }

    @Override // com.eidlink.idocr.e.m1
    public m1 h() {
        if (this.W) {
            b3 b3Var = new b3();
            b3Var.V = this.V;
            return b3Var;
        }
        Vector vector = new Vector();
        for (int i = 0; i != this.V.size(); i++) {
            vector.addElement(this.V.elementAt(i));
        }
        b3 b3Var2 = new b3();
        b3Var2.V = vector;
        b3Var2.l();
        return b3Var2;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        Enumeration enumerationJ = j();
        int iK = k();
        while (enumerationJ.hasMoreElements()) {
            iK = (iK * 17) ^ a(enumerationJ).hashCode();
        }
        return iK;
    }

    @Override // com.eidlink.idocr.e.m1
    public m1 i() {
        m3 m3Var = new m3();
        m3Var.V = this.V;
        return m3Var;
    }

    @Override // java.lang.Iterable
    public Iterator<y0> iterator() {
        return new fk.a(m());
    }

    public Enumeration j() {
        return this.V.elements();
    }

    public int k() {
        return this.V.size();
    }

    public void l() {
        if (this.W) {
            return;
        }
        this.W = true;
        if (this.V.size() > 1) {
            int size = this.V.size() - 1;
            boolean z = true;
            while (z) {
                int i = 0;
                byte[] bArrA = a((y0) this.V.elementAt(0));
                z = false;
                int i2 = 0;
                while (i2 != size) {
                    int i3 = i2 + 1;
                    byte[] bArrA2 = a((y0) this.V.elementAt(i3));
                    if (a(bArrA, bArrA2)) {
                        bArrA = bArrA2;
                    } else {
                        Object objElementAt = this.V.elementAt(i2);
                        Vector vector = this.V;
                        vector.setElementAt(vector.elementAt(i3), i2);
                        this.V.setElementAt(objElementAt, i3);
                        z = true;
                        i = i2;
                    }
                    i2 = i3;
                }
                size = i;
            }
        }
    }

    public y0[] m() {
        y0[] y0VarArr = new y0[k()];
        for (int i = 0; i != k(); i++) {
            y0VarArr[i] = a(i);
        }
        return y0VarArr;
    }

    public String toString() {
        return this.V.toString();
    }

    public p1(y0 y0Var) {
        Vector vector = new Vector();
        this.V = vector;
        this.W = false;
        vector.addElement(y0Var);
    }

    public static p1 a(t1 t1Var, boolean z) {
        if (z) {
            if (t1Var.l()) {
                return (p1) t1Var.j();
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        m1 m1VarJ = t1Var.j();
        if (t1Var.l()) {
            if (t1Var instanceof f2) {
                return new d2(m1VarJ);
            }
            return new m3(m1VarJ);
        }
        if (m1VarJ instanceof p1) {
            return (p1) m1VarJ;
        }
        if (m1VarJ instanceof n1) {
            n1 n1Var = (n1) m1VarJ;
            if (t1Var instanceof f2) {
                return new d2(n1Var.l());
            }
            return new m3(n1Var.l());
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + t1Var.getClass().getName());
    }

    public y0 a(int i) {
        return (y0) this.V.elementAt(i);
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (!(m1Var instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) m1Var;
        if (k() != p1Var.k()) {
            return false;
        }
        Enumeration enumerationJ = j();
        Enumeration enumerationJ2 = p1Var.j();
        while (enumerationJ.hasMoreElements()) {
            y0 y0VarA = a(enumerationJ);
            y0 y0VarA2 = a(enumerationJ2);
            m1 m1VarB = y0VarA.b();
            m1 m1VarB2 = y0VarA2.b();
            if (m1VarB != m1VarB2 && !m1VarB.equals(m1VarB2)) {
                return false;
            }
        }
        return true;
    }

    public final y0 a(Enumeration enumeration) {
        y0 y0Var = (y0) enumeration.nextElement();
        return y0Var == null ? t2.V : y0Var;
    }

    public p1(z0 z0Var, boolean z) {
        this.V = new Vector();
        this.W = false;
        for (int i = 0; i != z0Var.a(); i++) {
            this.V.addElement(z0Var.a(i));
        }
        if (z) {
            l();
        }
    }

    public final boolean a(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i = 0; i != iMin; i++) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                return (b & UnsignedBytes.MAX_VALUE) < (b2 & UnsignedBytes.MAX_VALUE);
            }
        }
        return iMin == bArr.length;
    }

    public final byte[] a(y0 y0Var) {
        try {
            return y0Var.b().a("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public p1(y0[] y0VarArr, boolean z) {
        this.V = new Vector();
        this.W = false;
        for (int i = 0; i != y0VarArr.length; i++) {
            this.V.addElement(y0VarArr[i]);
        }
        if (z) {
            l();
        }
    }
}
