package com.eidlink.idocr.e;

import com.eidlink.idocr.e.th;
import com.eidlink.idocr.e.vh;

/* compiled from: XMSSNodeUtil.java */
/* loaded from: classes.dex */
public class gi {
    public static fi a(xh xhVar, ai aiVar, vh vhVar) {
        double d;
        if (aiVar == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (vhVar == null) {
            throw new NullPointerException("address == null");
        }
        int iC = xhVar.b().c();
        byte[][] bArrA = aiVar.a();
        fi[] fiVarArr = new fi[bArrA.length];
        for (int i = 0; i < bArrA.length; i++) {
            fiVarArr[i] = new fi(0, bArrA[i]);
        }
        bi biVarB = new vh.b().b(vhVar.b()).a(vhVar.c()).c(vhVar.e()).d(0).e(vhVar.g()).a(vhVar.a()).b();
        while (true) {
            vh vhVar2 = (vh) biVarB;
            if (iC <= 1) {
                return fiVarArr[0];
            }
            int i2 = 0;
            while (true) {
                d = iC / 2;
                if (i2 >= ((int) Math.floor(d))) {
                    break;
                }
                vhVar2 = (vh) new vh.b().b(vhVar2.b()).a(vhVar2.c()).c(vhVar2.e()).d(vhVar2.f()).e(i2).a(vhVar2.a()).b();
                int i3 = i2 * 2;
                fiVarArr[i2] = a(xhVar, fiVarArr[i3], fiVarArr[i3 + 1], vhVar2);
                i2++;
            }
            if (iC % 2 == 1) {
                fiVarArr[(int) Math.floor(d)] = fiVarArr[iC - 1];
            }
            iC = (int) Math.ceil(iC / 2.0d);
            biVarB = new vh.b().b(vhVar2.b()).a(vhVar2.c()).c(vhVar2.e()).d(vhVar2.f() + 1).e(vhVar2.g()).a(vhVar2.a()).b();
        }
    }

    public static fi a(xh xhVar, fi fiVar, fi fiVar2, bi biVar) {
        if (fiVar == null) {
            throw new NullPointerException("left == null");
        }
        if (fiVar2 != null) {
            if (fiVar.getHeight() != fiVar2.getHeight()) {
                throw new IllegalStateException("height of both nodes must be equal");
            }
            if (biVar != null) {
                byte[] bArrC = xhVar.c();
                if (biVar instanceof vh) {
                    vh vhVar = (vh) biVar;
                    biVar = (vh) new vh.b().b(vhVar.b()).a(vhVar.c()).c(vhVar.e()).d(vhVar.f()).e(vhVar.g()).a(0).b();
                } else if (biVar instanceof th) {
                    th thVar = (th) biVar;
                    biVar = (th) new th.b().b(thVar.b()).a(thVar.c()).c(thVar.e()).d(thVar.f()).a(0).b();
                }
                byte[] bArrC2 = xhVar.a().c(bArrC, biVar.d());
                if (biVar instanceof vh) {
                    vh vhVar2 = (vh) biVar;
                    biVar = (vh) new vh.b().b(vhVar2.b()).a(vhVar2.c()).c(vhVar2.e()).d(vhVar2.f()).e(vhVar2.g()).a(1).b();
                } else if (biVar instanceof th) {
                    th thVar2 = (th) biVar;
                    biVar = (th) new th.b().b(thVar2.b()).a(thVar2.c()).c(thVar2.e()).d(thVar2.f()).a(1).b();
                }
                byte[] bArrC3 = xhVar.a().c(bArrC, biVar.d());
                if (biVar instanceof vh) {
                    vh vhVar3 = (vh) biVar;
                    biVar = (vh) new vh.b().b(vhVar3.b()).a(vhVar3.c()).c(vhVar3.e()).d(vhVar3.f()).e(vhVar3.g()).a(2).b();
                } else if (biVar instanceof th) {
                    th thVar3 = (th) biVar;
                    biVar = (th) new th.b().b(thVar3.b()).a(thVar3.c()).c(thVar3.e()).d(thVar3.f()).a(2).b();
                }
                byte[] bArrC4 = xhVar.a().c(bArrC, biVar.d());
                int iB = xhVar.b().b();
                byte[] bArr = new byte[iB * 2];
                for (int i = 0; i < iB; i++) {
                    bArr[i] = (byte) (fiVar.b()[i] ^ bArrC3[i]);
                }
                for (int i2 = 0; i2 < iB; i2++) {
                    bArr[i2 + iB] = (byte) (fiVar2.b()[i2] ^ bArrC4[i2]);
                }
                return new fi(fiVar.getHeight(), xhVar.a().b(bArrC2, bArr));
            }
            throw new NullPointerException("address == null");
        }
        throw new NullPointerException("right == null");
    }
}
