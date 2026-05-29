package com.eidlink.idocr.e;

import javax.crypto.interfaces.PBEKey;

/* compiled from: PBKDF1KeyWithParameters.java */
/* loaded from: classes.dex */
public class u9 extends t9 implements PBEKey {
    public final byte[] X;
    public final int Y;

    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        return this.Y;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        return this.X;
    }
}
