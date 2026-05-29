package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.modules.x.k3;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: AvailabilityChecker.java */
/* loaded from: classes.dex */
public final class f3<M extends k3> {
    public static final Comparator<Field> a = new a();
    public final List<Field> b = new ArrayList();
    public final List<Field> c = new ArrayList();

    /* compiled from: AvailabilityChecker.java */
    public static class a implements Comparator<Field> {
        @Override // java.util.Comparator
        public int compare(Field field, Field field2) {
            return field.getName().compareTo(field2.getName());
        }
    }

    public f3(Class<M> cls) {
        for (Field field : cls.getDeclaredFields()) {
            n3 n3Var = (n3) field.getAnnotation(n3.class);
            if (n3Var != null) {
                if (n3Var.label() == k3.c.REQUIRED) {
                    try {
                        this.b.add(cls.getField(field.getName()));
                    } catch (NoSuchFieldException unused) {
                        throw new AssertionError("No message field found for message field " + field.getName());
                    }
                }
                if (n3Var.label() == k3.c.REPEATED) {
                    try {
                        this.c.add(cls.getField(field.getName()));
                    } catch (NoSuchFieldException unused2) {
                        throw new AssertionError("No message field found for message field " + field.getName());
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(this.b, a);
    }
}
