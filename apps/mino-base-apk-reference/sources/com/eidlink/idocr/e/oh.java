package com.eidlink.idocr.e;

import com.eidlink.idocr.e.th;
import com.eidlink.idocr.e.vh;
import com.eidlink.idocr.e.wh;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

/* compiled from: BDS.java */
/* loaded from: classes.dex */
public final class oh implements Serializable {
    public transient xh V;
    public final int W;
    public final List<qh> X;
    public int Y;
    public fi Z;
    public List<fi> a0;
    public Map<Integer, LinkedList<fi>> b0;
    public Stack<fi> c0;
    public Map<Integer, fi> d0;
    public int e0;
    public boolean f0;

    public oh(ii iiVar, int i) {
        this(iiVar.f(), iiVar.d(), iiVar.e());
        this.e0 = i;
        this.f0 = true;
    }

    public oh a(byte[] bArr, byte[] bArr2, wh whVar) {
        return new oh(this, bArr, bArr2, whVar);
    }

    public final void b(byte[] bArr, byte[] bArr2, wh whVar) {
        if (whVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        vh vhVar = (vh) new vh.b().b(whVar.b()).a(whVar.c()).b();
        th thVar = (th) new th.b().b(whVar.b()).a(whVar.c()).b();
        for (int i = 0; i < (1 << this.W); i++) {
            whVar = (wh) new wh.b().b(whVar.b()).a(whVar.c()).e(i).c(whVar.e()).d(whVar.f()).a(whVar.a()).b();
            xh xhVar = this.V;
            xhVar.a(xhVar.a(bArr2, whVar), bArr);
            ai aiVarA = this.V.a(whVar);
            vhVar = (vh) new vh.b().b(vhVar.b()).a(vhVar.c()).c(i).d(vhVar.f()).e(vhVar.g()).a(vhVar.a()).b();
            fi fiVarA = gi.a(this.V, aiVarA, vhVar);
            thVar = (th) new th.b().b(thVar.b()).a(thVar.c()).d(i).a(thVar.a()).b();
            while (!this.c0.isEmpty() && this.c0.peek().getHeight() == fiVarA.getHeight()) {
                int iFloor = (int) Math.floor(i / (1 << fiVarA.getHeight()));
                if (iFloor == 1) {
                    this.a0.add(fiVarA.m129clone());
                }
                if (iFloor == 3 && fiVarA.getHeight() < this.W - this.Y) {
                    this.X.get(fiVarA.getHeight()).a(fiVarA.m129clone());
                }
                if (iFloor >= 3 && (iFloor & 1) == 1 && fiVarA.getHeight() >= this.W - this.Y && fiVarA.getHeight() <= this.W - 2) {
                    if (this.b0.get(Integer.valueOf(fiVarA.getHeight())) == null) {
                        LinkedList<fi> linkedList = new LinkedList<>();
                        linkedList.add(fiVarA.m129clone());
                        this.b0.put(Integer.valueOf(fiVarA.getHeight()), linkedList);
                    } else {
                        this.b0.get(Integer.valueOf(fiVarA.getHeight())).add(fiVarA.m129clone());
                    }
                }
                th thVar2 = (th) new th.b().b(thVar.b()).a(thVar.c()).c(thVar.e()).d((thVar.f() - 1) / 2).a(thVar.a()).b();
                fi fiVarA2 = gi.a(this.V, this.c0.pop(), fiVarA, thVar2);
                fi fiVar = new fi(fiVarA2.getHeight() + 1, fiVarA2.b());
                thVar = (th) new th.b().b(thVar2.b()).a(thVar2.c()).c(thVar2.e() + 1).d(thVar2.f()).a(thVar2.a()).b();
                fiVarA = fiVar;
            }
            this.c0.push(fiVarA);
        }
        this.Z = this.c0.pop();
    }

    public final void c(byte[] bArr, byte[] bArr2, wh whVar) {
        if (whVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.f0) {
            throw new IllegalStateException("index already used");
        }
        if (this.e0 > (1 << this.W) - 2) {
            throw new IllegalStateException("index out of bounds");
        }
        vh vhVar = (vh) new vh.b().b(whVar.b()).a(whVar.c()).b();
        th thVar = (th) new th.b().b(whVar.b()).a(whVar.c()).b();
        int iA = mi.a(this.e0, this.W);
        if (((this.e0 >> (iA + 1)) & 1) == 0 && iA < this.W - 1) {
            this.d0.put(Integer.valueOf(iA), this.a0.get(iA).m129clone());
        }
        if (iA == 0) {
            whVar = (wh) new wh.b().b(whVar.b()).a(whVar.c()).e(this.e0).c(whVar.e()).d(whVar.f()).a(whVar.a()).b();
            xh xhVar = this.V;
            xhVar.a(xhVar.a(bArr2, whVar), bArr);
            this.a0.set(0, gi.a(this.V, this.V.a(whVar), (vh) new vh.b().b(vhVar.b()).a(vhVar.c()).c(this.e0).d(vhVar.f()).e(vhVar.g()).a(vhVar.a()).b()));
        } else {
            int i = iA - 1;
            fi fiVarA = gi.a(this.V, this.a0.get(i), this.d0.get(Integer.valueOf(i)), (th) new th.b().b(thVar.b()).a(thVar.c()).c(i).d(this.e0 >> iA).a(thVar.a()).b());
            this.a0.set(iA, new fi(fiVarA.getHeight() + 1, fiVarA.b()));
            this.d0.remove(Integer.valueOf(i));
            for (int i2 = 0; i2 < iA; i2++) {
                if (i2 < this.W - this.Y) {
                    this.a0.set(i2, this.X.get(i2).c());
                } else {
                    this.a0.set(i2, this.b0.get(Integer.valueOf(i2)).removeFirst());
                }
            }
            int iMin = Math.min(iA, this.W - this.Y);
            for (int i3 = 0; i3 < iMin; i3++) {
                int i4 = this.e0 + 1 + ((1 << i3) * 3);
                if (i4 < (1 << this.W)) {
                    this.X.get(i3).a(i4);
                }
            }
        }
        for (int i5 = 0; i5 < ((this.W - this.Y) >> 1); i5++) {
            qh qhVarB = b();
            if (qhVarB != null) {
                qhVarB.a(this.c0, this.V, bArr, bArr2, whVar);
            }
        }
        this.e0++;
    }

    public void d() {
        if (this.a0 == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.b0 == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.c0 == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.X == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.d0 == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!mi.a(this.W, this.e0)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    public void a(ii iiVar) {
        if (this.W != iiVar.d()) {
            throw new IllegalStateException("wrong height");
        }
        this.V = iiVar.f();
    }

    public oh(ii iiVar, byte[] bArr, byte[] bArr2, wh whVar) {
        this(iiVar.f(), iiVar.d(), iiVar.e());
        b(bArr, bArr2, whVar);
    }

    public oh(ii iiVar, byte[] bArr, byte[] bArr2, wh whVar, int i) {
        this(iiVar.f(), iiVar.d(), iiVar.e());
        b(bArr, bArr2, whVar);
        while (this.e0 < i) {
            c(bArr, bArr2, whVar);
            this.f0 = false;
        }
    }

    public oh(xh xhVar, int i, int i2) {
        this.V = xhVar;
        this.W = i;
        this.Y = i2;
        if (i2 <= i && i2 >= 2) {
            int i3 = i - i2;
            if (i3 % 2 == 0) {
                this.a0 = new ArrayList();
                this.b0 = new TreeMap();
                this.c0 = new Stack<>();
                this.X = new ArrayList();
                for (int i4 = 0; i4 < i3; i4++) {
                    this.X.add(new qh(i4));
                }
                this.d0 = new TreeMap();
                this.e0 = 0;
                this.f0 = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    public oh(oh ohVar, byte[] bArr, byte[] bArr2, wh whVar) {
        this.V = ohVar.V;
        this.W = ohVar.W;
        this.Y = ohVar.Y;
        this.Z = ohVar.Z;
        this.a0 = new ArrayList(ohVar.a0);
        this.b0 = ohVar.b0;
        this.c0 = (Stack) ohVar.c0.clone();
        this.X = ohVar.X;
        this.d0 = new TreeMap(ohVar.d0);
        this.e0 = ohVar.e0;
        c(bArr, bArr2, whVar);
        ohVar.f0 = true;
    }

    public final qh b() {
        qh qhVar = null;
        for (qh qhVar2 : this.X) {
            if (!qhVar2.d() && qhVar2.e() && (qhVar == null || qhVar2.getHeight() < qhVar.getHeight() || (qhVar2.getHeight() == qhVar.getHeight() && qhVar2.b() < qhVar.b()))) {
                qhVar = qhVar2;
            }
        }
        return qhVar;
    }

    public int c() {
        return this.e0;
    }
}
