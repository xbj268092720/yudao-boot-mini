package com.alipay.sdk.m.s0;

import android.content.Context;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import java.util.zip.Adler32;

/* loaded from: classes.dex */
public class c {
    public static b a;
    public static final Object b = new Object();

    public static synchronized b b(Context context) {
        b bVar = a;
        if (bVar != null) {
            return bVar;
        }
        if (context == null) {
            return null;
        }
        b bVarA = a(context);
        a = bVarA;
        return bVarA;
    }

    public static long a(b bVar) {
        if (bVar == null) {
            return 0L;
        }
        String str = String.format("%s%s%s%s%s", bVar.c(), bVar.d(), Long.valueOf(bVar.a()), bVar.e(), bVar.b());
        if (com.alipay.sdk.m.q0.f.b(str)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(str.getBytes());
        return adler32.getValue();
    }

    public static b a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (b) {
            String strE = d.a(context).e();
            if (com.alipay.sdk.m.q0.f.b(strE)) {
                return null;
            }
            if (strE.endsWith(SignParameters.NEW_LINE)) {
                strE = strE.substring(0, strE.length() - 1);
            }
            b bVar = new b();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strA = com.alipay.sdk.m.q0.d.a(context);
            String strB = com.alipay.sdk.m.q0.d.b(context);
            bVar.c(strA);
            bVar.a(strA);
            bVar.b(jCurrentTimeMillis);
            bVar.b(strB);
            bVar.d(strE);
            bVar.a(a(bVar));
            return bVar;
        }
    }
}
