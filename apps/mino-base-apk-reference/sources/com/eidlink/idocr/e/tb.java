package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecP128R1Curve.java */
/* loaded from: classes.dex */
public class tb extends ua.b {
    public static final BigInteger j = new BigInteger(1, rk.a("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));
    public wb i;

    public tb() {
        super(j);
        this.i = new wb(this, null, null);
        this.b = a(new BigInteger(1, rk.a("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.c = a(new BigInteger(1, rk.a("E87579C11079F43DD824993C2CEE5ED3")));
        this.d = new BigInteger(1, rk.a("FFFFFFFE0000000075A30D1B9038A115"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new tb();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 2;
    }

    @Override // com.eidlink.idocr.e.ua
    public int i() {
        return j.bitLength();
    }

    @Override // com.eidlink.idocr.e.ua
    public xa j() {
        return this.i;
    }

    @Override // com.eidlink.idocr.e.ua
    public va a(BigInteger bigInteger) {
        return new vb(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new wb(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new wb(this, vaVar, vaVar2, vaVarArr, z);
    }
}
