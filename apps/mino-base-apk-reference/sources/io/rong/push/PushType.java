package io.rong.push;

import android.text.TextUtils;
import io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorUtils;
import io.rong.push.common.RLog;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public enum PushType {
    UNKNOWN("UNKNOWN", "unknown"),
    RONG("RONG", "rong"),
    HUAWEI("HW", HardwareEarMonitorUtils.MANUFACTURER_HUAWEI),
    XIAOMI("MI", HardwareEarMonitorUtils.MANUFACTURER_XIAOMI),
    GOOGLE_FCM("FCM", "google"),
    GOOGLE_GCM("GCM", "google"),
    MEIZU("MEIZU", "meizu"),
    VIVO("VIVO", HardwareEarMonitorUtils.MANUFACTURER_VIVO),
    OPPO("OPPO", "oppo|realme|oneplus"),
    HONOR("HONOR", HardwareEarMonitorUtils.MANUFACTURER_HONOR);

    private static final String TAG = "PushType";
    private String name;
    private String os;

    PushType(String name, String os) {
        this.name = name;
        this.os = os;
    }

    public String getName() {
        return this.name;
    }

    public String getOs() {
        return this.os;
    }

    public static PushType getType(String name) {
        if (TextUtils.isEmpty(name)) {
            return RONG;
        }
        for (PushType pushType : values()) {
            if (pushType.getName().equals(name)) {
                return pushType;
            }
        }
        return RONG;
    }

    public void appendOs(String... osList) {
        if (osList == null || osList.length == 0) {
            RLog.e(TAG, "appendOs: The params cannot be empty or null!");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : osList) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.os += "|" + TextUtils.join("|", arrayList);
    }
}
