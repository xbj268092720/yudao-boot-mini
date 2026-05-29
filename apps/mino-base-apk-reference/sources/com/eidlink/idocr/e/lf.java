package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT571K1Curve.java */
/* loaded from: classes.dex */
public class lf extends ua.a {
    public mf j;

    public lf() {
        super(571, 2, 5, 10);
        this.j = new mf(this, null, null);
        this.b = a(BigInteger.valueOf(0L));
        this.c = a(BigInteger.valueOf(1L));
        this.d = new BigInteger(1, rk.a("020000000000000000000000000000000000000000000000000000000000000000000000131850E1F19A63E4B391A8DB917F4138B630D84BE5D639381E91DEB45CFE778F637C1001"));
        this.e = BigInteger.valueOf(4L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new lf();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public wa c() {
        return new ib();
    }

    @Override // com.eidlink.idocr.e.ua
    public int i() {
        return 571;
    }

    @Override // com.eidlink.idocr.e.ua
    public xa j() {
        return this.j;
    }

    @Override // com.eidlink.idocr.e.ua.a
    public boolean n() {
        return true;
    }

    @Override // com.eidlink.idocr.e.ua
    public va a(BigInteger bigInteger) {
        return new kf(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new mf(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new mf(this, vaVar, vaVar2, vaVarArr, z);
    }
}
