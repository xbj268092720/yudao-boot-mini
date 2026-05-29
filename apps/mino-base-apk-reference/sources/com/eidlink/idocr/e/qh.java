package com.eidlink.idocr.e;

import com.eidlink.idocr.e.th;
import com.eidlink.idocr.e.vh;
import com.eidlink.idocr.e.wh;
import java.io.Serializable;
import java.util.Stack;

/* compiled from: BDSTreeHash.java */
/* loaded from: classes.dex */
public class qh implements Serializable {
    public fi V;
    public final int W;
    public int X;
    public int Y;
    public boolean Z = false;
    public boolean a0 = false;

    public qh(int i) {
        this.W = i;
    }

    public void a(int i) {
        this.V = null;
        this.X = this.W;
        this.Y = i;
        this.Z = true;
        this.a0 = false;
    }

    public int b() {
        return this.Y;
    }

    public fi c() {
        return this.V.m129clone();
    }

    public boolean d() {
        return this.a0;
    }

    public boolean e() {
        return this.Z;
    }

    public int getHeight() {
        if (!this.Z || this.a0) {
            return Integer.MAX_VALUE;
        }
        return this.X;
    }

    public void a(Stack<fi> stack, xh xhVar, byte[] bArr, byte[] bArr2, wh whVar) {
        if (whVar != null) {
            if (!this.a0 && this.Z) {
                wh whVar2 = (wh) new wh.b().b(whVar.b()).a(whVar.c()).e(this.Y).c(whVar.e()).d(whVar.f()).a(whVar.a()).b();
                vh vhVar = (vh) new vh.b().b(whVar2.b()).a(whVar2.c()).c(this.Y).b();
                th thVar = (th) new th.b().b(whVar2.b()).a(whVar2.c()).d(this.Y).b();
                xhVar.a(xhVar.a(bArr2, whVar2), bArr);
                fi fiVarA = gi.a(xhVar, xhVar.a(whVar2), vhVar);
                while (!stack.isEmpty() && stack.peek().getHeight() == fiVarA.getHeight() && stack.peek().getHeight() != this.W) {
                    th thVar2 = (th) new th.b().b(thVar.b()).a(thVar.c()).c(thVar.e()).d((thVar.f() - 1) / 2).a(thVar.a()).b();
                    fi fiVarA2 = gi.a(xhVar, stack.pop(), fiVarA, thVar2);
                    fi fiVar = new fi(fiVarA2.getHeight() + 1, fiVarA2.b());
                    thVar = (th) new th.b().b(thVar2.b()).a(thVar2.c()).c(thVar2.e() + 1).d(thVar2.f()).a(thVar2.a()).b();
                    fiVarA = fiVar;
                }
                fi fiVar2 = this.V;
                if (fiVar2 == null) {
                    this.V = fiVarA;
                } else if (fiVar2.getHeight() == fiVarA.getHeight()) {
                    th thVar3 = (th) new th.b().b(thVar.b()).a(thVar.c()).c(thVar.e()).d((thVar.f() - 1) / 2).a(thVar.a()).b();
                    fiVarA = new fi(this.V.getHeight() + 1, gi.a(xhVar, this.V, fiVarA, thVar3).b());
                    this.V = fiVarA;
                } else {
                    stack.push(fiVarA);
                }
                if (this.V.getHeight() == this.W) {
                    this.a0 = true;
                    return;
                } else {
                    this.X = fiVarA.getHeight();
                    this.Y++;
                    return;
                }
            }
            throw new IllegalStateException("finished or not initialized");
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    public void a(fi fiVar) {
        this.V = fiVar;
        int height = fiVar.getHeight();
        this.X = height;
        if (height == this.W) {
            this.a0 = true;
        }
    }
}
