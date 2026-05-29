package com.alipay.blueshield;

import android.content.Context;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ModelProtectModule implements IModelProtectModule {
    private static final Object LOCK = new Object();
    private boolean isInited = false;

    private int loadTa() {
        int errorCode;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                errorCode = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(-365867877, new Object[0])).intValue();
                HashMap map = new HashMap();
                map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map.put("stee_rtv", String.valueOf(errorCode));
                map.put("stee_from", "abs");
                map.put("stee_ta_name", "dynamic_base_ta");
                h.a("stee", "core_init", map);
            } catch (EdgeException e) {
                errorCode = e.getErrorCode();
                HashMap map2 = new HashMap();
                map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map2.put("stee_rtv", String.valueOf(errorCode));
                map2.put("stee_from", "abs");
                map2.put("stee_ta_name", "dynamic_base_ta");
                h.a("stee", "core_init", map2);
            }
            return errorCode;
        } catch (Throwable th) {
            HashMap map3 = new HashMap();
            map3.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            map3.put("stee_rtv", String.valueOf(0));
            map3.put("stee_from", "abs");
            map3.put("stee_ta_name", "dynamic_base_ta");
            h.a("stee", "core_init", map3);
            throw th;
        }
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        try {
            EdgeNativeImplBridge.scpInvokeEvent(-1205199742, new Object[0]);
        } catch (EdgeException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        int iLoadTa = 0;
        if (this.isInited) {
            return 0;
        }
        try {
        } catch (EdgeException e) {
            e.printStackTrace();
        }
        if (!((Boolean) EdgeNativeImplBridge.scpInvokeEvent(804497118, new Object[0])).booleanValue()) {
            return 2;
        }
        iLoadTa = loadTa();
        if (iLoadTa != 0) {
            return iLoadTa;
        }
        this.isInited = true;
        return iLoadTa;
    }

    @Override // com.alipay.blueshield.IModelProtectModule
    public int nnSecRunStee(long j, long j2, int i, long j3, int i2, long j4, int i3, long j5, int i4) throws EdgeException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            int iIntValue = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(1559447622, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i), Long.valueOf(j3), Integer.valueOf(i2), Long.valueOf(j4), Integer.valueOf(i3), Long.valueOf(j5), Integer.valueOf(i4))).intValue();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (TrustedTerminalUtils.shouldSample(0)) {
                String strValueOf = String.valueOf(0);
                String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
                String strValueOf3 = String.valueOf(0);
                HashMap map = new HashMap();
                map.put("cost", strValueOf2);
                map.put("error", strValueOf3);
                a0.c("ModelProtectModule", "nnSecRunStee", strValueOf, map);
            }
            return iIntValue;
        } catch (EdgeException e) {
            throw new EdgeException(e.getErrorCode(), e.getMessage());
        }
    }
}
