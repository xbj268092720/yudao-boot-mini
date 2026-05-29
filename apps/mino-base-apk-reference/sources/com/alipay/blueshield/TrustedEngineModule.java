package com.alipay.blueshield;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.blueshield.ITrustedEngineModule;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public class TrustedEngineModule implements ITrustedEngineModule {
    private static final boolean DEBUG = true;
    private static final int DEFAULT_HEAP = 1048576;
    private static final Object LOCK = new Object();
    private boolean isInit = false;
    private int code = 0;

    @Override // com.alipay.blueshield.ITrustedEngineModule
    public ITrustedEngineModule.ITrustedEngine createEngine(Context context, String str, String str2) throws TrustedException {
        return createEngine(context, str, str2, 1048576);
    }

    @Override // com.alipay.blueshield.ITrustedEngineModule
    public boolean destroyEngine(ITrustedEngineModule.ITrustedEngine iTrustedEngine) throws TrustedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iTrustedEngine != null && (iTrustedEngine instanceof TrustedEngine)) {
            TrustedEngine trustedEngine = (TrustedEngine) iTrustedEngine;
            if (!TextUtils.isEmpty(trustedEngine.getSteeName())) {
                trustedEngine.release();
                try {
                    try {
                        int iIntValue = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(985439871, trustedEngine.getSteeName())).intValue();
                        HashMap map = new HashMap();
                        map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        map.put("stee_rtv", String.valueOf(iIntValue));
                        h.a("stee", "generic_destory", map);
                    } catch (EdgeException e) {
                        e.printStackTrace();
                        int errorCode = e.getErrorCode();
                        HashMap map2 = new HashMap();
                        map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        map2.put("stee_rtv", String.valueOf(errorCode));
                        h.a("stee", "generic_destory", map2);
                    }
                } catch (Throwable th) {
                    HashMap map3 = new HashMap();
                    map3.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    map3.put("stee_rtv", String.valueOf(0));
                    h.a("stee", "generic_destory", map3);
                    throw th;
                }
            }
        }
        return false;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        ?? r10 = "generic_init";
        String strValueOf = "stee_use_time";
        if (this.isInit) {
            return this.code;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.code = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(738741377, new Object[0])).intValue();
        } catch (EdgeException e) {
            e.printStackTrace();
            this.code = e.getErrorCode();
        } finally {
            HashMap map = new HashMap();
            map.put(strValueOf, String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            map.put("stee_rtv", String.valueOf(this.code));
            h.a("stee", (String) r10, map);
        }
        this.isInit = true;
        r10 = this.code;
        return r10;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:5|(2:43|6)|(6:47|7|(3:49|8|(1:10)(1:55))|11|45|12)|41|20|(1:22)(5:23|53|24|(1:27)|28)) */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0041 A[EXC_TOP_SPLITTER, PHI: r0 r2
  0x0041: PHI (r0v7 java.io.ByteArrayOutputStream) = (r0v3 java.io.ByteArrayOutputStream), (r0v8 java.io.ByteArrayOutputStream), (r0v8 java.io.ByteArrayOutputStream) binds: [B:19:0x003f, B:36:0x0041, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0041: PHI (r2v5 byte[]) = (r2v2 byte[]), (r2v6 byte[]), (r2v6 byte[]) binds: [B:19:0x003f, B:36:0x0041, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.alipay.blueshield.ITrustedEngineModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ITrustedEngineModule.ITrustedEngine createEngine(Context context, String str, String str2, int i) throws TrustedException, IOException {
        InputStream inputStreamOpen;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray;
        int errorCode;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.code != 0) {
            errorCode = 14;
        } else {
            byte[] bArr = new byte[1024];
            try {
                inputStreamOpen = context.getAssets().open("otpTA.bin");
            } catch (Throwable unused) {
                inputStreamOpen = null;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int i2 = inputStreamOpen.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    } catch (Throwable unused2) {
                        if (inputStreamOpen != null) {
                        }
                        byteArray = null;
                        if (byteArrayOutputStream != null) {
                        }
                        if (byteArray == null) {
                        }
                        HashMap map = new HashMap();
                        map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        map.put("stee_rtv", String.valueOf(errorCode));
                        h.a("stee", "generic_create_inst", map);
                        if (errorCode == 0) {
                        }
                    }
                }
                byteArrayOutputStream.flush();
                byteArray = byteArrayOutputStream.toByteArray();
                try {
                    inputStreamOpen.close();
                } catch (IOException unused3) {
                }
            } catch (Throwable unused4) {
                byteArrayOutputStream = null;
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused5) {
                    }
                }
                byteArray = null;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                if (byteArray == null) {
                }
                HashMap map2 = new HashMap();
                map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map2.put("stee_rtv", String.valueOf(errorCode));
                h.a("stee", "generic_create_inst", map2);
                if (errorCode == 0) {
                }
            }
            byteArrayOutputStream.close();
            if (byteArray == null) {
                errorCode = 16;
            } else {
                String str3 = "stee_" + UUID.randomUUID().toString();
                try {
                    int iIntValue = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(2094307553, str3, byteArray, Integer.valueOf(i))).intValue();
                    trustedEngine = iIntValue == 0 ? new TrustedEngine(str3) : null;
                    errorCode = iIntValue;
                } catch (EdgeException e) {
                    errorCode = e.getErrorCode();
                }
            }
        }
        HashMap map22 = new HashMap();
        map22.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        map22.put("stee_rtv", String.valueOf(errorCode));
        h.a("stee", "generic_create_inst", map22);
        if (errorCode == 0) {
            return trustedEngine;
        }
        throw new TrustedException(errorCode, "Create stee instance failed!");
    }
}
