package com.eidlink.idocr.e;

import java.io.InputStream;

/* compiled from: LimitedInputStream.java */
/* loaded from: classes.dex */
public abstract class t3 extends InputStream {
    public final InputStream V;
    public int W;

    public t3(InputStream inputStream, int i) {
        this.V = inputStream;
        this.W = i;
    }

    public int a() {
        return this.W;
    }

    public void a(boolean z) {
        InputStream inputStream = this.V;
        if (inputStream instanceof q3) {
            ((q3) inputStream).b(z);
        }
    }
}
