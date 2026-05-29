package com.eidlink.idocr.e;

import javax.crypto.spec.IvParameterSpec;

/* compiled from: AEADParameterSpec.java */
/* loaded from: classes.dex */
public class ca extends IvParameterSpec {
    public final byte[] a;
    public final int b;

    public byte[] a() {
        return fk.a(this.a);
    }

    public int b() {
        return this.b;
    }

    public byte[] c() {
        return getIV();
    }
}
