package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: DERSequenceParser.java */
/* loaded from: classes.dex */
public class a3 implements o1 {
    public r1 V;

    public a3(r1 r1Var) {
        this.V = r1Var;
    }

    @Override // com.eidlink.idocr.e.p3
    public m1 a() {
        return new z2(this.V.b());
    }

    @Override // com.eidlink.idocr.e.y0
    public m1 b() {
        try {
            return a();
        } catch (IOException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }
}
