package com.alipay.alipaysecuritysdk.modules.x;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.api.service.SyncService;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;

/* compiled from: SyncHandleService.java */
/* loaded from: classes.dex */
public class g1 implements SyncService.SyncListener {
    public static g1 a;

    public static g1 a() {
        if (a == null) {
            synchronized (g1.class) {
                if (a == null) {
                    a = new g1();
                }
            }
        }
        return a;
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.SyncService.SyncListener
    public void handle(String str, String str2) {
        String str3 = "apdid sync biz:" + str + ", len:" + str2.length() + ", data:" + str2;
        String globalSwitch = GlobalConfig.getGlobalSwitch("TDynamicSyncSwitch");
        boolean z = false;
        int iA = h.a(globalSwitch, 0);
        if (iA != 0 && (iA & 1) == 1) {
            z = true;
        }
        if (z) {
            String str4 = "T_DYNAMIC_SYNC_SWITCH close " + globalSwitch;
            return;
        }
        try {
            if (SyncService.EDGE_SYNC_SINGLE_BIZ_ID.equals(str) || SyncService.EDGE_SYNC_UID_BIZ_ID.equals(str) || SyncService.EDGE_SYNC_GLOBAL_BIZ_ID.equals(str) || SyncService.EDGE_SYNC_DEGRAGE_TO_CONFIG_BIZ_ID.equals(str)) {
                JSONObject object = JSON.parseObject(str2);
                if (object.containsKey("terminal_dynamic_config")) {
                    String string = object.getString("terminal_dynamic_config");
                    String string2 = object.getString("app_name");
                    if (Constant.SDK_OS.equals(JSON.parseObject(string).getString(DynamicModel.KEY_DYNAMIC_OS))) {
                        u0 u0VarA = u0.a();
                        if (string2 == null) {
                            string2 = "";
                        }
                        u0VarA.a(string2, string);
                    }
                }
            }
        } catch (Exception e) {
            z.a.e("SEC_SDK-sync", e);
        }
    }
}
