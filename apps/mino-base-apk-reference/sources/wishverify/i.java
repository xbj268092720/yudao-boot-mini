package wishverify;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import net.sf.scuba.smartcards.ISOFileInfo;

/* loaded from: classes3.dex */
public class i {
    public static int a(byte[] bArr, ByteBuffer byteBuffer) {
        if (bArr.length == 0) {
            return 0;
        }
        long j = 0;
        for (int i = 0; i < bArr.length; i += 2) {
            byteBuffer.put(bArr[i]);
            byteBuffer.put(bArr[i + 1]);
            double dAbs = Math.abs((int) byteBuffer.getShort(0));
            j += (long) (dAbs * dAbs);
            byteBuffer.clear();
        }
        return (int) (Math.log10(j / bArr.length) * 10.0d);
    }

    public static String a(String str) {
        return "<font color='#fb5d01'>" + str + "</font>";
    }

    public static String a(String str, int i, int i2, String str2) {
        return str + File.separator + String.valueOf(System.currentTimeMillis()) + Integer.toString(i) + Integer.toString(i2) + "." + str2;
    }

    public static void a(File file) {
        if (file != null && file.exists() && file.isFile()) {
            try {
                file.delete();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean a(File file, int i, int i2, int i3) throws IOException {
        long length = file.length() - 8;
        long j = length + 36;
        long j2 = i * i2 * (i3 / 8);
        try {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.write(a(length, j, i, i2, j2, i3));
                randomAccessFile.close();
                return true;
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        } catch (FileNotFoundException | IOException unused) {
            return false;
        }
    }

    public static boolean a(byte[] bArr) {
        if (bArr.length == 0) {
            return false;
        }
        for (byte b : bArr) {
            if (b != 0) {
                return true;
            }
        }
        return false;
    }

    public static byte[] a(long j, long j2, long j3, int i, long j4, int i2) {
        return new byte[]{82, 73, 70, 70, (byte) (j2 & 255), (byte) ((j2 >> 8) & 255), (byte) ((j2 >> 16) & 255), (byte) ((j2 >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) i, 0, (byte) (j3 & 255), (byte) ((j3 >> 8) & 255), (byte) ((j3 >> 16) & 255), (byte) ((j3 >> 24) & 255), (byte) (j4 & 255), (byte) ((j4 >> 8) & 255), (byte) ((j4 >> 16) & 255), (byte) ((j4 >> 24) & 255), (byte) (i * (i2 / 8)), 0, (byte) i2, 0, ISOFileInfo.FMD_BYTE, 97, 116, 97, (byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)};
    }
}
