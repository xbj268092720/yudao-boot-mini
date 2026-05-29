package net.sf.scuba.smartcards;

import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.alipay.sdk.m.p.a;
import java.math.BigInteger;
import net.sf.scuba.util.Hex;
import org.jmrtd.cbeff.ISO781611;

/* loaded from: classes3.dex */
public class ISOFileInfo extends FileInfo {
    public static final byte A0 = -96;
    public static final byte A1 = -95;
    public static final byte A2 = -94;
    public static final byte A5 = -91;
    public static final byte AB = -85;
    public static final byte AC = -84;
    public static final byte CHANNEL_SECURITY = -114;
    public static final byte DATA_BYTES1 = Byte.MIN_VALUE;
    public static final byte DATA_BYTES2 = -127;
    public static final byte DF_NAME = -124;
    public static final byte ENV_TEMP_EF = -115;
    public static final byte FCI_BYTE = 111;
    public static final byte FCI_EXT = -121;
    public static final byte FCP_BYTE = 98;
    public static final byte FILE_DESCRIPTOR = -126;
    public static final byte FILE_IDENTIFIER = -125;
    public static final byte FMD_BYTE = 100;
    public static final byte LCS_BYTE = -118;
    public static final byte PROP_INFO = -123;
    public static final byte SECURITY_ATTR_COMPACT = -116;
    public static final byte SECURITY_ATTR_EXP = -117;
    public static final byte SECURITY_ATTR_PROP = -122;
    public static final byte SHORT_EF = -120;
    public byte[] a0;
    public byte[] a1;
    public byte[] a2;
    public byte[] a5;
    public byte[] ab;
    public byte[] ac;
    public byte channelSecurity;
    public byte dataCodingByte;
    public byte descriptorByte;
    public byte[] dfName;
    public short envTempEF;
    public short fciExt;
    public short fid;
    public int fileLength;
    public int fileLengthFCI;
    public byte lcsByte;
    public byte mainTag;
    public short maxRecordSize;
    public short maxRecordsCount;
    public byte[] propInfo;
    public byte[] secAttrCompact;
    public byte[] secAttrExp;
    public byte[] secAttrProp;
    public byte shortEF;

