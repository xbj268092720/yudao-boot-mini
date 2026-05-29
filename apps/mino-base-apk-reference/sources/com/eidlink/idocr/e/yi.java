package com.eidlink.idocr.e;

import java.io.IOException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* compiled from: McElieceKeyFactorySpi.java */
/* loaded from: classes.dex */
public class yi extends KeyFactorySpi implements ba {
    @Override // com.eidlink.idocr.e.ba
    public PrivateKey a(v4 v4Var) {
        qg qgVarA = qg.a(v4Var.g().b());
        return new vi(new gh(qgVarA.i(), qgVarA.h(), qgVarA.f(), qgVarA.g(), qgVarA.j(), qgVarA.k(), qgVarA.l()));
    }

    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            v4 v4VarA = v4.a(m1.a(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!sg.c.equals(v4VarA.f().f())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                }
                qg qgVarA = qg.a(v4VarA.g());
                return new vi(new gh(qgVarA.i(), qgVarA.h(), qgVarA.f(), qgVarA.g(), qgVarA.j(), qgVarA.k(), qgVarA.l()));
            } catch (IOException unused) {
                throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
            }
        } catch (IOException e) {
            throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e);
        }
    }

    @Override // java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            p5 p5VarA = p5.a(m1.a(((X509EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!sg.c.equals(p5VarA.f().f())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                }
                rg rgVarA = rg.a(p5VarA.h());
                return new wi(new hh(rgVarA.g(), rgVarA.h(), rgVarA.f()));
            } catch (IOException e) {
                throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e.getMessage());
            }
        } catch (IOException e2) {
            throw new InvalidKeySpecException(e2.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public KeySpec engineGetKeySpec(Key key, Class cls) {
        return null;
    }

    @Override // java.security.KeyFactorySpi
    public Key engineTranslateKey(Key key) {
        return null;
    }
}
