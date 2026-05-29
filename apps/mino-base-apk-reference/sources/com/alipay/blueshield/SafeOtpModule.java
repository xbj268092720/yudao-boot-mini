package com.alipay.blueshield;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.a3;
import com.alipay.alipaysecuritysdk.modules.x.c3;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.r0;
import com.alipay.alipaysecuritysdk.modules.x.y2;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.alipaysecuritysdk.modules.x.z2;
import com.alipay.blueshield.ITrustedEngineModule;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SafeOtpModule implements ISafeOtpModule {
    private static final Object LOCK = new Object();
    private int initStatus = -1;
    private volatile ITrustedEngineModule.ITrustedEngine mEngine = null;
    private Context mContext = null;
    private boolean createFailed = false;
    public c3 cryptoInstance = null;

    /* JADX INFO: Access modifiers changed from: private */
    public void testCreateSteeInstance(Context context) {
    }

    private void testSteeOtpSHA1(final String str, final byte[] bArr, final long j, final int i) {
        if (!h.a(z2.STEE_VM_OTP) || this.createFailed || TextUtils.isEmpty(str) || bArr == null) {
            return;
        }
        r0 r0VarA = r0.a();
        r0VarA.b.execute(new Runnable() { // from class: com.alipay.blueshield.SafeOtpModule.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                String str2;
                int i2;
                HashMap map;
                int i3;
                int i4;
                SafeOtpModule safeOtpModule = SafeOtpModule.this;
                safeOtpModule.testCreateSteeInstance(safeOtpModule.mContext);
                if (SafeOtpModule.this.mEngine == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    ITrustedEngineModule.ITrustedEngine iTrustedEngine = SafeOtpModule.this.mEngine;
                    byte[] bArr2 = bArr;
                    String str3 = (String) iTrustedEngine.invoke("stee_ta_c5b026a3c23ec27b220220713L", String.class, bArr2, Integer.valueOf(bArr2.length), Long.valueOf(j), Integer.valueOf(i));
                    try {
                        boolean zEquals = str.equals(str3);
                        map = new HashMap();
                        str2 = str3;
                        i3 = 0;
                        i4 = zEquals;
                    } catch (Throwable th) {
                        th = th;
                        str2 = str3;
                        try {
                            if (th instanceof a3) {
                                a3 a3Var = th;
                                i2 = 0;
                            } else {
                                i2 = -100;
                            }
                            map = new HashMap();
                            i3 = i2;
                            i4 = 0;
                            map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            map.put("stee_rtv", String.valueOf(i3));
                            map.put("stee_otp_org", str);
                            map.put("stee_otp_stee", str2);
                            map.put("stee_otp_equal", String.valueOf(i4));
                            h.a("stee", "otp_sm3_sha1_test", map);
                        } catch (Throwable th2) {
                            HashMap map2 = new HashMap();
                            map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            map2.put("stee_rtv", String.valueOf(0));
                            map2.put("stee_otp_org", str);
                            map2.put("stee_otp_stee", str2);
                            map2.put("stee_otp_equal", String.valueOf(0));
                            h.a("stee", "otp_sm3_sha1_test", map2);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = null;
                }
                map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map.put("stee_rtv", String.valueOf(i3));
                map.put("stee_otp_org", str);
                map.put("stee_otp_stee", str2);
                map.put("stee_otp_equal", String.valueOf(i4));
                h.a("stee", "otp_sm3_sha1_test", map);
            }
        });
    }

    private void testSteeOtpSm3(final String str, final String str2, final String str3, final long j, final int i) {
        if (!h.a(z2.STEE_VM_OTP) || this.createFailed || TextUtils.isEmpty(str)) {
            return;
        }
        r0 r0VarA = r0.a();
        r0VarA.b.execute(new Runnable() { // from class: com.alipay.blueshield.SafeOtpModule.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                String str4;
                int i2;
                HashMap map;
                int i3;
                int i4;
                String str5;
                SafeOtpModule safeOtpModule = SafeOtpModule.this;
                safeOtpModule.testCreateSteeInstance(safeOtpModule.mContext);
                if (SafeOtpModule.this.mEngine == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    str5 = (String) SafeOtpModule.this.mEngine.invoke("stee_ta_c5b026a3c23ec27b120220713L", String.class, str2, str3, Long.valueOf(j), Integer.valueOf(i));
                } catch (Throwable th) {
                    th = th;
                    str4 = null;
                }
                try {
                    boolean zEquals = str.equals(str5);
                    map = new HashMap();
                    str4 = str5;
                    i3 = 0;
                    i4 = zEquals;
                } catch (Throwable th2) {
                    th = th2;
                    str4 = str5;
                    try {
                        if (th instanceof a3) {
                            a3 a3Var = th;
                            i2 = 0;
                        } else {
                            i2 = -100;
                        }
                        map = new HashMap();
                        i3 = i2;
                        i4 = 0;
                        map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        map.put("stee_rtv", String.valueOf(i3));
                        map.put("stee_otp_org", str);
                        map.put("stee_otp_stee", str4);
                        map.put("stee_otp_equal", String.valueOf(i4));
                        h.a("stee", "otp_sm3_test", map);
                    } catch (Throwable th3) {
                        HashMap map2 = new HashMap();
                        map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        map2.put("stee_rtv", String.valueOf(0));
                        map2.put("stee_otp_org", str);
                        map2.put("stee_otp_stee", str4);
                        map2.put("stee_otp_equal", String.valueOf(0));
                        h.a("stee", "otp_sm3_test", map2);
                        throw th3;
                    }
                }
                map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map.put("stee_rtv", String.valueOf(i3));
                map.put("stee_otp_org", str);
                map.put("stee_otp_stee", str4);
                map.put("stee_otp_equal", String.valueOf(i4));
                h.a("stee", "otp_sm3_test", map);
            }
        });
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        return 0;
    }

    @Override // com.alipay.blueshield.ISafeOtpModule
    public String getOtpCommon(int i, String str, String str2, long j, int i2, int i3) {
        int errorCode;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = null;
        try {
            errorCode = 0;
            str3 = (String) EdgeNativeImplBridge.scpInvokeEvent(-1572659691, Integer.valueOf(i), str.getBytes("UTF-8"), str2, Long.valueOf(j), Integer.valueOf(i2), Integer.valueOf(i3), 0);
        } catch (EdgeException e) {
            z.a.e("SEC_SDK-ttm", "Get Common OTP  fail:", new TrustedException(e.getErrorCode()));
            errorCode = e.getErrorCode();
        } catch (UnsupportedEncodingException unused) {
            errorCode = -1;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(this.initStatus);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            a0.c("SafeOtpModule", "getOtpCommon", strValueOf, map);
        }
        return str3;
    }

    @Override // com.alipay.blueshield.ISafeOtpModule
    public String getOtpCommonWithSecret(int i, byte[] bArr, String str, long j, int i2, int i3) {
        int errorCode;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            errorCode = 0;
            str2 = (String) EdgeNativeImplBridge.scpInvokeEvent(-1572659691, Integer.valueOf(i), bArr, str, Long.valueOf(j), Integer.valueOf(i2), Integer.valueOf(i3), 1);
        } catch (EdgeException e) {
            z.a.e("SEC_SDK-ttm", "Get Common OTP  fail:", new TrustedException(e.getErrorCode()));
            errorCode = e.getErrorCode();
            str2 = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(this.initStatus);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            a0.c("SafeOtpModule", "getOtpCommon", strValueOf, map);
        }
        return str2;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        int errorCode;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.initStatus = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(-1904161268, new Object[0])).intValue();
            errorCode = -1;
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
        }
        int i = this.initStatus != 0 ? errorCode : 0;
        c3 c3VarA = y2.b().a();
        this.cryptoInstance = c3VarA;
        if (c3VarA == null) {
            i = -2;
        }
        if (i != 0) {
            z.a.e("SEC_SDK-ttm", "Security OTP init fail:", new TrustedException(i));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(i)) {
            String strValueOf = String.valueOf(this.initStatus);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(i);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            a0.c("SafeOtpModule", "initialize", strValueOf, map);
        }
        this.mContext = context.getApplicationContext();
        return i;
    }
}
