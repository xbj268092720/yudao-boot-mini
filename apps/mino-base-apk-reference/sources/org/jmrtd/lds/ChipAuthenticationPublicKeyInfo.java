package org.jmrtd.lds;

import com.eidlink.idocr.e.e1;
import com.eidlink.idocr.e.h1;
import com.eidlink.idocr.e.l3;
import com.eidlink.idocr.e.m1;
import com.eidlink.idocr.e.z0;
import java.math.BigInteger;
import java.security.PublicKey;
import org.jmrtd.Util;

/* loaded from: classes3.dex */
public class ChipAuthenticationPublicKeyInfo extends SecurityInfo {
    public static final long serialVersionUID = 5687291829854501771L;
    public BigInteger keyId;
    public String oid;
    public PublicKey publicKey;

    public ChipAuthenticationPublicKeyInfo(PublicKey publicKey) {
        this(publicKey, (BigInteger) null);
    }

    public static boolean checkRequiredIdentifier(String str) {
        return SecurityInfo.ID_PK_DH.equals(str) || SecurityInfo.ID_PK_ECDH.equals(str);
    }

    public static String toProtocolOIDString(String str) {
        return SecurityInfo.ID_PK_DH.equals(str) ? "id-PK-DH" : SecurityInfo.ID_PK_ECDH.equals(str) ? "id-PK-ECDH" : str;
    }

    public void checkFields() {
        try {
            if (checkRequiredIdentifier(this.oid)) {
            } else {
                throw new IllegalArgumentException("Wrong identifier: " + this.oid);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Malformed ChipAuthenticationInfo", e);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!ChipAuthenticationPublicKeyInfo.class.equals(obj.getClass())) {
            return false;
        }
        ChipAuthenticationPublicKeyInfo chipAuthenticationPublicKeyInfo = (ChipAuthenticationPublicKeyInfo) obj;
        if (!this.oid.equals(chipAuthenticationPublicKeyInfo.oid)) {
            return false;
        }
        BigInteger bigInteger = this.keyId;
        return ((bigInteger == null && chipAuthenticationPublicKeyInfo.keyId == null) || (bigInteger != null && bigInteger.equals(chipAuthenticationPublicKeyInfo.keyId))) && this.publicKey.equals(chipAuthenticationPublicKeyInfo.publicKey);
    }

    @Override // org.jmrtd.lds.SecurityInfo
    @Deprecated
    public m1 getDERObject() {
        z0 z0Var = new z0();
        z0Var.a(new h1(this.oid));
        z0Var.a(Util.toSubjectPublicKeyInfo(this.publicKey).b());
        BigInteger bigInteger = this.keyId;
        if (bigInteger != null) {
            z0Var.a(new e1(bigInteger));
        }
        return new l3(z0Var);
    }

    public BigInteger getKeyId() {
        return this.keyId;
    }

    @Override // org.jmrtd.lds.SecurityInfo
    public String getObjectIdentifier() {
        return this.oid;
    }

    @Override // org.jmrtd.lds.SecurityInfo
    public String getProtocolOIDString() {
        return toProtocolOIDString(this.oid);
    }

    public PublicKey getSubjectPublicKey() {
        return this.publicKey;
    }

    public int hashCode() {
        int iHashCode = this.oid.hashCode();
        BigInteger bigInteger = this.keyId;
        int iHashCode2 = iHashCode + (bigInteger == null ? 111 : bigInteger.hashCode());
        PublicKey publicKey = this.publicKey;
        return ((iHashCode2 + (publicKey != null ? publicKey.hashCode() : 111)) * 1337) + 123;
    }

    public String toString() {
        StringBuilder sbAppend = new StringBuilder("ChipAuthenticationPublicKeyInfo [protocol: ").append(toProtocolOIDString(this.oid)).append(", chipAuthenticationPublicKey: ").append(Util.getDetailedPublicKeyAlgorithm(getSubjectPublicKey())).append(", keyId: ");
        BigInteger bigInteger = this.keyId;
        return sbAppend.append(bigInteger == null ? "-" : bigInteger.toString()).append("]").toString();
    }

    public ChipAuthenticationPublicKeyInfo(PublicKey publicKey, BigInteger bigInteger) {
        this(Util.inferProtocolIdentifier(publicKey), publicKey, bigInteger);
    }

    public ChipAuthenticationPublicKeyInfo(String str, PublicKey publicKey) {
        this(str, publicKey, null);
    }

    public ChipAuthenticationPublicKeyInfo(String str, PublicKey publicKey, BigInteger bigInteger) {
        this.oid = str;
        this.publicKey = Util.reconstructPublicKey(publicKey);
        this.keyId = bigInteger;
        checkFields();
    }
}
