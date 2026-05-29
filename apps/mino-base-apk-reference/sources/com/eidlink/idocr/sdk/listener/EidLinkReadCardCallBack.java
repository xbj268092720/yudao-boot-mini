package com.eidlink.idocr.sdk.listener;

/* loaded from: classes.dex */
public abstract class EidLinkReadCardCallBack {
    public abstract byte[] transceiveTypeA(byte[] bArr);

    public abstract byte[] transceiveTypeB(byte[] bArr);

    public byte[] transmit(byte[] bArr) {
        return transceiveTypeA(bArr);
    }
}
