package org.jmrtd.io;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public class PositionInputStream extends InputStream {
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public static final long MARK_NOT_SET = -1;
    public InputStream carrier;
    public long position = 0;
    public long markedPosition = -1;

    public PositionInputStream(InputStream inputStream) {
        this.carrier = inputStream;
    }

    public long getPosition() {
        return this.position;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.carrier.mark(i);
        this.markedPosition = this.position;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.carrier.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.carrier.read();
        if (i >= 0) {
            this.position++;
        }
        return i;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.carrier.reset();
        this.position = this.markedPosition;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        long jSkip = this.carrier.skip(j);
        if (jSkip <= 0) {
            LOGGER.warning("Carrier (" + this.carrier.getClass().getCanonicalName() + ")'s skip(" + j + ") only skipped " + jSkip + ", position = " + this.position);
        }
        this.position += jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.carrier.read(bArr, i, i2);
        this.position += i3;
        return i3;
    }
}
