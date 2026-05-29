package org.jmrtd.protocol;

import java.io.Serializable;
import javax.crypto.SecretKey;
import net.sf.scuba.smartcards.APDUWrapper;

/* loaded from: classes3.dex */
public abstract class SecureMessagingWrapper implements Serializable, APDUWrapper {
    public static final long serialVersionUID = 4709645514566992414L;
    public int maxTranceiveLength;
    public boolean shouldCheckMAC;

    public SecureMessagingWrapper(int i, boolean z) {
        this.maxTranceiveLength = i;
        this.shouldCheckMAC = z;
    }

    public abstract SecretKey getEncryptionKey();

    public abstract SecretKey getMACKey();

    public int getMaxTranceiveLength() {
        return this.maxTranceiveLength;
    }

    public abstract long getSendSequenceCounter();

    public boolean shouldCheckMAC() {
        return this.shouldCheckMAC;
    }
}
