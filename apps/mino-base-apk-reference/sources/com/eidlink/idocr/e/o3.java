package com.eidlink.idocr.e;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DefiniteLengthInputStream.java */
/* loaded from: classes.dex */
public class o3 extends t3 {
    public static final byte[] Z = new byte[0];
    public final int X;
    public int Y;

    public o3(InputStream inputStream, int i) {
        super(inputStream, i);
        if (i < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this.X = i;
        this.Y = i;
        if (i == 0) {
            a(true);
        }
    }

    @Override // com.eidlink.idocr.e.t3
    public int a() {
        return this.Y;
    }

    public byte[] b() throws EOFException {
        int i = this.Y;
        if (i == 0) {
            return Z;
        }
        byte[] bArr = new byte[i];
        int iA = i - tk.a(this.V, bArr);
        this.Y = iA;
        if (iA != 0) {
            throw new EOFException("DEF length " + this.X + " object truncated by " + this.Y);
        }
        a(true);
        return bArr;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.Y == 0) {
            return -1;
        }
        int i = this.V.read();
        if (i < 0) {
            throw new EOFException("DEF length " + this.X + " object truncated by " + this.Y);
        }
        int i2 = this.Y - 1;
        this.Y = i2;
        if (i2 == 0) {
            a(true);
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.Y;
        if (i3 == 0) {
            return -1;
        }
        int i4 = this.V.read(bArr, i, Math.min(i2, i3));
        if (i4 >= 0) {
            int i5 = this.Y - i4;
            this.Y = i5;
            if (i5 == 0) {
                a(true);
            }
            return i4;
        }
        throw new EOFException("DEF length " + this.X + " object truncated by " + this.Y);
    }
}
