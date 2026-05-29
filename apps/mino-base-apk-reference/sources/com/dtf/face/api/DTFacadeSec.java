package com.dtf.face.api;

import android.content.Context;
import android.os.Message;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.dtf.face.ToygerConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_zkfv_1tj;

/* loaded from: classes.dex */
public class DTFacadeSec {

    /* renamed from: com.dtf.face.api.DTFacadeSec$1, reason: invalid class name */
    public static class AnonymousClass1 implements SgomInfoManager.ITokenUpdate {
        public final /* synthetic */ long val$alipayDeviceStartTime;
        public final /* synthetic */ APICallback val$apiCallback;

        public AnonymousClass1(long j, APICallback aPICallback) {
            this.val$alipayDeviceStartTime = j;
            this.val$apiCallback = aPICallback;
        }

        @Override // com.alipay.zoloz.toyger.SgomInfoManager.ITokenUpdate
        public void onUpdate(Message message) {
            String str = (String) message.obj;
            int i = message.what;
            message.recycle();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.val$alipayDeviceStartTime;
            if (i != 0) {
                ToygerConfig.getInstance().setApdidDeviceToken("");
                RecordService.getInstance().recordEvent(4, "deviceTokenInit", "status", "false", RecordConst.LOG_ERR_CODE, String.valueOf(i), "initCost", String.valueOf(jCurrentTimeMillis));
                APICallback aPICallback = this.val$apiCallback;
                if (aPICallback != null) {
                    aPICallback.onError(String.valueOf(i), null, null);
                    return;
                }
                return;
            }
            ToygerConfig.getInstance().setApdidDeviceToken(str);
            RecordService.getInstance().recordEvent(4, "deviceTokenInit", "status", "true", "initCost", String.valueOf(jCurrentTimeMillis));
            APICallback aPICallback2 = this.val$apiCallback;
            if (aPICallback2 != null) {
                aPICallback2.onSuccess(str);
            }
        }
    }

    static {
        java2jni_do_not_delete_this_library_zkfv_1tj.loadLibrary();
    }

    public static native String initApdid(Context context, APICallback<String> aPICallback);
}
