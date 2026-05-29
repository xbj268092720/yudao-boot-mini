package com.eidlink.idocr.e;

/* compiled from: SHA384Digest.java */
/* loaded from: classes.dex */
public class j7 extends c7 {
    public j7() {
    }

    @Override // com.eidlink.idocr.e.c7, com.eidlink.idocr.e.k6
    public void a() {
        super.a();
        this.e = -3766243637369397544L;
        this.f = 7105036623409894663L;
        this.g = -7973340178411365097L;
        this.h = 1526699215303891257L;
        this.i = 7436329637833083697L;
        this.j = -8163818279084223215L;
        this.k = -2662702644619276377L;
        this.l = 5167115440072839076L;
    }

    @Override // com.eidlink.idocr.e.k6
    public int b() {
        return 48;
    }

    @Override // com.eidlink.idocr.e.kk
    public kk d() {
        return new j7(this);
    }

    @Override // com.eidlink.idocr.e.k6
    public int doFinal(byte[] bArr, int i) {
        f();
        lk.a(this.e, bArr, i);
        lk.a(this.f, bArr, i + 8);
        lk.a(this.g, bArr, i + 16);
        lk.a(this.h, bArr, i + 24);
        lk.a(this.i, bArr, i + 32);
        lk.a(this.j, bArr, i + 40);
        a();
        return 48;
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "SHA-384";
    }

    public j7(j7 j7Var) {
        super(j7Var);
    }

    @Override // com.eidlink.idocr.e.kk
    public void a(kk kkVar) {
        super.a((c7) kkVar);
    }
}
