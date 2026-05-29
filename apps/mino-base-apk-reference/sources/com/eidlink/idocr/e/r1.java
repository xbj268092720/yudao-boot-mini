package com.eidlink.idocr.e;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: ASN1StreamParser.java */
/* loaded from: classes.dex */
public class r1 {
    public final InputStream a;
    public final int b;
    public final byte[][] c;

    public r1(InputStream inputStream) {
        this(inputStream, v3.a(inputStream));
    }

    public y0 a(int i) throws b1 {
        if (i == 4) {
            return new a2(this);
        }
        if (i == 8) {
            return new n2(this);
        }
        if (i == 16) {
            return new c2(this);
        }
        if (i == 17) {
            return new e2(this);
        }
        throw new b1("unknown BER object encountered: 0x" + Integer.toHexString(i));
    }

    public z0 b() throws IOException {
        z0 z0Var = new z0();
        while (true) {
            y0 y0VarA = a();
            if (y0VarA == null) {
                return z0Var;
            }
            if (y0VarA instanceof p3) {
                z0Var.a(((p3) y0VarA).a());
            } else {
                z0Var.a(y0VarA.b());
            }
        }
    }

    public r1(InputStream inputStream, int i) {
        this.a = inputStream;
        this.b = i;
        this.c = new byte[11][];
    }

    public m1 a(boolean z, int i) throws IOException {
        if (!z) {
            return new e3(false, i, new v2(((o3) this.a).b()));
        }
        z0 z0VarB = b();
        if (this.a instanceof q3) {
            if (z0VarB.a() == 1) {
                return new f2(true, i, z0VarB.a(0));
            }
            return new f2(false, i, y1.a(z0VarB));
        }
        if (z0VarB.a() == 1) {
            return new e3(true, i, z0VarB.a(0));
        }
        return new e3(false, i, o2.a(z0VarB));
    }

    public y0 a() throws IOException {
        int i = this.a.read();
        if (i == -1) {
            return null;
        }
        a(false);
        int iB = d1.b(this.a, i);
        boolean z = (i & 32) != 0;
        int iA = d1.a(this.a, this.b);
        if (iA < 0) {
            if (z) {
                r1 r1Var = new r1(new q3(this.a, this.b), this.b);
                if ((i & 64) != 0) {
                    return new x1(iB, r1Var);
                }
                if ((i & 128) != 0) {
                    return new g2(true, iB, r1Var);
                }
                return r1Var.a(iB);
            }
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        o3 o3Var = new o3(this.a, iA);
        if ((i & 64) != 0) {
            return new j2(z, iB, o3Var.b());
        }
        if ((i & 128) != 0) {
            return new g2(z, iB, new r1(o3Var));
        }
        if (!z) {
            if (iB != 4) {
                try {
                    return d1.a(iB, o3Var, this.c);
                } catch (IllegalArgumentException e) {
                    throw new b1("corrupted stream detected", e);
                }
            }
            return new w2(o3Var);
        }
        if (iB == 4) {
            return new a2(new r1(o3Var));
        }
        if (iB == 8) {
            return new n2(new r1(o3Var));
        }
        if (iB == 16) {
            return new a3(new r1(o3Var));
        }
        if (iB == 17) {
            return new c3(new r1(o3Var));
        }
        throw new IOException("unknown tag " + iB + " encountered");
    }

    public final void a(boolean z) {
        InputStream inputStream = this.a;
        if (inputStream instanceof q3) {
            ((q3) inputStream).b(z);
        }
    }
}
