package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT113R2Curve.java */
/* loaded from: classes.dex */
public class rd extends ua.a {
    public sd j;

    public rd() {
        super(113, 9, 0, 0);
        this.j = new sd(this, null, null);
        this.b = a(new BigInteger(1, rk.a("00689918DBEC7E5A0DD6DFC0AA55C7")));
        this.c = a(new BigInteger(1, rk.a("0095E9A9EC9B297BD4BF36E059184F")));
        this.d = new BigInteger(1, rk.a("010000000000000108789B2496AF93"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new rd();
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
        return new sd(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new sd(this, vaVar, vaVar2, vaVarArr, z);
    }
}
