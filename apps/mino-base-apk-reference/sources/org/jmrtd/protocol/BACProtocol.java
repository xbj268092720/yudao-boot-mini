package org.jmrtd.protocol;

import com.google.common.primitives.UnsignedBytes;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.SecretKey;
import net.sf.scuba.smartcards.CardServiceException;
import org.jmrtd.APDULevelBACCapable;
import org.jmrtd.AccessKeySpec;
import org.jmrtd.BACKeySpec;
import org.jmrtd.Util;

/* loaded from: classes3.dex */
public class BACProtocol {
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public int maxTranceiveLength;
    public Random random = new SecureRandom();
    public APDULevelBACCapable service;
    public boolean shouldCheckMAC;

    public BACProtocol(APDULevelBACCapable aPDULevelBACCapable, int i, boolean z) {
        this.service = aPDULevelBACCapable;
        this.maxTranceiveLength = i;
        this.shouldCheckMAC = z;
    }

    public static byte[] computeKeySeedForBAC(BACKeySpec bACKeySpec) {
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
            return computeKeySeedForBAC(fixDocumentNumber(documentNumber), dateOfBirth, dateOfExpiry);
        }
        throw new IllegalArgumentException("Wrong document number. Found " + documentNumber);
    }

    public static long computeSendSequenceCounter(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 8 || bArr2 == null || bArr2.length != 8) {
            throw new IllegalStateException("Wrong length input");
        }
        long j = 0;
        for (int i = 4; i < 8; i++) {
            j = (j << 8) + (bArr[i] & UnsignedBytes.MAX_VALUE);
        }
        for (int i2 = 4; i2 < 8; i2++) {
            j = (j << 8) + (bArr2[i2] & UnsignedBytes.MAX_VALUE);
        }
        return j;
    }

    private SecureMessagingWrapper doBACStep(SecretKey secretKey, SecretKey secretKey2) throws CardServiceException {
        try {
            byte[] bArrSendGetChallenge = this.service.sendGetChallenge();
            byte[] bArr = new byte[8];
            this.random.nextBytes(bArr);
            byte[] bArr2 = new byte[16];
            this.random.nextBytes(bArr2);
            try {
                byte[] bArr3 = new byte[16];
                System.arraycopy(this.service.sendMutualAuth(bArr, bArrSendGetChallenge, bArr2, secretKey, secretKey2), 16, bArr3, 0, 16);
                byte[] bArr4 = new byte[16];
                for (int i = 0; i < 16; i++) {
                    bArr4[i] = (byte) ((bArr2[i] & UnsignedBytes.MAX_VALUE) ^ (bArr3[i] & UnsignedBytes.MAX_VALUE));
                }
                return new DESedeSecureMessagingWrapper(Util.deriveKey(bArr4, 1), Util.deriveKey(bArr4, 2), this.maxTranceiveLength, this.shouldCheckMAC, computeSendSequenceCounter(bArrSendGetChallenge, bArr));
            } catch (CardServiceException e) {
                e.setType(2);
                throw e;
            }
        } catch (CardServiceException e2) {
            e2.setType(1);
            throw e2;
        }
    }

    public static String fixDocumentNumber(String str) {
        StringBuilder sb = new StringBuilder(str == null ? "" : str.replace('<', ' ').trim().replace(' ', '<'));
        while (sb.length() < 9) {
            sb.append('<');
        }
        return sb.toString();
    }

    public BACResult doBAC(AccessKeySpec accessKeySpec) throws CardServiceException {
        try {
            byte[] key = accessKeySpec.getKey();
            return new BACResult(accessKeySpec, doBACStep(Util.deriveKey(key, 1), Util.deriveKey(key, 2)));
        } catch (GeneralSecurityException e) {
            throw new CardServiceException("Error during BAC", e);
        } catch (CardServiceException e2) {
            LOGGER.log(Level.WARNING, "BAC failed", (Throwable) e2);
            throw e2;
        }
    }

    public BACResult doBAC(SecretKey secretKey, SecretKey secretKey2) {
        return new BACResult(doBACStep(secretKey, secretKey2));
    }

    public static byte[] computeKeySeedForBAC(String str, String str2, String str3) {
        return Util.computeKeySeed(str, str2, str3, "SHA-1", true);
    }
}
