package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: Curve25519.java */
/* loaded from: classes.dex */
public class lb extends ua.b {
    public static final BigInteger j = hg.c(mb.a);
    public ob i;

    public lb() {
        super(j);
        this.i = new ob(this, null, null);
        this.b = a(new BigInteger(1, rk.a("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144")));
        this.c = a(new BigInteger(1, rk.a("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864")));
        this.d = new BigInteger(1, rk.a("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.e = BigInteger.valueOf(8L);
        this.f = 4;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new lb();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 4;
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
        return new nb(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new ob(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new ob(this, vaVar, vaVar2, vaVarArr, z);
    }
}
