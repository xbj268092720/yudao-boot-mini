package com.eidlink.idocr.e;

/* compiled from: RainbowPrivateKey.java */
/* loaded from: classes.dex */
public class tg extends g1 {
    public e1 V;
    public h1 W;
    public byte[][] X;
    public byte[] Y;
    public byte[][] Z;
    public byte[] a0;
    public byte[] b0;
    public kh[] c0;

    public tg(n1 n1Var) {
        int i = 0;
        if (n1Var.a(0) instanceof e1) {
            this.V = e1.a(n1Var.a(0));
        } else {
            this.W = h1.a(n1Var.a(0));
        }
        n1 n1Var2 = (n1) n1Var.a(1);
        this.X = new byte[n1Var2.k()][];
        for (int i2 = 0; i2 < n1Var2.k(); i2++) {
            this.X[i2] = ((i1) n1Var2.a(i2)).j();
        }
        this.Y = ((i1) ((n1) n1Var.a(2)).a(0)).j();
        n1 n1Var3 = (n1) n1Var.a(3);
        this.Z = new byte[n1Var3.k()][];
        for (int i3 = 0; i3 < n1Var3.k(); i3++) {
            this.Z[i3] = ((i1) n1Var3.a(i3)).j();
        }
        this.a0 = ((i1) ((n1) n1Var.a(4)).a(0)).j();
        this.b0 = ((i1) ((n1) n1Var.a(5)).a(0)).j();
        n1 n1Var4 = (n1) n1Var.a(6);
        byte[][][][] bArr = new byte[n1Var4.k()][][][];
        byte[][][][] bArr2 = new byte[n1Var4.k()][][][];
        byte[][][] bArr3 = new byte[n1Var4.k()][][];
        byte[][] bArr4 = new byte[n1Var4.k()][];
        int i4 = 0;
        while (i4 < n1Var4.k()) {
            n1 n1Var5 = (n1) n1Var4.a(i4);
            n1 n1Var6 = (n1) n1Var5.a(i);
            bArr[i4] = new byte[n1Var6.k()][][];
            for (int i5 = i; i5 < n1Var6.k(); i5++) {
                n1 n1Var7 = (n1) n1Var6.a(i5);
                bArr[i4][i5] = new byte[n1Var7.k()][];
                for (int i6 = 0; i6 < n1Var7.k(); i6++) {
                    bArr[i4][i5][i6] = ((i1) n1Var7.a(i6)).j();
                }
            }
            n1 n1Var8 = (n1) n1Var5.a(1);
            bArr2[i4] = new byte[n1Var8.k()][][];
            for (int i7 = 0; i7 < n1Var8.k(); i7++) {
                n1 n1Var9 = (n1) n1Var8.a(i7);
                bArr2[i4][i7] = new byte[n1Var9.k()][];
                for (int i8 = 0; i8 < n1Var9.k(); i8++) {
                    bArr2[i4][i7][i8] = ((i1) n1Var9.a(i8)).j();
                }
            }
            n1 n1Var10 = (n1) n1Var5.a(2);
            bArr3[i4] = new byte[n1Var10.k()][];
            for (int i9 = 0; i9 < n1Var10.k(); i9++) {
                bArr3[i4][i9] = ((i1) n1Var10.a(i9)).j();
            }
            bArr4[i4] = ((i1) n1Var5.a(3)).j();
            i4++;
            i = 0;
        }
        int length = this.b0.length - 1;
        this.c0 = new kh[length];
        int i10 = 0;
        while (i10 < length) {
            byte[] bArr5 = this.b0;
            int i11 = i10 + 1;
            this.c0[i10] = new kh(bArr5[i10], bArr5[i11], lh.a(bArr[i10]), lh.a(bArr2[i10]), lh.a(bArr3[i10]), lh.a(bArr4[i10]));
            i10 = i11;
        }
    }

    public static tg a(Object obj) {
        if (obj instanceof tg) {
            return (tg) obj;
        }
        if (obj != null) {
            return new tg(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        e1 e1Var = this.V;
        if (e1Var != null) {
            z0Var.a(e1Var);
        } else {
            z0Var.a(this.W);
        }
        z0 z0Var2 = new z0();
        int i = 0;
        while (true) {
            byte[][] bArr = this.X;
            if (i >= bArr.length) {
                break;
            }
            z0Var2.a(new v2(bArr[i]));
            i++;
        }
        z0Var.a(new z2(z0Var2));
        z0 z0Var3 = new z0();
        z0Var3.a(new v2(this.Y));
        z0Var.a(new z2(z0Var3));
        z0 z0Var4 = new z0();
        int i2 = 0;
        while (true) {
            byte[][] bArr2 = this.Z;
            if (i2 >= bArr2.length) {
                break;
            }
            z0Var4.a(new v2(bArr2[i2]));
            i2++;
        }
        z0Var.a(new z2(z0Var4));
        z0 z0Var5 = new z0();
        z0Var5.a(new v2(this.a0));
        z0Var.a(new z2(z0Var5));
        z0 z0Var6 = new z0();
        z0Var6.a(new v2(this.b0));
        z0Var.a(new z2(z0Var6));
        z0 z0Var7 = new z0();
        for (int i3 = 0; i3 < this.c0.length; i3++) {
            z0 z0Var8 = new z0();
            byte[][][] bArrA = lh.a(this.c0[i3].a());
            z0 z0Var9 = new z0();
            for (int i4 = 0; i4 < bArrA.length; i4++) {
                z0 z0Var10 = new z0();
                for (int i5 = 0; i5 < bArrA[i4].length; i5++) {
                    z0Var10.a(new v2(bArrA[i4][i5]));
                }
                z0Var9.a(new z2(z0Var10));
            }
            z0Var8.a(new z2(z0Var9));
            byte[][][] bArrA2 = lh.a(this.c0[i3].b());
            z0 z0Var11 = new z0();
            for (int i6 = 0; i6 < bArrA2.length; i6++) {
                z0 z0Var12 = new z0();
                for (int i7 = 0; i7 < bArrA2[i6].length; i7++) {
                    z0Var12.a(new v2(bArrA2[i6][i7]));
                }
                z0Var11.a(new z2(z0Var12));
            }
            z0Var8.a(new z2(z0Var11));
            byte[][] bArrA3 = lh.a(this.c0[i3].d());
            z0 z0Var13 = new z0();
            for (byte[] bArr3 : bArrA3) {
                z0Var13.a(new v2(bArr3));
            }
            z0Var8.a(new z2(z0Var13));
            z0Var8.a(new v2(lh.a(this.c0[i3].c())));
            z0Var7.a(new z2(z0Var8));
        }
        z0Var.a(new z2(z0Var7));
        return new z2(z0Var);
    }

    public short[] f() {
        return lh.a(this.Y);
    }

    public short[] g() {
        return lh.a(this.a0);
    }

    public short[][] h() {
        return lh.a(this.X);
    }

    public short[][] i() {
        return lh.a(this.Z);
    }

    public kh[] j() {
        return this.c0;
    }

    public int[] k() {
        return lh.b(this.b0);
    }

    public tg(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, kh[] khVarArr) {
        this.V = new e1(1L);
        this.X = lh.a(sArr);
        this.Y = lh.a(sArr2);
        this.Z = lh.a(sArr3);
        this.a0 = lh.a(sArr4);
        this.b0 = lh.a(iArr);
        this.c0 = khVarArr;
    }
}
