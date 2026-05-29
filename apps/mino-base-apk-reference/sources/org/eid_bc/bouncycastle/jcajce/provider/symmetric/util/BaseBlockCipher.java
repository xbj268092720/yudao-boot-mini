package org.eid_bc.bouncycastle.jcajce.provider.symmetric.util;

import com.eidlink.idocr.e.a9;
import com.eidlink.idocr.e.b9;
import com.eidlink.idocr.e.c4;
import com.eidlink.idocr.e.c8;
import com.eidlink.idocr.e.c9;
import com.eidlink.idocr.e.ca;
import com.eidlink.idocr.e.d8;
import com.eidlink.idocr.e.da;
import com.eidlink.idocr.e.e6;
import com.eidlink.idocr.e.e8;
import com.eidlink.idocr.e.f6;
import com.eidlink.idocr.e.f8;
import com.eidlink.idocr.e.g8;
import com.eidlink.idocr.e.h6;
import com.eidlink.idocr.e.h8;
import com.eidlink.idocr.e.i8;
import com.eidlink.idocr.e.j6;
import com.eidlink.idocr.e.j8;
import com.eidlink.idocr.e.k8;
import com.eidlink.idocr.e.k9;
import com.eidlink.idocr.e.l8;
import com.eidlink.idocr.e.l9;
import com.eidlink.idocr.e.m6;
import com.eidlink.idocr.e.m8;
import com.eidlink.idocr.e.m9;
import com.eidlink.idocr.e.n8;
import com.eidlink.idocr.e.n9;
import com.eidlink.idocr.e.nk;
import com.eidlink.idocr.e.o6;
import com.eidlink.idocr.e.o8;
import com.eidlink.idocr.e.p8;
import com.eidlink.idocr.e.p9;
import com.eidlink.idocr.e.q9;
import com.eidlink.idocr.e.t9;
import com.eidlink.idocr.e.u8;
import com.eidlink.idocr.e.u9;
import com.eidlink.idocr.e.v8;
import com.eidlink.idocr.e.w8;
import com.eidlink.idocr.e.y8;
import com.eidlink.idocr.e.z8;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.PBE;

/* loaded from: classes3.dex */
public class BaseBlockCipher extends BaseWrapCipher implements PBE {
    public static final Class gcmSpecClass = ClassUtil.loadClass(BaseBlockCipher.class, "javax.crypto.spec.GCMParameterSpec");
    public c9 aeadParams;
    public Class[] availableSpecs;
    public e6 baseEngine;
    public GenericBlockCipher cipher;
    public int digest;
    public BlockCipherProvider engineProvider;
    public boolean fixedIv;
    public int ivLength;
    public l9 ivParam;
    public int keySizeInBits;
    public String modeName;
    public boolean padded;
    public String pbeAlgorithm;
    public PBEParameterSpec pbeSpec;
    public int scheme;

    public static class AEADGenericBlockCipher implements GenericBlockCipher {
        public static final Constructor aeadBadTagConstructor;
        public c8 cipher;

        static {
            Class clsLoadClass = ClassUtil.loadClass(BaseBlockCipher.class, "javax.crypto.AEADBadTagException");
            if (clsLoadClass != null) {
                aeadBadTagConstructor = findExceptionConstructor(clsLoadClass);
            } else {
                aeadBadTagConstructor = null;
            }
        }

        public AEADGenericBlockCipher(c8 c8Var) {
            this.cipher = c8Var;
        }

