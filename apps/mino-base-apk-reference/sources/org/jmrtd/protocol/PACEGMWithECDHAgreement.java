package org.jmrtd.protocol;

import com.eidlink.idocr.e.xa;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import org.jmrtd.Util;

/* loaded from: classes3.dex */
public class PACEGMWithECDHAgreement {
    public ECPrivateKey privateKey;

    public ECPoint doPhase(PublicKey publicKey) throws InvalidKeyException {
        if (this.privateKey == null) {
            throw new IllegalStateException("Not initialized!");
        }
        if (!(publicKey instanceof ECPublicKey)) {
            throw new InvalidKeyException("Not an ECPublicKey");
        }
        xa xaVarP = Util.toBouncyECPublicKeyParameters((ECPublicKey) publicKey).a().a(Util.toBouncyECPrivateKeyParameters(this.privateKey).a()).p();
        if (xaVarP.l()) {
            throw new IllegalStateException("Infinity");
        }
        return Util.fromBouncyCastleECPoint(xaVarP);
    }

    public void init(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof ECPrivateKey)) {
            throw new InvalidKeyException("Not an ECPrivateKey");
        }
        this.privateKey = (ECPrivateKey) privateKey;
    }
}
