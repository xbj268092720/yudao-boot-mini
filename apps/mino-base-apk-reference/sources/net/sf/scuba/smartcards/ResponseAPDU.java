package net.sf.scuba.smartcards;

import com.google.common.primitives.UnsignedBytes;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class ResponseAPDU implements Serializable {
    public static final long serialVersionUID = 6962744978375594225L;
    public byte[] apdu;

    public ResponseAPDU(byte[] bArr) {
        byte[] bArr2 = (byte[]) bArr.clone();
        check(bArr2);
        this.apdu = bArr2;
    }

    public static void check(byte[] bArr) {
        if (bArr.length < 2) {
            throw new IllegalArgumentException("apdu must be at least 2 bytes long");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        byte[] bArr = (byte[]) objectInputStream.readUnshared();
        this.apdu = bArr;
        check(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ResponseAPDU) {
            return Arrays.equals(this.apdu, ((ResponseAPDU) obj).apdu);
        }
        return false;
    }

    public byte[] getBytes() {
        return (byte[]) this.apdu.clone();
    }

    public byte[] getData() {
        byte[] bArr = this.apdu;
        int length = bArr.length - 2;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public int getNr() {
        return this.apdu.length - 2;
    }

    public int getSW() {
        return (getSW1() << 8) | getSW2();
    }

    public int getSW1() {
        return this.apdu[r0.length - 2] & UnsignedBytes.MAX_VALUE;
    }

    public int getSW2() {
        return this.apdu[r0.length - 1] & UnsignedBytes.MAX_VALUE;
    }

    public int hashCode() {
        return Arrays.hashCode(this.apdu);
    }

    public String toString() {
        return "ResponseAPDU: " + this.apdu.length + " bytes, SW=" + Integer.toHexString(getSW());
    }
}
