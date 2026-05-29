package com.alipay.alipaysecuritysdk.modules.x;

import io.rong.rtslog.RtsLogConst;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: JSONArray.java */
/* loaded from: classes.dex */
public class h1 {
    public ArrayList a;

    public h1() {
        this.a = new ArrayList();
    }

    public Object a(int i) throws i1 {
        Object obj = (i < 0 || i >= this.a.size()) ? null : this.a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new i1("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            StringBuilder sbAppend = new StringBuilder().append('[');
            int size = this.a.size();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    stringBuffer.append(RtsLogConst.COMMA);
                }
                stringBuffer.append(j1.b(this.a.get(i)));
            }
            return sbAppend.append(stringBuffer.toString()).append(']').toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
    
        if (r0 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0080, code lost:
    
        throw r7.a("Expected a '" + new java.lang.Character(r0) + "'");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h1(k1 k1Var) throws i1 {
        char c;
        this();
        char c2 = k1Var.c();
        if (c2 == '[') {
            c = ']';
        } else {
            if (c2 != '(') {
                throw k1Var.a("A JSONArray text must start with '['");
            }
            c = ')';
        }
        if (k1Var.c() == ']') {
            return;
        }
        k1Var.a();
        while (true) {
            if (k1Var.c() == ',') {
                k1Var.a();
                this.a.add(null);
            } else {
                k1Var.a();
                this.a.add(k1Var.d());
            }
            char c3 = k1Var.c();
            if (c3 == ')') {
                break;
            }
            if (c3 == ',' || c3 == ';') {
                if (k1Var.c() == ']') {
                    return;
                } else {
                    k1Var.a();
                }
            } else if (c3 != ']') {
                throw k1Var.a("Expected a ',' or ']'");
            }
        }
    }

    public h1(Collection collection) {
        this.a = new ArrayList(collection);
    }
}
