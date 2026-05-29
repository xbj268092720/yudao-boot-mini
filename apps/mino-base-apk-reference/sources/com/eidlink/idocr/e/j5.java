package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

/* compiled from: IETFUtils.java */
/* loaded from: classes.dex */
public class j5 {
    public static int a(char c) {
        if ('0' > c || c > '9') {
            return (('a' > c || c > 'f') ? c - 'A' : c - 'a') + 10;
        }
        return c - '0';
    }

    public static d5[] a(String str, g5 g5Var) {
        k5 k5Var = new k5(str);
        f5 f5Var = new f5(g5Var);
        while (k5Var.a()) {
            String strB = k5Var.b();
            if (strB.indexOf(43) > 0) {
                k5 k5Var2 = new k5(strB, '+');
                k5 k5Var3 = new k5(k5Var2.b(), com.alipay.sdk.m.p.a.h);
                String strB2 = k5Var3.b();
                if (!k5Var3.a()) {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
                String strB3 = k5Var3.b();
                h1 h1VarB = g5Var.b(strB2.trim());
                if (k5Var2.a()) {
                    Vector vector = new Vector();
                    Vector vector2 = new Vector();
                    vector.addElement(h1VarB);
                    vector2.addElement(d(strB3));
                    while (k5Var2.a()) {
                        k5 k5Var4 = new k5(k5Var2.b(), com.alipay.sdk.m.p.a.h);
                        String strB4 = k5Var4.b();
                        if (!k5Var4.a()) {
                            throw new IllegalArgumentException("badly formatted directory string");
                        }
                        String strB5 = k5Var4.b();
                        vector.addElement(g5Var.b(strB4.trim()));
                        vector2.addElement(d(strB5));
                    }
                    f5Var.a(a(vector), b(vector2));
                } else {
                    f5Var.a(h1VarB, d(strB3));
                }
            } else {
                k5 k5Var5 = new k5(strB, com.alipay.sdk.m.p.a.h);
                String strB6 = k5Var5.b();
                if (!k5Var5.a()) {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
                f5Var.a(g5Var.b(strB6.trim()), d(k5Var5.b()));
            }
        }
        return f5Var.a().f();
    }

    public static boolean b(char c) {
        return ('0' <= c && c <= '9') || ('a' <= c && c <= 'f') || ('A' <= c && c <= 'F');
    }

    public static String[] b(Vector vector) {
        int size = vector.size();
        String[] strArr = new String[size];
        for (int i = 0; i != size; i++) {
            strArr[i] = (String) vector.elementAt(i);
        }
        return strArr;
    }

    public static String c(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char cCharAt = str.charAt(0);
            stringBuffer.append(cCharAt);
            int i = 1;
            while (i < str.length()) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt != ' ' || cCharAt2 != ' ') {
                    stringBuffer.append(cCharAt2);
                }
                i++;
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    public static String d(String str) {
        int i;
        if (str.length() == 0 || (str.indexOf(92) < 0 && str.indexOf(34) < 0)) {
            return str.trim();
        }
        char[] charArray = str.toCharArray();
        StringBuffer stringBuffer = new StringBuffer(str.length());
        if (charArray[0] == '\\' && charArray[1] == '#') {
            stringBuffer.append("\\#");
            i = 2;
        } else {
            i = 0;
        }
        boolean z = false;
        int length = 0;
        boolean z2 = false;
        char c = 0;
        boolean z3 = false;
        while (i != charArray.length) {
            char c2 = charArray[i];
            if (c2 != ' ') {
                z3 = true;
            }
            if (c2 != '\"') {
                if (c2 == '\\' && !z && !z2) {
                    length = stringBuffer.length();
                    z = true;
                } else if (c2 != ' ' || z || z3) {
                    if (!z || !b(c2)) {
                        stringBuffer.append(c2);
                    } else if (c != 0) {
                        stringBuffer.append((char) ((a(c) * 16) + a(c2)));
                        z = false;
                        c = 0;
                    } else {
                        c = c2;
                    }
                }
                i++;
            } else if (z) {
                stringBuffer.append(c2);
            } else {
                z2 = !z2;
            }
            z = false;
            i++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.charAt(stringBuffer.length() - 1) == ' ' && length != stringBuffer.length() - 1) {
                stringBuffer.setLength(stringBuffer.length() - 1);
            }
        }
        return stringBuffer.toString();
    }

    public static m1 b(String str) {
        try {
            return m1.a(rk.a(str.substring(1)));
        } catch (IOException e) {
            throw new IllegalStateException("unknown encoding in name: " + e);
        }
    }

    public static h1[] a(Vector vector) {
        int size = vector.size();
        h1[] h1VarArr = new h1[size];
        for (int i = 0; i != size; i++) {
            h1VarArr[i] = (h1) vector.elementAt(i);
        }
        return h1VarArr;
    }

    public static h1 a(String str, Hashtable hashtable) {
        if (nk.d(str).startsWith("OID.")) {
            return new h1(str.substring(4));
        }
        if (str.charAt(0) >= '0' && str.charAt(0) <= '9') {
            return new h1(str);
        }
        h1 h1Var = (h1) hashtable.get(nk.b(str));
        if (h1Var != null) {
            return h1Var;
        }
        throw new IllegalArgumentException("Unknown object id - " + str + " - passed to distinguished name");
    }

    public static y0 a(String str, int i) {
        int length = (str.length() - i) / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 != length; i2++) {
            int i3 = (i2 * 2) + i;
            char cCharAt = str.charAt(i3);
            char cCharAt2 = str.charAt(i3 + 1);
            bArr[i2] = (byte) (a(cCharAt2) | (a(cCharAt) << 4));
        }
        return m1.a(bArr);
    }

