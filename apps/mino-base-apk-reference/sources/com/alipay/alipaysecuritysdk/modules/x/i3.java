package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.modules.x.h3;

/* compiled from: Extension.java */
/* loaded from: classes.dex */
public final class i3<T extends h3<?>, E> implements Comparable<i3<?, ?>> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Comparable
    public int compareTo(i3<?, ?> i3Var) {
        i3<?, ?> i3Var2 = i3Var;
        if (i3Var2 == this) {
            return 0;
        }
        i3Var2.getClass();
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i3)) {
            return false;
        }
        i3<T, E> i3Var = (i3) obj;
        if (i3Var != this) {
            i3Var.getClass();
        }
        return true;
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        return String.format("[%s %s %s = %d]", null, null, null, 0);
    }
}
