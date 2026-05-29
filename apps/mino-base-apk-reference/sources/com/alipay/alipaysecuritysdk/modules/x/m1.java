package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

/* compiled from: CollectionCodec.java */
/* loaded from: classes.dex */
public class m1 implements t1, u1 {
    @Override // com.alipay.alipaysecuritysdk.modules.x.u1
    public Object a(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(q1.a(it.next()));
        }
        return arrayList;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1
    public Object a(Object obj, Type type) throws Exception {
        Collection arrayList = null;
        if (!obj.getClass().equals(h1.class)) {
            return null;
        }
        Class<?> clsA = h.a(type);
        h1 h1Var = (h1) obj;
        if (clsA == AbstractCollection.class) {
            arrayList = new ArrayList();
        } else if (clsA.isAssignableFrom(HashSet.class)) {
            arrayList = new HashSet();
        } else if (clsA.isAssignableFrom(LinkedHashSet.class)) {
            arrayList = new LinkedHashSet();
        } else if (clsA.isAssignableFrom(TreeSet.class)) {
            arrayList = new TreeSet();
        } else if (clsA.isAssignableFrom(ArrayList.class)) {
            arrayList = new ArrayList();
        } else if (clsA.isAssignableFrom(EnumSet.class)) {
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            }
        } else {
            try {
                arrayList = (Collection) clsA.newInstance();
            } catch (Exception unused) {
                throw new IllegalArgumentException("create instane error, class " + clsA.getName());
            }
        }
        if (type instanceof ParameterizedType) {
            Type type3 = ((ParameterizedType) type).getActualTypeArguments()[0];
            for (int i = 0; i < h1Var.a.size(); i++) {
                arrayList.add(p1.a(h1Var.a(i), type3));
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Does not support the implement for generics.");
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1, com.alipay.alipaysecuritysdk.modules.x.u1
    public boolean a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls);
    }
}
