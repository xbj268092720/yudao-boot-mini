package org.ejbca.cvc.example;

import com.alipay.sdk.m.p.d;
import com.eidlink.idocr.e.ma;
import java.io.File;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.Security;
import org.ejbca.cvc.AuthorizationRoleEnum;
import org.ejbca.cvc.CAReferenceField;
import org.ejbca.cvc.CertificateGenerator;
import org.ejbca.cvc.CertificateParser;
import org.ejbca.cvc.HolderReferenceField;

/* loaded from: classes3.dex */
public final class GenerateCert {
    public static void main(String[] strArr) throws Throwable {
        try {
            Security.addProvider(new ma());
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(d.a, "BC");
            keyPairGenerator.initialize(1024, new SecureRandom());
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            CAReferenceField cAReferenceField = new CAReferenceField("SE", "PASS-CVCA", "00111");
            HolderReferenceField holderReferenceField = new HolderReferenceField(cAReferenceField.getCountry(), cAReferenceField.getMnemonic(), cAReferenceField.getSequence());
            FileHelper.writeFile(new File("C:/cv_certs/mycert1.cvcert"), CertificateGenerator.createTestCertificate(keyPairGenerateKeyPair.getPublic(), keyPairGenerateKeyPair.getPrivate(), cAReferenceField, holderReferenceField, "SHA1WithRSA", AuthorizationRoleEnum.IS).getDEREncoded());
            System.out.println(CertificateParser.parseCertificate(FileHelper.loadFile(new File("C:/cv_certs/mycert1.cvcert"))).getAsText(""));
        } catch (Exception unused) {
        }
    }
}
