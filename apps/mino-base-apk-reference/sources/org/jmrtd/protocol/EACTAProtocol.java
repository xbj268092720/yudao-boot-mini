package org.jmrtd.protocol;

import com.eidlink.idocr.e.ka;
import com.eidlink.idocr.e.la;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.util.List;
import javax.crypto.interfaces.DHPublicKey;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.tlv.TLVOutputStream;
import net.sf.scuba.tlv.TLVUtil;
import org.jmrtd.APDULevelEACTACapable;
import org.jmrtd.Util;
import org.jmrtd.cert.CVCAuthorizationTemplate;
import org.jmrtd.cert.CVCPrincipal;
import org.jmrtd.cert.CardVerifiableCertificate;
import org.jmrtd.lds.icao.MRZInfo;

/* loaded from: classes3.dex */
public class EACTAProtocol {
    public static final Provider BC_PROVIDER = Util.getBouncyCastleProvider();
    public static final int TAG_CVCERTIFICATE_SIGNATURE = 24375;
    public APDULevelEACTACapable service;
    public SecureMessagingWrapper wrapper;

    public EACTAProtocol(APDULevelEACTACapable aPDULevelEACTACapable, SecureMessagingWrapper secureMessagingWrapper) {
        this.service = aPDULevelEACTACapable;
        this.wrapper = secureMessagingWrapper;
    }

    public static byte[] deriveIdentifier(String str) {
        int length = str.length();
        byte[] bArr = new byte[length + 1];
        try {
            System.arraycopy(str.getBytes("ISO-8859-1"), 0, bArr, 0, length);
            bArr[length] = (byte) MRZInfo.checkDigit(str);
            return bArr;
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("Unsupported encoding", e);
        }
    }

    public static byte[] getKeyData(String str, PublicKey publicKey) {
        if ("DH".equals(str)) {
            return ((DHPublicKey) publicKey).getY().toByteArray();
        }
        if ("ECDH".equals(str)) {
            return ((la) publicKey).a().a(false);
        }
        throw new IllegalArgumentException("Unsupported agreement algorithm " + str);
    }

    public synchronized EACTAResult doEACTA(CVCPrincipal cVCPrincipal, List<CardVerifiableCertificate> list, PrivateKey privateKey, String str, EACCAResult eACCAResult, String str2) {
        return doTA(cVCPrincipal, list, privateKey, str, eACCAResult, deriveIdentifier(str2));
    }

    public synchronized EACTAResult doTA(CVCPrincipal cVCPrincipal, List<CardVerifiableCertificate> list, PrivateKey privateKey, String str, EACCAResult eACCAResult, PACEResult pACEResult) {
        try {
        } catch (NoSuchAlgorithmException e) {
            throw new CardServiceException("No such algorithm", e);
        }
        return doTA(cVCPrincipal, list, privateKey, str, eACCAResult, deriveIdentifier(pACEResult));
    }

