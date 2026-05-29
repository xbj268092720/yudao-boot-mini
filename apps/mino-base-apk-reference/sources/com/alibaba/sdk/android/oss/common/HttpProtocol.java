package com.alibaba.sdk.android.oss.common;

import com.alipay.sdk.m.n.a;
import com.alipay.sdk.m.n.b;

/* loaded from: classes.dex */
public enum HttpProtocol {
    HTTP(a.s),
    HTTPS(b.a);

    private final String httpProtocol;

    HttpProtocol(String str) {
        this.httpProtocol = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.httpProtocol;
    }
}
