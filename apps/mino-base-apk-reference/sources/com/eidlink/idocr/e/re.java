package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT233R1Curve.java */
/* loaded from: classes.dex */
public class re extends ua.a {
    public se j;

    public re() {
        super(233, 74, 0, 0);
        this.j = new se(this, null, null);
        this.b = a(BigInteger.valueOf(1L));
        this.c = a(new BigInteger(1, rk.a("0066647EDE6C332C7F8C0923BB58213B333B20E9CE4281FE115F7D8F90AD")));
        this.d = new BigInteger(1, rk.a("01000000000000000000000000000013E974E72F8A6922031D2603CFE0D7"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new re();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 6;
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
        return false;
    }

    @Override // com.eidlink.idocr.e.ua
    public va a(BigInteger bigInteger) {
        return new oe(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new se(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new se(this, vaVar, vaVar2, vaVarArr, z);
    }
}
