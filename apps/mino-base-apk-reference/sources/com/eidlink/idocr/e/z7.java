package com.eidlink.idocr.e;

import java.util.Hashtable;

/* compiled from: HMac.java */
/* loaded from: classes.dex */
public class z7 implements n6 {
    public static Hashtable h;
    public k6 a;
    public int b;
    public int c;
    public kk d;
    public kk e;
    public byte[] f;
    public byte[] g;

    static {
        Hashtable hashtable = new Hashtable();
        h = hashtable;
        hashtable.put("GOST3411", ik.a(32));
        h.put("MD2", ik.a(16));
        h.put("MD4", ik.a(64));
        h.put("MD5", ik.a(64));
        h.put("RIPEMD128", ik.a(64));
        h.put("RIPEMD160", ik.a(64));
        h.put("SHA-1", ik.a(64));
        h.put("SHA-224", ik.a(64));
        h.put("SHA-256", ik.a(64));
        h.put("SHA-384", ik.a(128));
        h.put("SHA-512", ik.a(128));
        h.put("Tiger", ik.a(64));
        h.put("Whirlpool", ik.a(64));
    }

    public z7(k6 k6Var) {
        this(k6Var, a(k6Var));
    }

    public static int a(k6 k6Var) {
        if (k6Var instanceof l6) {
            return ((l6) k6Var).c();
        }
        Integer num = (Integer) h.get(k6Var.getAlgorithmName());
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalArgumentException("unknown digest passed: " + k6Var.getAlgorithmName());
    }

    @Override // com.eidlink.idocr.e.n6
    public int b() {
        return this.b;
    }

    @Override // com.eidlink.idocr.e.n6
    public int doFinal(byte[] bArr, int i) {
        this.a.doFinal(this.g, this.c);
        kk kkVar = this.e;
        if (kkVar != null) {
            ((kk) this.a).a(kkVar);
            k6 k6Var = this.a;
            k6Var.a(this.g, this.c, k6Var.b());
        } else {
            k6 k6Var2 = this.a;
            byte[] bArr2 = this.g;
            k6Var2.a(bArr2, 0, bArr2.length);
        }
        int iDoFinal = this.a.doFinal(bArr, i);
        int i2 = this.c;
        while (true) {
            byte[] bArr3 = this.g;
            if (i2 >= bArr3.length) {
                break;
            }
            bArr3[i2] = 0;
            i2++;
        }
        kk kkVar2 = this.d;
        if (kkVar2 != null) {
            ((kk) this.a).a(kkVar2);
        } else {
            k6 k6Var3 = this.a;
            byte[] bArr4 = this.f;
            k6Var3.a(bArr4, 0, bArr4.length);
        }
        return iDoFinal;
    }

    public z7(k6 k6Var, int i) {
        this.a = k6Var;
        int iB = k6Var.b();
        this.b = iB;
        this.c = i;
        this.f = new byte[i];
        this.g = new byte[i + iB];
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(h6 h6Var) {
        byte[] bArr;
        this.a.a();
        byte[] bArrA = ((k9) h6Var).a();
        int length = bArrA.length;
        if (length > this.c) {
            this.a.a(bArrA, 0, length);
            this.a.doFinal(this.f, 0);
            length = this.b;
        } else {
            System.arraycopy(bArrA, 0, this.f, 0, length);
        }
        while (true) {
            bArr = this.f;
            if (length >= bArr.length) {
                break;
            }
            bArr[length] = 0;
            length++;
        }
        System.arraycopy(bArr, 0, this.g, 0, this.c);
        a(this.f, this.c, (byte) 54);
        a(this.g, this.c, (byte) 92);
        k6 k6Var = this.a;
        if (k6Var instanceof kk) {
            kk kkVarD = ((kk) k6Var).d();
            this.e = kkVarD;
            ((k6) kkVarD).a(this.g, 0, this.c);
        }
        k6 k6Var2 = this.a;
        byte[] bArr2 = this.f;
        k6Var2.a(bArr2, 0, bArr2.length);
        k6 k6Var3 = this.a;
        if (k6Var3 instanceof kk) {
            this.d = ((kk) k6Var3).d();
        }
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(byte b) {
        this.a.a(b);
    }

    @Override // com.eidlink.idocr.e.n6
    public void a(byte[] bArr, int i, int i2) {
        this.a.a(bArr, i, i2);
    }

    @Override // com.eidlink.idocr.e.n6
    public void a() {
        this.a.a();
        k6 k6Var = this.a;
        byte[] bArr = this.f;
        k6Var.a(bArr, 0, bArr.length);
    }

    public static void a(byte[] bArr, int i, byte b) {
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ b);
        }
    }
}
