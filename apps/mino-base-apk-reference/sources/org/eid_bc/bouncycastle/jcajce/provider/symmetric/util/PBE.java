package org.eid_bc.bouncycastle.jcajce.provider.symmetric.util;

import com.eidlink.idocr.e.d7;
import com.eidlink.idocr.e.e9;
import com.eidlink.idocr.e.f7;
import com.eidlink.idocr.e.h6;
import com.eidlink.idocr.e.k9;
import com.eidlink.idocr.e.l9;
import com.eidlink.idocr.e.n7;
import com.eidlink.idocr.e.p6;
import com.eidlink.idocr.e.s7;
import com.eidlink.idocr.e.s9;
import com.eidlink.idocr.e.t7;
import com.eidlink.idocr.e.u7;
import com.eidlink.idocr.e.v7;
import com.eidlink.idocr.e.z6;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

/* loaded from: classes3.dex */
public interface PBE {
    public static final int GOST3411 = 6;
    public static final int MD2 = 5;
    public static final int MD5 = 0;
    public static final int OPENSSL = 3;
    public static final int PKCS12 = 2;
    public static final int PKCS5S1 = 0;
    public static final int PKCS5S1_UTF8 = 4;
    public static final int PKCS5S2 = 1;
    public static final int PKCS5S2_UTF8 = 5;
    public static final int RIPEMD160 = 2;
    public static final int SHA1 = 1;
    public static final int SHA224 = 7;
    public static final int SHA256 = 4;
    public static final int SHA384 = 8;
    public static final int SHA3_224 = 10;
    public static final int SHA3_256 = 11;
    public static final int SHA3_384 = 12;
    public static final int SHA3_512 = 13;
    public static final int SHA512 = 9;
    public static final int TIGER = 3;

    public static class Util {
        public static byte[] convertPassword(int i, PBEKeySpec pBEKeySpec) {
            return i == 2 ? p6.a(pBEKeySpec.getPassword()) : (i == 5 || i == 4) ? p6.c(pBEKeySpec.getPassword()) : p6.b(pBEKeySpec.getPassword());
        }

        public static p6 makePBEGenerator(int i, int i2) {
            if (i == 0 || i == 4) {
                if (i2 == 0) {
                    return new u7(s9.a());
                }
                if (i2 == 1) {
                    return new u7(s9.b());
                }
                if (i2 == 5) {
                    return new u7(new d7());
                }
                throw new IllegalStateException("PKCS5 scheme 1 only supports MD2, MD5 and SHA1.");
            }
            if (i != 1 && i != 5) {
                if (i != 2) {
                    return new s7();
                }
                switch (i2) {
                    case 0:
                        return new t7(s9.a());
                    case 1:
                        return new t7(s9.b());
                    case 2:
                        return new t7(new f7());
                    case 3:
                        return new t7(new n7());
                    case 4:
                        return new t7(s9.d());
                    case 5:
                        return new t7(new d7());
                    case 6:
                        return new t7(new z6());
                    case 7:
                        return new t7(s9.c());
                    case 8:
                        return new t7(s9.e());
                    case 9:
                        return new t7(s9.j());
                    default:
                        throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                }
            }
            switch (i2) {
                case 0:
                    return new v7(s9.a());
                case 1:
                    return new v7(s9.b());
                case 2:
                    return new v7(new f7());
                case 3:
                    return new v7(new n7());
                case 4:
                    return new v7(s9.d());
                case 5:
                    return new v7(new d7());
                case 6:
                    return new v7(new z6());
                case 7:
                    return new v7(s9.c());
                case 8:
                    return new v7(s9.e());
                case 9:
                    return new v7(s9.j());
                case 10:
                    return new v7(s9.f());
                case 11:
                    return new v7(s9.g());
                case 12:
                    return new v7(s9.h());
                case 13:
                    return new v7(s9.i());
                default:
                    throw new IllegalStateException("unknown digest scheme for PBE PKCS5S2 encryption.");
            }
        }

