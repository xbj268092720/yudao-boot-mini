package com.eidlink.idocr.e;

import androidx.media3.exoplayer.RendererCapabilities;
import com.google.common.primitives.UnsignedBytes;

/* compiled from: CMac.java */
/* loaded from: classes.dex */
public class y7 implements n6 {
    public byte[] a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public int e;
    public e6 f;
    public int g;
    public byte[] h;
    public byte[] i;

    public y7(e6 e6Var) {
        this(e6Var, e6Var.b() * 8);
    }

    public static int a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i = 0;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            int i2 = bArr[length] & UnsignedBytes.MAX_VALUE;
            bArr2[length] = (byte) (i | (i2 << 1));
            i = (i2 >>> 7) & 1;
        }
    }

    public void b(h6 h6Var) {
        if (h6Var != null && !(h6Var instanceof k9)) {
            throw new IllegalArgumentException("CMac mode only permits key to be set.");
        }
    }

    @Override // com.eidlink.idocr.e.n6
    public int doFinal(byte[] bArr, int i) {
        byte[] bArr2;
        if (this.e == this.f.b()) {
            bArr2 = this.h;
        } else {
            new w8().a(this.d, this.e);
            bArr2 = this.i;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr3 = this.c;
            if (i2 >= bArr3.length) {
                this.f.a(this.d, 0, bArr3, 0);
                System.arraycopy(this.c, 0, bArr, i, this.g);
                a();
                return this.g;
            }
            byte[] bArr4 = this.d;
            bArr4[i2] = (byte) (bArr4[i2] ^ bArr2[i2]);
            i2++;
        }
    }

    public y7(e6 e6Var, int i) {
        if (i % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        if (i > e6Var.b() * 8) {
            throw new IllegalArgumentException("MAC size must be less or equal to " + (e6Var.b() * 8));
        }
        this.f = new d8(e6Var);
        this.g = i / 8;
        this.a = a(e6Var.b());
        this.c = new byte[e6Var.b()];
        this.d = new byte[e6Var.b()];
        this.b = new byte[e6Var.b()];
        this.e = 0;
    }

    @Override // com.eidlink.idocr.e.n6
    public int b() {
        return this.g;
    }

    public final byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i = (-a(bArr, bArr2)) & 255;
        int length = bArr.length - 3;
        byte b = bArr2[length];
        byte[] bArr3 = this.a;
        bArr2[length] = (byte) (b ^ (bArr3[1] & i));
        int length2 = bArr.length - 2;
        bArr2[length2] = (byte) ((bArr3[2] & i) ^ bArr2[length2]);
        int length3 = bArr.length - 1;
        bArr2[length3] = (byte) ((i & bArr3[3]) ^ bArr2[length3]);
        return bArr2;
    }

    public static byte[] a(int i) {
        int i2;
        int i3 = i * 8;
        switch (i3) {
            case 64:
            case 320:
                i2 = 27;
                break;
            case 128:
            case 192:
                i2 = 135;
                break;
            case 160:
                i2 = 45;
                break;
            case 224:
                i2 = 777;
                break;
            case 256:
                i2 = 1061;
                break;
            case RendererCapabilities.MODE_SUPPORT_MASK /* 384 */:
                i2 = 4109;
                break;
            case 448:
                i2 = 2129;
                break;
            case 512:
                i2 = 293;
                break;
            case 768:
                i2 = 655377;
                break;
            case 1024:
                i2 = 524355;
                break;
            case 2048:
                i2 = 548865;
                break;
            default:
                throw new IllegalArgumentException("Unknown block size for CMAC: " + i3);
        }
        return lk.a(i2);
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(h6 h6Var) {
        b(h6Var);
        this.f.init(true, h6Var);
        byte[] bArr = this.b;
        byte[] bArr2 = new byte[bArr.length];
        this.f.a(bArr, 0, bArr2, 0);
        byte[] bArrA = a(bArr2);
        this.h = bArrA;
        this.i = a(bArrA);
        a();
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(byte b) {
        int i = this.e;
        byte[] bArr = this.d;
        if (i == bArr.length) {
            this.f.a(bArr, 0, this.c, 0);
            this.e = 0;
        }
        byte[] bArr2 = this.d;
        int i2 = this.e;
        this.e = i2 + 1;
        bArr2[i2] = b;
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(byte[] bArr, int i, int i2) {
        if (i2 >= 0) {
            int iB = this.f.b();
            int i3 = this.e;
            int i4 = iB - i3;
            if (i2 > i4) {
                System.arraycopy(bArr, i, this.d, i3, i4);
                this.f.a(this.d, 0, this.c, 0);
                this.e = 0;
                i2 -= i4;
                i += i4;
                while (i2 > iB) {
                    this.f.a(bArr, i, this.c, 0);
                    i2 -= iB;
                    i += iB;
                }
            }
            System.arraycopy(bArr, i, this.d, this.e, i2);
            this.e += i2;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }

    @Override // com.eidlink.idocr.e.n6
    public void a() {
        int i = 0;
        while (true) {
            byte[] bArr = this.d;
            if (i < bArr.length) {
                bArr[i] = 0;
                i++;
            } else {
                this.e = 0;
                this.f.a();
                return;
            }
        }
    }
}
