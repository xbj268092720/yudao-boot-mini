package com.alipay.alipaysecuritysdk.modules.x;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.alipay.alipaysecuritysdk.scan.bridge.ScanJNIBridge;
import com.mobile.auth.gatewayauth.Constant;

/* compiled from: RepackDetection.java */
/* loaded from: classes.dex */
public final class x0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            long jDoApkVerifyWork = ScanJNIBridge.doApkVerifyWork(b0.b().b);
            int i = (int) (jDoApkVerifyWork >> 32);
            int i2 = i & 2097151;
            int i3 = (i >> 21) & AnalyticsListener.EVENT_DRM_KEYS_LOADED;
            int i4 = (int) jDoApkVerifyWork;
            int i5 = i4 & 2097151;
            int i6 = (i4 >> 21) & AnalyticsListener.EVENT_DRM_KEYS_LOADED;
            String str = "repack result majorErrCode:" + i2 + " minorErrCode:" + i5 + " minorLineNum:" + i6;
            a0.a(x.UC_RDS_APK_VERIFY, String.valueOf(i2), String.valueOf(i5), i3 + "-" + i6);
            boolean unused = y0.a = true;
        } catch (Throwable th) {
            z.a.e("SEC_SDK-repack", th);
            a0.a(x.UC_RDS_APK_VERIFY, Constant.CODE_ERROR_GET_CONFIG_FAIL, "0", "0-0");
        }
    }
}
