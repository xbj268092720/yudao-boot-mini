package org.jmrtd.protocol;

import com.eidlink.idocr.e.h1;
import com.eidlink.idocr.e.xa;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import net.sf.scuba.tlv.TLVInputStream;
import net.sf.scuba.tlv.TLVOutputStream;
import net.sf.scuba.tlv.TLVUtil;
import net.sf.scuba.util.Hex;
import org.jmrtd.APDULevelPACECapable;
import org.jmrtd.AccessKeySpec;
import org.jmrtd.BACKeySpec;
import org.jmrtd.PACEException;
import org.jmrtd.PACEKeySpec;
import org.jmrtd.PACESecretKeySpec;
import org.jmrtd.Util;
import org.jmrtd.lds.CVCAFile;
import org.jmrtd.lds.PACEInfo;

/* loaded from: classes3.dex */
public class PACEProtocol {
    public int maxTranceiveLength;
    public Random random = new SecureRandom();
    public APDULevelPACECapable service;
    public boolean shouldCheckMAC;
    public SecureMessagingWrapper wrapper;
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public static final Provider BC_PROVIDER = Util.getBouncyCastleProvider();
    public static final byte[] IV_FOR_PACE_CAM_DECRYPTION = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public static final byte[] C0_LENGTH_128 = {-90, 104, -119, ISO7816.INS_PSO, 124, 65, -29, ISO7816.INS_GET_DATA, 115, -97, SignedBytes.MAX_POWER_OF_TWO, ISO7816.INS_READ_BINARY, 87, ISO7816.INS_LOAD_KEY_FILE, 89, 4};
    public static final byte[] C1_LENGTH_128 = {-92, -31, 54, -84, 114, 95, 115, ISOFileInfo.SECURITY_ATTR_EXP, 1, -63, -10, 2, Ascii.ETB, -63, -120, -83};
    public static final byte[] C0_LENGTH_256 = {-44, 99, ISO7816.INS_UPDATE_BINARY, 82, ISO7816.INS_DECREASE_STAMPED, Ascii.DC2, 78, -9, -119, ISO7816.INS_MANAGE_CHANNEL, 84, -104, 109, ISO7816.INS_GET_DATA, 10, Ascii.ETB, 78, 40, -33, 117, ISOFileInfo.SECURITY_ATTR_COMPACT, -70, ISOFileInfo.A0, 63, ISO7816.INS_CHANGE_CHV, 6, Ascii.SYN, 65, 77, 90, Ascii.SYN, 118};
    public static final byte[] C1_LENGTH_256 = {84, -67, 114, 85, -16, -86, -8, 49, -66, -61, CVCAFile.CAR_TAG, 63, -49, 57, ISO7816.INS_UPDATE_BINARY, -101, 108, -65, 6, 102, 119, ISO7816.INS_WRITE_BINARY, -6, -82, 90, -83, -39, -99, -8, -27, 53, Ascii.ETB};

    public PACEProtocol(APDULevelPACECapable aPDULevelPACECapable, SecureMessagingWrapper secureMessagingWrapper, int i, boolean z) {
        this.service = aPDULevelPACECapable;
        this.wrapper = secureMessagingWrapper;
        this.maxTranceiveLength = i;
        this.shouldCheckMAC = z;
    }

    private void checkConsistency(String str, String str2, String str3, int i, AlgorithmParameterSpec algorithmParameterSpec) {
        if (str == null) {
            throw new IllegalArgumentException("Unknown agreement algorithm");
        }
        if (!"ECDH".equalsIgnoreCase(str) && !"DH".equalsIgnoreCase(str)) {
            throw new IllegalArgumentException("Unsupported agreement algorithm, expected ECDH or DH, found \"" + str + "\"");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("Unknown cipher algorithm");
        }
        if (!"DESede".equalsIgnoreCase(str2) && !"AES".equalsIgnoreCase(str2)) {
            throw new IllegalArgumentException("Unsupported cipher algorithm, expected DESede or AES, found \"" + str2 + "\"");
        }
        if (!"SHA-1".equalsIgnoreCase(str3) && !"SHA1".equalsIgnoreCase(str3) && !"SHA-256".equalsIgnoreCase(str3) && !"SHA256".equalsIgnoreCase(str3)) {
            throw new IllegalArgumentException("Unsupported cipher algorithm, expected DESede or AES, found \"" + str3 + "\"");
        }
        if (i != 128 && i != 192 && i != 256) {
            throw new IllegalArgumentException("Unsupported key length, expected 128, 192, or 256, found " + i);
        }
        if ("ECDH".equalsIgnoreCase(str) && !(algorithmParameterSpec instanceof ECParameterSpec)) {
            throw new IllegalArgumentException("Expected ECParameterSpec for agreement algorithm \"" + str + "\", found " + algorithmParameterSpec.getClass().getCanonicalName());
        }
        if ("DH".equalsIgnoreCase(str) && !(algorithmParameterSpec instanceof DHParameterSpec)) {
            throw new IllegalArgumentException("Expected DHParameterSpec for agreement algorithm \"" + str + "\", found " + algorithmParameterSpec.getClass().getCanonicalName());
        }
    }

