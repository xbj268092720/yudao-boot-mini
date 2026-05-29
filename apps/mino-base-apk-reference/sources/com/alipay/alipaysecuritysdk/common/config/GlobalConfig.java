package com.alipay.alipaysecuritysdk.common.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.api.service.ConfigService;
import com.alipay.alipaysecuritysdk.api.service.ServiceManager;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.o0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.sdk.m.y.l;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class GlobalConfig {
    private static Map<String, Configuration> configurationMap;

    public static class a extends HashMap<String, Configuration> {
        public a() {
            put(ServiceManager.DEFAULT_APP_NAME, Configuration.getConfiguration(Locale.China, 0));
        }
    }

    static {
        initConfigurationMap();
        o0.a("switch", "secStoreDegradeSwitch", "1");
        o0.a("switch", "secStoreRecallSwitch", "0");
        o0.a("switch", "secStoreLocalInfoSwitch", "1");
        o0.a("switch", "TDynamicDetectSwitch", "0");
        o0.a("switch", "scp_framework_options_switch", "{\"main\":0}");
        o0.a("switch", "edge_scp_framework_init", "0");
        o0.a("switch", "edge_scp_framework_multi_worker", "1");
        o0.a("switch", "edge_scp_framework_timer", "1");
        o0.a("switch", "mm_fatal_switch", "0");
        o0.a("switch", "mm_fatal_inline_hook_switch", "0");
        o0.a("switch", "edge_device_color_update_switch", "0");
        o0.a("switch", "edge_device_color_code", "");
        o0.a("switch", "edge_detect_use_dvm", "1");
        o0.a("switch", "edge_device_color_native", "0");
        o0.a("switch", "edge_device_color_degrade", "0");
        o0.a("switch", "sync_config_switch", "1");
        o0.a("switch", "repack_switch", "1");
        o0.a("switch", "rpc_config_timeout", "3600000");
        o0.a("switch", "device_info_collect_config", "{\"m_ft\":[]}");
        o0.a("switch", "edge_device_info_cache_threshold", "600000");
        o0.a("switch", "edge_resource_manager_switch", "{\"main\":1000,\"pull\":{\"edgex\":[\"behavior\",\"strategy\",\"material\",\"event\"]}}");
        o0.a("switch", "edge_resource_manager_gray_switch", "");
        o0.a("switch", "edge_event_detect_switch", "{}");
        o0.a("switch", "edge_event_detect_control_switch", "{}");
        o0.a("switch", "edge_event_detect_full_monitor_config", "{\"17\":\"100\", \"18\":\"100\"}");
        o0.a("switch", "edge_tads_upload_tscenterdata", "1");
        o0.a("switch", "edge_tads_log_config", "{\"hit\":100, \"nohit\":1}");
        o0.a("switch", "edge_vlc_multi_key_switch", "1");
        o0.a("switch", "edge_vlc_op_distinct_call", "1");
        o0.a("switch", "edge_auto_lua_switch", "1");
        o0.a("switch", "edge_lua_uplog", "1");
        o0.a("switch", "edge_lua_collect_atomic_data", "0");
        o0.a("switch", "edge_lua_native_switch", "1");
        o0.a("switch", "edge_screen_capture_config", "1");
        o0.a("switch", "edge_call_forward_switch_on", "1");
        o0.a("switch", "scp_async_init_switch", "{\"uss\":1,\"bsd\":{\"async\":5000,\"uss\":1}}");
        o0.a("switch", "edge_buleshield_si_pkg_hash", "1");
        o0.a("switch", "edge_buleshield_si_pkg_name", "1");
        o0.a("switch", "edge_buleshield_sign_switch", "0");
        o0.a("switch", "edge_buleshield_sign_degrade", "0");
        o0.a("switch", "apdid_do_first_swich", "1");
        o0.a("switch", "edge_tiny_cloud_interceptor_disable", "0");
        o0.a("switch", "edge_tiny_cloud_function_disable", "0");
        o0.a("switch", "edge_djy_dynamic_detecting_controller_switch", "{\"open\":\"1\",\"defaultExpire\":\"60\",\"concurrencyNum\":\"3\"}");
        o0.a("switch", "mraas_apsec_main_apdid_switch", String.valueOf(7));
        o0.a("switch", "mraas_apsec_main_color_switch", String.valueOf(1));
        o0.a("switch", "mraas_apsec_main_sign_switch", String.valueOf(7));
        o0.a("switch", "mraas_apsec_main_flow_switch", String.valueOf(7));
    }

    private static String getConfigValue(String str) {
        ConfigService configService = (ConfigService) ServiceManager.getService("", ServiceManager.TYPE_SERVICE_CONFIG);
        if (!h.e(str)) {
            return "";
        }
        String config = configService != null ? configService.getConfig(str) : "";
        return h.d(config) ? o0.a("switch", str) : config;
    }

    public static Configuration getConfiguration(String str) {
        initConfigurationMap();
        if (h.d(str)) {
            str = ServiceManager.DEFAULT_APP_NAME;
        }
        Configuration configuration = configurationMap.get(str);
        if (configuration == null) {
            z.a.e("SEC_SDK-apdid", str + ", configuration is null");
        }
        return configuration;
    }

    public static String getGlobalSwitch(String str) {
        String config;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConfigService configService = (ConfigService) ServiceManager.getService(ServiceManager.DEFAULT_APP_NAME, ServiceManager.TYPE_SERVICE_CONFIG);
        config = "";
        if (h.e(str)) {
            config = configService != null ? configService.getConfig(str) : "";
            if (h.d(config)) {
                config = o0.a("switch", str);
            }
        }
        String str2 = "global switch: {key: " + str + ", val: " + config + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + l.d;
        return config;
    }

    public static boolean getGlobalSwitchBoolean(String str, boolean z) {
        if (h.d(str)) {
            return z;
        }
        String configValue = getConfigValue(str);
        if ("1".equals(configValue) || "true".equals(configValue)) {
            return true;
        }
        return z;
    }

    public static int getGlobalSwitchInt(String str, int i) {
        String config;
        if (h.d(str)) {
            return i;
        }
        config = "";
        ConfigService configService = (ConfigService) ServiceManager.getService("", ServiceManager.TYPE_SERVICE_CONFIG);
        if (h.e(str)) {
            config = configService != null ? configService.getConfig(str) : "";
            if (h.d(config)) {
                config = o0.a("switch", str);
            }
        }
        return h.a(config, i);
    }

    public static JSONObject getGlobalSwitchJson(String str, String str2) {
        String config;
        if (h.d(str)) {
            return JSON.parseObject(str2);
        }
        config = "";
        ConfigService configService = (ConfigService) ServiceManager.getService("", ServiceManager.TYPE_SERVICE_CONFIG);
        if (h.e(str)) {
            config = configService != null ? configService.getConfig(str) : "";
            if (h.d(config)) {
                config = o0.a("switch", str);
            }
        }
        try {
            return JSON.parseObject(config);
        } catch (Exception unused) {
            return JSON.parseObject(str2);
        }
    }

    private static void initConfigurationMap() {
        if (configurationMap == null) {
            configurationMap = new a();
        }
    }

    public static void setConfiguration(String str, Configuration configuration) {
        initConfigurationMap();
        if (h.d(str)) {
            str = ServiceManager.DEFAULT_APP_NAME;
        }
        configurationMap.put(str, configuration);
    }

    public static void showConfiguration(String str) {
        initConfigurationMap();
        if (h.d(str)) {
            str = ServiceManager.DEFAULT_APP_NAME;
        }
        Configuration configuration = configurationMap.get(str);
        if (configuration == null) {
            z.a.e("SEC_SDK-apdid", str + ", configuration is null");
            return;
        }
        String str2 = "locale  : " + configuration.locale;
        String str3 = "gateway : " + configuration.gateway;
        String str4 = "needUmid: " + configuration.needUmid;
        String str5 = "secret  : " + configuration.secret;
        String str6 = "envMode : " + configuration.envMode;
    }

    public static <T> T getGlobalSwitch(String str, String str2, T t) {
        String strA;
        strA = "";
        ConfigService configService = (ConfigService) ServiceManager.getService("", ServiceManager.TYPE_SERVICE_CONFIG);
        if (h.e(str)) {
            strA = configService != null ? configService.getConfig(str) : "";
            if (h.d(strA)) {
                strA = o0.a("switch", str);
            }
        }
        if (h.d(strA)) {
            strA = o0.a("switch", str);
        }
        try {
            JSONObject object = JSON.parseObject(strA);
            if (object != null && object.containsKey(str2)) {
                if (t instanceof Boolean) {
                    return (T) object.getBoolean(str2);
                }
                if (t instanceof Integer) {
                    return (T) object.getInteger(str2);
                }
                if (t instanceof Double) {
                    return (T) object.getDouble(str2);
                }
                if (t instanceof List) {
                    return (T) JSONObject.parseArray(object.getString(str2), String.class);
                }
                if (t instanceof JSONObject) {
                    return (T) object.getJSONObject(str2);
                }
            }
        } catch (Exception unused) {
        }
        return t;
    }
}
