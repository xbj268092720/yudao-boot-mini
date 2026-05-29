package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT233K1Curve.java */
/* loaded from: classes.dex */
public class pe extends ua.a {
    public qe j;

    public pe() {
        super(233, 74, 0, 0);
        this.j = new qe(this, null, null);
        this.b = a(BigInteger.valueOf(0L));
        this.c = a(BigInteger.valueOf(1L));
        this.d = new BigInteger(1, rk.a("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
        this.e = BigInteger.valueOf(4L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new pe();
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
        return 233;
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
        return new oe(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new qe(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new qe(this, vaVar, vaVar2, vaVarArr, z);
    }
}
