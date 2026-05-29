package org.jmrtd;

import net.sf.scuba.smartcards.APDUWrapper;

/* loaded from: classes3.dex */
public interface APDULevelReadBinaryCapable {
    byte[] sendReadBinary(APDUWrapper aPDUWrapper, int i, int i2, int i3, boolean z, boolean z2);

    void sendSelectApplet(APDUWrapper aPDUWrapper, byte[] bArr);

    void sendSelectFile(APDUWrapper aPDUWrapper, short s);
}
