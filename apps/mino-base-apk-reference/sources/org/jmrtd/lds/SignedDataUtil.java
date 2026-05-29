package org.jmrtd.lds;

import com.alipay.sdk.m.p.d;
import com.eidlink.idocr.e.b4;
import com.eidlink.idocr.e.d1;
import com.eidlink.idocr.e.d4;
import com.eidlink.idocr.e.e3;
import com.eidlink.idocr.e.e4;
import com.eidlink.idocr.e.e5;
import com.eidlink.idocr.e.f4;
import com.eidlink.idocr.e.g1;
import com.eidlink.idocr.e.g4;
import com.eidlink.idocr.e.h1;
import com.eidlink.idocr.e.l3;
import com.eidlink.idocr.e.l5;
import com.eidlink.idocr.e.m1;
import com.eidlink.idocr.e.m3;
import com.eidlink.idocr.e.m5;
import com.eidlink.idocr.e.n1;
import com.eidlink.idocr.e.p1;
import com.eidlink.idocr.e.r4;
import com.eidlink.idocr.e.s5;
import com.eidlink.idocr.e.t1;
import com.eidlink.idocr.e.v2;
import com.eidlink.idocr.e.w4;
import com.eidlink.idocr.e.y0;
import com.eidlink.idocr.e.z0;
import com.eidlink.idocr.e.z3;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jmrtd.Util;

/* loaded from: classes3.dex */
public final class SignedDataUtil {
    public static final String IEEE_P1363_SHA1_OID = "1.3.14.3.2.26";
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public static final String PKCS1_MD2_WITH_RSA_OID = "1.2.840.113549.1.1.2";
    public static final String PKCS1_MD4_WITH_RSA_OID = "1.2.840.113549.1.1.3";
    public static final String PKCS1_MD5_WITH_RSA_OID = "1.2.840.113549.1.1.4";
    public static final String PKCS1_MGF1 = "1.2.840.113549.1.1.8";
    public static final String PKCS1_RSASSA_PSS_OID = "1.2.840.113549.1.1.10";
    public static final String PKCS1_RSA_OID = "1.2.840.113549.1.1.1";
    public static final String PKCS1_SHA1_WITH_RSA_OID = "1.2.840.113549.1.1.5";
    public static final String PKCS1_SHA224_WITH_RSA_OID = "1.2.840.113549.1.1.14";
    public static final String PKCS1_SHA256_WITH_RSA_OID = "1.2.840.113549.1.1.11";
    public static final String PKCS1_SHA384_WITH_RSA_OID = "1.2.840.113549.1.1.12";
    public static final String PKCS1_SHA512_WITH_RSA_OID = "1.2.840.113549.1.1.13";
    public static final String RFC_3369_CONTENT_TYPE_OID = "1.2.840.113549.1.9.3";
    public static final String RFC_3369_MESSAGE_DIGEST_OID = "1.2.840.113549.1.9.4";
    public static final String RFC_3369_SIGNED_DATA_OID = "1.2.840.113549.1.7.2";
    public static final String X9_SHA1_WITH_ECDSA_OID = "1.2.840.10045.4.1";
    public static final String X9_SHA224_WITH_ECDSA_OID = "1.2.840.10045.4.3.1";
    public static final String X9_SHA256_WITH_ECDSA_OID = "1.2.840.10045.4.3.2";
    public static final String X9_SHA384_WITH_ECDSA_OID = "1.2.840.10045.4.3.3";
    public static final String X9_SHA512_WITH_ECDSA_OID = "1.2.840.10045.4.3.4";

    public static void checkEContent(Collection<z3> collection, String str, byte[] bArr) throws SignatureException {
        for (z3 z3Var : collection) {
            if (RFC_3369_MESSAGE_DIGEST_OID.equals(z3Var.f().k())) {
                p1 p1VarG = z3Var.g();
                if (p1VarG.k() != 1) {
                    LOGGER.warning("Expected only one attribute value in signedAttribute message digest in eContent!");
                }
                byte[] bArrJ = ((v2) p1VarG.a(0)).j();
                if (bArrJ == null) {
                    LOGGER.warning("Error extracting signedAttribute message digest in eContent!");
                }
                if (!Arrays.equals(bArrJ, MessageDigest.getInstance(str).digest(bArr))) {
                    throw new SignatureException("Error checking signedAttribute message digest in eContent!");
                }
            }
        }
    }

