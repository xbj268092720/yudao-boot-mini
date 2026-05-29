package com.alipay.alipaysecuritysdk.modules.x;

/* compiled from: RpcException.java */
/* loaded from: classes.dex */
public class n2 extends RuntimeException {
    public n2(Integer num, String str) {
        super(a(num, str));
        num.intValue();
    }

    public static String a(Integer num, String str) {
        StringBuilder sb = new StringBuilder("RPCException: ");
        if (num != null) {
            sb.append("[").append(num).append("]");
        }
        sb.append(" : ");
        if (str != null) {
            sb.append(str);
        }
        return sb.toString();
    }

    public n2(Integer num, String str, Throwable th) {
        super(a(num, str), th);
        num.intValue();
    }
}