        public static h6 makePBEMacParameters(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            p6 p6VarMakePBEGenerator = makePBEGenerator(bCPBEKey.getType(), bCPBEKey.getDigest());
            p6VarMakePBEGenerator.a(bCPBEKey.getEncoded(), pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            return p6VarMakePBEGenerator.a(bCPBEKey.getKeySize());
        }

        public static h6 makePBEParameters(byte[] bArr, int i, int i2, int i3, int i4, AlgorithmParameterSpec algorithmParameterSpec, String str) throws InvalidAlgorithmParameterException {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new InvalidAlgorithmParameterException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            p6 p6VarMakePBEGenerator = makePBEGenerator(i, i2);
            p6VarMakePBEGenerator.a(bArr, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            h6 h6VarA = i4 != 0 ? p6VarMakePBEGenerator.a(i3, i4) : p6VarMakePBEGenerator.b(i3);
            if (str.startsWith("DES")) {
                if (h6VarA instanceof l9) {
                    e9.a(((k9) ((l9) h6VarA).b()).a());
                } else {
                    e9.a(((k9) h6VarA).a());
                }
            }
            return h6VarA;
        }

        public static h6 makePBEMacParameters(PBEKeySpec pBEKeySpec, int i, int i2, int i3) {
            p6 p6VarMakePBEGenerator = makePBEGenerator(i, i2);
            byte[] bArrConvertPassword = convertPassword(i, pBEKeySpec);
            p6VarMakePBEGenerator.a(bArrConvertPassword, pBEKeySpec.getSalt(), pBEKeySpec.getIterationCount());
            h6 h6VarA = p6VarMakePBEGenerator.a(i3);
            for (int i4 = 0; i4 != bArrConvertPassword.length; i4++) {
                bArrConvertPassword[i4] = 0;
            }
            return h6VarA;
        }

        public static h6 makePBEMacParameters(SecretKey secretKey, int i, int i2, int i3, PBEParameterSpec pBEParameterSpec) {
            p6 p6VarMakePBEGenerator = makePBEGenerator(i, i2);
            byte[] encoded = secretKey.getEncoded();
            p6VarMakePBEGenerator.a(secretKey.getEncoded(), pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            h6 h6VarA = p6VarMakePBEGenerator.a(i3);
            for (int i4 = 0; i4 != encoded.length; i4++) {
                encoded[i4] = 0;
            }
            return h6VarA;
        }

        public static h6 makePBEParameters(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec, String str) {
            h6 h6VarB;
            if (algorithmParameterSpec != null && (algorithmParameterSpec instanceof PBEParameterSpec)) {
                PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
                p6 p6VarMakePBEGenerator = makePBEGenerator(bCPBEKey.getType(), bCPBEKey.getDigest());
                byte[] encoded = bCPBEKey.getEncoded();
                if (bCPBEKey.shouldTryWrongPKCS12()) {
                    encoded = new byte[2];
                }
                p6VarMakePBEGenerator.a(encoded, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
                if (bCPBEKey.getIvSize() != 0) {
                    h6VarB = p6VarMakePBEGenerator.a(bCPBEKey.getKeySize(), bCPBEKey.getIvSize());
                } else {
                    h6VarB = p6VarMakePBEGenerator.b(bCPBEKey.getKeySize());
                }
                if (str.startsWith("DES")) {
                    if (h6VarB instanceof l9) {
                        e9.a(((k9) ((l9) h6VarB).b()).a());
                    } else {
                        e9.a(((k9) h6VarB).a());
                    }
                }
                return h6VarB;
            }
            throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
        }

        public static h6 makePBEParameters(PBEKeySpec pBEKeySpec, int i, int i2, int i3, int i4) {
            h6 h6VarB;
            p6 p6VarMakePBEGenerator = makePBEGenerator(i, i2);
            byte[] bArrConvertPassword = convertPassword(i, pBEKeySpec);
            p6VarMakePBEGenerator.a(bArrConvertPassword, pBEKeySpec.getSalt(), pBEKeySpec.getIterationCount());
            if (i4 != 0) {
                h6VarB = p6VarMakePBEGenerator.a(i3, i4);
            } else {
                h6VarB = p6VarMakePBEGenerator.b(i3);
            }
            for (int i5 = 0; i5 != bArrConvertPassword.length; i5++) {
                bArrConvertPassword[i5] = 0;
            }
            return h6VarB;
        }
    }
}
