package com.eidlink.idocr.e;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: ASN1ObjectIdentifier.java */
/* loaded from: classes.dex */
public class h1 extends m1 {
    public static final ConcurrentMap<a, h1> X = new ConcurrentHashMap();
    public final String V;
    public byte[] W;

    /* compiled from: ASN1ObjectIdentifier.java */
    public static class a {
        public final int a;
        public final byte[] b;

        public a(byte[] bArr) {
            this.a = fk.b(bArr);
            this.b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return fk.a(this.b, ((a) obj).b);
            }
            return false;
        }

        public int hashCode() {
            return this.a;
        }
    }

    public h1(byte[] bArr) {
        int i;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        BigInteger bigIntegerShiftLeft = null;
        int i2 = 0;
        long j = 0;
        while (i2 != bArr.length) {
            int i3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
            if (j <= 72057594037927808L) {
                i = i2;
                long j2 = j + (i3 & 127);
                if ((i3 & 128) == 0) {
                    if (z) {
                        if (j2 < 40) {
                            stringBuffer.append('0');
                        } else if (j2 < 80) {
                            stringBuffer.append('1');
                            j2 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j2 -= 80;
                        }
                        z = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                }
            } else {
                i = i2;
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j) : bigIntegerShiftLeft).or(BigInteger.valueOf(i3 & 127));
                if ((i3 & 128) == 0) {
                    if (z) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
            i2 = i + 1;
        }
        this.V = stringBuffer.toString();
        this.W = fk.a(bArr);
    }

    public static h1 a(Object obj) {
        if (obj == null || (obj instanceof h1)) {
            return (h1) obj;
        }
        if (obj instanceof y0) {
            y0 y0Var = (y0) obj;
            if (y0Var.b() instanceof h1) {
                return (h1) y0Var.b();
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (h1) m1.a((byte[]) obj);
        } catch (IOException e) {
            throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e.getMessage());
        }
    }

    public static boolean c(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2') {
            return false;
        }
        return a(str, 2);
    }

    public h1 b(String str) {
        return new h1(this, str);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        int length = j().length;
        return v3.a(length) + 1 + length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return this.V.hashCode();
    }

    public final synchronized byte[] j() {
        if (this.W == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            a(byteArrayOutputStream);
            this.W = byteArrayOutputStream.toByteArray();
        }
        return this.W;
    }

    public String k() {
        return this.V;
    }

    public h1 l() {
        a aVar = new a(j());
        ConcurrentMap<a, h1> concurrentMap = X;
        h1 h1Var = concurrentMap.get(aVar);
        if (h1Var != null) {
            return h1Var;
        }
        h1 h1VarPutIfAbsent = concurrentMap.putIfAbsent(aVar, this);
        return h1VarPutIfAbsent == null ? this : h1VarPutIfAbsent;
    }

    public String toString() {
        return k();
    }

    public static h1 b(byte[] bArr) {
        h1 h1Var = X.get(new a(bArr));
        return h1Var == null ? new h1(bArr) : h1Var;
    }

    public static h1 a(t1 t1Var, boolean z) {
        m1 m1VarJ = t1Var.j();
        if (!z && !(m1VarJ instanceof h1)) {
            return b(i1.a((Object) m1VarJ).j());
        }
        return a((Object) m1VarJ);
    }

    public final void a(ByteArrayOutputStream byteArrayOutputStream, long j) {
        byte[] bArr = new byte[9];
        int i = 8;
        bArr[8] = (byte) (((int) j) & 127);
        while (j >= 128) {
            j >>= 7;
            i--;
            bArr[i] = (byte) ((((int) j) & 127) | 128);
        }
        byteArrayOutputStream.write(bArr, i, 9 - i);
    }

    public final void a(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i = iBitLength - 1;
        for (int i2 = i; i2 >= 0; i2--) {
            bArr[i2] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i] = (byte) (bArr[i] & Ascii.DEL);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    public final void a(ByteArrayOutputStream byteArrayOutputStream) {
        u3 u3Var = new u3(this.V);
        int i = Integer.parseInt(u3Var.b()) * 40;
        String strB = u3Var.b();
        if (strB.length() <= 18) {
            a(byteArrayOutputStream, i + Long.parseLong(strB));
        } else {
            a(byteArrayOutputStream, new BigInteger(strB).add(BigInteger.valueOf(i)));
        }
        while (u3Var.a()) {
            String strB2 = u3Var.b();
            if (strB2.length() <= 18) {
                a(byteArrayOutputStream, Long.parseLong(strB2));
            } else {
                a(byteArrayOutputStream, new BigInteger(strB2));
            }
        }
    }

    public h1(String str) {
        if (str != null) {
            if (c(str)) {
                this.V = str;
                return;
            }
            throw new IllegalArgumentException("string " + str + " not an OID");
        }
        throw new IllegalArgumentException("'identifier' cannot be null");
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        byte[] bArrJ = j();
        k1Var.a(6);
        k1Var.b(bArrJ.length);
        k1Var.a(bArrJ);
    }

    public h1(h1 h1Var, String str) {
        if (a(str, 0)) {
            this.V = h1Var.k() + "." + str;
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID branch");
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var == this) {
            return true;
        }
        if (m1Var instanceof h1) {
            return this.V.equals(((h1) m1Var).V);
        }
        return false;
    }

    public static boolean a(String str, int i) {
        boolean z;
        char cCharAt;
        int length = str.length();
        do {
            z = false;
            while (true) {
                length--;
                if (length < i) {
                    return z;
                }
                cCharAt = str.charAt(length);
                if ('0' > cCharAt || cCharAt > '9') {
                    break;
                }
                z = true;
            }
            if (cCharAt != '.') {
                break;
            }
        } while (z);
        return false;
    }
}
