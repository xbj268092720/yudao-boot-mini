package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: ArrayCodec.java */
/* loaded from: classes.dex */
public class l1 implements t1, u1 {
    @Override // com.alipay.alipaysecuritysdk.modules.x.u1
    public Object a(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(q1.a(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1
    public Object a(Object obj, Type type) throws Exception {
        if (!obj.getClass().equals(h1.class)) {
            return null;
        }
        h1 h1Var = (h1) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int size = h1Var.a.size();
            Object objNewInstance = Array.newInstance(componentType, size);
            for (int i = 0; i < size; i++) {
                Array.set(objNewInstance, i, p1.a(h1Var.a(i), componentType));
            }
            return objNewInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1, com.alipay.alipaysecuritysdk.modules.x.u1
    public boolean a(Class<?> cls) {
        return cls.isArray();
    }
}
