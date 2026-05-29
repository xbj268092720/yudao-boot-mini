package com.eidlink.idocr.e;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;

/* compiled from: AbstractX500NameStyle.java */
/* loaded from: classes.dex */
public abstract class h5 implements g5 {
    public static Hashtable a(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    @Override // com.eidlink.idocr.e.g5
    public int b(e5 e5Var) {
        d5[] d5VarArrF = e5Var.f();
        int iHashCode = 0;
        for (int i = 0; i != d5VarArrF.length; i++) {
            if (d5VarArrF[i].h()) {
                c5[] c5VarArrG = d5VarArrF[i].g();
                for (int i2 = 0; i2 != c5VarArrG.length; i2++) {
                    iHashCode = (iHashCode ^ c5VarArrG[i2].f().hashCode()) ^ a(c5VarArrG[i2].g());
                }
            } else {
                iHashCode = (iHashCode ^ d5VarArrF[i].f().f().hashCode()) ^ a(d5VarArrF[i].f().g());
            }
        }
        return iHashCode;
    }

    public final int a(y0 y0Var) {
        return j5.a(j5.a(y0Var)).hashCode();
    }

    @Override // com.eidlink.idocr.e.g5
    public y0 a(h1 h1Var, String str) {
        if (str.length() != 0 && str.charAt(0) == '#') {
            try {
                return j5.a(str, 1);
            } catch (IOException unused) {
                throw new l1("can't recode value for oid " + h1Var.k());
            }
        }
        if (str.length() != 0 && str.charAt(0) == '\\') {
            str = str.substring(1);
        }
        return b(h1Var, str);
    }

    public y0 b(h1 h1Var, String str) {
        return new f3(str);
    }

    @Override // com.eidlink.idocr.e.g5
    public boolean a(e5 e5Var, e5 e5Var2) {
        d5[] d5VarArrF = e5Var.f();
        d5[] d5VarArrF2 = e5Var2.f();
        if (d5VarArrF.length != d5VarArrF2.length) {
            return false;
        }
        boolean z = (d5VarArrF[0].f() == null || d5VarArrF2[0].f() == null) ? false : !d5VarArrF[0].f().f().equals(d5VarArrF2[0].f().f());
        for (int i = 0; i != d5VarArrF.length; i++) {
            if (!a(z, d5VarArrF[i], d5VarArrF2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean a(boolean z, d5 d5Var, d5[] d5VarArr) {
        if (z) {
            for (int length = d5VarArr.length - 1; length >= 0; length--) {
                d5 d5Var2 = d5VarArr[length];
                if (d5Var2 != null && a(d5Var, d5Var2)) {
                    d5VarArr[length] = null;
                    return true;
                }
            }
        } else {
            for (int i = 0; i != d5VarArr.length; i++) {
                d5 d5Var3 = d5VarArr[i];
                if (d5Var3 != null && a(d5Var, d5Var3)) {
                    d5VarArr[i] = null;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean a(d5 d5Var, d5 d5Var2) {
        return j5.a(d5Var, d5Var2);
    }
}