    public static p1 createAuthenticatedAttributes(String str, String str2, b4 b4Var) {
        if ("SHA256".equals(str)) {
            str = "SHA-256";
        }
        return new m3(new g1[]{new z3(new h1(RFC_3369_CONTENT_TYPE_OID), createSingletonSet(new h1(str2))).b(), new z3(new h1(RFC_3369_MESSAGE_DIGEST_OID), createSingletonSet(new v2(Util.getMessageDigest(str).digest(((v2) b4Var.f()).j())))).b()});
    }

    public static n1 createCertificate(X509Certificate x509Certificate) throws IOException, CertificateException {
        try {
            d1 d1Var = new d1(x509Certificate.getEncoded());
            try {
                return (n1) d1Var.d();
            } finally {
                try {
                    d1Var.close();
                } catch (IOException e) {
                    LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e);
                }
            }
        } catch (IOException e2) {
            throw new CertificateException("Could not construct certificate byte stream", e2);
        }
    }

    public static n1 createDigestAlgorithms(String str) {
        h1 h1Var = new h1(lookupOIDByMnemonic(str));
        z0 z0Var = new z0();
        z0Var.a(h1Var);
        return new l3(z0Var);
    }

    public static e4 createSignedData(String str, String str2, String str3, b4 b4Var, byte[] bArr, X509Certificate x509Certificate) {
        return new e4(createSingletonSet(createDigestAlgorithms(str)), b4Var, createSingletonSet(createCertificate(x509Certificate)), null, createSingletonSet(createSignerInfo(str, str2, str3, b4Var, bArr, x509Certificate).b()));
    }

    public static g4 createSignerInfo(String str, String str2, String str3, b4 b4Var, byte[] bArr, X509Certificate x509Certificate) {
        return new g4(new f4(new d4(new e5(x509Certificate.getIssuerX500Principal().getName("RFC2253")), x509Certificate.getSerialNumber())), new l5(new h1(lookupOIDByMnemonic(str))), createAuthenticatedAttributes(str, str3, b4Var), new l5(new h1(lookupOIDByMnemonic(str2))), new v2(bArr), null);
    }

    public static p1 createSingletonSet(g1 g1Var) {
        return new m3(new y0[]{g1Var});
    }

    public static X509Certificate decodeCertificate(m5 m5Var) {
        return (X509Certificate) CertificateFactory.getInstance("X.509", Util.getBouncyCastleProvider()).generateCertificate(new ByteArrayInputStream(m5Var.a("DER")));
    }

    public static List<z3> getAttributes(p1 p1Var) {
        ArrayList list = Collections.list(p1Var.j());
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(z3.a((n1) it.next()));
        }
        return arrayList;
    }

    public static List<X509Certificate> getCertificates(e4 e4Var) {
        p1 p1VarF = e4Var.f();
        int iK = p1VarF == null ? 0 : p1VarF.k();
        ArrayList arrayList = new ArrayList(iK);
        if (iK <= 0) {
            return arrayList;
        }
        for (int i = 0; i < iK; i++) {
            try {
                arrayList.add(decodeCertificate(m5.a(p1VarF.a(i))));
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Exception in decoding certificate", (Throwable) e);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x004b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:24:0x004b */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m1 getContent(e4 e4Var) throws Throwable {
        d1 d1Var;
        FilterInputStream filterInputStream;
        FilterInputStream filterInputStream2 = null;
        try {
            try {
                d1Var = new d1(new ByteArrayInputStream(((v2) e4Var.g().f()).j()));
                try {
                    m1 m1VarD = d1Var.d();
                    try {
                        d1Var.close();
                    } catch (IOException e) {
                        LOGGER.log(Level.FINE, "Exception closing input stream", (Throwable) e);
                    }
                    return m1VarD;
                } catch (IOException e2) {
                    e = e2;
                    LOGGER.log(Level.WARNING, "Unexpected exception", (Throwable) e);
                    if (d1Var != null) {
                        try {
                            d1Var.close();
                        } catch (IOException e3) {
                            LOGGER.log(Level.FINE, "Exception closing input stream", (Throwable) e3);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                filterInputStream2 = filterInputStream;
                if (filterInputStream2 != null) {
                    try {
                        filterInputStream2.close();
                    } catch (IOException e4) {
                        LOGGER.log(Level.FINE, "Exception closing input stream", (Throwable) e4);
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            d1Var = null;
        } catch (Throwable th2) {
            th = th2;
            if (filterInputStream2 != null) {
            }
            throw th;
        }
    }

    public static String getDigestEncryptionAlgorithm(e4 e4Var) {
        try {
            String strK = getSignerInfo(e4Var).h().f().k();
            if (strK != null) {
                return lookupMnemonicByOID(strK);
            }
            LOGGER.warning("Could not determine digest encryption algorithm OID");
            return null;
        } catch (NoSuchAlgorithmException e) {
            LOGGER.log(Level.WARNING, "No such algorithm", (Throwable) e);
            return null;
        }
    }

    public static AlgorithmParameterSpec getDigestEncryptionAlgorithmParams(e4 e4Var) {
        try {
            l5 l5VarH = getSignerInfo(e4Var).h();
            y0 y0VarG = l5VarH.g();
            if (PKCS1_RSASSA_PSS_OID.equals(l5VarH.f().k())) {
                return toAlgorithmParameterSpec(w4.a(y0VarG));
            }
            return null;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
            return null;
        }
    }

    public static X509Certificate getDocSigningCertificate(e4 e4Var) {
        List<X509Certificate> certificates = getCertificates(e4Var);
        if (certificates == null || certificates.isEmpty()) {
            return null;
        }
        int size = certificates.size();
        if (size != 1) {
            LOGGER.warning("Found " + size + " certificates, interpreting last one as document signer certificate");
        }
        return certificates.get(size - 1);
    }

    public static byte[] getEContent(e4 e4Var) throws SignatureException {
        g4 signerInfo = getSignerInfo(e4Var);
        p1 p1VarF = signerInfo.f();
        byte[] bArrJ = ((v2) e4Var.g().f()).j();
        if (p1VarF.k() == 0) {
            return bArrJ;
        }
        String strK = signerInfo.g().f().k();
        byte[] bArrA = null;
        try {
            bArrA = p1VarF.a("DER");
            checkEContent(getAttributes(p1VarF), strK, bArrJ);
            return bArrA;
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Error getting signedAttributes", (Throwable) e);
            return bArrA;
        } catch (NoSuchAlgorithmException e2) {
            LOGGER.log(Level.WARNING, "Error checking signedAttributes in eContent! No such algorithm: \"" + strK, (Throwable) e2);
            return bArrA;
        }
    }

    public static byte[] getEncryptedDigest(e4 e4Var) {
        return getSignerInfo(e4Var).i().j();
    }

    public static d4 getIssuerAndSerialNumber(e4 e4Var) {
        d4 d4VarA = d4.a(getSignerInfo(e4Var).j().f());
        return new d4(d4VarA.f(), d4VarA.g().k());
    }

    public static m1 getObjectFromTaggedObject(y0 y0Var) throws IOException {
        if (!(y0Var instanceof t1)) {
            throw new IOException("Was expecting an ASN1TaggedObject, found " + y0Var.getClass().getCanonicalName());
        }
        t1 t1Var = (t1) y0Var;
        int iK = t1Var.k();
        if (iK == 0) {
            return t1Var.j();
        }
        throw new IOException("Was expecting tag 0, found " + Integer.toHexString(iK));
    }

    public static g4 getSignerInfo(e4 e4Var) {
        p1 p1VarH = e4Var.h();
        if (p1VarH == null || p1VarH.k() <= 0) {
            throw new IllegalArgumentException("No signer info in signed data");
        }
        if (p1VarH.k() > 1) {
            LOGGER.warning("Found " + p1VarH.k() + " signerInfos");
        }
        return g4.a(p1VarH.a(0));
    }

    public static String getSignerInfoDigestAlgorithm(e4 e4Var) {
        try {
            return lookupMnemonicByOID(getSignerInfo(e4Var).g().f().k());
        } catch (NoSuchAlgorithmException e) {
            LOGGER.log(Level.WARNING, "No such algorithm" + e);
            return null;
        }
    }

    public static String lookupMnemonicByOID(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        if (str.equals(s5.e.k())) {
            return "O";
        }
        if (str.equals(s5.f.k())) {
            return "OU";
        }
        if (str.equals(s5.a.k())) {
            return "CN";
        }
        if (str.equals(s5.b.k())) {
            return "C";
        }
        if (str.equals(s5.d.k())) {
            return "ST";
        }
        if (str.equals(s5.c.k())) {
            return "L";
        }
        if (str.equals(s5.j.k())) {
            return "SHA-1";
        }
        if (str.equals(r4.f.k())) {
            return "SHA-224";
        }
        if (str.equals(r4.c.k())) {
            return "SHA-256";
        }
        if (str.equals(r4.d.k())) {
            return "SHA-384";
        }
        if (str.equals(r4.e.k())) {
            return "SHA-512";
        }
        if (str.equals(X9_SHA1_WITH_ECDSA_OID)) {
            return "SHA1withECDSA";
        }
        if (str.equals(X9_SHA224_WITH_ECDSA_OID)) {
            return "SHA224withECDSA";
        }
        if (str.equals(X9_SHA256_WITH_ECDSA_OID)) {
            return "SHA256withECDSA";
        }
        if (str.equals(X9_SHA384_WITH_ECDSA_OID)) {
            return "SHA384withECDSA";
        }
        if (str.equals(X9_SHA512_WITH_ECDSA_OID)) {
            return "SHA512withECDSA";
        }
        if (str.equals(PKCS1_RSA_OID)) {
            return d.a;
        }
        if (str.equals(PKCS1_MD2_WITH_RSA_OID)) {
            return "MD2withRSA";
        }
        if (str.equals(PKCS1_MD4_WITH_RSA_OID)) {
            return "MD4withRSA";
        }
        if (str.equals(PKCS1_MD5_WITH_RSA_OID)) {
            return "MD5withRSA";
        }
        if (str.equals(PKCS1_SHA1_WITH_RSA_OID)) {
            return "SHA1withRSA";
        }
        if (str.equals(PKCS1_SHA256_WITH_RSA_OID)) {
            return "SHA256withRSA";
        }
        if (str.equals(PKCS1_SHA384_WITH_RSA_OID)) {
            return "SHA384withRSA";
        }
        if (str.equals(PKCS1_SHA512_WITH_RSA_OID)) {
            return "SHA512withRSA";
        }
        if (str.equals(PKCS1_SHA224_WITH_RSA_OID)) {
            return "SHA224withRSA";
        }
        if (str.equals(IEEE_P1363_SHA1_OID)) {
            return "SHA-1";
        }
        if (str.equals(PKCS1_RSASSA_PSS_OID)) {
            return "SSAwithRSA/PSS";
        }
        if (str.equals(PKCS1_MGF1)) {
            return "MGF1";
        }
        throw new NoSuchAlgorithmException("Unknown OID " + str);
    }

    public static String lookupOIDByMnemonic(String str) throws NoSuchAlgorithmException {
        if ("O".equals(str)) {
            return s5.e.k();
        }
        if ("OU".equals(str)) {
            return s5.f.k();
        }
        if ("CN".equals(str)) {
            return s5.a.k();
        }
        if ("C".equals(str)) {
            return s5.b.k();
        }
        if ("ST".equals(str)) {
            return s5.d.k();
        }
        if ("L".equals(str)) {
            return s5.c.k();
        }
        if ("SHA-1".equalsIgnoreCase(str) || "SHA1".equalsIgnoreCase(str)) {
            return s5.j.k();
        }
        if ("SHA-224".equalsIgnoreCase(str) || "SHA224".equalsIgnoreCase(str)) {
            return r4.f.k();
        }
        if ("SHA-256".equalsIgnoreCase(str) || "SHA256".equalsIgnoreCase(str)) {
            return r4.c.k();
        }
        if ("SHA-384".equalsIgnoreCase(str) || "SHA384".equalsIgnoreCase(str)) {
            return r4.d.k();
        }
        if ("SHA-512".equalsIgnoreCase(str) || "SHA512".equalsIgnoreCase(str)) {
            return r4.e.k();
        }
        if (d.a.equalsIgnoreCase(str)) {
            return PKCS1_RSA_OID;
        }
        if ("MD2withRSA".equalsIgnoreCase(str)) {
            return PKCS1_MD2_WITH_RSA_OID;
        }
        if ("MD4withRSA".equalsIgnoreCase(str)) {
            return PKCS1_MD4_WITH_RSA_OID;
        }
        if ("MD5withRSA".equalsIgnoreCase(str)) {
            return PKCS1_MD5_WITH_RSA_OID;
        }
        if ("SHA1withRSA".equalsIgnoreCase(str)) {
            return PKCS1_SHA1_WITH_RSA_OID;
        }
        if ("SHA256withRSA".equalsIgnoreCase(str)) {
            return PKCS1_SHA256_WITH_RSA_OID;
        }
        if ("SHA384withRSA".equalsIgnoreCase(str)) {
            return PKCS1_SHA384_WITH_RSA_OID;
        }
        if ("SHA512withRSA".equalsIgnoreCase(str)) {
            return PKCS1_SHA512_WITH_RSA_OID;
        }
        if ("SHA224withRSA".equalsIgnoreCase(str)) {
            return PKCS1_SHA224_WITH_RSA_OID;
        }
        if ("SHA1withECDSA".equalsIgnoreCase(str)) {
            return X9_SHA1_WITH_ECDSA_OID;
        }
        if ("SHA224withECDSA".equalsIgnoreCase(str)) {
            return X9_SHA224_WITH_ECDSA_OID;
        }
        if ("SHA256withECDSA".equalsIgnoreCase(str)) {
            return X9_SHA256_WITH_ECDSA_OID;
        }
        if ("SHA384withECDSA".equalsIgnoreCase(str)) {
            return X9_SHA384_WITH_ECDSA_OID;
        }
        if ("SHA512withECDSA".equalsIgnoreCase(str)) {
            return X9_SHA512_WITH_ECDSA_OID;
        }
        if ("SAwithRSA/PSS".equalsIgnoreCase(str) || "SSAwithRSA/PSS".equalsIgnoreCase(str) || "RSASSA-PSS".equalsIgnoreCase(str)) {
            return PKCS1_RSASSA_PSS_OID;
        }
        if ("MGF1".equalsIgnoreCase(str) || "SHA256withRSAandMGF1".equalsIgnoreCase(str) || "SHA512withRSAandMGF1".equalsIgnoreCase(str)) {
            return PKCS1_MGF1;
        }
        throw new NoSuchAlgorithmException("Unknown name " + str);
    }

    public static e4 readSignedData(InputStream inputStream) throws IOException {
        n1 n1Var = (n1) new d1(inputStream).d();
        if (n1Var.k() != 2) {
            throw new IOException("Was expecting a DER sequence of length 2, found a DER sequence of length " + n1Var.k());
        }
        String strK = ((h1) n1Var.a(0)).k();
        if (!RFC_3369_SIGNED_DATA_OID.equals(strK)) {
            throw new IOException("Was expecting signed-data content type OID (1.2.840.113549.1.7.2), found " + strK);
        }
        m1 objectFromTaggedObject = getObjectFromTaggedObject(n1Var.a(1));
        if (objectFromTaggedObject instanceof n1) {
            return e4.a(objectFromTaggedObject);
        }
        throw new IOException("Was expecting an ASN.1 sequence as content");
    }

    public static byte[] signData(String str, String str2, String str3, b4 b4Var, PrivateKey privateKey, String str4) throws SignatureException, InvalidKeyException {
        try {
            byte[] bArrA = createAuthenticatedAttributes(str, str3, b4Var).a("DER");
            Signature signature = str4 != null ? Signature.getInstance(str2, str4) : Signature.getInstance(str2);
            signature.initSign(privateKey);
            signature.update(bArrA);
            return signature.sign();
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
            return null;
        }
    }

    public static AlgorithmParameterSpec toAlgorithmParameterSpec(w4 w4Var) throws NoSuchAlgorithmException {
        String strK = w4Var.f().f().k();
        l5 l5VarG = w4Var.g();
        String strK2 = l5VarG.f().k();
        return new PSSParameterSpec(lookupMnemonicByOID(strK), lookupMnemonicByOID(strK2), toMaskGenAlgorithmParameterSpec(l5VarG), w4Var.h().intValue(), w4Var.i().intValue());
    }

    public static AlgorithmParameterSpec toMaskGenAlgorithmParameterSpec(l5 l5Var) {
        try {
            y0 y0VarG = l5Var.g();
            if (y0VarG != null) {
                return new MGF1ParameterSpec(lookupMnemonicByOID(l5.a(y0VarG).f().k()));
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
        }
        return new MGF1ParameterSpec("SHA-1");
    }

    public static void writeData(e4 e4Var, OutputStream outputStream) {
        z0 z0Var = new z0();
        z0Var.a(new h1(RFC_3369_SIGNED_DATA_OID));
        z0Var.a(new e3(0, e4Var));
        outputStream.write(new l3(z0Var).a("DER"));
    }
}
