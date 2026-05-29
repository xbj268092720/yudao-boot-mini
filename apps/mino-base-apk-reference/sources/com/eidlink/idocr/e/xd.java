package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT131R2Curve.java */
/* loaded from: classes.dex */
public class xd extends ua.a {
    public yd j;

    public xd() {
        super(131, 2, 3, 8);
        this.j = new yd(this, null, null);
        this.b = a(new BigInteger(1, rk.a("03E5A88919D7CAFCBF415F07C2176573B2")));
        this.c = a(new BigInteger(1, rk.a("04B8266A46C55657AC734CE38F018F2192")));
        this.d = new BigInteger(1, rk.a("0400000000000000016954A233049BA98F"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new xd();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public int i() {
        return 131;
    }

    @Override // com.eidlink.idocr.e.ua
    public xa j() {
        return this.j;
    }

    @Override // com.eidlink.idocr.e.ua.a
    public boolean n() {
        return false;
    }

    @Override // com.eidlink.idocr.e.ua
    public va a(BigInteger bigInteger) {
        return new ud(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new yd(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new yd(this, vaVar, vaVar2, vaVarArr, z);
    }
}
