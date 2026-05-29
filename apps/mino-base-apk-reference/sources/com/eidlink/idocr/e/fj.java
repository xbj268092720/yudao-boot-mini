package com.eidlink.idocr.e;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* compiled from: RainbowKeyFactorySpi.java */
/* loaded from: classes.dex */
public class fj extends KeyFactorySpi implements ba {
    @Override // com.eidlink.idocr.e.ba
    public PrivateKey a(v4 v4Var) {
        tg tgVarA = tg.a(v4Var.g());
        return new dj(tgVarA.h(), tgVarA.f(), tgVarA.i(), tgVarA.g(), tgVarA.k(), tgVarA.j());
    }

    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof rj) {
            return new dj((rj) keySpec);
        }
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            return a(v4.a(m1.a(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
        } catch (Exception e) {
            throw new InvalidKeySpecException(e.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof sj) {
            return new ej((sj) keySpec);
        }
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
        }
        try {
            return a(p5.a(((X509EncodedKeySpec) keySpec).getEncoded()));
        } catch (Exception e) {
            throw new InvalidKeySpecException(e.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof dj) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
            if (rj.class.isAssignableFrom(cls)) {
                dj djVar = (dj) key;
                return new rj(djVar.c(), djVar.a(), djVar.d(), djVar.b(), djVar.f(), djVar.e());
            }
        } else {
            if (!(key instanceof ej)) {
                throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
            if (sj.class.isAssignableFrom(cls)) {
                ej ejVar = (ej) key;
                return new sj(ejVar.e(), ejVar.b(), ejVar.d(), ejVar.c());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + cls + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof dj) || (key instanceof ej)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }

    public PublicKey a(p5 p5Var) {
        ug ugVarA = ug.a(p5Var.h());
        return new ej(ugVarA.i(), ugVarA.f(), ugVarA.h(), ugVarA.g());
    }
}