    public synchronized EACTAResult doTA(CVCPrincipal cVCPrincipal, List<CardVerifiableCertificate> list, PrivateKey privateKey, String str, EACCAResult eACCAResult, byte[] bArr) {
        byte[] bArrSendGetChallenge;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    byte[] keyHash = eACCAResult.getKeyHash();
                    if (keyHash != null) {
                        CardVerifiableCertificate cardVerifiableCertificate = list.get(0);
                        if (CVCAuthorizationTemplate.Role.CVCA.equals(cardVerifiableCertificate.getAuthorizationTemplate().getRole())) {
                            CVCPrincipal holderReference = cardVerifiableCertificate.getHolderReference();
                            if (cVCPrincipal != null && !cVCPrincipal.equals(holderReference)) {
                                throw new CardServiceException("First certificate holds wrong authority, found \"" + holderReference.getName() + "\", expected \"" + cVCPrincipal.getName() + "\"");
                            }
                            if (cVCPrincipal == null) {
                                cVCPrincipal = holderReference;
                            }
                            list.remove(0);
                        }
                        CVCPrincipal authorityReference = cardVerifiableCertificate.getAuthorityReference();
                        if (cVCPrincipal != null && !cVCPrincipal.equals(authorityReference)) {
                            throw new CardServiceException("First certificate not signed by expected CA, found " + authorityReference.getName() + ", expected " + cVCPrincipal.getName());
                        }
                        if (cVCPrincipal == null) {
                            cVCPrincipal = authorityReference;
                        }
                        CardVerifiableCertificate cardVerifiableCertificate2 = list.get(list.size() - 1);
                        CVCAuthorizationTemplate.Role role = cardVerifiableCertificate2.getAuthorizationTemplate().getRole();
                        if (CVCAuthorizationTemplate.Role.IS.equals(role)) {
                            for (CardVerifiableCertificate cardVerifiableCertificate3 : list) {
                                try {
                                    this.service.sendMSESetDST(this.wrapper, TLVUtil.wrapDO(131, cardVerifiableCertificate3.getAuthorityReference().getName().getBytes("ISO-8859-1")));
                                    byte[] certBodyData = cardVerifiableCertificate3.getCertBodyData();
                                    byte[] signature = cardVerifiableCertificate3.getSignature();
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    TLVOutputStream tLVOutputStream = new TLVOutputStream(byteArrayOutputStream);
                                    tLVOutputStream.writeTag(TAG_CVCERTIFICATE_SIGNATURE);
                                    tLVOutputStream.writeValue(signature);
                                    tLVOutputStream.close();
                                    this.service.sendPSOExtendedLengthMode(this.wrapper, certBodyData, byteArrayOutputStream.toByteArray());
                                } catch (CardServiceException e) {
                                    throw e;
                                } catch (Exception e2) {
                                    throw new CardServiceException("Exception", e2);
                                }
                            }
                            if (privateKey != null) {
                                this.service.sendMSESetATExtAuth(this.wrapper, TLVUtil.wrapDO(131, cardVerifiableCertificate2.getHolderReference().getName().getBytes("ISO-8859-1")));
                                bArrSendGetChallenge = this.service.sendGetChallenge(this.wrapper);
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                byteArrayOutputStream2.write(bArr);
                                byteArrayOutputStream2.write(bArrSendGetChallenge);
                                byteArrayOutputStream2.write(keyHash);
                                byteArrayOutputStream2.close();
                                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                String sigAlgName = cardVerifiableCertificate2.getSigAlgName();
                                if (sigAlgName != null) {
                                    Signature signature2 = Signature.getInstance(sigAlgName, BC_PROVIDER);
                                    signature2.initSign(privateKey);
                                    signature2.update(byteArray);
                                    byte[] bArrSign = signature2.sign();
                                    if (sigAlgName.toUpperCase().endsWith("ECDSA")) {
                                        bArrSign = Util.getRawECDSASignature(bArrSign, (int) Math.ceil(((ka) privateKey).b().a().i() / 8.0d));
                                    }
                                    this.service.sendMutualAuthenticate(this.wrapper, bArrSign);
                                } else {
                                    throw new IllegalStateException("Could not determine signature algorithm for terminal certificate " + cardVerifiableCertificate2.getHolderReference().getName());
                                }
                            } else {
                                throw new CardServiceException("No terminal key");
                            }
                        } else {
                            throw new CardServiceException("Last certificate in chain (" + cardVerifiableCertificate2.getHolderReference().getName() + ") does not have role IS, but has role " + role);
                        }
                    } else {
                        throw new IllegalArgumentException("CA key hash is null");
                    }
                }
            } catch (CardServiceException e3) {
                throw e3;
            } catch (Exception e4) {
                throw new CardServiceException("Exception", e4);
            }
        }
        throw new IllegalArgumentException("Need at least 1 certificate to perform TA, found: " + list);
        return new EACTAResult(eACCAResult, cVCPrincipal, list, privateKey, null, bArrSendGetChallenge);
    }

    public static byte[] deriveIdentifier(PACEResult pACEResult) throws NoSuchAlgorithmException {
        String agreementAlg = pACEResult.getAgreementAlg();
        PublicKey pICCPublicKey = pACEResult.getPICCPublicKey();
        if ("DH".equals(agreementAlg)) {
            return MessageDigest.getInstance("SHA-1").digest(getKeyData(agreementAlg, pICCPublicKey));
        }
        if ("ECDH".equals(agreementAlg)) {
            return Util.alignKeyDataToSize(Util.i2os(((la) pICCPublicKey).a().b().l()), (int) Math.ceil(r5.b().a().i() / 8.0d));
        }
        throw new NoSuchAlgorithmException("Unsupported agreement algorithm " + agreementAlg);
    }
}
