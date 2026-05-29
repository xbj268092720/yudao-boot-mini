package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.security.spec.ECPoint;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* compiled from: EC5Util.java */
/* loaded from: classes.dex */
public class w9 {
    public static Map a = new HashMap();

    static {
        Enumeration enumerationA = o7.a();
        while (enumerationA.hasMoreElements()) {
            String str = (String) enumerationA.nextElement();
            x5 x5VarA = t5.a(str);
            if (x5VarA != null) {
                a.put(x5VarA.f(), o7.a(str).f());
            }
        }
        x5 x5VarA2 = o7.a("Curve25519");
        a.put(new ua.e(x5VarA2.f().h().b(), x5VarA2.f().d().l(), x5VarA2.f().e().l()), x5VarA2.f());
    }

    public static ECPoint a(xa xaVar) {
        xa xaVarP = xaVar.p();
        return new ECPoint(xaVarP.b().l(), xaVarP.c().l());
    }
}
