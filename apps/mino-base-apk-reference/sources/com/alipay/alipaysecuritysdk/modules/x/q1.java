package com.alipay.alipaysecuritysdk.modules.x;

import java.util.ArrayList;
import java.util.List;

/* compiled from: JSONSerializer.java */
/* loaded from: classes.dex */
public class q1 {
    public static List<u1> a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(new w1());
        a.add(new o1());
        a.add(new n1());
        a.add(new s1());
        a.add(new m1());
        a.add(new l1());
        a.add(new r1());
    }

    public static Object a(Object obj) throws Exception {
        Object objA;
        if (obj == null) {
            return null;
        }
        for (u1 u1Var : a) {
            if (u1Var.a(obj.getClass()) && (objA = u1Var.a(obj)) != null) {
                return objA;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}
