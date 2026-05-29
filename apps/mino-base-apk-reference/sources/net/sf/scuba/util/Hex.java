package net.sf.scuba.util;

import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.google.common.primitives.UnsignedBytes;

/* loaded from: classes3.dex */
public class Hex {
    public static final String HEXCHARS = "0123456789abcdefABCDEF";
    public static final boolean LEFT = true;
    public static final String PRINTABLE = " .,:;'`\"<>()[]{}?/\\!@#$%^&*_-=+|~0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final boolean RIGHT = false;

    public static String byteToHexString(byte b) {
        int i = b & UnsignedBytes.MAX_VALUE;
        return ((i < 16 ? "0" : "") + Integer.toHexString(i)).toUpperCase();
    }

    public static String bytesToASCIIString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            char c = (char) b;
            if (PRINTABLE.indexOf(c) < 0) {
                c = '.';
            }
            sb.append(Character.toString(c));
        }
        return sb.toString();
    }

    public static String[] bytesToASCIIStrings(byte[] bArr, int i) {
        byte[][] bArrSplit = split(bArr, i);
        String[] strArr = new String[bArrSplit.length];
        for (int i2 = 0; i2 < bArrSplit.length; i2++) {
            strArr[i2] = bytesToASCIIString(bArrSplit[i2]);
        }
        return strArr;
    }

    public static String bytesToHexString(byte[] bArr) {
        return bytesToHexString(bArr, 1000);
    }

    public static String bytesToPrettyString(byte[] bArr) {
        return bytesToPrettyString(bArr, 16, true, 4, null, true);
    }

    public static String bytesToSpacedHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < bArr.length) {
            sb.append(byteToHexString(bArr[i]));
            sb.append(i < bArr.length + (-1) ? " " : "");
            i++;
        }
        return sb.toString().toUpperCase();
    }

    public static String[] bytesToSpacedHexStrings(byte[] bArr, int i, int i2) {
        byte[][] bArrSplit = split(bArr, i);
        String[] strArr = new String[bArrSplit.length];
        for (int i3 = 0; i3 < bArrSplit.length; i3++) {
            strArr[i3] = pad(bytesToSpacedHexString(bArrSplit[i3]), i2, ' ', false);
        }
        return strArr;
    }

    public static int hexDigitToInt(char c) {
        switch (c) {
            case '0':
                return 0;
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
                return 6;
            case '7':
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            default:
                switch (c) {
                    case 'A':
                        return 10;
                    case 'B':
                        return 11;
                    case 'C':
                        return 12;
                    case 'D':
                        return 13;
                    case 'E':
                        return 14;
                    case 'F':
                        return 15;
                    default:
                        switch (c) {
                            case 'a':
                                return 10;
                            case 'b':
                                return 11;
                            case 'c':
                                return 12;
                            case 'd':
                                return 13;
                            case 'e':
                                return 14;
                            case 'f':
                                return 15;
                            default:
                                throw new NumberFormatException();
                        }
                }
        }
    }

    public static byte hexStringToByte(String str) {
        byte[] bArrHexStringToBytes = hexStringToBytes(str);
        if (bArrHexStringToBytes == null || bArrHexStringToBytes.length != 1) {
            throw new NumberFormatException();
        }
        return bArrHexStringToBytes[0];
    }

    public static byte[] hexStringToBytes(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isWhitespace(cCharAt)) {
                if (HEXCHARS.indexOf(cCharAt) < 0) {
                    throw new NumberFormatException();
                }
                sb.append(cCharAt);
            }
        }
        if (sb.length() % 2 != 0) {
            sb.insert(0, "0");
        }
        byte[] bArr = new byte[sb.length() / 2];
        for (int i2 = 0; i2 < sb.length(); i2 += 2) {
            bArr[i2 / 2] = (byte) (((hexDigitToInt(sb.charAt(i2)) & 255) << 4) | (hexDigitToInt(sb.charAt(i2 + 1)) & 255));
        }
        return bArr;
    }

    public static int hexStringToInt(String str) {
        byte[] bArrHexStringToBytes = hexStringToBytes(str);
        if (bArrHexStringToBytes == null || bArrHexStringToBytes.length != 4) {
            throw new NumberFormatException();
        }
        return (bArrHexStringToBytes[3] & UnsignedBytes.MAX_VALUE) | ((bArrHexStringToBytes[0] & UnsignedBytes.MAX_VALUE) << 24) | ((bArrHexStringToBytes[1] & UnsignedBytes.MAX_VALUE) << 16) | ((bArrHexStringToBytes[2] & UnsignedBytes.MAX_VALUE) << 8);
    }

    public static short hexStringToShort(String str) {
        byte[] bArrHexStringToBytes = hexStringToBytes(str);
        if (bArrHexStringToBytes == null || bArrHexStringToBytes.length != 2) {
            throw new NumberFormatException();
        }
        return (short) ((bArrHexStringToBytes[1] & UnsignedBytes.MAX_VALUE) | ((bArrHexStringToBytes[0] & UnsignedBytes.MAX_VALUE) << 8));
    }

    public static String intToHexString(int i) {
        return ((i < 268435456 ? "0" : "") + (i < 16777216 ? "0" : "") + (i < 1048576 ? "0" : "") + (i < 65536 ? "0" : "") + (i < 4096 ? "0" : "") + (i < 256 ? "0" : "") + (i >= 16 ? "" : "0") + Integer.toHexString(i)).toUpperCase();
    }

    public static String pad(String str, int i, char c, boolean z) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        if (length >= i) {
            return str;
        }
        int i2 = i - length;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(c);
        }
        return (z ? sb.append(str) : new StringBuilder().append(str).append(sb.toString())).toString();
    }

    public static String shortToHexString(short s) {
        int i = 65535 & s;
        String strSubstring = (i < 4096 ? "0" : "") + (i < 256 ? "0" : "") + (i >= 16 ? "" : "0") + Integer.toHexString(s);
        if (strSubstring.length() > 4) {
            strSubstring = strSubstring.substring(strSubstring.length() - 4, strSubstring.length());
        }
        return strSubstring.toUpperCase();
    }

    public static byte[][] split(byte[] bArr, int i) {
        int length = bArr.length / i;
        int length2 = bArr.length % i;
        byte[][] bArr2 = new byte[(length2 > 0 ? 1 : 0) + length][];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            byte[] bArr3 = new byte[i];
            bArr2[i3] = bArr3;
            System.arraycopy(bArr, i2, bArr3, 0, i);
            i2 += i;
        }
        if (length2 > 0) {
            byte[] bArr4 = new byte[length2];
            bArr2[length] = bArr4;
            System.arraycopy(bArr, i2, bArr4, 0, length2);
        }
        return bArr2;
    }

    public static String toHexString(byte[] bArr) {
        return bytesToHexString(bArr, 0, bArr.length, 1000);
    }

    public static String bytesToHexString(byte[] bArr, int i) {
        return bArr == null ? "NULL" : bytesToHexString(bArr, 0, bArr.length, i);
    }

    public static String bytesToPrettyString(byte[] bArr, int i, boolean z, int i2, String str, boolean z2) {
        StringBuilder sb = new StringBuilder();
        String[] strArrBytesToSpacedHexStrings = bytesToSpacedHexStrings(bArr, i, i * 3);
        String[] strArrBytesToASCIIStrings = bytesToASCIIStrings(bArr, i);
        int i3 = 0;
        while (i3 < strArrBytesToSpacedHexStrings.length) {
            if (z) {
                sb.append(pad(Integer.toHexString(i3 * i).toUpperCase(), i2, '0', true) + ": ");
            } else {
                sb.append(pad(i3 == 0 ? str : "", i2, ' ', true) + " ");
            }
            sb.append(strArrBytesToSpacedHexStrings[i3]);
            if (z2) {
                sb.append(" " + strArrBytesToASCIIStrings[i3]);
            }
            sb.append(SignParameters.NEW_LINE);
            i3++;
        }
        return sb.toString();
    }

    public static String toHexString(byte[] bArr, int i) {
        return bytesToHexString(bArr, 0, bArr.length, i);
    }

    public static String bytesToHexString(byte[] bArr, int i, int i2, int i3) {
        if (bArr == null) {
            return "NULL";
        }
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 != 0 && i4 % i3 == 0) {
                sb.append(SignParameters.NEW_LINE);
            }
            sb.append(byteToHexString(bArr[i + i4]));
        }
        return sb.toString();
    }

    public static String bytesToHexString(byte[] bArr, int i, int i2) {
        return bytesToHexString(bArr, i, i2, 1000);
    }
}
