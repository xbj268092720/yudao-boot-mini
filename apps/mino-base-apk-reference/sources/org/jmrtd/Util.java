package org.jmrtd;

import com.alipay.sdk.m.p.a;
import com.eidlink.idocr.e.d1;
import com.eidlink.idocr.e.e1;
import com.eidlink.idocr.e.f9;
import com.eidlink.idocr.e.g9;
import com.eidlink.idocr.e.h1;
import com.eidlink.idocr.e.i9;
import com.eidlink.idocr.e.j9;
import com.eidlink.idocr.e.l5;
import com.eidlink.idocr.e.la;
import com.eidlink.idocr.e.m1;
import com.eidlink.idocr.e.ma;
import com.eidlink.idocr.e.n1;
import com.eidlink.idocr.e.oa;
import com.eidlink.idocr.e.p5;
import com.eidlink.idocr.e.pa;
import com.eidlink.idocr.e.t4;
import com.eidlink.idocr.e.t5;
import com.eidlink.idocr.e.u5;
import com.eidlink.idocr.e.ua;
import com.eidlink.idocr.e.va;
import com.eidlink.idocr.e.x5;
import com.eidlink.idocr.e.xa;
import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.tlv.TLVInputStream;
import net.sf.scuba.tlv.TLVUtil;
import org.jmrtd.lds.SecurityInfo;
import org.jmrtd.lds.icao.MRZInfo;

/* loaded from: classes3.dex */
public final class Util {
    public static final int ENC_MODE = 1;
    public static final int MAC_MODE = 2;
    public static final int PACE_MODE = 3;
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public static final Provider BC_PROVIDER = new ma();

    public static ECPoint add(ECPoint eCPoint, ECPoint eCPoint2, ECParameterSpec eCParameterSpec) {
        return fromBouncyCastleECPoint(toBouncyCastleECPoint(eCPoint, eCParameterSpec).a(toBouncyCastleECPoint(eCPoint2, eCParameterSpec)));
    }

    public static byte[] alignKeyDataToSize(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        int length = bArr.length < i ? bArr.length : i;
        System.arraycopy(bArr, bArr.length - length, bArr2, i - length, length);
        return bArr2;
    }

    public static BigInteger computeAffineY(BigInteger bigInteger, ECParameterSpec eCParameterSpec) {
        ua bouncyCastleECCurve = toBouncyCastleECCurve(eCParameterSpec);
        va vaVarD = bouncyCastleECCurve.d();
        va vaVarE = bouncyCastleECCurve.e();
        va vaVarA = bouncyCastleECCurve.a(bigInteger);
        return vaVarA.c(vaVarA).a(vaVarD).c(vaVarA).a(vaVarE).i().l();
    }

    public static byte[] computeKeySeed(String str, String str2, String str3, String str4, boolean z) {
        return computeKeySeed(str + MRZInfo.checkDigit(str) + str2 + MRZInfo.checkDigit(str2) + str3 + MRZInfo.checkDigit(str3), str4, z);
    }

    public static SecretKey deriveKey(byte[] bArr, int i) {
        return deriveKey(bArr, "DESede", 128, i);
    }

