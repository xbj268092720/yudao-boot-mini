package com.eidlink.idocr.e;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: DERExternal.java */
/* loaded from: classes.dex */
public class m2 extends m1 {
    public h1 V;
    public e1 W;
    public m1 X;
    public int Y;
    public m1 Z;

    public m2(z0 z0Var) {
        int i = 0;
        m1 m1VarA = a(z0Var, 0);
        if (m1VarA instanceof h1) {
            this.V = (h1) m1VarA;
            m1VarA = a(z0Var, 1);
            i = 1;
        }
        if (m1VarA instanceof e1) {
            this.W = (e1) m1VarA;
            i++;
            m1VarA = a(z0Var, i);
        }
        if (!(m1VarA instanceof t1)) {
            this.X = m1VarA;
            i++;
            m1VarA = a(z0Var, i);
        }
        if (z0Var.a() != i + 1) {
            throw new IllegalArgumentException("input vector too large");
        }
        if (!(m1VarA instanceof t1)) {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        t1 t1Var = (t1) m1VarA;
        a(t1Var.k());
        this.Z = t1Var.j();
    }

    public final m1 a(z0 z0Var, int i) {
        if (z0Var.a() > i) {
            return z0Var.a(i).b();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return e().length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return true;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        h1 h1Var = this.V;
        int iHashCode = h1Var != null ? h1Var.hashCode() : 0;
        e1 e1Var = this.W;
        if (e1Var != null) {
            iHashCode ^= e1Var.hashCode();
        }
        m1 m1Var = this.X;
        if (m1Var != null) {
            iHashCode ^= m1Var.hashCode();
        }
        return iHashCode ^ this.Z.hashCode();
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        h1 h1Var = this.V;
        if (h1Var != null) {
            byteArrayOutputStream.write(h1Var.a("DER"));
        }
        e1 e1Var = this.W;
        if (e1Var != null) {
            byteArrayOutputStream.write(e1Var.a("DER"));
        }
        m1 m1Var = this.X;
        if (m1Var != null) {
            byteArrayOutputStream.write(m1Var.a("DER"));
        }
        byteArrayOutputStream.write(new e3(true, this.Y, this.Z).a("DER"));
        k1Var.a(32, 8, byteArrayOutputStream.toByteArray());
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        m1 m1Var2;
        e1 e1Var;
        h1 h1Var;
        if (!(m1Var instanceof m2)) {
            return false;
        }
        if (this == m1Var) {
            return true;
        }
        m2 m2Var = (m2) m1Var;
        h1 h1Var2 = this.V;
        if (h1Var2 != null && ((h1Var = m2Var.V) == null || !h1Var.equals(h1Var2))) {
            return false;
        }
        e1 e1Var2 = this.W;
        if (e1Var2 != null && ((e1Var = m2Var.W) == null || !e1Var.equals(e1Var2))) {
            return false;
        }
        m1 m1Var3 = this.X;
        if (m1Var3 == null || ((m1Var2 = m2Var.X) != null && m1Var2.equals(m1Var3))) {
            return this.Z.equals(m2Var.Z);
        }
        return false;
    }

    public final void a(int i) {
        if (i >= 0 && i <= 2) {
            this.Y = i;
            return;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i);
    }
}
