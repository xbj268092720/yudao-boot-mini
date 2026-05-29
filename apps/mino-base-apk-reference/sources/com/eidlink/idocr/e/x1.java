package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: BERApplicationSpecificParser.java */
/* loaded from: classes.dex */
public class x1 implements u0 {
    public final int V;
    public final r1 W;

    public x1(int i, r1 r1Var) {
        this.V = i;
        this.W = r1Var;
    }

    @Override // com.eidlink.idocr.e.p3
    public m1 a() {
        return new w1(this.V, this.W.b());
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
