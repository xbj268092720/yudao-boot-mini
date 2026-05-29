package com.alipay.softtee.component;

import com.alipay.alipaysecuritysdk.modules.x.d3;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.HashMap;

/* loaded from: classes.dex */
public class MIComponent implements d3 {
    public static final Object a = new Object();
    public boolean b = false;

    @Override // com.alipay.alipaysecuritysdk.modules.x.d3
    public int b() {
        int iC = 0;
        if (this.b) {
            return 0;
        }
        synchronized (a) {
            try {
            } catch (EdgeException e) {
                e.printStackTrace();
            }
            if (!((Boolean) EdgeNativeImplBridge.scpInvokeEvent(804497118, new Object[0])).booleanValue()) {
                return 2;
            }
            iC = c();
            if (iC != 0) {
                return iC;
            }
            this.b = true;
            return iC;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, java.lang.String] */
    public final int c() {
        String strValueOf = "stee_use_time";
        long jCurrentTimeMillis = System.currentTimeMillis();
        int errorCode = 0;
        try {
            errorCode = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(-365867877, new Object[0])).intValue();
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
        } finally {
            HashMap map = new HashMap();
            map.put(strValueOf, String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            map.put("stee_rtv", String.valueOf(errorCode));
            map.put("stee_ta_name", "dynamic_base_ta");
            h.a("stee", "core_init", map);
        }
        return errorCode;
    }
}