        public static Constructor findExceptionConstructor(Class cls) {
            try {
                return cls.getConstructor(String.class);
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int doFinal(byte[] bArr, int i) throws BadPaddingException {
            BadPaddingException badPaddingException;
            try {
                return this.cipher.doFinal(bArr, i);
            } catch (m6 e) {
                Constructor constructor = aeadBadTagConstructor;
                if (constructor != null) {
                    try {
                        badPaddingException = (BadPaddingException) constructor.newInstance(e.getMessage());
                    } catch (Exception unused) {
                        badPaddingException = null;
                    }
                    if (badPaddingException != null) {
                        throw badPaddingException;
                    }
                }
                throw new BadPaddingException(e.getMessage());
            }
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public String getAlgorithmName() {
            return this.cipher.getUnderlyingCipher().getAlgorithmName();
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getOutputSize(int i) {
            return this.cipher.getOutputSize(i);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public e6 getUnderlyingCipher() {
            return this.cipher.getUnderlyingCipher();
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getUpdateOutputSize(int i) {
            return this.cipher.getUpdateOutputSize(i);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void init(boolean z, h6 h6Var) {
            this.cipher.init(z, h6Var);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processByte(byte b, byte[] bArr, int i) {
            return this.cipher.processByte(b, bArr, i);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
            return this.cipher.processBytes(bArr, i, i2, bArr2, i3);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void updateAAD(byte[] bArr, int i, int i2) {
            this.cipher.a(bArr, i, i2);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public boolean wrapOnNoPadding() {
            return false;
        }
    }

    public interface GenericBlockCipher {
        int doFinal(byte[] bArr, int i);

        String getAlgorithmName();

        int getOutputSize(int i);

        e6 getUnderlyingCipher();

        int getUpdateOutputSize(int i);

        void init(boolean z, h6 h6Var);

        int processByte(byte b, byte[] bArr, int i);

        int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

        void updateAAD(byte[] bArr, int i, int i2);

        boolean wrapOnNoPadding();
    }

    public static class InvalidKeyOrParametersException extends InvalidKeyException {
        public final Throwable cause;

        public InvalidKeyOrParametersException(String str, Throwable th) {
            super(str);
            this.cause = th;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }
    }

    public BaseBlockCipher(e6 e6Var) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, da.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = e6Var;
        this.cipher = new BufferedGenericBlockCipher(e6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h6 adjustParameters(AlgorithmParameterSpec algorithmParameterSpec, h6 h6Var) {
        n9 n9Var;
        if (!(h6Var instanceof l9)) {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                l9 l9Var = new l9(h6Var, ((IvParameterSpec) algorithmParameterSpec).getIV());
                this.ivParam = l9Var;
                n9Var = l9Var;
            } else {
                if (!(algorithmParameterSpec instanceof da)) {
                    return h6Var;
                }
                da daVar = (da) algorithmParameterSpec;
                n9 n9Var2 = new n9(h6Var, daVar.b());
                n9Var = n9Var2;
                if (daVar.a() != null) {
                    n9Var = n9Var2;
                    if (this.ivLength != 0) {
                        return new l9(n9Var2, daVar.a());
                    }
                }
            }
            return n9Var;
        }
        h6 h6VarB = ((l9) h6Var).b();
        if (algorithmParameterSpec instanceof IvParameterSpec) {
            l9 l9Var2 = new l9(h6VarB, ((IvParameterSpec) algorithmParameterSpec).getIV());
            this.ivParam = l9Var2;
            return l9Var2;
        }
        if (!(algorithmParameterSpec instanceof da)) {
            return h6Var;
        }
        da daVar2 = (da) algorithmParameterSpec;
        n9 n9Var3 = new n9(h6Var, daVar2.b());
        if (daVar2.a() == null || this.ivLength == 0) {
            return n9Var3;
        }
        l9 l9Var3 = new l9(h6VarB, daVar2.a());
        this.ivParam = l9Var3;
        return l9Var3;
    }

    private boolean isAEADModeName(String str) {
        return "CCM".equals(str) || "EAX".equals(str) || "GCM".equals(str) || "OCB".equals(str);
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] bArr, int i, int i2) throws IllegalBlockSizeException {
        int iEngineGetOutputSize = engineGetOutputSize(i2);
        byte[] bArr2 = new byte[iEngineGetOutputSize];
        int iProcessBytes = i2 != 0 ? this.cipher.processBytes(bArr, i, i2, bArr2, 0) : 0;
        try {
            int iDoFinal = iProcessBytes + this.cipher.doFinal(bArr2, iProcessBytes);
            if (iDoFinal == iEngineGetOutputSize) {
                return bArr2;
            }
            byte[] bArr3 = new byte[iDoFinal];
            System.arraycopy(bArr2, 0, bArr3, 0, iDoFinal);
            return bArr3;
        } catch (j6 e) {
            throw new IllegalBlockSizeException(e.getMessage());
        }
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        return this.baseEngine.b();
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public byte[] engineGetIV() {
        c9 c9Var = this.aeadParams;
        if (c9Var != null) {
            return c9Var.d();
        }
        l9 l9Var = this.ivParam;
        if (l9Var != null) {
            return l9Var.a();
        }
        return null;
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineGetOutputSize(int i) {
        return this.cipher.getOutputSize(i);
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() throws InvalidParameterSpecException, IOException {
        if (this.engineParams == null) {
            if (this.pbeSpec != null) {
                try {
                    this.engineParams = createParametersInstance(this.pbeAlgorithm);
                    this.engineParams.init(this.pbeSpec);
                } catch (Exception unused) {
                    return null;
                }
            } else if (this.aeadParams != null) {
                try {
                    this.engineParams = createParametersInstance("GCM");
                    this.engineParams.init(new c4(this.aeadParams.d(), this.aeadParams.c() / 8).e());
                } catch (Exception e) {
                    throw new RuntimeException(e.toString());
                }
            } else if (this.ivParam != null) {
                String algorithmName = this.cipher.getUnderlyingCipher().getAlgorithmName();
                if (algorithmName.indexOf(47) >= 0) {
                    algorithmName = algorithmName.substring(0, algorithmName.indexOf(47));
                }
                try {
                    this.engineParams = createParametersInstance(algorithmName);
                    this.engineParams.init(new IvParameterSpec(this.ivParam.a()));
                } catch (Exception e2) {
                    throw new RuntimeException(e2.toString());
                }
            }
        }
        return this.engineParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v79, types: [com.eidlink.idocr.e.l9] */
    /* JADX WARN: Type inference failed for: r7v11, types: [com.eidlink.idocr.e.h6] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24, types: [com.eidlink.idocr.e.l9] */
    /* JADX WARN: Type inference failed for: r7v26, types: [com.eidlink.idocr.e.h6] */
    /* JADX WARN: Type inference failed for: r7v31, types: [com.eidlink.idocr.e.c9] */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v60 */
    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws NoSuchMethodException, InvalidKeyException, SecurityException, InvalidAlgorithmParameterException {
        h6 h6VarMakePBEParameters;
        k9 l9Var;
        h6 p9Var;
        l9 l9Var2;
        h6 h6VarMakePBEParameters2;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.engineParams = null;
        this.aeadParams = null;
        if (!(key instanceof SecretKey)) {
            throw new InvalidKeyException("Key for algorithm " + (key != null ? key.getAlgorithm() : null) + " not suitable for symmetric enryption.");
        }
        if (algorithmParameterSpec == null && this.baseEngine.getAlgorithmName().startsWith("RC5-64")) {
            throw new InvalidAlgorithmParameterException("RC5 requires an RC5ParametersSpec to be passed in.");
        }
        int i2 = this.scheme;
        if (i2 == 2) {
            try {
                SecretKey secretKey = (SecretKey) key;
                if (algorithmParameterSpec instanceof PBEParameterSpec) {
                    this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
                }
                boolean z = secretKey instanceof PBEKey;
                if (z && this.pbeSpec == null) {
                    PBEKey pBEKey = (PBEKey) secretKey;
                    if (pBEKey.getSalt() == null) {
                        throw new InvalidAlgorithmParameterException("PBEKey requires parameters to specify salt");
                    }
                    this.pbeSpec = new PBEParameterSpec(pBEKey.getSalt(), pBEKey.getIterationCount());
                }
                if (this.pbeSpec == null && !z) {
                    throw new InvalidKeyException("Algorithm requires a PBE key");
                }
                if (key instanceof BCPBEKey) {
                    h6 param = ((BCPBEKey) key).getParam();
                    if (param instanceof l9) {
                        h6VarMakePBEParameters = param;
                    } else {
                        if (param != null) {
                            throw new InvalidKeyException("Algorithm requires a PBE key suitable for PKCS12");
                        }
                        h6VarMakePBEParameters = PBE.Util.makePBEParameters(secretKey.getEncoded(), 2, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
                    }
                } else {
                    h6VarMakePBEParameters = PBE.Util.makePBEParameters(secretKey.getEncoded(), 2, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
                }
                boolean z2 = h6VarMakePBEParameters instanceof l9;
                l9Var = h6VarMakePBEParameters;
                if (z2) {
                    this.ivParam = (l9) h6VarMakePBEParameters;
                    l9Var = h6VarMakePBEParameters;
                }
            } catch (Exception unused) {
                throw new InvalidKeyException("PKCS12 requires a SecretKey/PBEKey");
            }
        } else if (key instanceof t9) {
            t9 t9Var = (t9) key;
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
            }
            if ((t9Var instanceof u9) && this.pbeSpec == null) {
                u9 u9Var = (u9) t9Var;
                this.pbeSpec = new PBEParameterSpec(u9Var.getSalt(), u9Var.getIterationCount());
            }
            h6 h6VarMakePBEParameters3 = PBE.Util.makePBEParameters(t9Var.getEncoded(), 0, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
            boolean z3 = h6VarMakePBEParameters3 instanceof l9;
            l9Var = h6VarMakePBEParameters3;
            if (z3) {
                this.ivParam = (l9) h6VarMakePBEParameters3;
                l9Var = h6VarMakePBEParameters3;
            }
        } else if (key instanceof BCPBEKey) {
            BCPBEKey bCPBEKey = (BCPBEKey) key;
            if (bCPBEKey.getOID() != null) {
                this.pbeAlgorithm = bCPBEKey.getOID().k();
            } else {
                this.pbeAlgorithm = bCPBEKey.getAlgorithm();
            }
            if (bCPBEKey.getParam() != null) {
                h6VarMakePBEParameters2 = adjustParameters(algorithmParameterSpec, bCPBEKey.getParam());
            } else {
                if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
                this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
                h6VarMakePBEParameters2 = PBE.Util.makePBEParameters(bCPBEKey, algorithmParameterSpec, this.cipher.getUnderlyingCipher().getAlgorithmName());
            }
            boolean z4 = h6VarMakePBEParameters2 instanceof l9;
            l9Var = h6VarMakePBEParameters2;
            if (z4) {
                this.ivParam = (l9) h6VarMakePBEParameters2;
                l9Var = h6VarMakePBEParameters2;
            }
        } else if (key instanceof PBEKey) {
            this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
            h6 h6VarMakePBEParameters4 = PBE.Util.makePBEParameters(((PBEKey) key).getEncoded(), this.scheme, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
            boolean z5 = h6VarMakePBEParameters4 instanceof l9;
            l9Var = h6VarMakePBEParameters4;
            if (z5) {
                this.ivParam = (l9) h6VarMakePBEParameters4;
                l9Var = h6VarMakePBEParameters4;
            }
        } else {
            if (i2 == 0 || i2 == 4 || i2 == 1 || i2 == 5) {
                throw new InvalidKeyException("Algorithm requires a PBE key");
            }
            l9Var = new k9(key.getEncoded());
        }
        if (algorithmParameterSpec instanceof ca) {
            if (!isAEADModeName(this.modeName) && !(this.cipher instanceof AEADGenericBlockCipher)) {
                throw new InvalidAlgorithmParameterException("AEADParameterSpec can only be used with AEAD modes.");
            }
            ca caVar = (ca) algorithmParameterSpec;
            l9Var = new c9(l9Var instanceof l9 ? (k9) ((l9) l9Var).b() : l9Var, caVar.b(), caVar.c(), caVar.a());
            this.aeadParams = l9Var;
        } else if (algorithmParameterSpec instanceof IvParameterSpec) {
            if (this.ivLength != 0) {
                IvParameterSpec ivParameterSpec = (IvParameterSpec) algorithmParameterSpec;
                if (ivParameterSpec.getIV().length != this.ivLength && !(this.cipher instanceof AEADGenericBlockCipher) && this.fixedIv) {
                    throw new InvalidAlgorithmParameterException("IV must be " + this.ivLength + " bytes long.");
                }
                l9Var = l9Var instanceof l9 ? new l9(((l9) l9Var).b(), ivParameterSpec.getIV()) : new l9(l9Var, ivParameterSpec.getIV());
                this.ivParam = l9Var;
            } else {
                String str = this.modeName;
                if (str != null && str.equals("ECB")) {
                    throw new InvalidAlgorithmParameterException("ECB mode does not use an IV");
                }
            }
        } else if (algorithmParameterSpec instanceof da) {
            da daVar = (da) algorithmParameterSpec;
            p9Var = new n9(new k9(key.getEncoded()), daVar.b());
            if (daVar.a() != null && this.ivLength != 0) {
                l9Var2 = p9Var instanceof l9 ? new l9(((l9) p9Var).b(), daVar.a()) : new l9(p9Var, daVar.a());
                this.ivParam = l9Var2;
                l9Var = l9Var2;
            }
            l9Var = p9Var;
        } else if (algorithmParameterSpec instanceof RC2ParameterSpec) {
            RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
            p9Var = new p9(key.getEncoded(), rC2ParameterSpec.getEffectiveKeyBits());
            if (rC2ParameterSpec.getIV() != null && this.ivLength != 0) {
                l9Var2 = p9Var instanceof l9 ? new l9(((l9) p9Var).b(), rC2ParameterSpec.getIV()) : new l9(p9Var, rC2ParameterSpec.getIV());
                this.ivParam = l9Var2;
                l9Var = l9Var2;
            }
            l9Var = p9Var;
        } else if (algorithmParameterSpec instanceof RC5ParameterSpec) {
            RC5ParameterSpec rC5ParameterSpec = (RC5ParameterSpec) algorithmParameterSpec;
            h6 q9Var = new q9(key.getEncoded(), rC5ParameterSpec.getRounds());
            if (!this.baseEngine.getAlgorithmName().startsWith("RC5")) {
                throw new InvalidAlgorithmParameterException("RC5 parameters passed to a cipher that is not RC5.");
            }
            if (this.baseEngine.getAlgorithmName().equals("RC5-32")) {
                if (rC5ParameterSpec.getWordSize() != 32) {
                    throw new InvalidAlgorithmParameterException("RC5 already set up for a word size of 32 not " + rC5ParameterSpec.getWordSize() + ".");
                }
            } else if (this.baseEngine.getAlgorithmName().equals("RC5-64") && rC5ParameterSpec.getWordSize() != 64) {
                throw new InvalidAlgorithmParameterException("RC5 already set up for a word size of 64 not " + rC5ParameterSpec.getWordSize() + ".");
            }
            if (rC5ParameterSpec.getIV() == null || this.ivLength == 0) {
                p9Var = q9Var;
                l9Var = p9Var;
            } else {
                l9Var2 = q9Var instanceof l9 ? new l9(((l9) q9Var).b(), rC5ParameterSpec.getIV()) : new l9(q9Var, rC5ParameterSpec.getIV());
                this.ivParam = l9Var2;
                l9Var = l9Var2;
            }
        } else {
            Class cls = gcmSpecClass;
            if (cls == null || !cls.isInstance(algorithmParameterSpec)) {
                if (algorithmParameterSpec != null && !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("unknown parameter type.");
                }
            } else {
                if (!isAEADModeName(this.modeName) && !(this.cipher instanceof AEADGenericBlockCipher)) {
                    throw new InvalidAlgorithmParameterException("GCMParameterSpec can only be used with AEAD modes.");
                }
                try {
                    c9 c9Var = new c9(l9Var instanceof l9 ? (k9) ((l9) l9Var).b() : l9Var, ((Integer) cls.getDeclaredMethod("getTLen", new Class[0]).invoke(algorithmParameterSpec, new Object[0])).intValue(), (byte[]) cls.getDeclaredMethod("getIV", new Class[0]).invoke(algorithmParameterSpec, new Object[0]));
                    this.aeadParams = c9Var;
                    l9Var = c9Var;
                } catch (Exception unused2) {
                    throw new InvalidAlgorithmParameterException("Cannot process GCMParameterSpec.");
                }
            }
        }
        m9 m9Var = l9Var;
        if (this.ivLength != 0) {
            boolean z6 = l9Var instanceof l9;
            m9Var = l9Var;
            if (!z6) {
                boolean z7 = l9Var instanceof c9;
                m9Var = l9Var;
                if (!z7) {
                    SecureRandom secureRandom2 = secureRandom == null ? new SecureRandom() : secureRandom;
                    if (i == 1 || i == 3) {
                        byte[] bArr = new byte[this.ivLength];
                        secureRandom2.nextBytes(bArr);
                        ?? l9Var3 = new l9(l9Var, bArr);
                        this.ivParam = l9Var3;
                        m9Var = l9Var3;
                    } else {
                        m9Var = l9Var;
                        if (this.cipher.getUnderlyingCipher().getAlgorithmName().indexOf("PGPCFB") < 0) {
                            throw new InvalidAlgorithmParameterException("no IV set when one expected");
                        }
                    }
                }
            }
        }
        if (secureRandom != null && this.padded) {
            m9Var = new m9(m9Var, secureRandom);
        }
        try {
            if (i == 1) {
                this.cipher.init(true, m9Var);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new InvalidParameterException("unknown opmode " + i + " passed");
                        }
                    }
                    this.cipher.init(true, m9Var);
                }
                this.cipher.init(false, m9Var);
            }
            GenericBlockCipher genericBlockCipher = this.cipher;
            if ((genericBlockCipher instanceof AEADGenericBlockCipher) && this.aeadParams == null) {
                this.aeadParams = new c9((k9) this.ivParam.b(), ((AEADGenericBlockCipher) genericBlockCipher).cipher.a().length * 8, this.ivParam.a());
            }
        } catch (Exception e) {
            throw new InvalidKeyOrParametersException(e.getMessage(), e);
        }
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineSetMode(String str) throws NoSuchAlgorithmException, NumberFormatException {
        String strD = nk.d(str);
        this.modeName = strD;
        if (strD.equals("ECB")) {
            this.ivLength = 0;
            this.cipher = new BufferedGenericBlockCipher(this.baseEngine);
            return;
        }
        if (this.modeName.equals("CBC")) {
            this.ivLength = this.baseEngine.b();
            this.cipher = new BufferedGenericBlockCipher(new d8(this.baseEngine));
            return;
        }
        if (this.modeName.startsWith("OFB")) {
            this.ivLength = this.baseEngine.b();
            if (this.modeName.length() != 3) {
                this.cipher = new BufferedGenericBlockCipher(new m8(this.baseEngine, Integer.parseInt(this.modeName.substring(3))));
                return;
            } else {
                e6 e6Var = this.baseEngine;
                this.cipher = new BufferedGenericBlockCipher(new m8(e6Var, e6Var.b() * 8));
                return;
            }
        }
        if (this.modeName.startsWith("CFB")) {
            this.ivLength = this.baseEngine.b();
            if (this.modeName.length() != 3) {
                this.cipher = new BufferedGenericBlockCipher(new f8(this.baseEngine, Integer.parseInt(this.modeName.substring(3))));
                return;
            } else {
                e6 e6Var2 = this.baseEngine;
                this.cipher = new BufferedGenericBlockCipher(new f8(e6Var2, e6Var2.b() * 8));
                return;
            }
        }
        if (this.modeName.startsWith("PGP")) {
            boolean zEqualsIgnoreCase = this.modeName.equalsIgnoreCase("PGPCFBwithIV");
            this.ivLength = this.baseEngine.b();
            this.cipher = new BufferedGenericBlockCipher(new o8(this.baseEngine, zEqualsIgnoreCase));
            return;
        }
        if (this.modeName.equalsIgnoreCase("OpenPGPCFB")) {
            this.ivLength = 0;
            this.cipher = new BufferedGenericBlockCipher(new n8(this.baseEngine));
            return;
        }
        if (this.modeName.startsWith("SIC")) {
            int iB = this.baseEngine.b();
            this.ivLength = iB;
            if (iB < 16) {
                throw new IllegalArgumentException("Warning: SIC-Mode can become a twotime-pad if the blocksize of the cipher is too small. Use a cipher with a block size of at least 128 bits (e.g. AES)");
            }
            this.fixedIv = false;
            this.cipher = new BufferedGenericBlockCipher(new f6(new p8(this.baseEngine)));
            return;
        }
        if (this.modeName.startsWith("CTR")) {
            this.ivLength = this.baseEngine.b();
            this.fixedIv = false;
            this.cipher = new BufferedGenericBlockCipher(new f6(new p8(this.baseEngine)));
            return;
        }
        if (this.modeName.startsWith("GOFB")) {
            this.ivLength = this.baseEngine.b();
            this.cipher = new BufferedGenericBlockCipher(new f6(new k8(this.baseEngine)));
            return;
        }
        if (this.modeName.startsWith("GCFB")) {
            this.ivLength = this.baseEngine.b();
            this.cipher = new BufferedGenericBlockCipher(new f6(new i8(this.baseEngine)));
            return;
        }
        if (this.modeName.startsWith("CTS")) {
            this.ivLength = this.baseEngine.b();
            this.cipher = new BufferedGenericBlockCipher(new g8(new d8(this.baseEngine)));
            return;
        }
        if (this.modeName.startsWith("CCM")) {
            this.ivLength = 12;
            this.cipher = new AEADGenericBlockCipher(new e8(this.baseEngine));
            return;
        }
        if (this.modeName.startsWith("OCB")) {
            BlockCipherProvider blockCipherProvider = this.engineProvider;
            if (blockCipherProvider == null) {
                throw new NoSuchAlgorithmException("can't support mode " + str);
            }
            this.ivLength = 15;
            this.cipher = new AEADGenericBlockCipher(new l8(this.baseEngine, blockCipherProvider.get()));
            return;
        }
        if (this.modeName.startsWith("EAX")) {
            this.ivLength = this.baseEngine.b();
            this.cipher = new AEADGenericBlockCipher(new h8(this.baseEngine));
        } else {
            if (!this.modeName.startsWith("GCM")) {
                throw new NoSuchAlgorithmException("can't support mode " + str);
            }
            this.ivLength = this.baseEngine.b();
            this.cipher = new AEADGenericBlockCipher(new j8(this.baseEngine));
        }
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        String strD = nk.d(str);
        if (strD.equals("NOPADDING")) {
            if (this.cipher.wrapOnNoPadding()) {
                this.cipher = new BufferedGenericBlockCipher(new f6(this.cipher.getUnderlyingCipher()));
                return;
            }
            return;
        }
        if (strD.equals("WITHCTS")) {
            this.cipher = new BufferedGenericBlockCipher(new g8(this.cipher.getUnderlyingCipher()));
            return;
        }
        this.padded = true;
        if (isAEADModeName(this.modeName)) {
            throw new NoSuchPaddingException("Only NoPadding can be used with AEAD modes.");
        }
        if (strD.equals("PKCS5PADDING") || strD.equals("PKCS7PADDING")) {
            this.cipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher());
            return;
        }
        if (strD.equals("ZEROBYTEPADDING")) {
            this.cipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new b9());
            return;
        }
        if (strD.equals("ISO10126PADDING") || strD.equals("ISO10126-2PADDING")) {
            this.cipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new v8());
            return;
        }
        if (strD.equals("X9.23PADDING") || strD.equals("X923PADDING")) {
            this.cipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new a9());
            return;
        }
        if (strD.equals("ISO7816-4PADDING") || strD.equals("ISO9797-1PADDING")) {
            this.cipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new w8());
        } else {
            if (!strD.equals("TBCPADDING")) {
                throw new NoSuchPaddingException("Padding " + str + " unknown.");
            }
            this.cipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new z8());
        }
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public byte[] engineUpdate(byte[] bArr, int i, int i2) {
        int updateOutputSize = this.cipher.getUpdateOutputSize(i2);
        if (updateOutputSize <= 0) {
            this.cipher.processBytes(bArr, i, i2, null, 0);
            return null;
        }
        byte[] bArr2 = new byte[updateOutputSize];
        int iProcessBytes = this.cipher.processBytes(bArr, i, i2, bArr2, 0);
        if (iProcessBytes == 0) {
            return null;
        }
        if (iProcessBytes == updateOutputSize) {
            return bArr2;
        }
        byte[] bArr3 = new byte[iProcessBytes];
        System.arraycopy(bArr2, 0, bArr3, 0, iProcessBytes);
        return bArr3;
    }

    @Override // javax.crypto.CipherSpi
    public void engineUpdateAAD(byte[] bArr, int i, int i2) {
        this.cipher.updateAAD(bArr, i, i2);
    }

    public static class BufferedGenericBlockCipher implements GenericBlockCipher {
        public f6 cipher;

        public BufferedGenericBlockCipher(f6 f6Var) {
            this.cipher = f6Var;
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int doFinal(byte[] bArr, int i) throws BadPaddingException {
            try {
                return this.cipher.a(bArr, i);
            } catch (m6 e) {
                throw new BadPaddingException(e.getMessage());
            }
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public String getAlgorithmName() {
            return this.cipher.b().getAlgorithmName();
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getOutputSize(int i) {
            return this.cipher.a(i);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public e6 getUnderlyingCipher() {
            return this.cipher.b();
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getUpdateOutputSize(int i) {
            return this.cipher.b(i);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void init(boolean z, h6 h6Var) {
            this.cipher.a(z, h6Var);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processByte(byte b, byte[] bArr, int i) {
            return this.cipher.a(b, bArr, i);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
            return this.cipher.a(bArr, i, i2, bArr2, i3);
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void updateAAD(byte[] bArr, int i, int i2) {
            throw new UnsupportedOperationException("AAD is not supported in the current mode.");
        }

        @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public boolean wrapOnNoPadding() {
            return !(this.cipher instanceof g8);
        }

        public BufferedGenericBlockCipher(e6 e6Var) {
            this.cipher = new y8(e6Var);
        }

        public BufferedGenericBlockCipher(e6 e6Var, u8 u8Var) {
            this.cipher = new y8(e6Var, u8Var);
        }
    }

    @Override // javax.crypto.CipherSpi
    public void engineUpdateAAD(ByteBuffer byteBuffer) {
        engineUpdateAAD(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.limit() - byteBuffer.position());
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineDoFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws IllegalBlockSizeException, ShortBufferException {
        int iProcessBytes;
        if (engineGetOutputSize(i2) + i3 <= bArr2.length) {
            if (i2 != 0) {
                try {
                    iProcessBytes = this.cipher.processBytes(bArr, i, i2, bArr2, i3);
                } catch (o6 e) {
                    throw new IllegalBlockSizeException(e.getMessage());
                } catch (j6 e2) {
                    throw new IllegalBlockSizeException(e2.getMessage());
                }
            } else {
                iProcessBytes = 0;
            }
            return iProcessBytes + this.cipher.doFinal(bArr2, i3 + iProcessBytes);
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws ShortBufferException {
        if (this.cipher.getUpdateOutputSize(i2) + i3 <= bArr2.length) {
            try {
                return this.cipher.processBytes(bArr, i, i2, bArr2, i3);
            } catch (j6 e) {
                throw new IllegalStateException(e.toString());
            }
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    public BaseBlockCipher(e6 e6Var, int i, int i2, int i3, int i4) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, da.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = e6Var;
        this.scheme = i;
        this.digest = i2;
        this.keySizeInBits = i3;
        this.ivLength = i4;
        this.cipher = new BufferedGenericBlockCipher(e6Var);
    }

    public BaseBlockCipher(BlockCipherProvider blockCipherProvider) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, da.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = blockCipherProvider.get();
        this.engineProvider = blockCipherProvider;
        this.cipher = new BufferedGenericBlockCipher(blockCipherProvider.get());
    }

    public BaseBlockCipher(c8 c8Var) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, da.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        e6 underlyingCipher = c8Var.getUnderlyingCipher();
        this.baseEngine = underlyingCipher;
        this.ivLength = underlyingCipher.b();
        this.cipher = new AEADGenericBlockCipher(c8Var);
    }

    public BaseBlockCipher(c8 c8Var, boolean z, int i) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, da.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = c8Var.getUnderlyingCipher();
        this.fixedIv = z;
        this.ivLength = i;
        this.cipher = new AEADGenericBlockCipher(c8Var);
    }

    public BaseBlockCipher(e6 e6Var, int i) {
        this(e6Var, true, i);
    }

    public BaseBlockCipher(e6 e6Var, boolean z, int i) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, da.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = e6Var;
        this.fixedIv = z;
        this.cipher = new BufferedGenericBlockCipher(e6Var);
        this.ivLength = i / 8;
    }

    public BaseBlockCipher(f6 f6Var, int i) {
        this(f6Var, true, i);
    }

    public BaseBlockCipher(f6 f6Var, boolean z, int i) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, da.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = f6Var.b();
        this.cipher = new BufferedGenericBlockCipher(f6Var);
        this.fixedIv = z;
        this.ivLength = i / 8;
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineInit(int i, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws NoSuchMethodException, InvalidParameterSpecException, InvalidKeyException, SecurityException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec = null;
        if (algorithmParameters != null) {
            int i2 = 0;
            while (true) {
                Class[] clsArr = this.availableSpecs;
                if (i2 == clsArr.length) {
                    break;
                }
                Class cls = clsArr[i2];
                if (cls != null) {
                    try {
                        parameterSpec = algorithmParameters.getParameterSpec(cls);
                        break;
                    } catch (Exception unused) {
                        continue;
                    }
                }
                i2++;
            }
            if (parameterSpec == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        }
        engineInit(i, key, parameterSpec, secureRandom);
        this.engineParams = algorithmParameters;
    }

    @Override // org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineInit(int i, Key key, SecureRandom secureRandom) throws NoSuchMethodException, InvalidKeyException, SecurityException {
        try {
            engineInit(i, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e) {
            throw new InvalidKeyException(e.getMessage());
        }
    }
}
