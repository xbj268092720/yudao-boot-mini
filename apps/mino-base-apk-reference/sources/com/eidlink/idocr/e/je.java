package com.eidlink.idocr.e;

import com.alibaba.fastjson.asm.Opcodes;
import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT193R1Curve.java */
/* loaded from: classes.dex */
public class je extends ua.a {
    public ke j;

    public je() {
        super(Opcodes.INSTANCEOF, 15, 0, 0);
        this.j = new ke(this, null, null);
        this.b = a(new BigInteger(1, rk.a("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.c = a(new BigInteger(1, rk.a("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.d = new BigInteger(1, rk.a("01000000000000000000000000C7F34A778F443ACC920EBA49"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new je();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public int i() {
        return Opcodes.INSTANCEOF;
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
        return new ie(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new ke(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new ke(this, vaVar, vaVar2, vaVarArr, z);
    }
}
