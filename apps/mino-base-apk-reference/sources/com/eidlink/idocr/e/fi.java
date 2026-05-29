package com.eidlink.idocr.e;

import java.io.Serializable;

/* compiled from: XMSSNode.java */
/* loaded from: classes.dex */
public final class fi implements Serializable {
    public final int V;
    public final byte[] W;

    public fi(int i, byte[] bArr) {
        this.V = i;
        this.W = bArr;
    }

    public byte[] b() {
        return mi.a(this.W);
    }

    public int getHeight() {
        return this.V;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public fi m129clone() {
        return new fi(getHeight(), b());
    }
}
