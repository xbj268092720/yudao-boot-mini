package org.jmrtd;

import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class PACESecretKeySpec extends SecretKeySpec implements AccessKeySpec {
    public static final long serialVersionUID = -5181060361947453857L;
    public byte keyReference;

    public PACESecretKeySpec(byte[] bArr, int i, int i2, String str, byte b) {
        super(bArr, i, i2, str);
        this.keyReference = b;
    }

    @Override // javax.crypto.spec.SecretKeySpec
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return super.equals(obj) && PACESecretKeySpec.class == obj.getClass() && this.keyReference == ((PACESecretKeySpec) obj).keyReference;
    }

    @Override // org.jmrtd.AccessKeySpec
    public byte[] getKey() {
        return super.getEncoded();
    }

    public byte getKeyReference() {
        return this.keyReference;
    }

    @Override // javax.crypto.spec.SecretKeySpec
    public int hashCode() {
        return (super.hashCode() * 31) + this.keyReference;
    }

    public PACESecretKeySpec(byte[] bArr, String str, byte b) {
        super(bArr, str);
        this.keyReference = b;
    }
}