    public static void a(StringBuffer stringBuffer, d5 d5Var, Hashtable hashtable) {
        if (d5Var.h()) {
            c5[] c5VarArrG = d5Var.g();
            boolean z = true;
            for (int i = 0; i != c5VarArrG.length; i++) {
                if (z) {
                    z = false;
                } else {
                    stringBuffer.append('+');
                }
                a(stringBuffer, c5VarArrG[i], hashtable);
            }
            return;
        }
        if (d5Var.f() != null) {
            a(stringBuffer, d5Var.f(), hashtable);
        }
    }

    public static void a(StringBuffer stringBuffer, c5 c5Var, Hashtable hashtable) {
        String str = (String) hashtable.get(c5Var.f());
        if (str != null) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(c5Var.f().k());
        }
        stringBuffer.append(com.alipay.sdk.m.p.a.h);
        stringBuffer.append(a(c5Var.g()));
    }

    public static String a(y0 y0Var) {
        StringBuffer stringBuffer = new StringBuffer();
        if ((y0Var instanceof s1) && !(y0Var instanceof g3)) {
            String strD = ((s1) y0Var).d();
            if (strD.length() > 0 && strD.charAt(0) == '#') {
                stringBuffer.append("\\" + strD);
            } else {
                stringBuffer.append(strD);
            }
        } else {
            try {
                stringBuffer.append("#" + a(rk.a(y0Var.b().a("DER"))));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        }
        int length = stringBuffer.length();
        int i = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 2 : 0;
        while (i != length) {
            if (stringBuffer.charAt(i) == ',' || stringBuffer.charAt(i) == '\"' || stringBuffer.charAt(i) == '\\' || stringBuffer.charAt(i) == '+' || stringBuffer.charAt(i) == '=' || stringBuffer.charAt(i) == '<' || stringBuffer.charAt(i) == '>' || stringBuffer.charAt(i) == ';') {
                stringBuffer.insert(i, "\\");
                i++;
                length++;
            }
            i++;
        }
        if (stringBuffer.length() > 0) {
            for (int i2 = 0; stringBuffer.length() > i2 && stringBuffer.charAt(i2) == ' '; i2 += 2) {
                stringBuffer.insert(i2, "\\");
            }
        }
        for (int length2 = stringBuffer.length() - 1; length2 >= 0 && stringBuffer.charAt(length2) == ' '; length2--) {
            stringBuffer.insert(length2, '\\');
        }
        return stringBuffer.toString();
    }

    public static String a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i = 0; i != length; i++) {
            cArr[i] = (char) (bArr[i] & UnsignedBytes.MAX_VALUE);
        }
        return new String(cArr);
    }

    public static String a(String str) {
        String strB = nk.b(str);
        int i = 0;
        if (strB.length() > 0 && strB.charAt(0) == '#') {
            Object objB = b(strB);
            if (objB instanceof s1) {
                strB = nk.b(((s1) objB).d());
            }
        }
        if (strB.length() > 1) {
            while (true) {
                int i2 = i + 1;
                if (i2 >= strB.length() || strB.charAt(i) != '\\' || strB.charAt(i2) != ' ') {
                    break;
                }
                i += 2;
            }
            int length = strB.length() - 1;
            while (true) {
                int i3 = length - 1;
                if (i3 <= 0 || strB.charAt(i3) != '\\' || strB.charAt(length) != ' ') {
                    break;
                }
                length -= 2;
            }
            if (i > 0 || length < strB.length() - 1) {
                strB = strB.substring(i, length + 1);
            }
        }
        return c(strB);
    }

    public static boolean a(d5 d5Var, d5 d5Var2) {
        if (d5Var.h()) {
            if (!d5Var2.h()) {
                return false;
            }
            c5[] c5VarArrG = d5Var.g();
            c5[] c5VarArrG2 = d5Var2.g();
            if (c5VarArrG.length != c5VarArrG2.length) {
                return false;
            }
            for (int i = 0; i != c5VarArrG.length; i++) {
                if (!a(c5VarArrG[i], c5VarArrG2[i])) {
                    return false;
                }
            }
            return true;
        }
        if (d5Var2.h()) {
            return false;
        }
        return a(d5Var.f(), d5Var2.f());
    }

    public static boolean a(c5 c5Var, c5 c5Var2) {
        if (c5Var == c5Var2) {
            return true;
        }
        return c5Var != null && c5Var2 != null && c5Var.f().equals(c5Var2.f()) && a(a(c5Var.g())).equals(a(a(c5Var2.g())));
    }
}
