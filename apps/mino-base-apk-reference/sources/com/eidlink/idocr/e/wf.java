package com.eidlink.idocr.e;

/* compiled from: GF2Polynomial.java */
/* loaded from: classes.dex */
public class wf implements yf {
    public final int[] a;

    public wf(int[] iArr) {
        this.a = fk.a(iArr);
    }

    @Override // com.eidlink.idocr.e.yf
    public int[] a() {
        return fk.a(this.a);
    }

    @Override // com.eidlink.idocr.e.yf
    public int b() {
        return this.a[r0.length - 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wf) {
            return fk.a(this.a, ((wf) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return fk.b(this.a);
    }
}
