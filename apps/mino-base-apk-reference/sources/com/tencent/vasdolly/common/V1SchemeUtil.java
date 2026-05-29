package com.tencent.vasdolly.common;

import com.tencent.vasdolly.common.apk.ApkSigningBlockUtils;
import com.tencent.vasdolly.common.apk.SignatureNotFoundException;
import com.tencent.vasdolly.common.apk.ZipUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* loaded from: classes2.dex */
public class V1SchemeUtil {
    public static void writeChannel(File file, String str) throws Exception {
        if (file == null || !file.exists() || !file.isFile() || str == null || str.isEmpty()) {
            throw new Exception("param error , file : " + file + " , channel : " + str);
        }
        byte[] bytes = str.getBytes("UTF-8");
        Pair<ByteBuffer, Long> eocd = getEocd(file);
        RandomAccessFile randomAccessFile = null;
        if (eocd.getFirst().remaining() == 22) {
            System.out.println("file : " + file.getAbsolutePath() + " , has no comment");
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                try {
                    randomAccessFile2.seek(file.length() - 2);
                    writeShort(bytes.length + 2 + ChannelConstants.V1_MAGIC.length, randomAccessFile2);
                    randomAccessFile2.write(bytes);
                    writeShort(bytes.length, randomAccessFile2);
                    randomAccessFile2.write(ChannelConstants.V1_MAGIC);
                    randomAccessFile2.close();
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            System.out.println("file : " + file.getAbsolutePath() + " , has comment");
            if (containV1Magic(file)) {
                try {
                    String channel = readChannel(file);
                    if (channel != null) {
                        file.delete();
                        throw new ChannelExistException("file : " + file.getAbsolutePath() + " has a channel : " + channel + ", only ignore");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            int unsignedInt16 = ZipUtils.getUnsignedInt16(eocd.getFirst(), 20);
            int length = bytes.length + unsignedInt16 + 2 + ChannelConstants.V1_MAGIC.length;
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "rw");
                try {
                    randomAccessFile3.seek((eocd.getSecond().longValue() + 22) - 2);
                    writeShort(length, randomAccessFile3);
                    randomAccessFile3.seek(eocd.getSecond().longValue() + 22 + unsignedInt16);
                    randomAccessFile3.write(bytes);
                    writeShort(bytes.length, randomAccessFile3);
                    randomAccessFile3.write(ChannelConstants.V1_MAGIC);
                    randomAccessFile3.close();
                } catch (Throwable th3) {
                    th = th3;
                    randomAccessFile = randomAccessFile3;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static void removeChannelByV1(File file) throws Exception {
        RandomAccessFile randomAccessFile;
        if (file == null || !file.exists() || !file.isFile()) {
            throw new Exception("param error , file : " + file);
        }
        Pair<ByteBuffer, Long> eocd = getEocd(file);
        if (eocd.getFirst().remaining() == 22) {
            System.out.println("file : " + file.getName() + " , has no comment");
            return;
        }
        System.out.println("file : " + file.getName() + " , has comment");
        int unsignedInt16 = ZipUtils.getUnsignedInt16(eocd.getFirst(), 20);
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Throwable th) {
            th = th;
        }
        try {
            randomAccessFile.seek((eocd.getSecond().longValue() + 22) - 2);
            writeShort(0, randomAccessFile);
            randomAccessFile.setLength(file.length() - unsignedInt16);
            System.out.println("file : " + file.getName() + " , remove comment success");
            randomAccessFile.close();
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    public static String readChannel(File file) throws Exception {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile2.length();
                byte[] bArr = new byte[ChannelConstants.V1_MAGIC.length];
                long length2 = length - ChannelConstants.V1_MAGIC.length;
                randomAccessFile2.seek(length2);
                randomAccessFile2.readFully(bArr);
                if (isV1MagicMatch(bArr)) {
                    long j = length2 - 2;
                    randomAccessFile2.seek(j);
                    int i = readShort(randomAccessFile2);
                    if (i > 0) {
                        randomAccessFile2.seek(j - i);
                        byte[] bArr2 = new byte[i];
                        randomAccessFile2.readFully(bArr2);
                        String strTrim = new String(bArr2, "UTF-8").trim();
                        randomAccessFile2.close();
                        return strTrim;
                    }
                    throw new Exception("zip channel info not found");
                }
                throw new Exception("zip v1 magic not found");
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void writeShort(int i, DataOutput dataOutput) throws IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putShort((short) i);
        dataOutput.write(byteBufferOrder.array());
    }

    private static short readShort(DataInput dataInput) throws IOException {
        byte[] bArr = new byte[2];
        dataInput.readFully(bArr);
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getShort(0);
    }

    public static boolean containV1Magic(File file) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile2.length();
                byte[] bArr = new byte[ChannelConstants.V1_MAGIC.length];
                randomAccessFile2.seek(length - ChannelConstants.V1_MAGIC.length);
                randomAccessFile2.readFully(bArr);
                boolean zIsV1MagicMatch = isV1MagicMatch(bArr);
                randomAccessFile2.close();
                return zIsV1MagicMatch;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean isV1MagicMatch(byte[] bArr) {
        if (bArr.length != ChannelConstants.V1_MAGIC.length) {
            return false;
        }
        for (int i = 0; i < ChannelConstants.V1_MAGIC.length; i++) {
            if (bArr[i] != ChannelConstants.V1_MAGIC[i]) {
                return false;
            }
        }
        return true;
    }

    public static Pair<ByteBuffer, Long> getEocd(File file) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        if (file == null || !file.exists() || !file.isFile()) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                Pair<ByteBuffer, Long> eocd = ApkSigningBlockUtils.getEocd(randomAccessFile2);
                if (ZipUtils.isZip64EndOfCentralDirectoryLocatorPresent(randomAccessFile2, eocd.getSecond().longValue())) {
                    throw new SignatureNotFoundException("ZIP64 APK not supported");
                }
                randomAccessFile2.close();
                return eocd;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void copyFile(File file, File file2) throws Throwable {
        FileChannel fileChannel;
        if (!file2.exists()) {
            file2.createNewFile();
        }
        FileChannel channel = null;
        try {
            FileChannel channel2 = new FileInputStream(file).getChannel();
            try {
                channel = new FileOutputStream(file2).getChannel();
                channel.transferFrom(channel2, 0L, channel2.size());
                if (channel2 != null) {
                    channel2.close();
                }
                if (channel != null) {
                    channel.close();
                }
            } catch (Throwable th) {
                th = th;
                FileChannel fileChannel2 = channel;
                channel = channel2;
                fileChannel = fileChannel2;
                if (channel != null) {
                    channel.close();
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileChannel = null;
        }
    }

    public static boolean containV1Signature(File file) {
        JarEntry jarEntry;
        try {
            JarFile jarFile = new JarFile(file);
            try {
                JarEntry jarEntry2 = jarFile.getJarEntry("META-INF/MANIFEST.MF");
                Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                while (true) {
                    if (!enumerationEntries.hasMoreElements()) {
                        jarEntry = null;
                        break;
                    }
                    JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                    if (jarEntryNextElement.getName().matches("META-INF/\\w+\\.SF")) {
                        jarEntry = jarFile.getJarEntry(jarEntryNextElement.getName());
                        break;
                    }
                }
                jarFile.close();
                if (jarEntry2 == null || jarEntry == null) {
                    jarFile.close();
                    return false;
                }
                jarFile.close();
                return true;
            } finally {
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static class ChannelExistException extends Exception {
        static final long serialVersionUID = -3387516993124229949L;

        public ChannelExistException() {
        }

        public ChannelExistException(String str) {
            super(str);
        }
    }
}
