package com.eidlink.idocr.e;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: ASN1OutputStream.java */
/* loaded from: classes.dex */
public class k1 {
    public OutputStream a;

    /* compiled from: ASN1OutputStream.java */
    public class a extends k1 {
        public boolean b;

        public a(k1 k1Var, OutputStream outputStream) {
            super(outputStream);
            this.b = true;
        }

        @Override // com.eidlink.idocr.e.k1
        public void a(int i) {
            if (this.b) {
                this.b = false;
            } else {
                super.a(i);
            }
        }
    }

    public k1(OutputStream outputStream) {
        this.a = outputStream;
    }

    public void a(int i) {
        this.a.write(i);
    }

    public void b(int i) {
        if (i <= 127) {
            a((byte) i);
            return;
        }
        int i2 = i;
        int i3 = 1;
        while (true) {
            i2 >>>= 8;
            if (i2 == 0) {
                break;
            } else {
                i3++;
            }
        }
        a((byte) (i3 | 128));
        for (int i4 = (i3 - 1) * 8; i4 >= 0; i4 -= 8) {
            a((byte) (i >> i4));
        }
    }

    public void a(byte[] bArr) {
        this.a.write(bArr);
    }

    public void a(byte[] bArr, int i, int i2) throws IOException {
        this.a.write(bArr, i, i2);
    }

    public void a(int i, byte[] bArr) {
        a(i);
        b(bArr.length);
        a(bArr);
    }

    public void a(int i, int i2) throws IOException {
        if (i2 < 31) {
            a(i | i2);
            return;
        }
        a(i | 31);
        if (i2 < 128) {
            a(i2);
            return;
        }
        byte[] bArr = new byte[5];
        int i3 = 4;
        bArr[4] = (byte) (i2 & 127);
        do {
            i2 >>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & 127) | 128);
        } while (i2 > 127);
        a(bArr, i3, 5 - i3);
    }

    public k1 b() {
        return new k3(this.a);
    }

    public void a(int i, int i2, byte[] bArr) throws IOException {
        a(i, i2);
        b(bArr.length);
        a(bArr);
    }

    public void a(y0 y0Var) {
        if (y0Var != null) {
            y0Var.b().a(this);
            return;
        }
        throw new IOException("null object detected");
    }

    public void a(m1 m1Var) throws IOException {
        if (m1Var != null) {
            m1Var.a(new a(this, this.a));
            return;
        }
        throw new IOException("null object detected");
    }

    public k1 a() {
        return new x2(this.a);
    }
}
