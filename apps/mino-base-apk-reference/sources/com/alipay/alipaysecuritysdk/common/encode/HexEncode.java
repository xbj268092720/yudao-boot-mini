package com.alipay.alipaysecuritysdk.common.encode;

import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;

/* loaded from: classes.dex */
public class HexEncode {
    private static final a encoder = new a();

    private static void appendHex(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15)).append("0123456789ABCDEF".charAt(b & 15));
    }

    public static byte[] decode(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            a aVar = encoder;
            int length = bArr.length;
            aVar.getClass();
            int i = 0;
            int i2 = length + 0;
            while (i2 > 0 && aVar.a((char) bArr[i2 - 1])) {
                i2--;
            }
            while (i < i2) {
                while (i < i2) {
                    if (!aVar.a((char) bArr[i])) {
                        break;
                    }
                    i++;
                }
                int i3 = i + 1;
                byte b = aVar.b[bArr[i]];
                while (i3 < i2 && aVar.a((char) bArr[i3])) {
                    i3++;
                }
                int i4 = i3 + 1;
                byteArrayOutputStream.write((b << 4) | aVar.b[bArr[i3]]);
                i = i4;
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("exception decoding HexEncode string: " + e);
        }
    }

    public static byte[] encode(byte[] bArr) {
        return encode(bArr, 0, bArr.length);
    }

    public static String toHex(String str) {
        return toHex(str.getBytes());
    }

    public static byte[] encode(byte[] bArr, int i, int i2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.a(bArr, i, i2, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("exception encoding HexEncode string: " + e);
        }
    }

    public static String toHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            appendHex(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    public static class a {
        public final byte[] a = {ISO7816.INS_DECREASE, 49, ISO7816.INS_INCREASE, 51, ISO7816.INS_DECREASE_STAMPED, 53, 54, 55, 56, 57, 97, ISOFileInfo.FCP_BYTE, 99, ISOFileInfo.FMD_BYTE, 101, 102};
        public final byte[] b = new byte[128];

        public a() {
            a();
        }

        public void a() {
            int i = 0;
            while (true) {
                byte[] bArr = this.a;
                if (i >= bArr.length) {
                    byte[] bArr2 = this.b;
                    bArr2[65] = bArr2[97];
                    bArr2[66] = bArr2[98];
                    bArr2[67] = bArr2[99];
                    bArr2[68] = bArr2[100];
                    bArr2[69] = bArr2[101];
                    bArr2[70] = bArr2[102];
                    return;
                }
                this.b[bArr[i]] = (byte) i;
                i++;
            }
        }

        public final boolean a(char c) {
            return c == '\n' || c == '\r' || c == '\t' || c == ' ';
        }

        public int a(byte[] bArr, int i, int i2, OutputStream outputStream) throws IOException {
            for (int i3 = i; i3 < i + i2; i3++) {
                int i4 = bArr[i3] & UnsignedBytes.MAX_VALUE;
                outputStream.write(this.a[i4 >>> 4]);
                outputStream.write(this.a[i4 & 15]);
            }
            return i2 * 2;
        }

        public int a(String str, OutputStream outputStream) throws IOException {
            int length = str.length();
            while (length > 0 && a(str.charAt(length - 1))) {
                length--;
            }
            int i = 0;
            int i2 = 0;
            while (i < length) {
                while (i < length && a(str.charAt(i))) {
                    i++;
                }
                int i3 = i + 1;
                byte b = this.b[str.charAt(i)];
                while (i3 < length && a(str.charAt(i3))) {
                    i3++;
                }
                outputStream.write((b << 4) | this.b[str.charAt(i3)]);
                i2++;
                i = i3 + 1;
            }
            return i2;
        }
    }

    public static int encode(byte[] bArr, OutputStream outputStream) throws IOException {
        return encoder.a(bArr, 0, bArr.length, outputStream);
    }

    public static int encode(byte[] bArr, int i, int i2, OutputStream outputStream) throws IOException {
        return encoder.a(bArr, i, i2, outputStream);
    }

    public static byte[] decode(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.a(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("exception decoding HexEncode string: " + e);
        }
    }

    public static int decode(String str, OutputStream outputStream) throws IOException {
        return encoder.a(str, outputStream);
    }
}