    public static byte[] computeKeySeedForPACE(AccessKeySpec accessKeySpec) {
        if (accessKeySpec == null) {
            throw new IllegalArgumentException("Access key cannot be null");
        }
        if (!(accessKeySpec instanceof BACKeySpec)) {
            if (accessKeySpec instanceof PACEKeySpec) {
                return ((PACEKeySpec) accessKeySpec).getKey();
            }
            LOGGER.warning("JMRTD doesn't recognize this type of access key, best effort key derivation!");
            return accessKeySpec.getKey();
        }
        BACKeySpec bACKeySpec = (BACKeySpec) accessKeySpec;
        String documentNumber = bACKeySpec.getDocumentNumber();
        String dateOfBirth = bACKeySpec.getDateOfBirth();
        String dateOfExpiry = bACKeySpec.getDateOfExpiry();
        if (dateOfBirth == null || dateOfBirth.length() != 6) {
            throw new IllegalArgumentException("Wrong date format used for date of birth. Expected yyMMdd, found " + dateOfBirth);
        }
        if (dateOfExpiry == null || dateOfExpiry.length() != 6) {
            throw new IllegalArgumentException("Wrong date format used for date of expiry. Expected yyMMdd, found " + dateOfExpiry);
        }
        if (documentNumber != null) {
            return computeKeySeedForPACE(fixDocumentNumber(documentNumber), dateOfBirth, dateOfExpiry);
        }
        throw new IllegalArgumentException("Wrong document number. Found " + documentNumber);
    }

