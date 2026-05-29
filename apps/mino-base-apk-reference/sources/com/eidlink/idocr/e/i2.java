package com.eidlink.idocr.e;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: ConstructedOctetStream.java */
/* loaded from: classes.dex */
public class i2 extends InputStream {
    public final r1 V;
    public boolean W = true;
    public InputStream X;

    public i2(r1 r1Var) {
        this.V = r1Var;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        j1 j1Var;
        int i3 = 0;
        if (this.X == null) {
            if (!this.W || (j1Var = (j1) this.V.a()) == null) {
                return -1;
            }
            this.W = false;
            this.X = j1Var.c();
        }
        while (true) {
            int i4 = this.X.read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                j1 j1Var2 = (j1) this.V.a();
                if (j1Var2 == null) {
                    this.X = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.X = j1Var2.c();
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        j1 j1Var;
        if (this.X == null) {
            if (!this.W || (j1Var = (j1) this.V.a()) == null) {
                return -1;
            }
            this.W = false;
            this.X = j1Var.c();
        }
        while (true) {
            int i = this.X.read();
            if (i >= 0) {
                return i;
            }
            j1 j1Var2 = (j1) this.V.a();
            if (j1Var2 == null) {
                this.X = null;
                return -1;
            }
            this.X = j1Var2.c();
        }
    }
}
