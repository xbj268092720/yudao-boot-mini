package com.eidlink.idocr.e;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ASN1BitString.java */
/* loaded from: classes.dex */
public abstract class v0 extends m1 implements s1 {
    public static final char[] X = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final byte[] V;
    public final int W;

    public v0(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("data cannot be null");
        }
        if (bArr.length == 0 && i != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i > 7 || i < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.V = fk.a(bArr);
        this.W = i;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (!(m1Var instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) m1Var;
        return this.W == v0Var.W && fk.a(j(), v0Var.j());
    }

    @Override // com.eidlink.idocr.e.s1
    public String d() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new k1(byteArrayOutputStream).a((y0) this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i = 0; i != byteArray.length; i++) {
                char[] cArr = X;
                stringBuffer.append(cArr[(byteArray[i] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e) {
            throw new l1("Internal error encoding BitString: " + e.getMessage(), e);
        }
    }

    @Override // com.eidlink.idocr.e.m1
    public m1 h() {
        return new l2(this.V, this.W);
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return this.W ^ fk.b(j());
    }

    @Override // com.eidlink.idocr.e.m1
    public m1 i() {
        return new j3(this.V, this.W);
    }

    public byte[] j() {
        return a(this.V, this.W);
    }

    public byte[] k() {
        if (this.W == 0) {
            return fk.a(this.V);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    public int l() {
        return this.W;
    }

    public String toString() {
        return d();
    }

    public static byte[] a(byte[] bArr, int i) {
        byte[] bArrA = fk.a(bArr);
        if (i > 0) {
            int length = bArr.length - 1;
            bArrA[length] = (byte) ((255 << i) & bArrA[length]);
        }
        return bArrA;
    }

    public static v0 a(int i, InputStream inputStream) throws IOException {
        if (i >= 1) {
            int i2 = inputStream.read();
            int i3 = i - 1;
            byte[] bArr = new byte[i3];
            if (i3 != 0) {
                if (tk.a(inputStream, bArr) != i3) {
                    throw new EOFException("EOF encountered in middle of BIT STRING");
                }
                if (i2 > 0 && i2 < 8) {
                    byte b = bArr[i3 - 1];
                    if (b != ((byte) ((255 << i2) & b))) {
                        return new j3(bArr, i2);
                    }
                }
            }
            return new l2(bArr, i2);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }
}
