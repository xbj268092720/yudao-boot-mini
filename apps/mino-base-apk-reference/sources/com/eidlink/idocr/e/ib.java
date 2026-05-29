package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import com.eidlink.idocr.e.xa;
import java.math.BigInteger;

/* compiled from: WTauNafMultiplier.java */
/* loaded from: classes.dex */
public class ib extends ra {
    public final xa.a a(xa.a aVar, kb kbVar, bb bbVar, byte b, byte b2) {
        kb[] kbVarArr = b == 0 ? eb.d : eb.f;
        return a(aVar, eb.a(b2, kbVar, (byte) 4, BigInteger.valueOf(16L), eb.a(b2, 4), kbVarArr), bbVar);
    }

    @Override // com.eidlink.idocr.e.ra
    public xa b(xa xaVar, BigInteger bigInteger) {
        if (!(xaVar instanceof xa.a)) {
            throw new IllegalArgumentException("Only ECPoint.AbstractF2m can be used in WTauNafMultiplier");
        }
        xa.a aVar = (xa.a) xaVar;
        ua.a aVar2 = (ua.a) aVar.e();
        int i = aVar2.i();
        byte bByteValue = aVar2.d().l().byteValue();
        byte bA = eb.a(bByteValue);
        return a(aVar, eb.a(bigInteger, i, bByteValue, aVar2.m(), bA, (byte) 10), aVar2.a(aVar, "bc_wtnaf"), bByteValue, bA);
    }

    public static xa.a a(xa.a aVar, byte[] bArr, bb bbVar) {
        xa.a[] aVarArrA;
        ua.a aVar2 = (ua.a) aVar.e();
        byte bByteValue = aVar2.d().l().byteValue();
        if (bbVar != null && (bbVar instanceof jb)) {
            aVarArrA = ((jb) bbVar).a();
        } else {
            aVarArrA = eb.a(aVar, bByteValue);
            jb jbVar = new jb();
            jbVar.a(aVarArrA);
            aVar2.a(aVar, "bc_wtnaf", jbVar);
        }
        xa.a[] aVarArr = new xa.a[aVarArrA.length];
        for (int i = 0; i < aVarArrA.length; i++) {
            aVarArr[i] = (xa.a) aVarArrA[i].o();
        }
        xa.a aVar3 = (xa.a) aVar.e().j();
        int i2 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i2++;
            byte b = bArr[length];
            if (b != 0) {
                aVar3 = (xa.a) aVar3.c(i2).a(b > 0 ? aVarArrA[b >>> 1] : aVarArr[(-b) >>> 1]);
                i2 = 0;
            }
        }
        return i2 > 0 ? aVar3.c(i2) : aVar3;
    }
}
