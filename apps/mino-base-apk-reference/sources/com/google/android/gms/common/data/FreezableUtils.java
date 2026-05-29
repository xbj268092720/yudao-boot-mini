package com.google.android.gms.common.data;

import com.alipay.apmobilesecuritysdk.common.RushTimeUtil$1;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-base@@18.3.0 */
/* loaded from: classes2.dex */
public final class FreezableUtils {
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(ArrayList<E> arrayList) {
        RushTimeUtil$1 rushTimeUtil$1 = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rushTimeUtil$1.add(arrayList.get(i).freeze());
        }
        return rushTimeUtil$1;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(Iterable<E> iterable) {
        RushTimeUtil$1 rushTimeUtil$1 = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            rushTimeUtil$1.add(it.next().freeze());
        }
        return rushTimeUtil$1;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(E[] eArr) {
        RushTimeUtil$1 rushTimeUtil$1 = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e : eArr) {
            rushTimeUtil$1.add(e.freeze());
        }
        return rushTimeUtil$1;
    }
}
