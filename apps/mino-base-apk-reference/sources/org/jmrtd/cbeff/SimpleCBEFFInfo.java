package org.jmrtd.cbeff;

import org.jmrtd.cbeff.BiometricDataBlock;

/* loaded from: classes3.dex */
public class SimpleCBEFFInfo<B extends BiometricDataBlock> implements CBEFFInfo {
    public B bdb;

    public SimpleCBEFFInfo(B b) {
        this.bdb = b;
    }

    public B getBiometricDataBlock() {
        return this.bdb;
    }
}
