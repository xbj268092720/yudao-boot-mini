package com.eidlink.idocr.e;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* compiled from: Extensions.java */
/* loaded from: classes.dex */
public class o5 extends g1 {
    public Hashtable V = new Hashtable();
    public Vector W = new Vector();

    public o5(n1 n1Var) {
        Enumeration enumerationJ = n1Var.j();
        while (enumerationJ.hasMoreElements()) {
            n5 n5VarA = n5.a(enumerationJ.nextElement());
            if (this.V.containsKey(n5VarA.f())) {
                throw new IllegalArgumentException("repeated extension found: " + n5VarA.f());
            }
            this.V.put(n5VarA.f(), n5VarA);
            this.W.addElement(n5VarA.f());
        }
    }

    public static o5 a(Object obj) {
        if (obj instanceof o5) {
            return (o5) obj;
        }
        if (obj != null) {
            return new o5(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        Enumeration enumerationElements = this.W.elements();
        while (enumerationElements.hasMoreElements()) {
            z0Var.a((n5) this.V.get((h1) enumerationElements.nextElement()));
        }
        return new z2(z0Var);
    }
}
