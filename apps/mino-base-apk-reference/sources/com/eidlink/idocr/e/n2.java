package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: DERExternalParser.java */
/* loaded from: classes.dex */
public class n2 implements y0, p3 {
    public r1 V;

    public n2(r1 r1Var) {
        this.V = r1Var;
    }

    @Override // com.eidlink.idocr.e.p3
    public m1 a() throws b1 {
        try {
            return new m2(this.V.b());
        } catch (IllegalArgumentException e) {
            throw new b1(e.getMessage(), e);
        }
    }

    @Override // com.eidlink.idocr.e.y0
    public m1 b() {
        try {
            return a();
        } catch (IOException e) {
            throw new l1("unable to get DER object", e);
        } catch (IllegalArgumentException e2) {
            throw new l1("unable to get DER object", e2);
        }
    }
}
