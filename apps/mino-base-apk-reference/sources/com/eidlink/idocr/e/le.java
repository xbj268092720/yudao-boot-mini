package com.eidlink.idocr.e;

import com.alibaba.fastjson.asm.Opcodes;
import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT193R2Curve.java */
/* loaded from: classes.dex */
public class le extends ua.a {
    public me j;

    public le() {
        super(Opcodes.INSTANCEOF, 15, 0, 0);
        this.j = new me(this, null, null);
        this.b = a(new BigInteger(1, rk.a("0163F35A5137C2CE3EA6ED8667190B0BC43ECD69977702709B")));
        this.c = a(new BigInteger(1, rk.a("00C9BB9E8927D4D64C377E2AB2856A5B16E3EFB7F61D4316AE")));
        this.d = new BigInteger(1, rk.a("010000000000000000000000015AAB561B005413CCD4EE99D5"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new le();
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
        return new me(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new me(this, vaVar, vaVar2, vaVarArr, z);
    }
}
