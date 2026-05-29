package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;

/* compiled from: JavaBeanCodec.java */
/* loaded from: classes.dex */
public class r1 implements t1, u1 {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // com.alipay.alipaysecuritysdk.modules.x.u1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(Object obj) throws Exception {
        Object objA;
        TreeMap treeMap = new TreeMap();
        Class<?> superclass = obj.getClass();
        Field[] declaredFields = superclass.getDeclaredFields();
        while (!superclass.equals(Object.class)) {
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (field == null || "this$0".equals(field.getName())) {
                        objA = null;
                    } else {
                        boolean zIsAccessible = field.isAccessible();
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            field.setAccessible(zIsAccessible);
                            objA = q1.a(obj2);
                        }
                    }
                    if (objA != null) {
                        treeMap.put(field.getName(), objA);
                    }
                }
            }
            superclass = superclass.getSuperclass();
            declaredFields = superclass.getDeclaredFields();
        }
        return treeMap;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1, com.alipay.alipaysecuritysdk.modules.x.u1
    public boolean a(Class<?> cls) {
        return true;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1
    public Object a(Object obj, Type type) throws Exception {
        if (!obj.getClass().equals(j1.class)) {
            return null;
        }
        j1 j1Var = (j1) obj;
        Class superclass = (Class) type;
        Object objNewInstance = superclass.newInstance();
        while (!superclass.equals(Object.class)) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (j1Var.b.containsKey(name)) {
                        field.setAccessible(true);
                        field.set(objNewInstance, p1.a(j1Var.a(name), genericType));
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        return objNewInstance;
    }
}
