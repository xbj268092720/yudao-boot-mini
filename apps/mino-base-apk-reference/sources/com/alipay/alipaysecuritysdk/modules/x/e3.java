package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.HashMap;

/* compiled from: STEEGenericComponent.java */
/* loaded from: classes.dex */
public class e3 implements d3 {
    public static final Object a = new Object();
    public boolean b = false;
    public int c = 0;

    @Override // com.alipay.alipaysecuritysdk.modules.x.d3
    public int b() {
        HashMap map;
        if (this.b) {
            return this.c;
        }
        synchronized (a) {
            if (this.b) {
                return this.c;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    this.c = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(738741377, new Object[0])).intValue();
                    map = new HashMap();
                    map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    map.put("stee_rtv", String.valueOf(this.c));
                } catch (EdgeException e) {
                    e.printStackTrace();
                    this.c = e.getErrorCode();
                    map = new HashMap();
                    map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    map.put("stee_rtv", String.valueOf(this.c));
                }
                h.a("stee", "generic_init", map);
                this.b = true;
                return this.c;
            } catch (Throwable th) {
                HashMap map2 = new HashMap();
                map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map2.put("stee_rtv", String.valueOf(this.c));
                h.a("stee", "generic_init", map2);
                throw th;
            }
        }
    }
}
