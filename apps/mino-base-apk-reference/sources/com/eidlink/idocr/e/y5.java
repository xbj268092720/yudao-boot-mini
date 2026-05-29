package com.eidlink.idocr.e;

/* compiled from: X9ECParametersHolder.java */
/* loaded from: classes.dex */
public abstract class y5 {
    public x5 a;

    public abstract x5 a();

    public synchronized x5 b() {
        if (this.a == null) {
            this.a = a();
        }
        return this.a;
    }
}
