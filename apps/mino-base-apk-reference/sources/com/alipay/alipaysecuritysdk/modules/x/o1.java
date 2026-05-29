package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.Type;

/* compiled from: EnumCodec.java */
/* loaded from: classes.dex */
public class o1 implements t1, u1 {
    @Override // com.alipay.alipaysecuritysdk.modules.x.t1
    public Object a(Object obj, Type type) throws Exception {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.u1
    public Object a(Object obj) throws Exception {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.t1, com.alipay.alipaysecuritysdk.modules.x.u1
    public boolean a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
