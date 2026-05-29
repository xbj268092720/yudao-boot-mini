package org.eid_bc.bouncycastle.jcajce.provider.symmetric;

import com.eidlink.idocr.e.a8;
import com.eidlink.idocr.e.aa;
import com.eidlink.idocr.e.d8;
import com.eidlink.idocr.e.e9;
import com.eidlink.idocr.e.h1;
import com.eidlink.idocr.e.h6;
import com.eidlink.idocr.e.k9;
import com.eidlink.idocr.e.l9;
import com.eidlink.idocr.e.p7;
import com.eidlink.idocr.e.q6;
import com.eidlink.idocr.e.r7;
import com.eidlink.idocr.e.s4;
import com.eidlink.idocr.e.t9;
import com.eidlink.idocr.e.u4;
import com.eidlink.idocr.e.w7;
import com.eidlink.idocr.e.w8;
import com.eidlink.idocr.e.x7;
import com.eidlink.idocr.e.x9;
import com.eidlink.idocr.e.y7;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.PBE;

/* loaded from: classes3.dex */
public final class DES {

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super(new d8(new p7()), 64);
        }
    }

    public static class CBCMAC extends BaseMac {
        public CBCMAC() {
            super(new w7(new p7()));
        }
    }

    public static class CMAC extends BaseMac {
        public CMAC() {
            super(new y7(new p7()));
        }
    }

    public static class DES64 extends BaseMac {
        public DES64() {
            super(new w7(new p7(), 64));
        }
    }

    public static class DES64with7816d4 extends BaseMac {
        public DES64with7816d4() {
            super(new w7(new p7(), 64, new w8()));
        }
    }

    public static class DES9797Alg3 extends BaseMac {
        public DES9797Alg3() {
            super(new a8(new p7()));
        }
    }

    public static class DES9797Alg3with7816d4 extends BaseMac {
        public DES9797Alg3with7816d4() {
            super(new a8(new p7(), new w8()));
        }
    }

    public static class DESCFB8 extends BaseMac {
        public DESCFB8() {
            super(new x7(new p7()));
        }
    }

    public static class DESPBEKeyFactory extends BaseSecretKeyFactory {
        public int digest;
        public boolean forCipher;
        public int ivSize;
        public int keySize;
        public int scheme;

        public DESPBEKeyFactory(String str, h1 h1Var, boolean z, int i, int i2, int i3, int i4) {
            super(str, h1Var);
            this.forCipher = z;
            this.scheme = i;
            this.digest = i2;
            this.keySize = i3;
            this.ivSize = i4;
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (!(keySpec instanceof PBEKeySpec)) {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
            PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
            if (pBEKeySpec.getSalt() != null) {
                h6 h6VarMakePBEParameters = this.forCipher ? PBE.Util.makePBEParameters(pBEKeySpec, this.scheme, this.digest, this.keySize, this.ivSize) : PBE.Util.makePBEMacParameters(pBEKeySpec, this.scheme, this.digest, this.keySize);
                e9.a((h6VarMakePBEParameters instanceof l9 ? (k9) ((l9) h6VarMakePBEParameters).b() : (k9) h6VarMakePBEParameters).a());
                return new BCPBEKey(this.algName, this.algOid, this.scheme, this.digest, this.keySize, this.ivSize, pBEKeySpec, h6VarMakePBEParameters);
            }
            int i = this.scheme;
            if (i == 0 || i == 4) {
                return new t9(pBEKeySpec.getPassword(), this.scheme == 0 ? q6.V : q6.W);
            }
            return new BCPBEKey(this.algName, this.algOid, i, this.digest, this.keySize, this.ivSize, pBEKeySpec, null);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new p7());
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("DES", null);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public SecretKey engineGenerateSecret(KeySpec keySpec) {
            return keySpec instanceof DESKeySpec ? new SecretKeySpec(((DESKeySpec) keySpec).getKey(), "DES") : super.engineGenerateSecret(keySpec);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public KeySpec engineGetKeySpec(SecretKey secretKey, Class cls) throws InvalidKeySpecException {
            if (cls == null) {
                throw new InvalidKeySpecException("keySpec parameter is null");
            }
            if (secretKey == null) {
                throw new InvalidKeySpecException("key parameter is null");
            }
            if (SecretKeySpec.class.isAssignableFrom(cls)) {
                return new SecretKeySpec(secretKey.getEncoded(), this.algName);
            }
            if (!DESKeySpec.class.isAssignableFrom(cls)) {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
            try {
                return new DESKeySpec(secretKey.getEncoded());
            } catch (Exception e) {
                throw new InvalidKeySpecException(e.toString());
            }
        }
    }

    public static class Mappings extends aa {
        public static final String PACKAGE = "org.eid_bc.bouncycastle.jcajce.provider.symmetric";
        public static final String PREFIX = DES.class.getName();

        private void addAlias(x9 x9Var, h1 h1Var, String str) {
            x9Var.a("Alg.Alias.KeyGenerator." + h1Var.k(), str);
            x9Var.a("Alg.Alias.KeyFactory." + h1Var.k(), str);
        }

        @Override // com.eidlink.idocr.e.aa
        public void configure(x9 x9Var) {
            StringBuilder sb = new StringBuilder();
            String str = PREFIX;
            x9Var.a("Cipher.DES", sb.append(str).append("$ECB").toString());
            x9Var.a("Cipher", s4.a, str + "$CBC");
            addAlias(x9Var, s4.a, "DES");
            x9Var.a("Cipher.DESRFC3211WRAP", str + "$RFC3211");
            x9Var.a("KeyGenerator.DES", str + "$KeyGenerator");
            x9Var.a("SecretKeyFactory.DES", str + "$KeyFactory");
            x9Var.a("Mac.DESCMAC", str + "$CMAC");
            x9Var.a("Mac.DESMAC", str + "$CBCMAC");
            x9Var.a("Alg.Alias.Mac.DES", "DESMAC");
            x9Var.a("Mac.DESMAC/CFB8", str + "$DESCFB8");
            x9Var.a("Alg.Alias.Mac.DES/CFB8", "DESMAC/CFB8");
            x9Var.a("Mac.DESMAC64", str + "$DES64");
            x9Var.a("Alg.Alias.Mac.DES64", "DESMAC64");
            x9Var.a("Mac.DESMAC64WITHISO7816-4PADDING", str + "$DES64with7816d4");
            x9Var.a("Alg.Alias.Mac.DES64WITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            x9Var.a("Alg.Alias.Mac.DESISO9797ALG1MACWITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            x9Var.a("Alg.Alias.Mac.DESISO9797ALG1WITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            x9Var.a("Mac.DESWITHISO9797", str + "$DES9797Alg3");
            x9Var.a("Alg.Alias.Mac.DESISO9797MAC", "DESWITHISO9797");
            x9Var.a("Mac.ISO9797ALG3MAC", str + "$DES9797Alg3");
            x9Var.a("Alg.Alias.Mac.ISO9797ALG3", "ISO9797ALG3MAC");
            x9Var.a("Mac.ISO9797ALG3WITHISO7816-4PADDING", str + "$DES9797Alg3with7816d4");
            x9Var.a("Alg.Alias.Mac.ISO9797ALG3MACWITHISO7816-4PADDING", "ISO9797ALG3WITHISO7816-4PADDING");
            x9Var.a("AlgorithmParameters.DES", "org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters");
            x9Var.a("Alg.Alias.AlgorithmParameters", s4.a, "DES");
            x9Var.a("AlgorithmParameterGenerator.DES", str + "$AlgParamGen");
            x9Var.a("Alg.Alias.AlgorithmParameterGenerator." + s4.a, "DES");
            x9Var.a("Cipher.PBEWITHMD2ANDDES", str + "$PBEWithMD2");
            x9Var.a("Cipher.PBEWITHMD5ANDDES", str + "$PBEWithMD5");
            x9Var.a("Cipher.PBEWITHSHA1ANDDES", str + "$PBEWithSHA1");
            x9Var.a("Alg.Alias.Cipher", u4.e, "PBEWITHMD2ANDDES");
            x9Var.a("Alg.Alias.Cipher", u4.f, "PBEWITHMD5ANDDES");
            x9Var.a("Alg.Alias.Cipher", u4.g, "PBEWITHSHA1ANDDES");
            x9Var.a("Alg.Alias.Cipher.PBEWITHMD2ANDDES-CBC", "PBEWITHMD2ANDDES");
            x9Var.a("Alg.Alias.Cipher.PBEWITHMD5ANDDES-CBC", "PBEWITHMD5ANDDES");
            x9Var.a("Alg.Alias.Cipher.PBEWITHSHA1ANDDES-CBC", "PBEWITHSHA1ANDDES");
            x9Var.a("SecretKeyFactory.PBEWITHMD2ANDDES", str + "$PBEWithMD2KeyFactory");
            x9Var.a("SecretKeyFactory.PBEWITHMD5ANDDES", str + "$PBEWithMD5KeyFactory");
            x9Var.a("SecretKeyFactory.PBEWITHSHA1ANDDES", str + "$PBEWithSHA1KeyFactory");
            x9Var.a("Alg.Alias.SecretKeyFactory.PBEWITHMD2ANDDES-CBC", "PBEWITHMD2ANDDES");
            x9Var.a("Alg.Alias.SecretKeyFactory.PBEWITHMD5ANDDES-CBC", "PBEWITHMD5ANDDES");
            x9Var.a("Alg.Alias.SecretKeyFactory.PBEWITHSHA1ANDDES-CBC", "PBEWITHSHA1ANDDES");
            x9Var.a("Alg.Alias.SecretKeyFactory." + u4.e, "PBEWITHMD2ANDDES");
            x9Var.a("Alg.Alias.SecretKeyFactory." + u4.f, "PBEWITHMD5ANDDES");
            x9Var.a("Alg.Alias.SecretKeyFactory." + u4.g, "PBEWITHSHA1ANDDES");
        }
    }

    public static class PBEWithMD2 extends BaseBlockCipher {
        public PBEWithMD2() {
            super(new d8(new p7()), 0, 5, 64, 8);
        }
    }

    public static class PBEWithMD2KeyFactory extends DESPBEKeyFactory {
        public PBEWithMD2KeyFactory() {
            super("PBEwithMD2andDES", u4.e, true, 0, 5, 64, 64);
        }
    }

    public static class PBEWithMD5 extends BaseBlockCipher {
        public PBEWithMD5() {
            super(new d8(new p7()), 0, 0, 64, 8);
        }
    }

    public static class PBEWithMD5KeyFactory extends DESPBEKeyFactory {
        public PBEWithMD5KeyFactory() {
            super("PBEwithMD5andDES", u4.f, true, 0, 0, 64, 64);
        }
    }

    public static class PBEWithSHA1 extends BaseBlockCipher {
        public PBEWithSHA1() {
            super(new d8(new p7()), 0, 1, 64, 8);
        }
    }

    public static class PBEWithSHA1KeyFactory extends DESPBEKeyFactory {
        public PBEWithSHA1KeyFactory() {
            super("PBEwithSHA1andDES", u4.g, true, 0, 1, 64, 64);
        }
    }

    public static class RFC3211 extends BaseWrapCipher {
        public RFC3211() {
            super(new r7(new p7()), 8);
        }
    }

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DES parameter generation.");
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() throws InvalidParameterSpecException {
            byte[] bArr = new byte[8];
            if (this.random == null) {
                this.random = new SecureRandom();
            }
            this.random.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("DES");
                algorithmParametersCreateParametersInstance.init(new IvParameterSpec(bArr));
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        }
    }
}
