package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* compiled from: JSONDeserializer.java */
/* loaded from: classes.dex */
public class p1 {
    public static List<t1> a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(new w1());
        a.add(new o1());
        a.add(new n1());
        a.add(new s1());
        a.add(new v1());
        a.add(new m1());
        a.add(new l1());
        a.add(new r1());
    }

    public static final <T> T a(Object obj, Type type) throws Exception {
        T t;
        for (t1 t1Var : a) {
            if (t1Var.a(h.a(type)) && (t = (T) t1Var.a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }
}
