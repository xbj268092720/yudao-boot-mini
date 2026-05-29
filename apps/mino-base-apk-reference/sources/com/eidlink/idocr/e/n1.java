package com.eidlink.idocr.e;

import com.eidlink.idocr.e.fk;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* compiled from: ASN1Sequence.java */
/* loaded from: classes.dex */
public abstract class n1 extends m1 implements jk<y0> {
    public Vector V;

    public n1() {
        this.V = new Vector();
    }

    public static n1 a(Object obj) {
        if (obj == null || (obj instanceof n1)) {
            return (n1) obj;
        }
        if (obj instanceof o1) {
            return a((Object) ((o1) obj).b());
        }
        if (obj instanceof byte[]) {
            try {
                return a((Object) m1.a((byte[]) obj));
            } catch (IOException e) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e.getMessage());
            }
        }
        if (obj instanceof y0) {
            m1 m1VarB = ((y0) obj).b();
            if (m1VarB instanceof n1) {
                return (n1) m1VarB;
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
        z2 z2Var = new z2();
        z2Var.V = this.V;
        return z2Var;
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
        l3 l3Var = new l3();
        l3Var.V = this.V;
        return l3Var;
    }

    @Override // java.lang.Iterable
    public Iterator<y0> iterator() {
        return new fk.a(l());
    }

    public Enumeration j() {
        return this.V.elements();
    }

    public int k() {
        return this.V.size();
    }

    public y0[] l() {
        y0[] y0VarArr = new y0[k()];
        for (int i = 0; i != k(); i++) {
            y0VarArr[i] = a(i);
        }
        return y0VarArr;
    }

    public String toString() {
        return this.V.toString();
    }

    public n1(y0 y0Var) {
        Vector vector = new Vector();
        this.V = vector;
        vector.addElement(y0Var);
    }

    public static n1 a(t1 t1Var, boolean z) {
        if (z) {
            if (t1Var.l()) {
                return a((Object) t1Var.j().b());
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        m1 m1VarJ = t1Var.j();
        if (t1Var.l()) {
            if (t1Var instanceof f2) {
                return new b2(m1VarJ);
            }
            return new l3(m1VarJ);
        }
        if (m1VarJ instanceof n1) {
            return (n1) m1VarJ;
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + t1Var.getClass().getName());
    }

    public y0 a(int i) {
        return (y0) this.V.elementAt(i);
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (!(m1Var instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) m1Var;
        if (k() != n1Var.k()) {
            return false;
        }
        Enumeration enumerationJ = j();
        Enumeration enumerationJ2 = n1Var.j();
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
        return (y0) enumeration.nextElement();
    }

    public n1(z0 z0Var) {
        this.V = new Vector();
        for (int i = 0; i != z0Var.a(); i++) {
            this.V.addElement(z0Var.a(i));
        }
    }

    public n1(y0[] y0VarArr) {
        this.V = new Vector();
        for (int i = 0; i != y0VarArr.length; i++) {
            this.V.addElement(y0VarArr[i]);
        }
    }
}
