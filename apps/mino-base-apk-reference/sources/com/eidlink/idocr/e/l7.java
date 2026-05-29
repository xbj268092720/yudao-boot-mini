package com.eidlink.idocr.e;

/* compiled from: SHA512Digest.java */
/* loaded from: classes.dex */
public class l7 extends c7 {
    public l7() {
    }

    @Override // com.eidlink.idocr.e.c7, com.eidlink.idocr.e.k6
    public void a() {
        super.a();
        this.e = 7640891576956012808L;
        this.f = -4942790177534073029L;
        this.g = 4354685564936845355L;
        this.h = -6534734903238641935L;
        this.i = 5840696475078001361L;
        this.j = -7276294671716946913L;
        this.k = 2270897969802886507L;
        this.l = 6620516959819538809L;
    }

    @Override // com.eidlink.idocr.e.k6
    public int b() {
        return 64;
    }

    @Override // com.eidlink.idocr.e.kk
    public kk d() {
        return new l7(this);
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
        lk.a(this.k, bArr, i + 48);
        lk.a(this.l, bArr, i + 56);
        a();
        return 64;
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "SHA-512";
    }

    public l7(l7 l7Var) {
        super(l7Var);
    }

    @Override // com.eidlink.idocr.e.kk
    public void a(kk kkVar) {
        a((c7) kkVar);
    }
}
