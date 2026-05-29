package com.eidlink.idocr.e;

import java.security.Provider;
import java.security.Security;

/* compiled from: BCJcaJceHelper.java */
/* loaded from: classes.dex */
public class ga extends ia {
    public static volatile Provider b;

    public ga() {
        super(a());
    }

    public static Provider a() {
        if (Security.getProvider("BC") != null) {
            return Security.getProvider("BC");
        }
        if (b != null) {
            return b;
        }
        b = new ma();
        return b;
    }
}
