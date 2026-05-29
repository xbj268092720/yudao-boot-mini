package com.eidlink.idocr.e;

import android.R;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

/* compiled from: GOFBBlockCipher.java */
/* loaded from: classes.dex */
public class k8 extends u6 {
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public int e;
    public final int f;
    public final e6 g;
    public boolean h;
    public int i;
    public int j;

    public k8(e6 e6Var) {
        super(e6Var);
        this.h = true;
        this.g = e6Var;
        int iB = e6Var.b();
        this.f = iB;
        if (iB != 8) {
            throw new IllegalArgumentException("GCTR only for 64 bit block ciphers");
        }
        this.b = new byte[e6Var.b()];
        this.c = new byte[e6Var.b()];
        this.d = new byte[e6Var.b()];
    }

    @Override // com.eidlink.idocr.e.e6
    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        a(bArr, i, this.f, bArr2, i2);
        return this.f;
    }

    @Override // com.eidlink.idocr.e.e6
    public int b() {
        return this.f;
    }

    @Override // com.eidlink.idocr.e.e6
    public String getAlgorithmName() {
        return this.g.getAlgorithmName() + "/GCTR";
    }

    @Override // com.eidlink.idocr.e.e6
    public void init(boolean z, h6 h6Var) {
        this.h = true;
        this.i = 0;
        this.j = 0;
        if (!(h6Var instanceof l9)) {
            a();
            if (h6Var != null) {
                this.g.init(true, h6Var);
                return;
            }
            return;
        }
        l9 l9Var = (l9) h6Var;
        byte[] bArrA = l9Var.a();
        int length = bArrA.length;
        byte[] bArr = this.b;
        if (length < bArr.length) {
            System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
            int i = 0;
            while (true) {
                byte[] bArr2 = this.b;
                if (i >= bArr2.length - bArrA.length) {
                    break;
                }
                bArr2[i] = 0;
                i++;
            }
        } else {
            System.arraycopy(bArrA, 0, bArr, 0, bArr.length);
        }
        a();
        if (l9Var.b() != null) {
            this.g.init(true, l9Var.b());
        }
    }

    @Override // com.eidlink.idocr.e.e6
    public void a() {
        this.h = true;
        this.i = 0;
        this.j = 0;
        byte[] bArr = this.b;
        System.arraycopy(bArr, 0, this.c, 0, bArr.length);
        this.e = 0;
        this.g.a();
    }

    public final int a(byte[] bArr, int i) {
        return ((bArr[i + 3] << Ascii.CAN) & ViewCompat.MEASURED_STATE_MASK) + ((bArr[i + 2] << 16) & 16711680) + ((bArr[i + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bArr[i] & UnsignedBytes.MAX_VALUE);
    }

    public final void a(int i, byte[] bArr, int i2) {
        bArr[i2 + 3] = (byte) (i >>> 24);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2] = (byte) i;
    }

    @Override // com.eidlink.idocr.e.u6
    public byte a(byte b) {
        if (this.e == 0) {
            if (this.h) {
                this.h = false;
                this.g.a(this.c, 0, this.d, 0);
                this.i = a(this.d, 0);
                this.j = a(this.d, 4);
            }
            int i = this.i + R.attr.cacheColorHint;
            this.i = i;
            int i2 = this.j + R.attr.hand_minute;
            this.j = i2;
            if (i2 < 16843012 && i2 > 0) {
                this.j = i2 + 1;
            }
            a(i, this.c, 0);
            a(this.j, this.c, 4);
            this.g.a(this.c, 0, this.d, 0);
        }
        byte[] bArr = this.d;
        int i3 = this.e;
        int i4 = i3 + 1;
        this.e = i4;
        byte b2 = (byte) (b ^ bArr[i3]);
        int i5 = this.f;
        if (i4 == i5) {
            this.e = 0;
            byte[] bArr2 = this.c;
            System.arraycopy(bArr2, i5, bArr2, 0, bArr2.length - i5);
            byte[] bArr3 = this.d;
            byte[] bArr4 = this.c;
            int length = bArr4.length;
            int i6 = this.f;
            System.arraycopy(bArr3, 0, bArr4, length - i6, i6);
        }
        return b2;
    }
}
