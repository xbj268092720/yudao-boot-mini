package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;
import java.lang.reflect.Array;

/* compiled from: Tables4kGCMMultiplier.java */
/* loaded from: classes.dex */
public class t8 implements r8 {
    public byte[] a;
    public long[][] b;

    @Override // com.eidlink.idocr.e.r8
    public void a(byte[] bArr) {
        if (this.b == null) {
            this.b = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 256, 2);
        } else if (fk.a(this.a, bArr)) {
            return;
        }
        byte[] bArrA = fk.a(bArr);
        this.a = bArrA;
        s8.a(bArrA, this.b[1]);
        long[] jArr = this.b[1];
        s8.c(jArr, jArr);
        for (int i = 2; i < 256; i += 2) {
            long[][] jArr2 = this.b;
            s8.a(jArr2[i >> 1], jArr2[i]);
            long[][] jArr3 = this.b;
            s8.a(jArr3[i], jArr3[1], jArr3[i + 1]);
        }
    }

    @Override // com.eidlink.idocr.e.r8
    public void b(byte[] bArr) {
        long[] jArr = this.b[bArr[15] & UnsignedBytes.MAX_VALUE];
        long j = jArr[0];
        long j2 = jArr[1];
        for (int i = 14; i >= 0; i--) {
            long[] jArr2 = this.b[bArr[i] & UnsignedBytes.MAX_VALUE];
            long j3 = j2 << 56;
            j2 = ((j2 >>> 8) | (j << 56)) ^ jArr2[1];
            j = (((((j >>> 8) ^ jArr2[0]) ^ j3) ^ (j3 >>> 1)) ^ (j3 >>> 2)) ^ (j3 >>> 7);
        }
        lk.a(j, bArr, 0);
        lk.a(j2, bArr, 8);
    }
}
