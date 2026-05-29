package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;

/* compiled from: GMNamedCurves.java */
/* loaded from: classes.dex */
public class k4 {
    public static y5 a = new a();
    public static y5 b = new b();
    public static final Hashtable c = new Hashtable();
    public static final Hashtable d = new Hashtable();
    public static final Hashtable e = new Hashtable();

    /* compiled from: GMNamedCurves.java */
    public static class a extends y5 {
        @Override // com.eidlink.idocr.e.y5
        public x5 a() {
            BigInteger bigIntegerB = k4.b("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF");
            BigInteger bigIntegerB2 = k4.b("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC");
            BigInteger bigIntegerB3 = k4.b("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93");
            BigInteger bigIntegerB4 = k4.b("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123");
            BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
            ua uaVarB = k4.b(new ua.e(bigIntegerB, bigIntegerB2, bigIntegerB3, bigIntegerB4, bigIntegerValueOf));
            return new x5(uaVarB, new z5(uaVarB, rk.a("0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0")), bigIntegerB4, bigIntegerValueOf, (byte[]) null);
        }
    }

    /* compiled from: GMNamedCurves.java */
    public static class b extends y5 {
        @Override // com.eidlink.idocr.e.y5
        public x5 a() {
            BigInteger bigIntegerB = k4.b("BDB6F4FE3E8B1D9E0DA8C0D46F4C318CEFE4AFE3B6B8551F");
            BigInteger bigIntegerB2 = k4.b("BB8E5E8FBC115E139FE6A814FE48AAA6F0ADA1AA5DF91985");
            BigInteger bigIntegerB3 = k4.b("1854BEBDC31B21B7AEFC80AB0ECD10D5B1B3308E6DBF11C1");
            BigInteger bigIntegerB4 = k4.b("BDB6F4FE3E8B1D9E0DA8C0D40FC962195DFAE76F56564677");
            BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
            ua uaVarB = k4.b(new ua.e(bigIntegerB, bigIntegerB2, bigIntegerB3, bigIntegerB4, bigIntegerValueOf));
            return new x5(uaVarB, new z5(uaVarB, rk.a("044AD5F7048DE709AD51236DE65E4D4B482C836DC6E410664002BB3A02D4AAADACAE24817A4CA3A1B014B5270432DB27D2")), bigIntegerB4, bigIntegerValueOf, (byte[]) null);
        }
    }

    static {
        a("wapip192v1", l4.d, b);
        a("sm2p256v1", l4.b, a);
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
        return (h1) c.get(nk.b(str));
    }

    public static void a(String str, h1 h1Var, y5 y5Var) {
        c.put(nk.b(str), h1Var);
        e.put(h1Var, str);
        d.put(h1Var, y5Var);
    }

    public static x5 a(h1 h1Var) {
        y5 y5Var = (y5) d.get(h1Var);
        if (y5Var == null) {
            return null;
        }
        return y5Var.b();
    }

    public static Enumeration a() {
        return e.elements();
    }
}