    public static PublicKey decodePublicKeyFromSmartCard(byte[] bArr, AlgorithmParameterSpec algorithmParameterSpec) {
        if (algorithmParameterSpec == null) {
            throw new IllegalArgumentException("Params cannot be null");
        }
        try {
            if (algorithmParameterSpec instanceof ECParameterSpec) {
                return Util.getPublicKey("EC", new ECPublicKeySpec(Util.os2ECPoint(bArr), (ECParameterSpec) algorithmParameterSpec));
            }
            if (!(algorithmParameterSpec instanceof DHParameterSpec)) {
                throw new IllegalArgumentException("Expected ECParameterSpec or DHParameterSpec, found " + algorithmParameterSpec.getClass().getCanonicalName());
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            try {
                if (dataInputStream.read() != 4) {
                    throw new IllegalArgumentException("Expected encoded public key to start with 0x04");
                }
                byte[] bArr2 = new byte[bArr.length - 1];
                dataInputStream.readFully(bArr2);
                DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
                return Util.getPublicKey("DH", new DHPublicKeySpec(Util.os2i(bArr2), dHParameterSpec.getP(), dHParameterSpec.getG()));
            } finally {
                dataInputStream.close();
            }
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
            throw new IllegalArgumentException(e);
        } catch (GeneralSecurityException e2) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e2);
            throw new IllegalArgumentException(e2);
        }
    }

    public static SecretKey deriveStaticPACEKey(AccessKeySpec accessKeySpec, String str) {
        return Util.deriveKey(computeKeySeedForPACE(accessKeySpec), PACEInfo.toCipherAlgorithm(str), PACEInfo.toKeyLength(str), null, 3, accessKeySpec instanceof PACEKeySpec ? ((PACEKeySpec) accessKeySpec).getKeyReference() : (byte) 0);
    }

    public static byte[] encodePublicKeyDataObject(String str, PublicKey publicKey) {
        return encodePublicKeyDataObject(str, publicKey, true);
    }

    public static byte[] encodePublicKeyForSmartCard(PublicKey publicKey) throws IOException, InvalidKeyException {
        if (publicKey == null) {
            throw new IllegalArgumentException("Cannot encode null public key");
        }
        if (!(publicKey instanceof ECPublicKey)) {
            if (publicKey instanceof DHPublicKey) {
                return Util.i2os(((DHPublicKey) publicKey).getY());
            }
            throw new InvalidKeyException("Unsupported public key: " + publicKey.getClass().getCanonicalName());
        }
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(Util.ecPoint2OS(eCPublicKey.getW()));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e) {
            throw new IllegalStateException("Internal error writing to memory", e);
        }
    }

    public static String fixDocumentNumber(String str) {
        String strReplace = str.replace('<', ' ').trim().replace(' ', '<');
        while (strReplace.length() < 9) {
            strReplace = strReplace + "<";
        }
        return strReplace;
    }

    public static byte[] generateAuthenticationToken(String str, SecretKey secretKey, PublicKey publicKey) {
        return generateAuthenticationToken(str, Util.getMac(inferMACAlgorithmFromCipherAlgorithm(PACEInfo.toCipherAlgorithm(str)), secretKey), publicKey);
    }

    public static ECPoint icartPointEncode(BigInteger bigInteger, ECParameterSpec eCParameterSpec) {
        BigInteger prime = Util.getPrime(eCParameterSpec);
        int cofactor = eCParameterSpec.getCofactor();
        BigInteger a = eCParameterSpec.getCurve().getA();
        BigInteger b = eCParameterSpec.getCurve().getB();
        BigInteger bigIntegerMod = bigInteger.modPow(BigInteger.valueOf(2L), prime).negate().mod(prime);
        BigInteger bigIntegerMod2 = bigIntegerMod.add(bigIntegerMod.modPow(BigInteger.valueOf(2L), prime)).mod(prime);
        BigInteger bigIntegerMod3 = b.negate().multiply(BigInteger.ONE.add(bigIntegerMod2)).multiply(a.multiply(bigIntegerMod2).modPow(prime.subtract(BigInteger.ONE).subtract(BigInteger.ONE), prime)).mod(prime);
        BigInteger bigIntegerMod4 = bigIntegerMod.multiply(bigIntegerMod3).mod(prime);
        BigInteger bigIntegerMod5 = bigIntegerMod3.modPow(BigInteger.valueOf(3L), prime).add(a.multiply(bigIntegerMod3)).add(b).mod(prime);
        BigInteger bigIntegerMod6 = bigInteger.modPow(BigInteger.valueOf(3L), prime).multiply(bigIntegerMod5).mod(prime);
        BigInteger bigIntegerModPow = bigIntegerMod5.modPow(prime.subtract(BigInteger.ONE).subtract(prime.add(BigInteger.ONE).multiply(BigInteger.valueOf(4L).modInverse(prime)).mod(prime)), prime);
        ECPoint eCPoint = bigIntegerModPow.modPow(BigInteger.valueOf(2L), prime).multiply(bigIntegerMod5).mod(prime).equals(BigInteger.ONE) ? new ECPoint(bigIntegerMod3, bigIntegerModPow.multiply(bigIntegerMod5).mod(prime)) : new ECPoint(bigIntegerMod4, bigIntegerModPow.multiply(bigIntegerMod6).mod(prime));
        if (cofactor == 1) {
            return Util.normalize(eCPoint, eCParameterSpec);
        }
        xa bouncyCastleECPoint = Util.toBouncyCastleECPoint(eCPoint, eCParameterSpec);
        bouncyCastleECPoint.a(BigInteger.valueOf(cofactor));
        return Util.fromBouncyCastleECPoint(bouncyCastleECPoint);
    }

    public static String inferMACAlgorithmFromCipherAlgorithm(String str) throws InvalidAlgorithmParameterException {
        if (str == null) {
            throw new IllegalArgumentException("Cannot infer MAC algorithm from cipher algorithm null");
        }
        if (str.startsWith("DESede")) {
            return "ISO9797ALG3WITHISO7816-4PADDING";
        }
        if (str.startsWith("AES")) {
            return "AESCMAC";
        }
        throw new InvalidAlgorithmParameterException("Cannot infer MAC algorithm from cipher algorithm \"" + str + "\"");
    }

    public static DHParameterSpec mapNonceGMWithDH(byte[] bArr, BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        BigInteger p = dHParameterSpec.getP();
        return new DHParameterSpec(p, dHParameterSpec.getG().modPow(Util.os2i(bArr), p).multiply(bigInteger).mod(p), dHParameterSpec.getL());
    }

    public static ECParameterSpec mapNonceGMWithECDH(byte[] bArr, ECPoint eCPoint, ECParameterSpec eCParameterSpec) {
        ECPoint generator = eCParameterSpec.getGenerator();
        EllipticCurve curve = eCParameterSpec.getCurve();
        BigInteger a = curve.getA();
        BigInteger b = curve.getB();
        BigInteger p = ((ECFieldFp) curve.getField()).getP();
        BigInteger order = eCParameterSpec.getOrder();
        int cofactor = eCParameterSpec.getCofactor();
        ECPoint eCPointAdd = Util.add(Util.multiply(Util.os2i(bArr), generator, eCParameterSpec), eCPoint, eCParameterSpec);
        if (!Util.toBouncyCastleECPoint(eCPointAdd, eCParameterSpec).n()) {
            LOGGER.info("ephemeralGenerator is not a valid point");
        }
        return new ECParameterSpec(new EllipticCurve(new ECFieldFp(p), a, b), eCPointAdd, order, cofactor);
    }

    public static AlgorithmParameterSpec mapNonceIMWithDH(byte[] bArr, byte[] bArr2, String str, DHParameterSpec dHParameterSpec) {
        BigInteger g = dHParameterSpec.getG();
        if (g == null || g.equals(BigInteger.ONE)) {
            throw new IllegalArgumentException("Invalid generator: " + g);
        }
        BigInteger p = dHParameterSpec.getP();
        return new DHParameterSpec(p, Util.os2i(pseudoRandomFunction(bArr, bArr2, p, str)).modPow(p.subtract(BigInteger.ONE).divide(dHParameterSpec instanceof PACEInfo.DHCParameterSpec ? ((PACEInfo.DHCParameterSpec) dHParameterSpec).getQ() : BigInteger.ONE), p), dHParameterSpec.getL());
    }

    public static AlgorithmParameterSpec mapNonceIMWithECDH(byte[] bArr, byte[] bArr2, String str, ECParameterSpec eCParameterSpec) {
        BigInteger prime = Util.getPrime(eCParameterSpec);
        BigInteger order = eCParameterSpec.getOrder();
        int cofactor = eCParameterSpec.getCofactor();
        BigInteger a = eCParameterSpec.getCurve().getA();
        BigInteger b = eCParameterSpec.getCurve().getB();
        return new ECParameterSpec(new EllipticCurve(new ECFieldFp(prime), a, b), icartPointEncode(Util.os2i(pseudoRandomFunction(bArr, bArr2, prime, str)), eCParameterSpec), order, cofactor);
    }

    public static byte[] pseudoRandomFunction(byte[] bArr, byte[] bArr2, BigInteger bigInteger, String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        byte[] bArr3;
        byte[] bArr4;
        if (bArr == null || bArr2 == null) {
            throw new IllegalArgumentException("Null nonce");
        }
        int length = bArr.length * 8;
        int length2 = bArr2.length * 8;
        if (length == 128) {
            bArr3 = C0_LENGTH_128;
            bArr4 = C1_LENGTH_128;
        } else {
            if (length != 192 && length != 256) {
                throw new IllegalArgumentException("Unknown length " + length + ", was expecting 128, 192, or 256");
            }
            bArr3 = C0_LENGTH_256;
            bArr4 = C1_LENGTH_256;
        }
        Cipher cipher = Cipher.getInstance(str + (str.endsWith("/CBC/NoPadding") ? "" : "/CBC/NoPadding"));
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[cipher.getBlockSize()]);
        cipher.init(1, new SecretKeySpec(bArr2, str), ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i * length < bigInteger.bitLength() + 64; i++) {
            try {
                try {
                    cipher.init(1, new SecretKeySpec(bArrDoFinal, 0, length2 / 8, str), ivParameterSpec);
                    bArrDoFinal = cipher.doFinal(bArr3);
                    byteArrayOutputStream.write(cipher.doFinal(bArr4));
                } catch (Exception e) {
                    LOGGER.log(Level.WARNING, "Could not write to stream", (Throwable) e);
                    byte[] bArrI2os = Util.i2os(Util.os2i(byteArrayOutputStream.toByteArray()).mod(bigInteger));
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        LOGGER.log(Level.FINE, "Could not close stream", (Throwable) e2);
                    }
                    return bArrI2os;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e3) {
                    LOGGER.log(Level.FINE, "Could not close stream", (Throwable) e3);
                }
            }
        }
        return Util.i2os(Util.os2i(byteArrayOutputStream.toByteArray()).mod(bigInteger));
    }

    public static PublicKey updateParameterSpec(PublicKey publicKey, PrivateKey privateKey) throws NoSuchAlgorithmException {
        if ((publicKey instanceof ECPublicKey) && (privateKey instanceof ECPrivateKey)) {
            return KeyFactory.getInstance("EC", BC_PROVIDER).generatePublic(new ECPublicKeySpec(((ECPublicKey) publicKey).getW(), ((ECPrivateKey) privateKey).getParams()));
        }
        throw new NoSuchAlgorithmException("Unsupported key type");
    }

    public PACEResult doPACE(AccessKeySpec accessKeySpec, String str, AlgorithmParameterSpec algorithmParameterSpec) throws PACEException {
        try {
            return doPACE(accessKeySpec, deriveStaticPACEKey(accessKeySpec, str), str, algorithmParameterSpec);
        } catch (GeneralSecurityException e) {
            throw new PACEException("PCD side error in key derivation step", e);
        }
    }

    public PACEMappingResult doPACEStep2(PACEInfo.MappingType mappingType, String str, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, Cipher cipher) throws PACEException {
        int iOrdinal = mappingType.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return doPACEStep2GM(str, algorithmParameterSpec, bArr);
        }
        if (iOrdinal == 3) {
            return doPACEStep2IM(str, algorithmParameterSpec, bArr, cipher);
        }
        throw new PACEException("Unsupported mapping type " + mappingType);
    }

    public PACEGMMappingResult doPACEStep2GM(String str, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr) throws IllegalStateException, NoSuchAlgorithmException, IOException, InvalidKeyException, PACEException, InvalidAlgorithmParameterException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, BC_PROVIDER);
            keyPairGenerator.initialize(algorithmParameterSpec);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
            PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
            PublicKey publicKeyDecodePublicKeyFromSmartCard = decodePublicKeyFromSmartCard(TLVUtil.unwrapDO(130, this.service.sendGeneralAuthenticate(this.wrapper, TLVUtil.wrapDO(129, encodePublicKeyForSmartCard(publicKey)), false)), algorithmParameterSpec);
            if ("ECDH".equals(str)) {
                PACEGMWithECDHAgreement pACEGMWithECDHAgreement = new PACEGMWithECDHAgreement();
                pACEGMWithECDHAgreement.init(privateKey);
                ECPoint eCPointDoPhase = pACEGMWithECDHAgreement.doPhase(publicKeyDecodePublicKeyFromSmartCard);
                return new PACEGMWithECDHMappingResult(algorithmParameterSpec, bArr, publicKeyDecodePublicKeyFromSmartCard, keyPairGenerateKeyPair, eCPointDoPhase, mapNonceGMWithECDH(bArr, eCPointDoPhase, (ECParameterSpec) algorithmParameterSpec));
            }
            if (!"DH".equals(str)) {
                throw new IllegalArgumentException("Unsupported parameters for mapping nonce, expected \"ECDH\" / ECParameterSpec or \"DH\" / DHParameterSpec, found \"" + str + "\" /" + algorithmParameterSpec.getClass().getCanonicalName());
            }
            KeyAgreement keyAgreement = KeyAgreement.getInstance(str);
            keyAgreement.init(privateKey);
            keyAgreement.doPhase(publicKeyDecodePublicKeyFromSmartCard, true);
            byte[] bArrGenerateSecret = keyAgreement.generateSecret();
            return new PACEGMWithDHMappingResult(algorithmParameterSpec, bArr, publicKeyDecodePublicKeyFromSmartCard, keyPairGenerateKeyPair, bArrGenerateSecret, mapNonceGMWithDH(bArr, Util.os2i(bArrGenerateSecret), (DHParameterSpec) algorithmParameterSpec));
        } catch (GeneralSecurityException e) {
            throw new PACEException("PCD side error in mapping nonce step", e);
        } catch (CardServiceException e2) {
            throw new PACEException("PICC side exception in mapping nonce step", e2);
        }
    }

    public PACEIMMappingResult doPACEStep2IM(String str, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, Cipher cipher) throws IOException, PACEException {
        try {
            byte[] bArr2 = new byte[bArr.length];
            this.random.nextBytes(bArr2);
            this.service.sendGeneralAuthenticate(this.wrapper, TLVUtil.wrapDO(129, bArr2), false);
            if ("ECDH".equals(str)) {
                return new PACEIMMappingResult(algorithmParameterSpec, bArr, bArr2, mapNonceIMWithECDH(bArr, bArr2, cipher.getAlgorithm(), (ECParameterSpec) algorithmParameterSpec));
            }
            if ("DH".equals(str)) {
                return new PACEIMMappingResult(algorithmParameterSpec, bArr, bArr2, mapNonceIMWithDH(bArr, bArr2, cipher.getAlgorithm(), (DHParameterSpec) algorithmParameterSpec));
            }
            throw new IllegalArgumentException("Unsupported parameters for mapping nonce, expected \"ECDH\" / ECParameterSpec or \"DH\" / DHParameterSpec, found \"" + str + "\" /" + algorithmParameterSpec.getClass().getCanonicalName());
        } catch (GeneralSecurityException e) {
            throw new PACEException("PCD side error in mapping nonce step", e);
        } catch (CardServiceException e2) {
            throw new PACEException("PICC side exception in mapping nonce step", e2, e2.getSW());
        }
    }

    public PublicKey doPACEStep3ExchangePublicKeys(PublicKey publicKey, AlgorithmParameterSpec algorithmParameterSpec) throws IOException, PACEException {
        try {
            PublicKey publicKeyDecodePublicKeyFromSmartCard = decodePublicKeyFromSmartCard(TLVUtil.unwrapDO(132, this.service.sendGeneralAuthenticate(this.wrapper, TLVUtil.wrapDO(131, encodePublicKeyForSmartCard(publicKey)), false)), algorithmParameterSpec);
            if (publicKey.equals(publicKeyDecodePublicKeyFromSmartCard)) {
                throw new PACEException("PCD's public key and PICC's public key are the same in key agreement step!");
            }
            return publicKeyDecodePublicKeyFromSmartCard;
        } catch (IllegalStateException e) {
            throw new PACEException("PCD side exception in key agreement step", e);
        } catch (GeneralSecurityException e2) {
            throw new PACEException("PCD side exception in key agreement step", e2);
        } catch (CardServiceException e3) {
            throw new PACEException("PICC side exception in key agreement step", e3, e3.getSW());
        }
    }

    public KeyPair doPACEStep3GenerateKeyPair(String str, AlgorithmParameterSpec algorithmParameterSpec) throws NoSuchAlgorithmException, PACEException, InvalidAlgorithmParameterException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, BC_PROVIDER);
            keyPairGenerator.initialize(algorithmParameterSpec);
            return keyPairGenerator.generateKeyPair();
        } catch (GeneralSecurityException e) {
            throw new PACEException("PCD side error during generation of PCD key pair", e);
        }
    }

    public byte[] doPACEStep3KeyAgreement(String str, PrivateKey privateKey, PublicKey publicKey) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException, PACEException {
        try {
            KeyAgreement keyAgreement = KeyAgreement.getInstance(str, BC_PROVIDER);
            keyAgreement.init(privateKey);
            keyAgreement.doPhase(updateParameterSpec(publicKey, privateKey), true);
            return keyAgreement.generateSecret();
        } catch (GeneralSecurityException e) {
            LOGGER.log(Level.WARNING, "PCD side error during key agreement", (Throwable) e);
            throw new PACEException("PCD side error during key agreement");
        }
    }

    public byte[] doPACEStep4(String str, PACEInfo.MappingType mappingType, KeyPair keyPair, PublicKey publicKey, SecretKey secretKey) throws IOException, PACEException {
        TLVInputStream tLVInputStream;
        Logger logger;
        Level level;
        try {
            try {
                tLVInputStream = new TLVInputStream(new ByteArrayInputStream(this.service.sendGeneralAuthenticate(this.wrapper, TLVUtil.wrapDO(133, generateAuthenticationToken(str, secretKey, publicKey)), true)));
                try {
                    int tag = tLVInputStream.readTag();
                    if (tag != 134) {
                        LOGGER.warning("Was expecting tag 0x86, found: " + Integer.toHexString(tag));
                    }
                    tLVInputStream.readLength();
                    byte[] value = tLVInputStream.readValue();
                    byte[] bArrGenerateAuthenticationToken = generateAuthenticationToken(str, secretKey, keyPair.getPublic());
                    if (!Arrays.equals(bArrGenerateAuthenticationToken, value)) {
                        throw new GeneralSecurityException("PICC authentication token mismatch, expectedPICCToken = " + Hex.bytesToHexString(bArrGenerateAuthenticationToken) + ", piccToken = " + Hex.bytesToHexString(value));
                    }
                    if (mappingType == PACEInfo.MappingType.CAM) {
                        int tag2 = tLVInputStream.readTag();
                        if (tag2 != 138) {
                            LOGGER.warning("Was expecting tag 0x8A, found: " + Integer.toHexString(tag2));
                        }
                        tLVInputStream.readLength();
                        return tLVInputStream.readValue();
                    }
                    try {
                        tLVInputStream.close();
                        return null;
                    } catch (IOException e) {
                        e = e;
                        logger = LOGGER;
                        level = Level.FINE;
                        logger.log(level, "Exception closing stream", (Throwable) e);
                        return null;
                    }
                } catch (IOException e2) {
                    LOGGER.log(Level.WARNING, "Could not parse step 4 response", (Throwable) e2);
                    try {
                        tLVInputStream.close();
                        return null;
                    } catch (IOException e3) {
                        e = e3;
                        logger = LOGGER;
                        level = Level.FINE;
                        logger.log(level, "Exception closing stream", (Throwable) e);
                        return null;
                    }
                }
            } finally {
                try {
                    tLVInputStream.close();
                } catch (IOException e4) {
                    LOGGER.log(Level.FINE, "Exception closing stream", (Throwable) e4);
                }
            }
        } catch (GeneralSecurityException e5) {
            throw new PACEException("PCD side exception in authentication token generation step", e5);
        } catch (CardServiceException e6) {
            throw new PACEException("PICC side exception in authentication token generation step", e6, e6.getSW());
        }
    }

    public static byte[] encodePublicKeyDataObject(String str, PublicKey publicKey, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        TLVOutputStream tLVOutputStream = new TLVOutputStream(byteArrayOutputStream);
        try {
            try {
                tLVOutputStream.writeTag(32585);
                if (publicKey instanceof DHPublicKey) {
                    DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
                    DHParameterSpec params = dHPublicKey.getParams();
                    BigInteger p = params.getP();
                    int l = params.getL();
                    BigInteger g = params.getG();
                    BigInteger y = dHPublicKey.getY();
                    tLVOutputStream.write(new h1(str).e());
                    if (!z) {
                        tLVOutputStream.writeTag(129);
                        tLVOutputStream.writeValue(Util.i2os(p));
                        tLVOutputStream.writeTag(130);
                        tLVOutputStream.writeValue(Util.i2os(BigInteger.valueOf(l)));
                        tLVOutputStream.writeTag(131);
                        tLVOutputStream.writeValue(Util.i2os(g));
                    }
                    tLVOutputStream.writeTag(132);
                    tLVOutputStream.writeValue(Util.i2os(y));
                } else {
                    if (!(publicKey instanceof ECPublicKey)) {
                        throw new InvalidKeyException("Unsupported public key: " + publicKey.getClass().getCanonicalName());
                    }
                    ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
                    ECParameterSpec params2 = eCPublicKey.getParams();
                    BigInteger prime = Util.getPrime(params2);
                    EllipticCurve curve = params2.getCurve();
                    BigInteger a = curve.getA();
                    BigInteger b = curve.getB();
                    ECPoint generator = params2.getGenerator();
                    BigInteger order = params2.getOrder();
                    int cofactor = params2.getCofactor();
                    ECPoint w = eCPublicKey.getW();
                    tLVOutputStream.write(new h1(str).e());
                    if (!z) {
                        tLVOutputStream.writeTag(129);
                        tLVOutputStream.writeValue(Util.i2os(prime));
                        tLVOutputStream.writeTag(130);
                        tLVOutputStream.writeValue(Util.i2os(a));
                        tLVOutputStream.writeTag(131);
                        tLVOutputStream.writeValue(Util.i2os(b));
                        BigInteger affineX = generator.getAffineX();
                        BigInteger affineY = generator.getAffineY();
                        tLVOutputStream.writeTag(132);
                        tLVOutputStream.write(Util.i2os(affineX));
                        tLVOutputStream.write(Util.i2os(affineY));
                        tLVOutputStream.writeValueEnd();
                        tLVOutputStream.writeTag(133);
                        tLVOutputStream.writeValue(Util.i2os(order));
                    }
                    tLVOutputStream.writeTag(134);
                    tLVOutputStream.writeValue(Util.ecPoint2OS(w));
                    if (!z) {
                        tLVOutputStream.writeTag(135);
                        tLVOutputStream.writeValue(Util.i2os(BigInteger.valueOf(cofactor)));
                    }
                }
                tLVOutputStream.writeValueEnd();
                tLVOutputStream.flush();
                try {
                    tLVOutputStream.close();
                } catch (IOException e) {
                    LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e);
                }
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e2) {
                LOGGER.log(Level.WARNING, "Exception", (Throwable) e2);
                throw new IllegalStateException("Error in encoding public key");
            }
        } finally {
        }
    }

    public byte[] doPACEStep1(SecretKey secretKey, Cipher cipher) throws InvalidKeyException, PACEException, InvalidAlgorithmParameterException {
        try {
            byte[] bArrUnwrapDO = TLVUtil.unwrapDO(128, this.service.sendGeneralAuthenticate(this.wrapper, new byte[0], false));
            cipher.init(2, secretKey, new IvParameterSpec(new byte[cipher.getBlockSize()]));
            return cipher.doFinal(bArrUnwrapDO);
        } catch (GeneralSecurityException e) {
            throw new PACEException("PCD side exception in tranceiving nonce step", e);
        } catch (CardServiceException e2) {
            throw new PACEException("PICC side exception in tranceiving nonce step", e2);
        }
    }

    private PACEResult doPACE(AccessKeySpec accessKeySpec, SecretKey secretKey, String str, AlgorithmParameterSpec algorithmParameterSpec) throws IllegalStateException, BadPaddingException, NoSuchPaddingException, NoSuchAlgorithmException, PACEException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrUnpad;
        PACEInfo.MappingType mappingType = PACEInfo.toMappingType(str);
        String keyAgreementAlgorithm = PACEInfo.toKeyAgreementAlgorithm(str);
        String cipherAlgorithm = PACEInfo.toCipherAlgorithm(str);
        String digestAlgorithm = PACEInfo.toDigestAlgorithm(str);
        int keyLength = PACEInfo.toKeyLength(str);
        checkConsistency(keyAgreementAlgorithm, cipherAlgorithm, digestAlgorithm, keyLength, algorithmParameterSpec);
        try {
            Cipher cipher = Cipher.getInstance(cipherAlgorithm + "/CBC/NoPadding");
            try {
                this.service.sendMSESetATMutualAuth(this.wrapper, str, secretKey instanceof PACESecretKeySpec ? ((PACESecretKeySpec) secretKey).getKeyReference() : (byte) 1, null);
                PACEMappingResult pACEMappingResultDoPACEStep2 = doPACEStep2(mappingType, keyAgreementAlgorithm, algorithmParameterSpec, doPACEStep1(secretKey, cipher), cipher);
                AlgorithmParameterSpec ephemeralParameters = pACEMappingResultDoPACEStep2.getEphemeralParameters();
                KeyPair keyPairDoPACEStep3GenerateKeyPair = doPACEStep3GenerateKeyPair(keyAgreementAlgorithm, ephemeralParameters);
                PublicKey publicKeyDoPACEStep3ExchangePublicKeys = doPACEStep3ExchangePublicKeys(keyPairDoPACEStep3GenerateKeyPair.getPublic(), ephemeralParameters);
                byte[] bArrDoPACEStep3KeyAgreement = doPACEStep3KeyAgreement(keyAgreementAlgorithm, keyPairDoPACEStep3GenerateKeyPair.getPrivate(), publicKeyDoPACEStep3ExchangePublicKeys);
                try {
                    SecretKey secretKeyDeriveKey = Util.deriveKey(bArrDoPACEStep3KeyAgreement, cipherAlgorithm, keyLength, 1);
                    SecretKey secretKeyDeriveKey2 = Util.deriveKey(bArrDoPACEStep3KeyAgreement, cipherAlgorithm, keyLength, 2);
                    byte[] bArrDoPACEStep4 = doPACEStep4(str, mappingType, keyPairDoPACEStep3GenerateKeyPair, publicKeyDoPACEStep3ExchangePublicKeys, secretKeyDeriveKey2);
                    try {
                        SecureMessagingWrapper secureMessagingWrapper = this.wrapper;
                        long sendSequenceCounter = secureMessagingWrapper == null ? 0L : secureMessagingWrapper.getSendSequenceCounter();
                        if (cipherAlgorithm.startsWith("DESede")) {
                            this.wrapper = new DESedeSecureMessagingWrapper(secretKeyDeriveKey, secretKeyDeriveKey2, this.maxTranceiveLength, this.shouldCheckMAC, 0L);
                        } else if (cipherAlgorithm.startsWith("AES")) {
                            this.wrapper = new AESSecureMessagingWrapper(secretKeyDeriveKey, secretKeyDeriveKey2, this.maxTranceiveLength, this.shouldCheckMAC, sendSequenceCounter);
                        } else {
                            LOGGER.warning("Unsupported cipher algorithm " + cipherAlgorithm);
                        }
                        if (PACEInfo.MappingType.CAM.equals(mappingType)) {
                            if (bArrDoPACEStep4 == null) {
                                LOGGER.warning("Encrypted Chip Authentication data is null");
                            }
                            try {
                                Cipher cipher2 = Cipher.getInstance("AES/CBC/NoPadding");
                                cipher2.init(2, secretKeyDeriveKey, new IvParameterSpec(IV_FOR_PACE_CAM_DECRYPTION));
                                bArrUnpad = Util.unpad(cipher2.doFinal(bArrDoPACEStep4));
                            } catch (GeneralSecurityException e) {
                                LOGGER.log(Level.WARNING, "Could not decrypt Chip Authentication data", (Throwable) e);
                                bArrUnpad = null;
                            }
                            return new PACECAMResult(accessKeySpec, keyAgreementAlgorithm, cipherAlgorithm, digestAlgorithm, keyLength, pACEMappingResultDoPACEStep2, keyPairDoPACEStep3GenerateKeyPair, publicKeyDoPACEStep3ExchangePublicKeys, bArrDoPACEStep4, bArrUnpad, this.wrapper);
                        }
                        return new PACEResult(accessKeySpec, mappingType, keyAgreementAlgorithm, cipherAlgorithm, digestAlgorithm, keyLength, pACEMappingResultDoPACEStep2, keyPairDoPACEStep3GenerateKeyPair, publicKeyDoPACEStep3ExchangePublicKeys, this.wrapper);
                    } catch (GeneralSecurityException e2) {
                        throw new IllegalStateException("Security exception in secure messaging establishment", e2);
                    }
                } catch (GeneralSecurityException e3) {
                    throw new PACEException("Security exception during secure messaging key derivation", e3);
                }
            } catch (CardServiceException e4) {
                throw new PACEException("PICC side error in static PACE key derivation step", e4, e4.getSW());
            }
        } catch (GeneralSecurityException e5) {
            throw new PACEException("PCD side error in static cipher construction during key derivation step", e5);
        }
    }

    public static byte[] generateAuthenticationToken(String str, Mac mac, PublicKey publicKey) throws IllegalStateException {
        byte[] bArrDoFinal = mac.doFinal(encodePublicKeyDataObject(str, publicKey));
        byte[] bArr = new byte[8];
        System.arraycopy(bArrDoFinal, 0, bArr, 0, 8);
        return bArr;
    }

    public static byte[] computeKeySeedForPACE(String str) {
        return Util.computeKeySeed(str, "SHA-1", false);
    }

    public static byte[] computeKeySeedForPACE(String str, String str2, String str3) {
        return Util.computeKeySeed(str, str2, str3, "SHA-1", false);
    }
}
