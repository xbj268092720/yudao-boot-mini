package com.eidlink.idocr.e;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: IndefiniteLengthInputStream.java */
/* loaded from: classes.dex */
public class q3 extends t3 {
    public int X;
    public int Y;
    public boolean Z;
    public boolean a0;

    public q3(InputStream inputStream, int i) throws IOException {
        super(inputStream, i);
        this.Z = false;
        this.a0 = true;
        this.X = inputStream.read();
        int i2 = inputStream.read();
        this.Y = i2;
        if (i2 < 0) {
            throw new EOFException();
        }
        b();
    }

    public void b(boolean z) {
        this.a0 = z;
        b();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.a0 || i2 < 3) {
            return super.read(bArr, i, i2);
        }
        if (this.Z) {
            return -1;
        }
        int i3 = this.V.read(bArr, i + 2, i2 - 2);
        if (i3 < 0) {
            throw new EOFException();
        }
        bArr[i] = (byte) this.X;
        bArr[i + 1] = (byte) this.Y;
        this.X = this.V.read();
        int i4 = this.V.read();
        this.Y = i4;
        if (i4 >= 0) {
            return i3 + 2;
        }
        throw new EOFException();
    }

    public final boolean b() {
        if (!this.Z && this.a0 && this.X == 0 && this.Y == 0) {
            this.Z = true;
            a(true);
        }
        return this.Z;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (b()) {
            return -1;
        }
        int i = this.V.read();
        if (i >= 0) {
            int i2 = this.X;
            this.X = this.Y;
            this.Y = i;
            return i2;
        }
        throw new EOFException();
    }
}
