package org.jmrtd.cbeff;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.AccessControlException;
import java.util.HashMap;
import java.util.logging.Logger;
import net.sf.scuba.tlv.TLVInputStream;
import net.sf.scuba.tlv.TLVUtil;

/* loaded from: classes3.dex */
public class ISO781611Decoder implements ISO781611 {
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public BiometricDataBlockDecoder<?> bdbDecoder;

    public ISO781611Decoder(BiometricDataBlockDecoder<?> biometricDataBlockDecoder) {
        this.bdbDecoder = biometricDataBlockDecoder;
    }

    private byte[] decodeSMTValue(InputStream inputStream) throws IOException {
        TLVInputStream tLVInputStream = inputStream instanceof TLVInputStream ? (TLVInputStream) inputStream : new TLVInputStream(inputStream);
        int tag = tLVInputStream.readTag();
        int length = tLVInputStream.readLength();
        if (tag == 129) {
            return tLVInputStream.readValue();
        }
        if (tag == 133) {
            throw new AccessControlException("Access denied. Biometric Information Template is statically protected.");
        }
        long jSkip = 0;
        if (tag == 142) {
            while (true) {
                long j = length;
                if (jSkip >= j) {
                    return null;
                }
                jSkip += tLVInputStream.skip(j);
            }
        } else {
            if (tag != 158) {
                LOGGER.info("Unsupported data object tag " + Integer.toHexString(tag));
                return null;
            }
            while (true) {
                long j2 = length;
                if (jSkip >= j2) {
                    return null;
                }
                jSkip += tLVInputStream.skip(j2);
            }
        }
    }

    private StandardBiometricHeader readBHT(InputStream inputStream, int i, int i2, int i3) throws IOException {
        TLVInputStream tLVInputStream = inputStream instanceof TLVInputStream ? (TLVInputStream) inputStream : new TLVInputStream(inputStream);
        if (i != 161) {
            LOGGER.warning("Expected tag " + Integer.toHexString(Opcodes.IF_ICMPLT) + ", found " + Integer.toHexString(i));
        }
        HashMap map = new HashMap();
        int length = 0;
        while (length < i2) {
            int tag = tLVInputStream.readTag();
            int tagLength = length + TLVUtil.getTagLength(tag) + TLVUtil.getLengthLength(tLVInputStream.readLength());
            byte[] value = tLVInputStream.readValue();
            length = tagLength + value.length;
            map.put(Integer.valueOf(tag), value);
        }
        return new StandardBiometricHeader(map);
    }

    private CBEFFInfo readBIT(InputStream inputStream, int i) {
        TLVInputStream tLVInputStream = inputStream instanceof TLVInputStream ? (TLVInputStream) inputStream : new TLVInputStream(inputStream);
        return readBIT(tLVInputStream.readTag(), tLVInputStream.readLength(), inputStream, i);
    }

    private ComplexCBEFFInfo readBITGroup(InputStream inputStream) throws IOException {
        TLVInputStream tLVInputStream = inputStream instanceof TLVInputStream ? (TLVInputStream) inputStream : new TLVInputStream(inputStream);
        int tag = tLVInputStream.readTag();
        if (tag == 32609) {
            return readBITGroup(tag, tLVInputStream.readLength(), inputStream);
        }
        throw new IllegalArgumentException("Expected tag " + Integer.toHexString(ISO781611.BIOMETRIC_INFORMATION_GROUP_TEMPLATE_TAG) + ", found " + Integer.toHexString(tag));
    }

    private BiometricDataBlock readBiometricDataBlock(InputStream inputStream, StandardBiometricHeader standardBiometricHeader, int i) throws IOException {
        TLVInputStream tLVInputStream = inputStream instanceof TLVInputStream ? (TLVInputStream) inputStream : new TLVInputStream(inputStream);
        int tag = tLVInputStream.readTag();
        if (tag == 24366 || tag == 32558) {
            return this.bdbDecoder.decode(inputStream, standardBiometricHeader, i, tLVInputStream.readLength());
        }
        throw new IllegalArgumentException("Expected tag BIOMETRIC_DATA_BLOCK_TAG (" + Integer.toHexString(ISO781611.BIOMETRIC_DATA_BLOCK_TAG) + ") or BIOMETRIC_DATA_BLOCK_TAG_ALT (" + Integer.toHexString(ISO781611.BIOMETRIC_DATA_BLOCK_CONSTRUCTED_TAG) + "), found " + Integer.toHexString(tag));
    }

    private void readStaticallyProtectedBIT(InputStream inputStream, int i, int i2, int i3) {
        TLVInputStream tLVInputStream = new TLVInputStream(new ByteArrayInputStream(decodeSMTValue(inputStream)));
        try {
            readBiometricDataBlock(new ByteArrayInputStream(decodeSMTValue(inputStream)), readBHT(tLVInputStream, tLVInputStream.readTag(), tLVInputStream.readLength(), i3), i3);
        } finally {
            tLVInputStream.close();
        }
    }

    public ComplexCBEFFInfo decode(InputStream inputStream) {
        return readBITGroup(inputStream);
    }

    private CBEFFInfo readBIT(int i, int i2, InputStream inputStream, int i3) throws IOException {
        TLVInputStream tLVInputStream = inputStream instanceof TLVInputStream ? (TLVInputStream) inputStream : new TLVInputStream(inputStream);
        if (i == 32608) {
            int tag = tLVInputStream.readTag();
            int length = tLVInputStream.readLength();
            if (tag == 125) {
                readStaticallyProtectedBIT(inputStream, tag, length, i3);
                return null;
            }
            if ((tag & 160) == 160) {
                return new SimpleCBEFFInfo(readBiometricDataBlock(inputStream, readBHT(inputStream, tag, length, i3), i3));
            }
            throw new IllegalArgumentException("Unsupported template tag: " + Integer.toHexString(tag));
        }
        throw new IllegalArgumentException("Expected tag BIOMETRIC_INFORMATION_TEMPLATE_TAG (" + Integer.toHexString(ISO781611.BIOMETRIC_INFORMATION_TEMPLATE_TAG) + "), found " + Integer.toHexString(i) + ", index is " + i3);
    }

    private ComplexCBEFFInfo readBITGroup(int i, int i2, InputStream inputStream) throws IOException {
        TLVInputStream tLVInputStream = inputStream instanceof TLVInputStream ? (TLVInputStream) inputStream : new TLVInputStream(inputStream);
        ComplexCBEFFInfo complexCBEFFInfo = new ComplexCBEFFInfo();
        if (i == 32609) {
            int tag = tLVInputStream.readTag();
            if (tag == 2) {
                int length = tLVInputStream.readLength();
                if (length == 1) {
                    byte[] value = tLVInputStream.readValue();
                    int i3 = value[0] & UnsignedBytes.MAX_VALUE;
                    for (int i4 = 0; i4 < i3; i4++) {
                        complexCBEFFInfo.add(readBIT(inputStream, i4));
                    }
                    return complexCBEFFInfo;
                }
                throw new IllegalArgumentException("BIOMETRIC_INFO_COUNT should have length 1, found length " + length);
            }
            throw new IllegalArgumentException("Expected tag BIOMETRIC_INFO_COUNT_TAG (" + Integer.toHexString(2) + ") in CBEFF structure, found " + Integer.toHexString(tag));
        }
        throw new IllegalArgumentException("Expected tag " + Integer.toHexString(ISO781611.BIOMETRIC_INFORMATION_GROUP_TEMPLATE_TAG) + ", found " + Integer.toHexString(i));
    }
}
