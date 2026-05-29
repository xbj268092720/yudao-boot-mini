package com.alipay.alipaysecuritysdk.modules.x;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: HttpUrlHeader.java */
/* loaded from: classes.dex */
public class h2 implements Serializable {
    public Map<String, String> a = new HashMap();

    public String a(String str) {
        return this.a.get(str);
    }
}
