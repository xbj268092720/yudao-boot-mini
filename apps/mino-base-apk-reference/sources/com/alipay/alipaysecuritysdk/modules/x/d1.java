package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceConfigRequest;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceConfigResult;
import com.alipay.alipaysecuritysdk.api.tool.StringTool;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.blueshield.IDeviceColorModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* compiled from: SecInfoManager.java */
/* loaded from: classes.dex */
public class d1 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ CountDownLatch d;

    public d1(e1 e1Var, Context context, String str, String[] strArr, CountDownLatch countDownLatch) {
        this.a = context;
        this.b = str;
        this.c = strArr;
        this.d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            DeviceConfigRequest deviceConfigRequest = new DeviceConfigRequest();
            Map<String, String> simpleDeviceInfo = b0.b().f.getSimpleDeviceInfo(this.a);
            deviceConfigRequest.os = Constant.SDK_OS;
            deviceConfigRequest.apdid = "";
            if (deviceConfigRequest.deviceDataMap == null) {
                deviceConfigRequest.deviceDataMap = new HashMap();
            }
            deviceConfigRequest.deviceDataMap.putAll(simpleDeviceInfo);
            DeviceConfigResult deviceConfigResultA = h.a(this.a, this.b, deviceConfigRequest);
            if (deviceConfigResultA == null || deviceConfigResultA.resultData == null) {
                this.c[1] = String.valueOf(4);
            } else {
                String strB = b0.b().g.b(this.b, deviceConfigResultA.resultData.get(IDeviceColorModule.UPDATE_LABEL_SCENE_DYNAMIC));
                if (StringTool.isBlank(strB)) {
                    this.c[1] = String.valueOf(3);
                } else {
                    this.c[0] = strB;
                    h.b(this.a, "si_pref", "76e4", strB);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            this.d.countDown();
            throw th;
        }
        this.d.countDown();
    }
}
