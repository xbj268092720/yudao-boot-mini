package com.alipay.alipaysecuritysdk.modules.x;

import java.io.IOException;

/* compiled from: WireOutput.java */
/* loaded from: classes.dex */
public final class r3 {
    public final byte[] a;
    public final int b;
    public int c;

    public r3(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.c = i;
        this.b = i + i2;
    }

    public static int a(int i) {
        if ((i & com.alipay.sdk.m.p.a.g) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int a(int i, s3 s3Var) {
        return (i << 3) | s3Var.value();
    }

    public static int a(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public void b(int i, s3 s3Var) throws IOException {
        d((i << 3) | s3Var.value());
    }

    public void c(int i) throws IOException {
        byte b = (byte) i;
        int i2 = this.c;
        if (i2 == this.b) {
            throw new IOException("Out of space: position=" + this.c + ", limit=" + this.b);
        }
        byte[] bArr = this.a;
        this.c = i2 + 1;
        bArr[i2] = b;
    }

    public void d(int i) throws IOException {
        while ((i & com.alipay.sdk.m.p.a.g) != 0) {
            c((i & 127) | 128);
            i >>>= 7;
        }
        c(i);
    }

    public void a(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i = this.b;
        int i2 = this.c;
        if (i - i2 < length) {
            throw new IOException("Out of space: position=" + this.c + ", limit=" + this.b);
        }
        System.arraycopy(bArr, 0, this.a, i2, length);
        this.c += length;
    }

    public void b(int i) throws IOException {
        c(i & 255);
        c((i >> 8) & 255);
        c((i >> 16) & 255);
        c((i >> 24) & 255);
    }

    public void b(long j) throws IOException {
        c(((int) j) & 255);
        c(((int) (j >> 8)) & 255);
        c(((int) (j >> 16)) & 255);
        c(((int) (j >> 24)) & 255);
        c(((int) (j >> 32)) & 255);
        c(((int) (j >> 40)) & 255);
        c(((int) (j >> 48)) & 255);
        c(((int) (j >> 56)) & 255);
    }

    public void c(long j) throws IOException {
        while (((-128) & j) != 0) {
            c((((int) j) & 127) | 128);
            j >>>= 7;
        }
        c((int) j);
    }
}
