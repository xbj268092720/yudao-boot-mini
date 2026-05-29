package org.jmrtd.protocol;

import java.security.KeyPair;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: classes3.dex */
public abstract class PACEGMMappingResult extends PACEMappingResult {
    public static final long serialVersionUID = -3373471956987358728L;
    public KeyPair pcdMappingKeyPair;
    public PublicKey piccMappingPublicKey;

    public PACEGMMappingResult(AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, PublicKey publicKey, KeyPair keyPair, AlgorithmParameterSpec algorithmParameterSpec2) {
        super(algorithmParameterSpec, bArr, algorithmParameterSpec2);
        this.piccMappingPublicKey = publicKey;
        this.pcdMappingKeyPair = keyPair;
    }

    @Override // org.jmrtd.protocol.PACEMappingResult
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        PACEGMMappingResult pACEGMMappingResult = (PACEGMMappingResult) obj;
        PublicKey publicKey = this.piccMappingPublicKey;
        if (publicKey == null) {
            if (pACEGMMappingResult.piccMappingPublicKey != null) {
                return false;
            }
        } else if (!publicKey.equals(pACEGMMappingResult.piccMappingPublicKey)) {
            return false;
        }
        KeyPair keyPair = this.pcdMappingKeyPair;
        if (keyPair == null) {
            if (pACEGMMappingResult.pcdMappingKeyPair != null) {
                return false;
            }
        } else if (!keyPair.equals(pACEGMMappingResult.pcdMappingKeyPair)) {
            return false;
        }
        return true;
    }

    public KeyPair getPCDMappingKeyPair() {
        return this.pcdMappingKeyPair;
    }

    public PublicKey getPICCMappingPublicKey() {
        return this.piccMappingPublicKey;
    }

    @Override // org.jmrtd.protocol.PACEMappingResult
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        PublicKey publicKey = this.piccMappingPublicKey;
        return iHashCode + (publicKey == null ? 0 : publicKey.hashCode());
    }
}
