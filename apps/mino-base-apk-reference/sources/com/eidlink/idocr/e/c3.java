package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: DERSetParser.java */
/* loaded from: classes.dex */
public class c3 implements q1 {
    public r1 V;

    public c3(r1 r1Var) {
        this.V = r1Var;
    }

    @Override // com.eidlink.idocr.e.p3
    public m1 a() {
        return new b3(this.V.b(), false);
    }

    @Override // com.eidlink.idocr.e.y0
    public m1 b() {
        try {
            return a();
        } catch (IOException e) {
            throw new l1(e.getMessage(), e);
        }
    }
}
