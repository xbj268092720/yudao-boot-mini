package com.eidlink.idocr.e;

import com.eidlink.idocr.e.wh;

/* compiled from: WOTSPlus.java */
/* loaded from: classes.dex */
public final class xh {
    public final zh a;
    public final uh b;
    public byte[] c;
    public byte[] d;

    public xh(zh zhVar) {
        if (zhVar == null) {
            throw new NullPointerException("params == null");
        }
        this.a = zhVar;
        int iB = zhVar.b();
        this.b = new uh(zhVar.a(), iB);
        this.c = new byte[iB];
        this.d = new byte[iB];
    }

    public void a(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        }
        if (bArr.length != this.a.b()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != this.a.b()) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.c = bArr;
        this.d = bArr2;
    }

    public zh b() {
        return this.a;
    }

    public byte[] c() {
        return mi.a(this.d);
    }

    public final byte[] a(byte[] bArr, int i, int i2, wh whVar) {
        int iB = this.a.b();
        if (bArr != null) {
            if (bArr.length != iB) {
                throw new IllegalArgumentException("startHash needs to be " + iB + "bytes");
            }
            if (whVar != null) {
                if (whVar.d() != null) {
                    int i3 = i + i2;
                    if (i3 > this.a.d() - 1) {
                        throw new IllegalArgumentException("max chain length must not be greater than w");
                    }
                    if (i2 == 0) {
                        return bArr;
                    }
                    byte[] bArrA = a(bArr, i, i2 - 1, whVar);
                    wh whVar2 = (wh) new wh.b().b(whVar.b()).a(whVar.c()).e(whVar.g()).c(whVar.e()).d(i3 - 1).a(0).b();
                    byte[] bArrC = this.b.c(this.d, whVar2.d());
                    byte[] bArrC2 = this.b.c(this.d, ((wh) new wh.b().b(whVar2.b()).a(whVar2.c()).e(whVar2.g()).c(whVar2.e()).d(whVar2.f()).a(1).b()).d());
                    byte[] bArr2 = new byte[iB];
                    for (int i4 = 0; i4 < iB; i4++) {
                        bArr2[i4] = (byte) (bArrA[i4] ^ bArrC2[i4]);
                    }
                    return this.b.a(bArrC, bArr2);
                }
                throw new NullPointerException("otsHashAddress byte array == null");
            }
            throw new NullPointerException("otsHashAddress == null");
        }
        throw new NullPointerException("startHash == null");
    }

    public byte[] a(byte[] bArr, wh whVar) {
        return this.b.c(bArr, ((wh) new wh.b().b(whVar.b()).a(whVar.c()).e(whVar.g()).b()).d());
    }

    public final byte[] a(int i) {
        if (i >= 0 && i < this.a.c()) {
            return this.b.c(this.c, mi.c(i, 32));
        }
        throw new IllegalArgumentException("index out of bounds");
    }

    public uh a() {
        return this.b;
    }

    public ai a(wh whVar) {
        if (whVar != null) {
            byte[][] bArr = new byte[this.a.c()][];
            for (int i = 0; i < this.a.c(); i++) {
                whVar = (wh) new wh.b().b(whVar.b()).a(whVar.c()).e(whVar.g()).c(i).d(whVar.f()).a(whVar.a()).b();
                bArr[i] = a(a(i), 0, this.a.d() - 1, whVar);
            }
            return new ai(this.a, bArr);
        }
        throw new NullPointerException("otsHashAddress == null");
    }
}
