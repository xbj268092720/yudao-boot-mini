package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RpcInvoker.java */
/* loaded from: classes.dex */
public class q2 {
    public static final ThreadLocal<Object> a = new ThreadLocal<>();
    public static final ThreadLocal<Map<String, Object>> b = new ThreadLocal<>();
    public AtomicInteger c = new AtomicInteger();
    public o2 d;

    public q2(o2 o2Var) {
        this.d = o2Var;
    }

    public final byte[] a(Method method, Object[] objArr, String str, int i, boolean z) throws n2 {
        g2 g2Var;
        ThreadLocal<Map<String, Object>> threadLocal = b;
        Map<String, Object> map = threadLocal.get() != null ? threadLocal.get() : null;
        try {
            HashMap map2 = new HashMap();
            map2.put("extParam", h.a(map));
            map2.put("operationType", str);
            map2.put(TtmlNode.ATTR_ID, i + "");
            map2.put("requestData", objArr == null ? "[]" : h.a(objArr));
            String strA = h.a((Map<String, String>) map2);
            Log.i("JsonSerializer", "request = " + strA);
            byte[] bytes = strA.getBytes();
            z1 z1Var = this.d.a;
            a2 a2Var = (a2) z1Var;
            i2 i2Var = new i2(a2Var.a.a);
            i2Var.c = bytes;
            i2Var.a(TtmlNode.ATTR_ID, String.valueOf(i));
            i2Var.a("operationType", str);
            a2Var.a.getClass();
            i2Var.a(BaseRequest.CONTENT_ENCODING_GZIP, String.valueOf(false));
            i2Var.d.add(new c2("uuid", UUID.randomUUID().toString()));
            List<c2> list = a2Var.a.b;
            if (list != null && !list.isEmpty()) {
                Iterator<c2> it = list.iterator();
                while (it.hasNext()) {
                    i2Var.d.add(it.next());
                }
            }
            Log.i("HttpCaller", "threadid = " + Thread.currentThread().getId() + "; " + i2Var.toString());
            try {
                Context applicationContext = ((a2) z1Var).b.a.getApplicationContext();
                g2 g2Var2 = g2.a;
                if (g2Var2 == null) {
                    synchronized (g2.class) {
                        g2Var = g2.a;
                        if (g2Var == null) {
                            g2Var = new g2(applicationContext);
                            g2.a = g2Var;
                        }
                    }
                    g2Var2 = g2Var;
                }
                l2 l2Var = (l2) ((FutureTask) g2Var2.a(i2Var)).get();
                if (l2Var == null) {
                    throw new n2(9, "response is null");
                }
                byte[] bArr = l2Var.a;
                b.set(null);
                return bArr;
            } catch (InterruptedException e) {
                throw new n2(13, "", e);
            } catch (CancellationException e2) {
                throw new n2(13, "", e2);
            } catch (ExecutionException e3) {
                Throwable cause = e3.getCause();
                if (cause == null || !(cause instanceof e2)) {
                    throw new n2(9, "", e3);
                }
                e2 e2Var = (e2) cause;
                int i2 = e2Var.a;
                switch (i2) {
                    case 1:
                        i2 = 2;
                        break;
                    case 2:
                        i2 = 3;
                        break;
                    case 3:
                        i2 = 4;
                        break;
                    case 4:
                        i2 = 5;
                        break;
                    case 5:
                        i2 = 6;
                        break;
                    case 6:
                        i2 = 7;
                        break;
                    case 7:
                        i2 = 8;
                        break;
                    case 8:
                        i2 = 15;
                        break;
                    case 9:
                        i2 = 16;
                        break;
                }
                throw new n2(Integer.valueOf(i2), e2Var.b);
            }
        } catch (Exception e4) {
            throw new n2(9, new StringBuilder("request  =").append(objArr).append(":").append(e4).toString() == null ? "" : e4.getMessage(), e4);
        }
    }
}
