package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;

/* compiled from: SetDeserializer.java */
/* loaded from: classes.dex */
public class v1 implements t1 {
    @Override // com.alipay.alipaysecuritysdk.modules.x.t1
    public Object a(Object obj, Type type) throws Exception {
        if (!obj.getClass().equals(h1.class)) {
            return null;
        }
        h1 h1Var = (h1) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < h1Var.a.size(); i++) {
            hashSet.add(p1.a(h1Var.a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1, com.alipay.alipaysecuritysdk.modules.x.u1
    public boolean a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
