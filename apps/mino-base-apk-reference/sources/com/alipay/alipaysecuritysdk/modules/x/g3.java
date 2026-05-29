package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.modules.x.m3;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: EnumAdapter.java */
/* loaded from: classes.dex */
public final class g3<E extends m3> {
    public static final Comparator<m3> a = new a();
    public final Class<E> b;
    public final int[] c;
    public final E[] d;
    public final boolean e;

    /* compiled from: EnumAdapter.java */
    public static class a implements Comparator<m3> {
        @Override // java.util.Comparator
        public int compare(m3 m3Var, m3 m3Var2) {
            return m3Var.a() - m3Var2.a();
        }
    }

    public g3(Class<E> cls) {
        this.b = cls;
        E[] enumConstants = cls.getEnumConstants();
        this.d = enumConstants;
        Arrays.sort(enumConstants, a);
        int length = enumConstants.length;
        if (enumConstants[0].a() == 1 && enumConstants[length - 1].a() == length) {
            this.e = true;
            this.c = null;
            return;
        }
        this.e = false;
        this.c = new int[length];
        for (int i = 0; i < length; i++) {
            this.c[i] = this.d[i].a();
        }
    }
}
