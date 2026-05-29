package com.dtf.face.nfc;

/* loaded from: classes.dex */
public final class MurmurHash3 {
    private MurmurHash3() {
    }

    public static int murmurhash3x8632(byte[] data, int offset, int len, int seed) {
        int i = (len & (-4)) + offset;
        while (offset < i) {
            int i2 = ((data[offset] & 255) | ((data[offset + 1] & 255) << 8) | ((data[offset + 2] & 255) << 16) | (data[offset + 3] << 24)) * (-862048943);
            int i3 = seed ^ (((i2 << 15) | (i2 >>> 17)) * 461845907);
            seed = (((i3 >>> 19) | (i3 << 13)) * 5) - 430675100;
            offset += 4;
        }
        int i4 = len & 3;
        if (i4 != 1) {
            if (i4 != 2) {
                i = i4 == 3 ? (data[i + 2] & 255) << 16 : 0;
            }
            i |= (data[i + 1] & 255) << 8;
            int i5 = ((data[i] & 255) | i) * (-862048943);
            seed ^= ((i5 >>> 17) | (i5 << 15)) * 461845907;
        } else {
            int i52 = ((data[i] & 255) | i) * (-862048943);
            seed ^= ((i52 >>> 17) | (i52 << 15)) * 461845907;
        }
        int i6 = seed ^ len;
        int i7 = (i6 ^ (i6 >>> 16)) * (-2048144789);
        int i8 = (i7 ^ (i7 >>> 13)) * (-1028477387);
        return i8 ^ (i8 >>> 16);
    }
}
