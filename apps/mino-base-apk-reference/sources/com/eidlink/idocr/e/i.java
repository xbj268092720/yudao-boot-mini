package com.eidlink.idocr.e;

import android.nfc.Tag;

/* compiled from: ReadIDCardManager.java */
/* loaded from: classes.dex */
public class i extends l {
    public static i a;

    public static i getInstance() {
        if (a == null) {
            synchronized (i.class) {
                if (a == null) {
                    a = new i();
                }
            }
        }
        return a;
    }

    public synchronized void a(Tag tag) {
        b0.a("NfcReadCard-intent", b0.d);
        s.T = null;
        s.E = true;
        s.H = false;
        s.q = 0;
        s.I = 1;
        s.X = 0;
        try {
            if (p.b == null) {
                s.w = System.currentTimeMillis();
                int iA = p.getInstance().a(r.NFC_B, tag);
                if (iA == 0) {
                    b0.a("NfcReadCard:mlen:" + s.n + "   mip " + s.L, b0.c);
                    g.getInstance().a();
                } else {
                    onFailed(iA);
                }
            }
        } catch (Exception e) {
            onFailed(-53002);
            b0.a(e);
        }
    }
}
