package org.jmrtd;

import com.alipay.alipaysecuritysdk.common.exception.ErrorCode;
import java.security.GeneralSecurityException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes3.dex */
public class BACKey implements BACKeySpec {
    public static final String SDF = "yyMMdd";
    public static final long serialVersionUID = -1059774581180524710L;
    public String dateOfBirth;
    public String dateOfExpiry;
    public String documentNumber;

    public BACKey() {
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(BACKey.class)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        BACKey bACKey = (BACKey) obj;
        return this.documentNumber.equals(bACKey.documentNumber) && this.dateOfBirth.equals(bACKey.dateOfBirth) && this.dateOfExpiry.equals(bACKey.dateOfExpiry);
    }

    @Override // org.jmrtd.AccessKeySpec
    public String getAlgorithm() {
        return "BAC";
    }

    @Override // org.jmrtd.BACKeySpec
    public String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Override // org.jmrtd.BACKeySpec
    public String getDateOfExpiry() {
        return this.dateOfExpiry;
    }

    @Override // org.jmrtd.BACKeySpec
    public String getDocumentNumber() {
        return this.documentNumber;
    }

    @Override // org.jmrtd.AccessKeySpec
    public byte[] getKey() {
        try {
            return Util.computeKeySeed(this.documentNumber, this.dateOfBirth, this.dateOfExpiry, "SHA-1", true);
        } catch (GeneralSecurityException e) {
            throw new IllegalArgumentException("Unexpected exception", e);
        }
    }

    public int hashCode() {
        String str = this.documentNumber;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + ErrorCode.E_KERNEL_BIN_TOO_LARGE) * 61;
        String str2 = this.dateOfBirth;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 61;
        String str3 = this.dateOfExpiry;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public void setDateOfBirth(String str) {
        this.dateOfBirth = str;
    }

    public void setDateOfExpiry(String str) {
        this.dateOfExpiry = str;
    }

    public void setDocumentNumber(String str) {
        this.documentNumber = str;
    }

    public String toString() {
        return this.documentNumber + ", " + this.dateOfBirth + ", " + this.dateOfExpiry;
    }

    public BACKey(String str, Date date, Date date2) {
        this(str, toString(date), toString(date2));
    }

    public static synchronized String toString(Date date) {
        return new SimpleDateFormat(SDF).format(date);
    }

    public BACKey(String str, String str2, String str3) {
        if (str != null) {
            if (str2 != null && str2.length() == 6) {
                if (str3 != null && str3.length() == 6) {
                    StringBuilder sb = new StringBuilder(str);
                    while (sb.length() < 9) {
                        sb.append('<');
                    }
                    this.documentNumber = sb.toString().trim();
                    this.dateOfBirth = str2;
                    this.dateOfExpiry = str3;
                    return;
                }
                throw new IllegalArgumentException("Illegal date: " + str3);
            }
            throw new IllegalArgumentException("Illegal date: " + str2);
        }
        throw new IllegalArgumentException("Illegal document number");
    }
}
