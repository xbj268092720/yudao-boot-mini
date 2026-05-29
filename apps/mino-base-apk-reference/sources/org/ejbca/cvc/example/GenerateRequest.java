package org.ejbca.cvc.example;

import com.alipay.sdk.m.p.d;
import com.eidlink.idocr.e.ma;
import java.io.File;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.Security;
import org.ejbca.cvc.CAReferenceField;
import org.ejbca.cvc.CVCAuthenticatedRequest;
import org.ejbca.cvc.CVCertificate;
import org.ejbca.cvc.CertificateGenerator;
import org.ejbca.cvc.HolderReferenceField;

/* loaded from: classes3.dex */
public final class GenerateRequest {
    public static void main(String[] strArr) throws NoSuchAlgorithmException, NoSuchProviderException {
        try {
            Security.addProvider(new ma());
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(d.a, "BC");
            keyPairGenerator.initialize(1024, new SecureRandom());
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            CAReferenceField cAReferenceField = new CAReferenceField("SE", "PASSRD1", "00008");
            CVCertificate cVCertificateCreateRequest = CertificateGenerator.createRequest(keyPairGenerateKeyPair, "SHA256WITHRSAANDMGF1", new HolderReferenceField("SE", "PASSRD1", "00009"));
            System.out.println(cVCertificateCreateRequest.getAsText());
            CVCAuthenticatedRequest cVCAuthenticatedRequestCreateAuthenticatedRequest = CertificateGenerator.createAuthenticatedRequest(cVCertificateCreateRequest, keyPairGenerateKeyPair, "SHA256WITHRSAANDMGF1", cAReferenceField);
            System.out.println(cVCAuthenticatedRequestCreateAuthenticatedRequest.getAsText());
            FileHelper.writeFile(new File("C:/cv_certs/request1.cvcert"), cVCAuthenticatedRequestCreateAuthenticatedRequest.getDEREncoded());
        } catch (Exception unused) {
        }
    }
}
