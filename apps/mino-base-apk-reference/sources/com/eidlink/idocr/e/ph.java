package com.eidlink.idocr.e;

import com.eidlink.idocr.e.wh;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: BDSStateMap.java */
/* loaded from: classes.dex */
public class ph implements Serializable {
    public final Map<Integer, oh> V = new TreeMap();

    public ph() {
    }

    public final void a(ci ciVar, long j, byte[] bArr, byte[] bArr2) {
        ii iiVarG = ciVar.g();
        int iD = iiVarG.d();
        long jB = mi.b(j, iD);
        int iA = mi.a(j, iD);
        wh whVar = (wh) new wh.b().a(jB).e(iA).b();
        int i = (1 << iD) - 1;
        if (iA < i) {
            if (a(0) == null || iA == 0) {
                a(0, new oh(iiVarG, bArr, bArr2, whVar));
            }
            a(0, bArr, bArr2, whVar);
        }
        for (int i2 = 1; i2 < ciVar.d(); i2++) {
            int iA2 = mi.a(jB, iD);
            jB = mi.b(jB, iD);
            wh whVar2 = (wh) new wh.b().b(i2).a(jB).e(iA2).b();
            if (iA2 < i && mi.a(j, iD, i2)) {
                if (a(i2) == null) {
                    a(i2, new oh(ciVar.g(), bArr, bArr2, whVar2));
                }
                a(i2, bArr, bArr2, whVar2);
            }
        }
    }

    public ph(ci ciVar, long j, byte[] bArr, byte[] bArr2) {
        for (long j2 = 0; j2 < j; j2++) {
            a(ciVar, j2, bArr, bArr2);
        }
    }

    public void a(ii iiVar) {
        Iterator<Integer> it = this.V.keySet().iterator();
        while (it.hasNext()) {
            oh ohVar = this.V.get(it.next());
            ohVar.a(iiVar);
            ohVar.d();
        }
    }

    public oh a(int i) {
        return this.V.get(ik.a(i));
    }

    public oh a(int i, byte[] bArr, byte[] bArr2, wh whVar) {
        return this.V.put(ik.a(i), this.V.get(ik.a(i)).a(bArr, bArr2, whVar));
    }

    public void a(int i, oh ohVar) {
        this.V.put(ik.a(i), ohVar);
    }
}
