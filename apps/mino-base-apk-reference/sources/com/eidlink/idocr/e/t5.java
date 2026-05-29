package com.eidlink.idocr.e;

import java.util.Enumeration;
import java.util.Vector;

/* compiled from: ECNamedCurveTable.java */
/* loaded from: classes.dex */
public class t5 {
    public static x5 a(String str) {
        x5 x5VarA = u5.a(str);
        if (x5VarA == null) {
            x5VarA = y4.c(str);
        }
        if (x5VarA == null) {
            x5VarA = q4.a(str);
        }
        if (x5VarA == null) {
            x5VarA = a5.a(str);
        }
        if (x5VarA == null) {
            x5VarA = w3.c(str);
        }
        if (x5VarA == null) {
            x5VarA = a(i4.a(str));
        }
        return x5VarA == null ? k4.c(str) : x5VarA;
    }

    public static Enumeration a() {
        Vector vector = new Vector();
        a(vector, u5.a());
        a(vector, y4.a());
        a(vector, q4.a());
        a(vector, a5.a());
        a(vector, w3.a());
        a(vector, i4.a());
        a(vector, k4.a());
        return vector.elements();
    }

    public static void a(Vector vector, Enumeration enumeration) {
        while (enumeration.hasMoreElements()) {
            vector.addElement(enumeration.nextElement());
        }
    }

    public static x5 a(g9 g9Var) {
        if (g9Var == null) {
            return null;
        }
        return new x5(g9Var.a(), g9Var.b(), g9Var.d(), g9Var.c(), g9Var.e());
    }
}