    public static byte[] ecPoint2OS(ECPoint eCPoint) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BigInteger affineX = eCPoint.getAffineX();
        BigInteger affineY = eCPoint.getAffineY();
        try {
            byteArrayOutputStream.write(4);
            byteArrayOutputStream.write(i2os(affineX));
            byteArrayOutputStream.write(i2os(affineY));
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Exception", e);
        }
    }

    public static ECPoint fromBouncyCastleECPoint(xa xaVar) {
        xa xaVarP = xaVar.p();
        if (!xaVarP.n()) {
            LOGGER.warning("point not valid");
        }
        return new ECPoint(xaVarP.b().l(), xaVarP.c().l());
    }

    public static Provider getBouncyCastleProvider() {
        return BC_PROVIDER;
    }

    public static byte[] getBytes(String str) {
        byte[] bytes = str.getBytes();
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
            return bytes;
        }
    }

    public static CertificateFactory getCertificateFactory(String str) {
        try {
            return CertificateFactory.getInstance(str);
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Certificate Factory, falling aar_back ot explicit BC", (Throwable) e);
            return CertificateFactory.getInstance(str, BC_PROVIDER);
        }
    }

    public static Cipher getCipher(String str) {
        try {
            return Cipher.getInstance(str);
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this cipher, falling aar_back to explicit BC", (Throwable) e);
            return Cipher.getInstance(str, BC_PROVIDER);
        }
    }

    public static String getCurveName(ECParameterSpec eCParameterSpec) {
        pa namedCurveSpec = toNamedCurveSpec(eCParameterSpec);
        if (namedCurveSpec == null) {
            return null;
        }
        return namedCurveSpec.a();
    }

    public static String getDetailedPrivateKeyAlgorithm(PrivateKey privateKey) {
        String curveName;
        if (privateKey == null) {
            return "null";
        }
        String algorithm = privateKey.getAlgorithm();
        return privateKey instanceof RSAPrivateKey ? algorithm + " [" + ((RSAPrivateKey) privateKey).getModulus().bitLength() + " bit]" : (!(privateKey instanceof ECPrivateKey) || (curveName = getCurveName(((ECPrivateKey) privateKey).getParams())) == null) ? algorithm : algorithm + " [" + curveName + "]";
    }

    public static String getDetailedPublicKeyAlgorithm(PublicKey publicKey) {
        if (publicKey == null) {
            return "null";
        }
        String algorithm = publicKey.getAlgorithm();
        if (publicKey instanceof RSAPublicKey) {
            return algorithm + " [" + ((RSAPublicKey) publicKey).getModulus().bitLength() + " bit]";
        }
        if (publicKey instanceof ECPublicKey) {
            String curveName = getCurveName(((ECPublicKey) publicKey).getParams());
            return curveName != null ? algorithm + " [" + curveName + "]" : algorithm;
        }
        if (!(publicKey instanceof DHPublicKey)) {
            return algorithm;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
        dHPublicKey.getY();
        DHParameterSpec params = dHPublicKey.getParams();
        return algorithm + " [p.length = " + params.getP().bitLength() + ", g.length = " + params.getG().bitLength() + ", l = " + params.getL() + "]";
    }

    public static KeyAgreement getKeyAgreement(String str) {
        try {
            return KeyAgreement.getInstance(str);
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Key Agreement, falling aar_back to explicit BC", (Throwable) e);
            return KeyAgreement.getInstance(str, BC_PROVIDER);
        }
    }

    public static KeyPairGenerator getKeyPairGenerator(String str) {
        try {
            return KeyPairGenerator.getInstance(str);
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Key Pair Generator, falling aar_back to explicit BC", (Throwable) e);
            return KeyPairGenerator.getInstance(str, BC_PROVIDER);
        }
    }

    public static Mac getMac(String str) {
        try {
            return Mac.getInstance(str);
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Mac, falling aar_back to explicit BC", (Throwable) e);
            return Mac.getInstance(str, BC_PROVIDER);
        }
    }

    public static MessageDigest getMessageDigest(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Message Digest, falling aar_back to explicit BC", (Throwable) e);
            return MessageDigest.getInstance(str, BC_PROVIDER);
        }
    }

    public static BigInteger getPrime(AlgorithmParameterSpec algorithmParameterSpec) {
        if (algorithmParameterSpec == null) {
            throw new IllegalArgumentException("Parameters null");
        }
        if (algorithmParameterSpec instanceof DHParameterSpec) {
            return ((DHParameterSpec) algorithmParameterSpec).getP();
        }
        if (!(algorithmParameterSpec instanceof ECParameterSpec)) {
            throw new IllegalArgumentException("Unsupported agreement algorithm, was expecting DHParameterSpec or ECParameterSpec, found " + algorithmParameterSpec.getClass().getCanonicalName());
        }
        ECField field = ((ECParameterSpec) algorithmParameterSpec).getCurve().getField();
        if (field instanceof ECFieldFp) {
            return ((ECFieldFp) field).getP();
        }
        throw new IllegalStateException("Was expecting prime field of type ECFieldFp, found " + field.getClass().getCanonicalName());
    }

    public static PublicKey getPublicKey(String str, KeySpec keySpec) {
        try {
            return KeyFactory.getInstance(str).generatePublic(keySpec);
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Key Factory or Public Key, falling aar_back to explicit BC", (Throwable) e);
            return KeyFactory.getInstance(str, BC_PROVIDER).generatePublic(keySpec);
        }
    }

    public static byte[] getRawECDSASignature(byte[] bArr, int i) throws IOException {
        d1 d1Var = new d1(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Enumeration enumerationJ = ((n1) d1Var.d()).j();
            while (enumerationJ.hasMoreElements()) {
                byteArrayOutputStream.write(alignKeyDataToSize(((e1) enumerationJ.nextElement()).k().toByteArray(), i));
            }
            byteArrayOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } finally {
            d1Var.close();
            byteArrayOutputStream.close();
        }
    }

    public static Signature getSignature(String str) {
        try {
            return Signature.getInstance(str);
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Signature, falling aar_back to explicit BC", (Throwable) e);
            return Signature.getInstance(str, BC_PROVIDER);
        }
    }

    public static byte[] i2os(BigInteger bigInteger, int i) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(256L);
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            BigInteger bigIntegerMod = bigInteger.mod(bigIntegerValueOf);
            bigInteger = bigInteger.divide(bigIntegerValueOf);
            bArr[(i - 1) - i2] = (byte) bigIntegerMod.intValue();
        }
        return bArr;
    }

    public static String inferDigestAlgorithmFromCipherAlgorithmForKeyDerivation(String str, int i) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if ("DESede".equals(str) || "AES-128".equals(str)) {
            return "SHA-1";
        }
        if ("AES".equals(str) && i == 128) {
            return "SHA-1";
        }
        if ("AES-256".equals(str) || "AES-192".equals(str)) {
            return "SHA-256";
        }
        if ("AES".equals(str) && (i == 192 || i == 256)) {
            return "SHA-256";
        }
        throw new IllegalArgumentException("Unsupported cipher algorithm or key length \"" + str + "\", " + i);
    }

    public static String inferDigestAlgorithmFromSignatureAlgorithm(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        String upperCase = str.toUpperCase();
        String str2 = upperCase.contains("WITH") ? upperCase.split("WITH")[0] : null;
        return "SHA1".equalsIgnoreCase(str2) ? "SHA-1" : "SHA224".equalsIgnoreCase(str2) ? "SHA-224" : "SHA256".equalsIgnoreCase(str2) ? "SHA-256" : "SHA384".equalsIgnoreCase(str2) ? "SHA-384" : "SHA512".equalsIgnoreCase(str2) ? "SHA-512" : str2;
    }

    public static String inferKeyAgreementAlgorithm(PublicKey publicKey) {
        if (publicKey instanceof ECPublicKey) {
            return "ECDH";
        }
        if (publicKey instanceof DHPublicKey) {
            return "DH";
        }
        throw new IllegalArgumentException("Unsupported public key: " + publicKey);
    }

    public static String inferProtocolIdentifier(PublicKey publicKey) {
        String algorithm = publicKey.getAlgorithm();
        if ("EC".equals(algorithm) || "ECDH".equals(algorithm)) {
            return SecurityInfo.ID_PK_ECDH;
        }
        if ("DH".equals(algorithm)) {
            return SecurityInfo.ID_PK_DH;
        }
        throw new IllegalArgumentException("Wrong key type. Was expecting ECDH or DH public key.");
    }

    public static boolean isValid(ECPoint eCPoint, ECParameterSpec eCParameterSpec) {
        return toBouncyCastleECPoint(eCPoint, eCParameterSpec).n();
    }

    public static ECPoint multiply(BigInteger bigInteger, ECPoint eCPoint, ECParameterSpec eCParameterSpec) {
        return fromBouncyCastleECPoint(toBouncyCastleECPoint(eCPoint, eCParameterSpec).a(bigInteger));
    }

    public static ECPoint normalize(ECPoint eCPoint, ECParameterSpec eCParameterSpec) {
        return fromBouncyCastleECPoint(toBouncyCastleECPoint(eCPoint, eCParameterSpec).p());
    }

    public static ECPoint os2ECPoint(byte[] bArr) {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        try {
            try {
                if (dataInputStream.read() != 4) {
                    throw new IllegalArgumentException("Expected encoded ECPoint to start with 0x04");
                }
                int length = (bArr.length - 1) / 2;
                byte[] bArr2 = new byte[length];
                byte[] bArr3 = new byte[length];
                dataInputStream.readFully(bArr2);
                dataInputStream.readFully(bArr3);
                dataInputStream.close();
                return new ECPoint(os2i(bArr2), os2i(bArr3));
            } catch (IOException e) {
                throw new IllegalArgumentException("Exception", e);
            }
        } finally {
            try {
                dataInputStream.close();
            } catch (IOException e2) {
                LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e2);
            }
        }
    }

    public static BigInteger os2fe(byte[] bArr, BigInteger bigInteger) {
        return os2i(bArr).mod(bigInteger);
    }

    public static BigInteger os2i(byte[] bArr) {
        if (bArr != null) {
            return os2i(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException();
    }

    public static byte[] pad(byte[] bArr, int i) {
        return pad(bArr, 0, bArr.length, i);
    }

    public static PublicKey reconstructPublicKey(PublicKey publicKey) {
        if (!(publicKey instanceof ECPublicKey)) {
            return publicKey;
        }
        try {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            return KeyFactory.getInstance("EC", BC_PROVIDER).generatePublic(new ECPublicKeySpec(eCPublicKey.getW(), toExplicitECParameterSpec(eCPublicKey.getParams())));
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Could not make public key param spec explicit", (Throwable) e);
            return publicKey;
        }
    }

    public static byte[] recoverMessage(int i, byte[] bArr) {
        int i2;
        if (bArr == null || bArr.length < 1) {
            throw new IllegalArgumentException("Plaintext is too short to recover message");
        }
        if (((bArr[bArr.length - 1] & 15) ^ 12) != 0) {
            throw new NumberFormatException("Could not get M1, malformed trailer");
        }
        if (((bArr[bArr.length - 1] & UnsignedBytes.MAX_VALUE) ^ 188) == 0) {
            i2 = 1;
        } else {
            if (((bArr[bArr.length - 1] & UnsignedBytes.MAX_VALUE) ^ 204) != 0) {
                throw new NumberFormatException("Not an ISO 9796-2 scheme 2 signature trailer");
            }
            i2 = 2;
        }
        byte b = bArr[0];
        if (((b & ISO7816.INS_GET_RESPONSE) ^ 64) != 0) {
            throw new NumberFormatException("Could not get M1");
        }
        if ((b & 32) == 0) {
            throw new NumberFormatException("Could not get M1, first byte indicates partial recovery not enabled: " + Integer.toHexString(bArr[0]));
        }
        int i3 = 0;
        while (i3 < bArr.length && ((bArr[i3] & 15) ^ 10) != 0) {
            i3++;
        }
        int i4 = i3 + 1;
        int length = ((bArr.length - i2) - i) - i4;
        if (length <= 0) {
            throw new NumberFormatException("Could not get M1");
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        return bArr2;
    }

    public static ua toBouncyCastleECCurve(ECParameterSpec eCParameterSpec) {
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECField field = curve.getField();
        if (!(field instanceof ECFieldFp)) {
            throw new IllegalArgumentException("Only prime field supported (for now), found " + field.getClass().getCanonicalName());
        }
        int cofactor = eCParameterSpec.getCofactor();
        return new ua.e(getPrime(eCParameterSpec), curve.getA(), curve.getB(), eCParameterSpec.getOrder(), BigInteger.valueOf(cofactor));
    }

    public static xa toBouncyCastleECPoint(ECPoint eCPoint, ECParameterSpec eCParameterSpec) {
        return toBouncyCastleECCurve(eCParameterSpec).a(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    public static g9 toBouncyECDomainParameters(ECParameterSpec eCParameterSpec) {
        return new g9(toBouncyCastleECCurve(eCParameterSpec), toBouncyCastleECPoint(eCParameterSpec.getGenerator(), eCParameterSpec), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed());
    }

    public static i9 toBouncyECPrivateKeyParameters(ECPrivateKey eCPrivateKey) {
        return new i9(eCPrivateKey.getS(), toBouncyECDomainParameters(eCPrivateKey.getParams()));
    }

    public static j9 toBouncyECPublicKeyParameters(ECPublicKey eCPublicKey) {
        ECParameterSpec params = eCPublicKey.getParams();
        return new j9(toBouncyCastleECPoint(eCPublicKey.getW(), params), toBouncyECDomainParameters(params));
    }

    public static pa toECNamedCurveSpec(oa oaVar) {
        return new pa(oaVar.f(), oaVar.a(), oaVar.b(), oaVar.d(), oaVar.c(), oaVar.e());
    }

    public static DHParameterSpec toExplicitDHParameterSpec(f9 f9Var) {
        f9Var.a();
        throw null;
    }

    public static ECParameterSpec toExplicitECParameterSpec(oa oaVar) {
        return toExplicitECParameterSpec(toECNamedCurveSpec(oaVar));
    }

    public static pa toNamedCurveSpec(ECParameterSpec eCParameterSpec) {
        if (eCParameterSpec == null) {
            return null;
        }
        if (eCParameterSpec instanceof pa) {
            return (pa) eCParameterSpec;
        }
        ArrayList<String> list = Collections.list(t5.a());
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.size() == 1 ? (pa) arrayList.get(0) : (pa) arrayList.get(0);
    }

    public static byte[] toOIDBytes(String str) {
        try {
            TLVInputStream tLVInputStream = new TLVInputStream(new ByteArrayInputStream(new h1(str).e()));
            try {
                tLVInputStream.readTag();
                tLVInputStream.readLength();
                byte[] value = tLVInputStream.readValue();
                tLVInputStream.close();
                return TLVUtil.wrapDO(128, value);
            } catch (Throwable th) {
                tLVInputStream.close();
                throw th;
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Illegal OID: \"" + str, e);
        }
    }

    public static PublicKey toPublicKey(p5 p5Var) {
        try {
            try {
                X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(p5Var.a("DER"));
                try {
                    return KeyFactory.getInstance("DH").generatePublic(x509EncodedKeySpec);
                } catch (GeneralSecurityException e) {
                    LOGGER.log(Level.FINE, "Not DH public key? Fine, let's try EC public key", (Throwable) e);
                    return KeyFactory.getInstance("EC", BC_PROVIDER).generatePublic(x509EncodedKeySpec);
                }
            } catch (Exception e2) {
                LOGGER.log(Level.WARNING, "Exception", (Throwable) e2);
                return null;
            }
        } catch (GeneralSecurityException e3) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e3);
            return null;
        }
    }

    public static p5 toSubjectPublicKeyInfo(PublicKey publicKey) throws IOException {
        try {
            String algorithm = publicKey.getAlgorithm();
            if (!"EC".equals(algorithm) && !"ECDH".equals(algorithm) && !(publicKey instanceof ECPublicKey)) {
                if (!"DH".equals(algorithm) && !(publicKey instanceof DHPublicKey)) {
                    throw new IllegalArgumentException("Unrecognized key type, found " + publicKey.getAlgorithm() + ", should be DH or ECDH");
                }
                try {
                    l5 l5VarF = p5.a(new d1(publicKey.getEncoded()).d()).f();
                    DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
                    DHParameterSpec params = dHPublicKey.getParams();
                    return new p5(new l5(l5VarF.f(), new t4(params.getP(), params.getG(), params.getL()).b()), new e1(dHPublicKey.getY()));
                } finally {
                }
            }
            try {
                p5 p5VarA = p5.a(new d1(publicKey.getEncoded()).d());
                l5 l5VarF2 = p5VarA.f();
                String strK = l5VarF2.f().k();
                if (!SecurityInfo.ID_EC_PUBLIC_KEY.equals(strK)) {
                    throw new IllegalStateException("Was expecting id-ecPublicKey (" + SecurityInfo.ID_EC_PUBLIC_KEY_TYPE + "), found " + strK);
                }
                m1 m1VarB = l5VarF2.g().b();
                if (!(m1VarB instanceof h1)) {
                    return p5VarA;
                }
                h1 h1Var = (h1) m1VarB;
                x5 x5VarA = u5.a(h1Var);
                if (x5VarA == null) {
                    throw new IllegalStateException("Could not find X9.62 named curve for OID " + h1Var.k());
                }
                xa xaVarG = x5VarA.g();
                return !(publicKey instanceof la) ? p5VarA : new p5(new l5(p5VarA.f().f(), new x5(x5VarA.f(), xaVarG.e().a(xaVarG.b().l(), xaVarG.c().l()), x5VarA.i(), x5VarA.h(), x5VarA.j()).b()), ((la) publicKey).a().a(false));
            } finally {
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
            return null;
        }
        LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
        return null;
    }

    public static byte[] unpad(byte[] bArr) throws BadPaddingException {
        int length = bArr.length - 1;
        while (length >= 0 && bArr[length] == 0) {
            length--;
        }
        if ((bArr[length] & UnsignedBytes.MAX_VALUE) != 128) {
            throw new BadPaddingException("Expected constant 0x80, found 0x" + Integer.toHexString(bArr[length] & UnsignedBytes.MAX_VALUE));
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public static SecretKey deriveKey(byte[] bArr, String str, int i, int i2) {
        return deriveKey(bArr, str, i, null, i2);
    }

    public static byte[] pad(byte[] bArr, int i, int i2, int i3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr, i, i2);
        byteArrayOutputStream.write(a.g);
        while (byteArrayOutputStream.size() % i3 != 0) {
            byteArrayOutputStream.write(0);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static ECParameterSpec toExplicitECParameterSpec(ECParameterSpec eCParameterSpec) {
        try {
            ECPoint generator = eCParameterSpec.getGenerator();
            BigInteger order = eCParameterSpec.getOrder();
            int cofactor = eCParameterSpec.getCofactor();
            EllipticCurve curve = eCParameterSpec.getCurve();
            BigInteger a = curve.getA();
            BigInteger b = curve.getB();
            ECField field = curve.getField();
            if (field instanceof ECFieldFp) {
                return new ECParameterSpec(new EllipticCurve(new ECFieldFp(((ECFieldFp) field).getP()), a, b), generator, order, cofactor);
            }
            if (field instanceof ECFieldF2m) {
                return new ECParameterSpec(new EllipticCurve(new ECFieldF2m(((ECFieldF2m) field).getM()), a, b), generator, order, cofactor);
            }
            LOGGER.warning("Could not make named EC param spec explicit");
            return eCParameterSpec;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Could not make named EC param spec explicit", (Throwable) e);
            return eCParameterSpec;
        }
    }

    public static byte[] computeKeySeed(String str, String str2, boolean z) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        messageDigest.update(getBytes(str));
        byte[] bArrDigest = messageDigest.digest();
        if (!z) {
            return bArrDigest;
        }
        byte[] bArr = new byte[16];
        System.arraycopy(bArrDigest, 0, bArr, 0, 16);
        return bArr;
    }

    public static SecretKey deriveKey(byte[] bArr, String str, int i, byte[] bArr2, int i2) {
        return deriveKey(bArr, str, i, bArr2, i2, (byte) 0);
    }

    public static BigInteger os2i(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            BigInteger bigIntegerAdd = BigInteger.ZERO;
            BigInteger bigIntegerValueOf = BigInteger.valueOf(256L);
            for (int i3 = i; i3 < i + i2; i3++) {
                bigIntegerAdd = bigIntegerAdd.multiply(bigIntegerValueOf).add(BigInteger.valueOf(bArr[i3] & UnsignedBytes.MAX_VALUE));
            }
            return bigIntegerAdd;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SecretKey deriveKey(byte[] bArr, String str, int i, byte[] bArr2, int i2, byte b) {
        byte[] bArr3;
        byte[] bArr4;
        MessageDigest messageDigest = getMessageDigest(inferDigestAlgorithmFromCipherAlgorithmForKeyDerivation(str, i));
        messageDigest.reset();
        messageDigest.update(bArr);
        if (bArr2 != null) {
            messageDigest.update(bArr2);
        }
        messageDigest.update(new byte[]{0, 0, 0, (byte) i2});
        byte[] bArrDigest = messageDigest.digest();
        if (!"DESede".equalsIgnoreCase(str) && !"3DES".equalsIgnoreCase(str)) {
            if (!"AES".equalsIgnoreCase(str) && !str.startsWith("AES")) {
                bArr4 = null;
            } else if (i == 128) {
                bArr3 = new byte[16];
                System.arraycopy(bArrDigest, 0, bArr3, 0, 16);
            } else if (i == 192) {
                bArr3 = new byte[24];
                System.arraycopy(bArrDigest, 0, bArr3, 0, 24);
            } else if (i == 256) {
                byte[] bArr5 = new byte[32];
                System.arraycopy(bArrDigest, 0, bArr5, 0, 32);
                bArr4 = bArr5;
            } else {
                throw new IllegalArgumentException("KDF can only use AES with 128-bit, 192-bit key or 256-bit length, found: " + i + "-bit key length");
            }
            return b != 0 ? new SecretKeySpec(bArr4, str) : new PACESecretKeySpec(bArr4, str, b);
        }
        if (i != 112 && i != 128) {
            throw new IllegalArgumentException("KDF can only use DESede with 128-bit key length");
        }
        bArr3 = new byte[24];
        System.arraycopy(bArrDigest, 0, bArr3, 0, 8);
        System.arraycopy(bArrDigest, 8, bArr3, 8, 8);
        System.arraycopy(bArrDigest, 0, bArr3, 16, 8);
        bArr4 = bArr3;
        if (b != 0) {
        }
    }

    public static Cipher getCipher(String str, int i, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance(str);
            cipher.init(i, key);
            return cipher;
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Cipher, falling aar_back to explicit BC", (Throwable) e);
            Cipher cipher2 = Cipher.getInstance(str, BC_PROVIDER);
            cipher2.init(i, key);
            return cipher2;
        }
    }

    public static Mac getMac(String str, Key key) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(key);
            return mac;
        } catch (Exception e) {
            LOGGER.log(Level.FINE, "Default provider could not provide this Mac, falling aar_back to explicit BC", (Throwable) e);
            Mac mac2 = Mac.getInstance(str, BC_PROVIDER);
            mac2.init(key);
            return mac2;
        }
    }

    public static byte[] i2os(BigInteger bigInteger) {
        int length = bigInteger.toString(16).length();
        if (length % 2 != 0) {
            length++;
        }
        return i2os(bigInteger, length / 2);
    }
}
