package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: JSONObject.java */
/* loaded from: classes.dex */
public class j1 {
    public static final Object a = new a();
    public Map b;

    /* compiled from: JSONObject.java */
    public static final class a {
        public final Object clone() {
            return this;
        }

        public boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public String toString() {
            return "null";
        }
    }

    public j1() {
        this.b = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(String str) {
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append('\"');
        int i = 0;
        char c = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\f') {
                stringBuffer.append("\\f");
            } else if (cCharAt == '\r') {
                stringBuffer.append("\\r");
            } else if (cCharAt == '\"') {
                stringBuffer.append('\\');
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '/') {
                if (c == '<') {
                    stringBuffer.append('\\');
                }
                stringBuffer.append(cCharAt);
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        stringBuffer.append("\\b");
                        break;
                    case '\t':
                        stringBuffer.append("\\t");
                        break;
                    case '\n':
                        stringBuffer.append("\\n");
                        break;
                    default:
                        if (cCharAt >= ' ' && ((cCharAt < 128 || cCharAt >= 160) && (cCharAt < 8192 || cCharAt >= 8448))) {
                            stringBuffer.append(cCharAt);
                            break;
                        } else {
                            stringBuffer.append("\\u" + ("000" + Integer.toHexString(cCharAt)).substring(r4.length() - 4));
                            break;
                        }
                }
            }
            i++;
            c = cCharAt;
        }
        stringBuffer.append('\"');
        return stringBuffer.toString();
    }

    public Object a(String str) throws i1 {
        Object obj = str == null ? null : this.b.get(str);
        if (obj != null) {
            return obj;
        }
        throw new i1("JSONObject[" + b(str) + "] not found.");
    }

    public String toString() {
        try {
            StringBuffer stringBuffer = new StringBuffer("{");
            for (Object obj : this.b.keySet()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                stringBuffer.append(b(obj.toString()));
                stringBuffer.append(':');
                stringBuffer.append(b(this.b.get(obj)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public j1(k1 k1Var) throws i1 {
        this();
        if (k1Var.c() != '{') {
            throw k1Var.a("A JSONObject text must begin with '{'");
        }
        while (true) {
            char c = k1Var.c();
            if (c == 0) {
                throw k1Var.a("A JSONObject text must end with '}'");
            }
            if (c == '}') {
                return;
            }
            k1Var.a();
            String string = k1Var.d().toString();
            char c2 = k1Var.c();
            if (c2 == '=') {
                if (k1Var.b() != '>') {
                    k1Var.a();
                }
            } else if (c2 != ':') {
                throw k1Var.a("Expected a ':' after a key");
            }
            a(string, k1Var.d());
            char c3 = k1Var.c();
            if (c3 != ',' && c3 != ';') {
                if (c3 != '}') {
                    throw k1Var.a("Expected a ',' or '}'");
                }
                return;
            } else if (k1Var.c() == '}') {
                return;
            } else {
                k1Var.a();
            }
        }
    }

    public j1 a(String str, Object obj) throws i1 {
        if (str == null) {
            throw new i1("Null key.");
        }
        if (obj != null) {
            a(obj);
            this.b.put(str, obj);
        } else {
            this.b.remove(str);
        }
        return this;
    }

    public static void a(Object obj) throws i1 {
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (d.isInfinite() || d.isNaN()) {
                throw new i1("JSON does not allow non-finite numbers.");
            }
            return;
        }
        if (obj instanceof Float) {
            Float f = (Float) obj;
            if (f.isInfinite() || f.isNaN()) {
                throw new i1("JSON does not allow non-finite numbers.");
            }
        }
    }

    public j1(Map map) {
        this.b = map;
    }

    public static String b(Object obj) throws i1 {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            a(number);
            String string = number.toString();
            if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
                return string;
            }
            while (string.endsWith("0")) {
                string = string.substring(0, string.length() - 1);
            }
            return string.endsWith(".") ? string.substring(0, string.length() - 1) : string;
        }
        if (!(obj instanceof Boolean) && !(obj instanceof j1) && !(obj instanceof h1)) {
            if (obj instanceof Map) {
                return new j1((Map) obj).toString();
            }
            if (obj instanceof Collection) {
                return new h1((Collection) obj).toString();
            }
            if (obj.getClass().isArray()) {
                h1 h1Var = new h1();
                if (obj.getClass().isArray()) {
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        h1Var.a.add(Array.get(obj, i));
                    }
                    return h1Var.toString();
                }
                throw new i1("JSONArray initial value should be a string or collection or array.");
            }
            return b(obj.toString());
        }
        return obj.toString();
    }
}