    public ISOFileInfo(byte[] bArr) throws CardServiceException {
        byte b;
        int i;
        byte[] bArr2;
        int i2;
        this.mainTag = (byte) -1;
        this.fileLength = -1;
        this.fileLengthFCI = -1;
        this.descriptorByte = (byte) -1;
        this.dataCodingByte = (byte) -1;
        this.maxRecordSize = (short) -1;
        this.maxRecordsCount = (short) -1;
        this.fid = (short) -1;
        this.dfName = null;
        this.propInfo = null;
        this.secAttrProp = null;
        this.secAttrExp = null;
        this.secAttrCompact = null;
        this.fciExt = (short) -1;
        this.envTempEF = (short) -1;
        this.shortEF = (byte) -1;
        this.lcsByte = (byte) -1;
        this.channelSecurity = (byte) -1;
        this.a0 = null;
        this.a1 = null;
        this.a2 = null;
        this.a5 = null;
        this.ab = null;
        this.ac = null;
        if (bArr.length != 0) {
            byte b2 = bArr[0];
            if (b2 != 111 && b2 != 98 && b2 != 100) {
                throw new CardServiceException("Malformed FCI data");
            }
            this.mainTag = b2;
            int i3 = bArr[1];
            byte[] bArr3 = new byte[i3];
            System.arraycopy(bArr, 2, bArr3, 0, i3);
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 + 1;
                try {
                    b = bArr3[i4];
                    int i6 = i5 + 1;
                    i = bArr3[i5];
                    bArr2 = new byte[i];
                    System.arraycopy(bArr3, i6, bArr2, 0, i);
                    i2 = i6 + i;
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw new CardServiceException("Malformed FCI.");
                }
                if (b == -91) {
                    byte[] bArr4 = new byte[i];
                    this.a5 = bArr4;
                    System.arraycopy(bArr2, 0, bArr4, 0, i);
                } else if (b == -85) {
                    byte[] bArr5 = new byte[i];
                    this.ab = bArr5;
                    System.arraycopy(bArr2, 0, bArr5, 0, i);
                } else {
                    if (b != -84) {
                        switch (b) {
                            case a.g /* -128 */:
                                this.fileLength = new BigInteger(bArr2).abs().intValue();
                                continue;
                            case -127:
                                checkLen(i, 2);
                                this.fileLengthFCI = new BigInteger(bArr2).intValue();
                                continue;
                            case -126:
                                checkLen(i, 1, 6);
                                this.descriptorByte = bArr2[0];
                                if (1 != i) {
                                    this.dataCodingByte = bArr2[1];
                                    if (2 == i) {
                                        break;
                                    } else {
                                        int i7 = 3;
                                        if (i == 3) {
                                            this.maxRecordSize = bArr2[2];
                                        } else {
                                            this.maxRecordSize = new BigInteger(new byte[]{bArr2[2], bArr2[3]}).shortValue();
                                            i7 = 4;
                                        }
                                        if (i7 != i) {
                                            if (i != 5) {
                                                this.maxRecordsCount = new BigInteger(new byte[]{bArr2[i7], bArr2[i7 + 1]}).shortValue();
                                                break;
                                            } else {
                                                this.maxRecordsCount = bArr2[i7];
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            case -125:
                                checkLen(i, 2);
                                this.fid = new BigInteger(bArr2).shortValue();
                                continue;
                            case -124:
                                checkLen(i, 0, 16);
                                byte[] bArr6 = new byte[i];
                                this.dfName = bArr6;
                                System.arraycopy(bArr2, 0, bArr6, 0, i);
                                continue;
                            case -123:
                                byte[] bArr7 = new byte[i];
                                this.propInfo = bArr7;
                                System.arraycopy(bArr2, 0, bArr7, 0, i);
                                continue;
                            case -122:
                                byte[] bArr8 = new byte[i];
                                this.secAttrProp = bArr8;
                                System.arraycopy(bArr2, 0, bArr8, 0, i);
                                continue;
                            case -121:
                                checkLen(i, 2);
                                this.fciExt = new BigInteger(bArr2).shortValue();
                                continue;
                            case -120:
                                checkLen(i, 0, 1);
                                if (i != 0) {
                                    this.shortEF = bArr2[0];
                                    break;
                                } else {
                                    this.shortEF = (byte) 0;
                                    continue;
                                }
                            default:
                                switch (b) {
                                    case -118:
                                        checkLen(i, 1);
                                        this.lcsByte = bArr2[0];
                                        continue;
                                    case -117:
                                        byte[] bArr9 = new byte[i];
                                        this.secAttrExp = bArr9;
                                        System.arraycopy(bArr2, 0, bArr9, 0, i);
                                        continue;
                                    case -116:
                                        byte[] bArr10 = new byte[i];
                                        this.secAttrCompact = bArr10;
                                        System.arraycopy(bArr2, 0, bArr10, 0, i);
                                        continue;
                                    case -115:
                                        checkLen(i, 2);
                                        this.envTempEF = new BigInteger(bArr2).shortValue();
                                        continue;
                                    case -114:
                                        checkLen(i, 1);
                                        this.channelSecurity = bArr2[0];
                                        continue;
                                        continue;
                                    default:
                                        switch (b) {
                                            case -96:
                                                byte[] bArr11 = new byte[i];
                                                this.a0 = bArr11;
                                                System.arraycopy(bArr2, 0, bArr11, 0, i);
                                                continue;
                                            case ISO781611.BIOMETRIC_HEADER_TEMPLATE_BASE_TAG /* -95 */:
                                                byte[] bArr12 = new byte[i];
                                                this.a1 = bArr12;
                                                System.arraycopy(bArr2, 0, bArr12, 0, i);
                                                continue;
                                            case -94:
                                                byte[] bArr13 = new byte[i];
                                                this.a2 = bArr13;
                                                System.arraycopy(bArr2, 0, bArr13, 0, i);
                                                continue;
                                                continue;
                                            default:
                                                throw new CardServiceException("Malformed FCI: unrecognized tag.");
                                        }
                                }
                        }
                        throw new CardServiceException("Malformed FCI.");
                    }
                    byte[] bArr14 = new byte[i];
                    this.ac = bArr14;
                    System.arraycopy(bArr2, 0, bArr14, 0, i);
                }
                i4 = i2;
            }
        }
    }

    public static byte[] catArray(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static void checkLen(int i, int i2) throws CardServiceException {
        if (i != i2) {
            throw new CardServiceException("Malformed FCI.");
        }
    }

    public static byte[] getArray(byte b, byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 2];
        bArr2[0] = b;
        bArr2[1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        return bArr2;
    }

    @Override // net.sf.scuba.smartcards.FileInfo
    public short getFID() {
        return this.fid;
    }

    @Override // net.sf.scuba.smartcards.FileInfo
    public int getFileLength() {
        return this.fileLength;
    }

    public String toString() {
        return "Length: " + this.fileLength + "\nLength FCI: " + this.fileLengthFCI + "\nDesc byte: " + ((int) this.descriptorByte) + "\nData byte: " + ((int) this.dataCodingByte) + "\nRecord size: " + ((int) this.maxRecordSize) + "\nRecord count: " + ((int) this.maxRecordsCount) + "\nFID: " + Hex.shortToHexString(this.fid) + "\nDF name: " + Hex.bytesToHexString(this.dfName) + "\npropInfo: " + Hex.bytesToHexString(this.propInfo) + "\nsecAttrProp: " + Hex.bytesToHexString(this.secAttrProp) + "\nsecAttrExp: " + Hex.bytesToHexString(this.secAttrExp) + "\nsecAttrComp: " + Hex.bytesToHexString(this.secAttrCompact) + "\nFCI ext: " + Hex.shortToHexString(this.fciExt) + "\nEF env temp: " + Hex.shortToHexString(this.envTempEF) + "\nShort EF: " + Hex.byteToHexString(this.shortEF) + "\nLCS byte: " + Hex.byteToHexString(this.lcsByte) + "\nChannel sec: " + Hex.byteToHexString(this.channelSecurity) + "\na0: " + Hex.bytesToHexString(this.a0) + "\na1: " + Hex.bytesToHexString(this.a1) + "\na2: " + Hex.bytesToHexString(this.a2) + "\na5: " + Hex.bytesToHexString(this.a5) + "\nab: " + Hex.bytesToHexString(this.ab) + "\nac: " + Hex.bytesToHexString(this.ac) + SignParameters.NEW_LINE;
    }

    public static void checkLen(int i, int i2, int i3) throws CardServiceException {
        if (i < i2 || i > i3) {
            throw new CardServiceException("Malformed FCI.");
        }
    }
}
