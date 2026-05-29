package com.alipay.blueshield;

import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.blueshield.ITrustedEngineModule;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TrustedEngine implements ITrustedEngineModule.ITrustedEngine {
    private static final int BASE_ARGC = 3;
    public boolean isRelease = false;
    private String mVmName;

    public TrustedEngine(String str) {
        this.mVmName = str;
    }

    public String getSteeName() {
        return this.mVmName;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[Catch: all -> 0x005c, EdgeException -> 0x005e, TryCatch #0 {EdgeException -> 0x005e, blocks: (B:6:0x001a, B:8:0x001d, B:10:0x0028, B:9:0x0026), top: B:22:0x001a, outer: #1 }] */
    @Override // com.alipay.blueshield.ITrustedEngineModule.ITrustedEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> T invoke(String str, Class cls, Object... objArr) throws TrustedException {
        Object[] objArr2;
        if (this.isRelease) {
            throw new TrustedException(15, "Stee instance already destory!");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int errorCode = 0;
        if (objArr != null) {
            try {
                try {
                    if (objArr.length != 0) {
                        objArr2 = new Object[objArr.length + 3];
                        System.arraycopy(objArr, 0, objArr2, 3, objArr.length);
                    } else {
                        objArr2 = new Object[3];
                    }
                } catch (EdgeException e) {
                    e.printStackTrace();
                    errorCode = e.getErrorCode();
                    throw new TrustedException(e.getErrorCode(), e.getMessage());
                }
            } finally {
                HashMap map = new HashMap();
                map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map.put("stee_rtv", String.valueOf(errorCode));
                map.put("stee_invoke_name", str);
                h.a("stee", "generic_invoke", map);
            }
        }
        objArr2[0] = this.mVmName;
        objArr2[1] = str;
        objArr2[2] = cls.getName();
        return (T) EdgeNativeImplBridge.scpInvokeEvent(1064552515, objArr2);
    }

    public void release() {
        this.isRelease = true;
    }
}
