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

/* compiled from: McElieceCCA2KeyFactorySpi.java */
/* loaded from: classes.dex */
public class xi extends KeyFactorySpi implements ba {
    @Override // com.eidlink.idocr.e.ba
    public PrivateKey a(v4 v4Var) {
        og ogVarA = og.a(v4Var.g().b());
        return new ti(new ch(ogVarA.j(), ogVarA.i(), ogVarA.g(), ogVarA.h(), ogVarA.k(), null));
    }

    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            v4 v4VarA = v4.a(m1.a(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!sg.d.equals(v4VarA.f().f())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                }
                og ogVarA = og.a(v4VarA.g());
                return new ti(new ch(ogVarA.j(), ogVarA.i(), ogVarA.g(), ogVarA.h(), ogVarA.k(), zi.a(ogVarA.f()).getAlgorithmName()));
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
                if (!sg.d.equals(p5VarA.f().f())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                }
                pg pgVarA = pg.a(p5VarA.h());
                return new ui(new dh(pgVarA.h(), pgVarA.i(), pgVarA.g(), zi.a(pgVarA.f()).getAlgorithmName()));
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
