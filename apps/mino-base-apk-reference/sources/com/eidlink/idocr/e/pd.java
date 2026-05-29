package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT113R1Curve.java */
/* loaded from: classes.dex */
public class pd extends ua.a {
    public qd j;

    public pd() {
        super(113, 9, 0, 0);
        this.j = new qd(this, null, null);
        this.b = a(new BigInteger(1, rk.a("003088250CA6E7C7FE649CE85820F7")));
        this.c = a(new BigInteger(1, rk.a("00E8BEE4D3E2260744188BE0E9C723")));
        this.d = new BigInteger(1, rk.a("0100000000000000D9CCEC8A39E56F"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new pd();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public int i() {
        return 113;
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
        return new od(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new qd(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new qd(this, vaVar, vaVar2, vaVarArr, z);
    }
}
