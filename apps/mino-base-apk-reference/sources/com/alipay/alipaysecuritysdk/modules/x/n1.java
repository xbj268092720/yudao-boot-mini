package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.Type;
import java.util.Date;

/* compiled from: DateCodec.java */
/* loaded from: classes.dex */
public class n1 implements t1, u1 {
    @Override // com.alipay.alipaysecuritysdk.modules.x.t1
    public Object a(Object obj, Type type) throws Exception {
        return new Date(((Long) obj).longValue());
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.u1
    public Object a(Object obj) throws Exception {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1, com.alipay.alipaysecuritysdk.modules.x.u1
    public boolean a(Class<?> cls) {
        return Date.class.isAssignableFrom(cls);
    }
}
