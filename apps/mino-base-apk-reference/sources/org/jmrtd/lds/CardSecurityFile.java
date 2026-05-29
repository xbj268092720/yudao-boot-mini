package org.jmrtd.lds;

import com.eidlink.idocr.e.b4;
import com.eidlink.idocr.e.e4;
import com.eidlink.idocr.e.h1;
import com.eidlink.idocr.e.m1;
import com.eidlink.idocr.e.m3;
import com.eidlink.idocr.e.p1;
import com.eidlink.idocr.e.v2;
import com.eidlink.idocr.e.z0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public class CardSecurityFile implements Serializable {
    public static final String CONTENT_TYPE_OID = "0.4.0.127.0.7.3.2.1";
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public static final long serialVersionUID = -3535507558193769952L;
    public X509Certificate certificate;
    public String digestAlgorithm;
    public String digestEncryptionAlgorithm;
    public byte[] encryptedDigest;
    public Set<SecurityInfo> securityInfos;

    public CardSecurityFile(String str, String str2, Collection<SecurityInfo> collection, PrivateKey privateKey, X509Certificate x509Certificate) {
        this(str, str2, collection, privateKey, x509Certificate, null);
    }

    public static b4 toContentInfo(String str, Collection<SecurityInfo> collection) {
        try {
            z0 z0Var = new z0();
            Iterator<SecurityInfo> it = collection.iterator();
            while (it.hasNext()) {
                z0Var.a(it.next().getDERObject());
            }
            return new b4(new h1(str), new v2(new m3(z0Var)));
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Error creating signedData", (Throwable) e);
            throw new IllegalArgumentException("Error DER encoding the security infos");
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(CardSecurityFile.class)) {
            return false;
        }
        Set<SecurityInfo> set = this.securityInfos;
        Set<SecurityInfo> set2 = ((CardSecurityFile) obj).securityInfos;
        if (set == null) {
            if (set2 != null) {
                return false;
            }
        } else {
            if (set2 != null) {
                return set.equals(set2);
            }
            if (set != null) {
                return false;
            }
        }
        return true;
    }

    public Collection<ChipAuthenticationInfo> getChipAuthenticationInfos() {
        ArrayList arrayList = new ArrayList(this.securityInfos.size());
        for (SecurityInfo securityInfo : this.securityInfos) {
            if (securityInfo instanceof ChipAuthenticationInfo) {
                arrayList.add((ChipAuthenticationInfo) securityInfo);
            }
        }
        return arrayList;
    }

    public Collection<ChipAuthenticationPublicKeyInfo> getChipAuthenticationPublicKeyInfos() {
        ArrayList arrayList = new ArrayList(this.securityInfos.size());
        for (SecurityInfo securityInfo : this.securityInfos) {
            if (securityInfo instanceof ChipAuthenticationPublicKeyInfo) {
                arrayList.add((ChipAuthenticationPublicKeyInfo) securityInfo);
            }
        }
        return arrayList;
    }

    public String getDigestAlgorithm() {
        return this.digestAlgorithm;
    }

    public String getDigestEncryptionAlgorithm() {
        return this.digestEncryptionAlgorithm;
    }

    public byte[] getEncoded() throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            writeContent(byteArrayOutputStream);
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Exception while encoding CardSecurityFile", (Throwable) e);
            return null;
        }
    }

    public byte[] getEncryptedDigest() {
        return this.encryptedDigest;
    }

    public Collection<PACEInfo> getPACEInfos() {
        ArrayList arrayList = new ArrayList(this.securityInfos.size());
        for (SecurityInfo securityInfo : this.securityInfos) {
            if (securityInfo instanceof PACEInfo) {
                arrayList.add((PACEInfo) securityInfo);
            }
        }
        return arrayList;
    }

    public Collection<SecurityInfo> getSecurityInfos() {
        return this.securityInfos;
    }

    public int hashCode() {
        return (this.securityInfos.hashCode() * 3) + 63;
    }

    public void readContent(InputStream inputStream) throws IOException {
        e4 signedData = SignedDataUtil.readSignedData(inputStream);
        this.digestAlgorithm = SignedDataUtil.getSignerInfoDigestAlgorithm(signedData);
        this.digestEncryptionAlgorithm = SignedDataUtil.getDigestEncryptionAlgorithm(signedData);
        this.certificate = SignedDataUtil.getDocSigningCertificate(signedData);
        this.securityInfos = getSecurityInfos(signedData);
        this.encryptedDigest = SignedDataUtil.getEncryptedDigest(signedData);
    }

    public String toString() {
        return "CardSecurityFile [" + this.securityInfos.toString() + "]";
    }

    public void writeContent(OutputStream outputStream) throws IOException {
        try {
            b4 contentInfo = toContentInfo(CONTENT_TYPE_OID, this.securityInfos);
            SignedDataUtil.writeData(SignedDataUtil.createSignedData(this.digestAlgorithm, this.digestEncryptionAlgorithm, CONTENT_TYPE_OID, contentInfo, this.encryptedDigest, this.certificate), outputStream);
        } catch (NoSuchAlgorithmException e) {
            throw new IOException("Unsupported algorithm", e);
        } catch (CertificateException e2) {
            throw new IOException("Certificate exception during SignedData creation", e2);
        } catch (GeneralSecurityException e3) {
            throw new IOException("General security exception", e3);
        }
    }

    public CardSecurityFile(String str, String str2, Collection<SecurityInfo> collection, PrivateKey privateKey, X509Certificate x509Certificate, String str3) {
        this(str, str2, collection, (byte[]) null, x509Certificate);
        this.encryptedDigest = SignedDataUtil.signData(str, str2, CONTENT_TYPE_OID, toContentInfo(CONTENT_TYPE_OID, collection), privateKey, str3);
    }

    public static Set<SecurityInfo> getSecurityInfos(e4 e4Var) throws Throwable {
        m1 content = SignedDataUtil.getContent(e4Var);
        if (!(content instanceof p1)) {
            throw new IOException("Was expecting an ASN1Set, found " + content.getClass());
        }
        p1 p1Var = (p1) content;
        HashSet hashSet = new HashSet();
        for (int i = 0; i < p1Var.k(); i++) {
            try {
                SecurityInfo securityInfo = SecurityInfo.getInstance(p1Var.a(i).b());
                if (securityInfo == null) {
                    LOGGER.log(Level.WARNING, "Could not parse, skipping security info");
                } else {
                    hashSet.add(securityInfo);
                }
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Exception while parsing, skipping security info", (Throwable) e);
            }
        }
        return hashSet;
    }

    public CardSecurityFile(String str, String str2, Collection<SecurityInfo> collection, byte[] bArr, X509Certificate x509Certificate) {
        if (collection == null) {
            throw new IllegalArgumentException("Null securityInfos");
        }
        if (x509Certificate != null) {
            this.digestAlgorithm = str;
            this.digestEncryptionAlgorithm = str2;
            this.securityInfos = new HashSet(collection);
            this.encryptedDigest = bArr;
            this.certificate = x509Certificate;
            return;
        }
        throw new IllegalArgumentException("Null certificate");
    }

    public CardSecurityFile(InputStream inputStream) throws IOException {
        readContent(inputStream);
    }
}
