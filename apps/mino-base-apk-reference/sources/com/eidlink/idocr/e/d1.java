package com.eidlink.idocr.e;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ASN1InputStream.java */
/* loaded from: classes.dex */
public class d1 extends FilterInputStream implements h2 {
    public final int V;
    public final boolean W;
    public final byte[][] X;

    public d1(InputStream inputStream) {
        this(inputStream, v3.a(inputStream));
    }

    public m1 a(int i, int i2, int i3) throws IOException {
        boolean z = (i & 32) != 0;
        o3 o3Var = new o3(this, i3);
        if ((i & 64) != 0) {
            return new j2(z, i2, o3Var.b());
        }
        if ((i & 128) != 0) {
            return new r1(o3Var).a(z, i2);
        }
        if (!z) {
            return a(i2, o3Var, this.X);
        }
        if (i2 != 4) {
            if (i2 == 8) {
                return new m2(a(o3Var));
            }
            if (i2 == 16) {
                return this.W ? new s3(o3Var.b()) : o2.a(a(o3Var));
            }
            if (i2 == 17) {
                return o2.b(a(o3Var));
            }
            throw new IOException("unknown tag " + i2 + " encountered");
        }
        z0 z0VarA = a(o3Var);
        int iA = z0VarA.a();
        i1[] i1VarArr = new i1[iA];
        for (int i4 = 0; i4 != iA; i4++) {
            i1VarArr[i4] = (i1) z0VarA.a(i4);
        }
        return new z1(i1VarArr);
    }

    public int b() {
        return this.V;
    }

    public int c() {
        return a(this, this.V);
    }

    public m1 d() {
        int i = read();
        if (i <= 0) {
            if (i != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iB = b(this, i);
        boolean z = (i & 32) != 0;
        int iC = c();
        if (iC >= 0) {
            try {
                return a(i, iB, iC);
            } catch (IllegalArgumentException e) {
                throw new b1("corrupted stream detected", e);
            }
        }
        if (!z) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        r1 r1Var = new r1(new q3(this, this.V), this.V);
        if ((i & 64) != 0) {
            return new x1(iB, r1Var).a();
        }
        if ((i & 128) != 0) {
            return new g2(true, iB, r1Var).a();
        }
        if (iB == 4) {
            return new a2(r1Var).a();
        }
        if (iB == 8) {
            return new n2(r1Var).a();
        }
        if (iB == 16) {
            return new c2(r1Var).a();
        }
        if (iB == 17) {
            return new e2(r1Var).a();
        }
        throw new IOException("unknown BER object encountered");
    }

    public d1(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public static int b(InputStream inputStream, int i) throws IOException {
        int i2 = i & 31;
        if (i2 != 31) {
            return i2;
        }
        int i3 = inputStream.read();
        if ((i3 & 127) == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        int i4 = 0;
        while (i3 >= 0 && (i3 & 128) != 0) {
            i4 = ((i3 & 127) | i4) << 7;
            i3 = inputStream.read();
        }
        if (i3 >= 0) {
            return i4 | (i3 & 127);
        }
        throw new EOFException("EOF found inside tag value.");
    }

    public d1(byte[] bArr, boolean z) {
        this(new ByteArrayInputStream(bArr), bArr.length, z);
    }

    public d1(InputStream inputStream, int i) {
        this(inputStream, i, false);
    }

    public d1(InputStream inputStream, int i, boolean z) {
        super(inputStream);
        this.V = i;
        this.W = z;
        this.X = new byte[11][];
    }

    public static char[] b(o3 o3Var) throws IOException {
        int i;
        int iA = o3Var.a() / 2;
        char[] cArr = new char[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            int i3 = o3Var.read();
            if (i3 < 0 || (i = o3Var.read()) < 0) {
                break;
            }
            cArr[i2] = (char) ((i3 << 8) | (i & 255));
        }
        return cArr;
    }

    public z0 a() {
        z0 z0Var = new z0();
        while (true) {
            m1 m1VarD = d();
            if (m1VarD == null) {
                return z0Var;
            }
            z0Var.a(m1VarD);
        }
    }

    public z0 a(o3 o3Var) {
        return new d1(o3Var).a();
    }

    public static int a(InputStream inputStream, int i) throws IOException {
        int i2 = inputStream.read();
        if (i2 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (i2 == 128) {
            return -1;
        }
        if (i2 <= 127) {
            return i2;
        }
        int i3 = i2 & 127;
        if (i3 > 4) {
            throw new IOException("DER length more than 4 bytes: " + i3);
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = inputStream.read();
            if (i6 < 0) {
                throw new EOFException("EOF found reading length");
            }
            i4 = (i4 << 8) + i6;
        }
        if (i4 < 0) {
            throw new IOException("corrupted stream - negative length found");
        }
        if (i4 < i) {
            return i4;
        }
        throw new IOException("corrupted stream - out of bounds length found");
    }

    public static byte[] a(o3 o3Var, byte[][] bArr) {
        int iA = o3Var.a();
        if (o3Var.a() < bArr.length) {
            byte[] bArr2 = bArr[iA];
            if (bArr2 == null) {
                bArr2 = new byte[iA];
                bArr[iA] = bArr2;
            }
            tk.a(o3Var, bArr2);
            return bArr2;
        }
        return o3Var.b();
    }

    public static m1 a(int i, o3 o3Var, byte[][] bArr) throws IOException {
        if (i == 10) {
            return a1.b(a(o3Var, bArr));
        }
        if (i == 12) {
            return new f3(o3Var.b());
        }
        if (i != 30) {
            switch (i) {
                case 1:
                    return w0.b(a(o3Var, bArr));
                case 2:
                    return new e1(o3Var.b(), false);
                case 3:
                    return v0.a(o3Var.a(), o3Var);
                case 4:
                    return new v2(o3Var.b());
                case 5:
                    return t2.V;
                case 6:
                    return h1.b(a(o3Var, bArr));
                default:
                    switch (i) {
                        case 18:
                            return new u2(o3Var.b());
                        case 19:
                            return new y2(o3Var.b());
                        case 20:
                            return new d3(o3Var.b());
                        case 21:
                            return new h3(o3Var.b());
                        case 22:
                            return new s2(o3Var.b());
                        case 23:
                            return new v1(o3Var.b());
                        case 24:
                            return new c1(o3Var.b());
                        case 25:
                            return new r2(o3Var.b());
                        case 26:
                            return new i3(o3Var.b());
                        case 27:
                            return new p2(o3Var.b());
                        case 28:
                            return new g3(o3Var.b());
                        default:
                            throw new IOException("unknown tag " + i + " encountered");
                    }
            }
        }
        return new k2(b(o3Var));
    }
}
