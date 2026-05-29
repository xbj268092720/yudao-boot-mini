package com.alipay.blueshield;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.r0;
import com.alipay.alipaysecuritysdk.modules.x.z0;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DeviceColorModule implements IDeviceColorModule {
    private static final int SLEEP_SECTION = 50;

    private static boolean isSwitchClose(int i) {
        return (Integer.parseInt(GlobalConfig.getGlobalSwitch("edge_device_color_update_switch")) & i) == i;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        return 0;
    }

    @Override // com.alipay.blueshield.IDeviceColorModule
    public String getColorInfo(int i, String str, String str2, Map<String, String> map) {
        return getColorInfo("", i, str, str2, map);
    }

    @Override // com.alipay.blueshield.IDeviceColorModule
    public String getColorLabel(int i) {
        return getColorLabel(i, "", null, null);
    }

    @Override // com.alipay.blueshield.IDeviceColorModule
    public synchronized int initColorInfo(int i) {
        int i2;
        int errorCode;
        String str;
        double dCurrentTimeMillis = System.currentTimeMillis();
        i2 = 1;
        try {
            errorCode = 0;
            str = (String) EdgeNativeImplBridge.scpInvokeEvent(402313584, Integer.valueOf(i));
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
            str = null;
        }
        if (str == null || str.length() <= 0) {
            i2 = -1;
        }
        double dCurrentTimeMillis2 = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("cost", String.valueOf(dCurrentTimeMillis2 - dCurrentTimeMillis));
        map.put("error", String.valueOf(errorCode));
        map.put("salt", h.b(str));
        a0.a("color_info", "init", "", map);
        return i2;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        updateColorCode("pull");
        return 0;
    }

    @Override // com.alipay.blueshield.IDeviceColorModule
    public void updateColorCode(String str) {
        updateColorCode(str, null);
    }

    @Override // com.alipay.blueshield.IDeviceColorModule
    public void updateColorLabel(final String str, String str2) {
        final String strOptString;
        System.currentTimeMillis();
        try {
            if (!isSwitchClose(1) && (strOptString = new JSONObject(str2).optString("color", "")) != null && strOptString.length() != 0) {
                final int i = IDeviceColorModule.UPDATE_LABEL_SCENE_STATIC.equals(str) ? 20 : 1;
                r0.a().b.execute(new Runnable() { // from class: com.alipay.blueshield.DeviceColorModule.1
                    @Override // java.lang.Runnable
                    public void run() throws InterruptedException {
                        try {
                            for (int i2 = i * 1000; i2 > 0; i2 -= 50) {
                                Thread.sleep(50L);
                            }
                            double dCurrentTimeMillis = System.currentTimeMillis();
                            int iB = z0.b(strOptString, -1);
                            double dCurrentTimeMillis2 = System.currentTimeMillis();
                            if (iB != 0) {
                                String strValueOf = String.valueOf(dCurrentTimeMillis2 - dCurrentTimeMillis);
                                String strValueOf2 = String.valueOf(iB);
                                HashMap map = new HashMap();
                                map.put("cost", strValueOf);
                                map.put("error", strValueOf2);
                                String str3 = "color_label: update " + str + " " + strValueOf + " " + iB;
                                a0.a("color_label", "update", str, map);
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    @Override // com.alipay.blueshield.IDeviceColorModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getColorInfo(String str, int i, String str2, String str3, Map<String, String> map) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int length;
        HashMap map2;
        String str10 = "color_info";
        if (map == null || map.isEmpty()) {
            str4 = null;
            str5 = null;
            str6 = null;
        } else {
            str4 = map.get(IDeviceColorModule.EDGE_TRACE_KEY);
            str5 = map.get("appid");
            str6 = map.get(IDeviceColorModule.EDGE_MODE_KEY);
            map.remove(IDeviceColorModule.EDGE_TRACE_KEY);
            map.remove("appid");
            map.remove(IDeviceColorModule.EDGE_MODE_KEY);
        }
        double dCurrentTimeMillis = System.currentTimeMillis();
        boolean zEquals = "1".equals(str6);
        try {
            str7 = "invoke";
        } catch (EdgeException e) {
            e = e;
            str7 = "invoke";
        }
        try {
            str8 = (String) EdgeNativeImplBridge.scpInvokeEvent(-385037678, Integer.valueOf(i), str, str2, str3.getBytes(), Integer.valueOf(zEquals ? 1 : 0));
        } catch (EdgeException e2) {
            e = e2;
            double dCurrentTimeMillis2 = System.currentTimeMillis();
            int length2 = str3 != null ? str3.length() : 0;
            HashMap map3 = new HashMap();
            map3.put("cost", String.valueOf(dCurrentTimeMillis2 - dCurrentTimeMillis));
            map3.put("error", String.valueOf(e.getErrorCode()));
            map3.put("bizlen", String.valueOf(length2));
            map3.put("retlen", String.valueOf(0));
            map3.put("trace", h.b(str4));
            map3.put("appid", h.b(str5));
            map3.put(IDeviceColorModule.EDGE_MODE_KEY, String.valueOf(zEquals ? 1 : 0));
            if (map != null && !map.isEmpty()) {
                map3.putAll(map);
            }
            str10 = "color_info";
            a0.a(str10, str7, h.b(str2), map3);
            str8 = "";
            double dCurrentTimeMillis3 = System.currentTimeMillis();
            if (str3 == null) {
            }
            if (str8 == null) {
            }
            map2 = new HashMap();
            map2.put("cost", String.valueOf(dCurrentTimeMillis3 - dCurrentTimeMillis));
            map2.put("error", String.valueOf(0));
            map2.put("bizlen", String.valueOf(length));
            map2.put("retlen", String.valueOf(length));
            map2.put("trace", h.b(str4));
            map2.put("appid", h.b(str5));
            map2.put(IDeviceColorModule.EDGE_MODE_KEY, String.valueOf(zEquals ? 1 : 0));
            String str11 = str7;
            if (map != null) {
                map2.putAll(map);
            }
            a0.a(str10, str11, h.b(str2), map2);
            return str9;
        }
        double dCurrentTimeMillis32 = System.currentTimeMillis();
        int length3 = str3 == null ? str3.length() : 0;
        if (str8 == null) {
            length = str8.length();
            str9 = str8;
        } else {
            str9 = str8;
            length = 0;
        }
        map2 = new HashMap();
        map2.put("cost", String.valueOf(dCurrentTimeMillis32 - dCurrentTimeMillis));
        map2.put("error", String.valueOf(0));
        map2.put("bizlen", String.valueOf(length3));
        map2.put("retlen", String.valueOf(length));
        map2.put("trace", h.b(str4));
        map2.put("appid", h.b(str5));
        map2.put(IDeviceColorModule.EDGE_MODE_KEY, String.valueOf(zEquals ? 1 : 0));
        String str112 = str7;
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        a0.a(str10, str112, h.b(str2), map2);
        return str9;
    }

    @Override // com.alipay.blueshield.IDeviceColorModule
    public String getColorLabel(int i, String str) {
        return getColorLabel(i, str, null, null);
    }

    @Override // com.alipay.blueshield.IDeviceColorModule
    public void updateColorCode(final String str, final String str2) {
        if (isSwitchClose(2)) {
            return;
        }
        final int i = "pull".equals(str) ? 20 : 1;
        r0.a().b.execute(new Runnable() { // from class: com.alipay.blueshield.DeviceColorModule.2
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                try {
                    for (int i2 = i * 1000; i2 > 0; i2 -= 50) {
                        Thread.sleep(50L);
                    }
                    String globalSwitch = str2;
                    if (globalSwitch == null || globalSwitch.length() <= 0) {
                        globalSwitch = GlobalConfig.getGlobalSwitch("edge_device_color_code");
                    }
                    if (h.d(globalSwitch)) {
                        return;
                    }
                    double dCurrentTimeMillis = System.currentTimeMillis();
                    int iA = z0.a(globalSwitch, -1);
                    double dCurrentTimeMillis2 = System.currentTimeMillis();
                    if (iA != 0) {
                        String strValueOf = String.valueOf(dCurrentTimeMillis2 - dCurrentTimeMillis);
                        String strValueOf2 = String.valueOf(iA);
                        HashMap map = new HashMap();
                        map.put("cost", strValueOf);
                        map.put("error", strValueOf2);
                        String str3 = "color_info: update " + str + " " + strValueOf + " " + iA;
                        a0.a("color_info", "update", str, map);
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    @Override // com.alipay.blueshield.IDeviceColorModule
    public String getColorLabel(int i, String str, String str2, Map<String, String> map) {
        try {
            return (String) EdgeNativeImplBridge.scpInvokeEvent(-1265978226, Integer.valueOf(i), str, str2);
        } catch (EdgeException e) {
            String strValueOf = String.valueOf(e.getErrorCode());
            HashMap map2 = new HashMap();
            map2.put("error", strValueOf);
            a0.a("color_label", "interface", h.b(str2), map2);
            return "";
        }
    }
}
