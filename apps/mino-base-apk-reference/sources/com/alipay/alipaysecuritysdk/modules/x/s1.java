package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: MapCodec.java */
/* loaded from: classes.dex */
public class s1 implements t1, u1 {
    @Override // com.alipay.alipaysecuritysdk.modules.x.u1
    public Object a(Object obj) throws Exception {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                throw new IllegalArgumentException("Map key must be String!");
            }
            treeMap.put((String) entry.getKey(), q1.a(entry.getValue()));
        }
        return treeMap;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1
    public Object a(Object obj, Type type) throws Exception {
        if (!obj.getClass().equals(j1.class)) {
            return null;
        }
        j1 j1Var = (j1) obj;
        Map<Object, Object> mapA = a(type);
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                for (String str : j1Var.b.keySet()) {
                    if (h.a((Class<?>) type3)) {
                        mapA.put(str, j1Var.a(str));
                    } else {
                        mapA.put(str, p1.a(j1Var.a(str), type3));
                    }
                }
                return mapA;
            }
            throw new IllegalArgumentException("Deserialize Map Key must be String.class");
        }
        throw new IllegalArgumentException("Deserialize Map must be Generics!");
    }

    public Map<Object, Object> a(Type type) {
        if (type == Properties.class) {
            return new Properties();
        }
        if (type == Hashtable.class) {
            return new Hashtable();
        }
        if (type == IdentityHashMap.class) {
            return new IdentityHashMap();
        }
        if (type != SortedMap.class && type != TreeMap.class) {
            if (type != ConcurrentMap.class && type != ConcurrentHashMap.class) {
                if (type != Map.class && type != HashMap.class) {
                    if (type == LinkedHashMap.class) {
                        return new LinkedHashMap();
                    }
                    if (type instanceof ParameterizedType) {
                        return a(((ParameterizedType) type).getRawType());
                    }
                    Class cls = (Class) type;
                    if (!cls.isInterface()) {
                        try {
                            return (Map) cls.newInstance();
                        } catch (Exception e) {
                            throw new IllegalArgumentException("unsupport type " + type, e);
                        }
                    }
                    throw new IllegalArgumentException("unsupport type " + type);
                }
                return new HashMap();
            }
            return new ConcurrentHashMap();
        }
        return new TreeMap();
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1, com.alipay.alipaysecuritysdk.modules.x.u1
    public boolean a(Class<?> cls) {
        return Map.class.isAssignableFrom(cls);
    }
}
