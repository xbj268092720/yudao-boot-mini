package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import com.alipay.softtee.component.MIComponent;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SoftTEE.java */
/* loaded from: classes.dex */
public class y2 {
    public static volatile y2 a;
    public static final Object b = new Object();
    public final Set<a> c;
    public final Map<a, d3> d;
    public Context e;

    /* compiled from: SoftTEE.java */
    public enum a {
        CRYPTO,
        ML,
        GENERIC
    }

    public y2() {
        HashSet hashSet = new HashSet();
        this.c = hashSet;
        this.d = new ConcurrentHashMap();
        this.e = null;
        hashSet.add(a.CRYPTO);
        hashSet.add(a.ML);
        hashSet.add(a.GENERIC);
    }

    public static y2 b() {
        Object obj = b;
        synchronized (obj) {
            if (a == null) {
                synchronized (obj) {
                    a = new y2();
                }
            }
        }
        return a;
    }

    public c3 a() {
        a aVar = a.CRYPTO;
        if (this.d.get(aVar) == null) {
            synchronized (b) {
                if (this.d.get(aVar) == null) {
                    Map<a, d3> map = this.d;
                    int iOrdinal = aVar.ordinal();
                    map.put(aVar, iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? null : new e3() : new MIComponent() : new b3());
                }
            }
        }
        d3 d3Var = this.d.get(aVar);
        if (d3Var == null || d3Var.b() != 0) {
            d3Var = null;
        }
        if (d3Var == null || !(d3Var instanceof c3)) {
            return null;
        }
        return (c3) d3Var;
    }
}
