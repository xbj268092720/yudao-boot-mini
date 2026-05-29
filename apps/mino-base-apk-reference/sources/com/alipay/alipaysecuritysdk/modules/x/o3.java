package com.alipay.alipaysecuritysdk.modules.x;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: TagMap.java */
/* loaded from: classes.dex */
public abstract class o3<T> {
    public static final Comparator<? super Map.Entry<Integer, ?>> a = new a();
    public List<T> b;

    /* compiled from: TagMap.java */
    public static class a implements Comparator<Map.Entry<Integer, ?>> {
        @Override // java.util.Comparator
        public int compare(Map.Entry<Integer, ?> entry, Map.Entry<Integer, ?> entry2) {
            return entry.getKey().compareTo(entry2.getKey());
        }
    }

    /* compiled from: TagMap.java */
    public static final class b<T> extends o3<T> {
        public Object[] c;

        public b(Map<Integer, T> map, int i) {
            super(map);
            this.c = new Object[i + 1];
            for (Map.Entry<Integer, T> entry : map.entrySet()) {
                Integer key = entry.getKey();
                if (key.intValue() <= 0) {
                    throw new IllegalArgumentException("Input map key is negative or zero");
                }
                this.c[key.intValue()] = entry.getValue();
            }
        }
    }

    /* compiled from: TagMap.java */
    public static final class c<T> extends o3<T> {
        public c(Map<Integer, T> map) {
            super(map);
        }
    }

    public o3(Map<Integer, T> map) {
        this.b = b(map);
    }

    public static <T> o3<T> a(Map<Integer, T> map) {
        Iterator<Integer> it = map.keySet().iterator();
        int i = -1;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue > i) {
                i = iIntValue;
            }
        }
        return i <= 64 || ((((float) map.size()) / ((float) i)) > 0.75f ? 1 : ((((float) map.size()) / ((float) i)) == 0.75f ? 0 : -1)) > 0 ? new b(map, i) : new c(map);
    }

    public static <T> List<T> b(Map<Integer, T> map) {
        TreeSet treeSet = new TreeSet(a);
        treeSet.addAll(map.entrySet());
        ArrayList arrayList = new ArrayList();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }
}
