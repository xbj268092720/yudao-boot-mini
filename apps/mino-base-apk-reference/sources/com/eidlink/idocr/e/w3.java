package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;

/* compiled from: ANSSINamedCurves.java */
/* loaded from: classes.dex */
public class w3 {
    public static y5 a = new a();
    public static final Hashtable b = new Hashtable();
    public static final Hashtable c = new Hashtable();
    public static final Hashtable d = new Hashtable();

    /* compiled from: ANSSINamedCurves.java */
    public static class a extends y5 {
        @Override // com.eidlink.idocr.e.y5
        public x5 a() {
            BigInteger bigIntegerB = w3.b("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C03");
            BigInteger bigIntegerB2 = w3.b("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C00");
            BigInteger bigIntegerB3 = w3.b("EE353FCA5428A9300D4ABA754A44C00FDFEC0C9AE4B1A1803075ED967B7BB73F");
            BigInteger bigIntegerB4 = w3.b("F1FD178C0B3AD58F10126DE8CE42435B53DC67E140D2BF941FFDD459C6D655E1");
            BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
            ua uaVarB = w3.b(new ua.e(bigIntegerB, bigIntegerB2, bigIntegerB3, bigIntegerB4, bigIntegerValueOf));
            return new x5(uaVarB, new z5(uaVarB, rk.a("04B6B3D4C356C139EB31183D4749D423958C27D2DCAF98B70164C97A2DD98F5CFF6142E0F7C8B204911F9271F0F3ECEF8C2701C307E8E4C9E183115A1554062CFB")), bigIntegerB4, bigIntegerValueOf, (byte[]) null);
        }
    }

    static {
        a("FRP256v1", x3.a, a);
    }

    public static ua b(ua uaVar) {
        return uaVar;
    }

    public static BigInteger b(String str) {
        return new BigInteger(1, rk.a(str));
    }

    public static x5 c(String str) {
        h1 h1VarD = d(str);
        if (h1VarD == null) {
            return null;
        }
        return a(h1VarD);
    }

    public static h1 d(String str) {
        return (h1) b.get(nk.b(str));
    }

    public static void a(String str, h1 h1Var, y5 y5Var) {
        b.put(nk.b(str), h1Var);
        d.put(h1Var, str);
        c.put(h1Var, y5Var);
    }

    public static x5 a(h1 h1Var) {
        y5 y5Var = (y5) c.get(h1Var);
        if (y5Var == null) {
            return null;
        }
        return y5Var.b();
    }

    public static Enumeration a() {
        return d.elements();
    }
}
