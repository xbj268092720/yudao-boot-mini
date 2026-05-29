package com.alipay.alipaysecuritysdk.modules.x;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.offline.DownloadService;

/* compiled from: BehaviorType.java */
/* loaded from: classes.dex */
public enum x {
    UC_SC_ERRORS("SEC_SDK_ERRORS", NotificationCompat.CATEGORY_ERROR),
    UC_SC_WARNS("SEC_SDK_WARNS", "warn"),
    UC_UTK_24_ZEROS("SEC_UMID_REPORT", "utk_24_zeros"),
    UC_UTK_UTDID("SEC_UMID_REPORT", "utk_utdid"),
    UC_UTK_NORMAL("SEC_UMID_REPORT", "utk_normal"),
    UC_UTK_ILLEGAL("SEC_UMID_REPORT", "utk_illegal"),
    UC_UTK_NOTPRINT("SEC_UMID_REPORT", "utk_notprint"),
    UC_APDID_LOCAL("SEC_GET_TOKEN", "getToken"),
    UC_APDID("SEC_GET_TOKEN", "initToken"),
    UC_EDGE_INIT_OK("EDGE_INIT_REPORT", "init_normal"),
    UC_EDGE_INIT_FAIL("EDGE_INIT_REPORT", "init_abnormal"),
    UC_EDGE_ASK_RISK("EDGE_GET_RISK_RESULT", "get_risk_result"),
    UC_EDGE_LOGIC_MODEL("EDGE_LOGIC_MODEL", "edge_logic_model"),
    UC_EDGE_POST_UA("EDGE_POST_UA", "post_ua"),
    UC_EDGE_SYNC("EDGE_SYNC_REPORT", "sync"),
    UC_EDGE_INJECT_LIST("EDGE_INJECT_LIST", "get_inject_list"),
    UC_EDGE_LOC_APPS("EDGE_LOC_HOOK_LIST", "hook_loc"),
    UC_RDS_APK_VERIFY("APK_VERIFY_RESULT", "VERIFIED"),
    UC_MSS_GET_RISK_TIME("UC_MSS_GET_RISK_TIME", "uc_mss_get_risk_time"),
    UC_EDGE_ERROR_STACK("EDGE_ERROR_STACK", "error_stack"),
    UC_EDGE_SENSOR_DATA("UC_EDGE_SENSOR_DATA", faceverify.g0.BLOB_ELEM_TYPE_SENSOR),
    UC_EDGE_BEHAVIOR_DATA("UC_EDGE_BEHAVIOR_DATA", "behavior"),
    UC_EDGE_BEHAVIOR_DATA_OTHER("UC_EDGE_BEHAVIOR_DATA_OTHER", "behaviorOther"),
    UC_EDGE_SENSOR_DATA_OTHER("UC_EDGE_SENSOR_DATA_OTHER", "sensorOther"),
    UC_EDGE_CHEAT_DATA_OTHER("UC_EDGE_CHEAT_DATA_OTHER", "cheatOther"),
    UC_EDGE_SCANH5_DATA("UC_EDGE_SCAN_H5_DATA", "scan_h5"),
    UC_EDGE_SCANH5_DATA_BIG_BODY("UC_EDGE_SCAN_H5_DATA_BIG_BODY", "scan_h5_big_body"),
    UC_EDGE_NEW_FEATURES("UC_EDGE_HEW_FEATURES", "edge_new_features"),
    UC_LOCAL_DEVICES_FEATURES("UC_LOCAL_DEVICES_FEATURES", "local_devices_features"),
    UC_EDGE_MODEL_BURIED("UC_EDGE_MODEL_BURIED", "edge_model_buried"),
    UC_EDGE_CASHIER_DATA("UC_EDGE_CASHIER_DATA", "CashierRpcData"),
    UC_EDGE_RPCLRKEY_DATA("UC_EDGE_RPCLRKEY_DATA", "RPCLRKeyData"),
    UC_EDGE_SYNC_UPDATE_DATA("UC_EDGE_SYNC_UPDATE_DATA", "EdgeSyncUpdateDATA"),
    UC_KEY_STORE_DATA("UC_KEY_STORE_DATA", "ApseKeyStoreData"),
    UC_EDGE_TRANSFER_DATA("UC_EDGE_TRANSFER_DATA", "TransferData"),
    UC_EDGE_SCAN_DATA("UC_EDGE_SCAN_DATA", "scanData"),
    UC_CP30_DATA("UC_CP30_DATA", "CP30Data"),
    UC_EDGE_FEATUREFULL_DATA("UC_EDGE_FEATUREFULL_DATA", "featureFull"),
    UC_EDGE_SAFE_STORE("UC_EDGE_SAFE_STORE", "safe_store"),
    UC_EDGE_SAFE_STORE_CHECK("UC_EDGE_SAFE_STORE_CHECK", "safe_store_check"),
    UC_EDGE_FOREGROUND("UC_EDGE_FOREGROUND", DownloadService.KEY_FOREGROUND),
    UC_EDGE_NEAR("UC_EDGE_NEAR", "near"),
    UC_EDGE_RESOURCE_UPDATE("UC_EDGE_RESOURCE_UPDATE", "edge_resource_update"),
    UC_EDGE_CONTENT_DETECT_RESULT("UC_EDGE_CONTENT_DETECT_RESULT", "edge_content_detect_result"),
    UC_LIBRARY_LOAD("UC_LIBRARY_LOAD", "library_load"),
    UC_DYNAMIC_ERROR("UC_DYNAMIC_ERROR", "uc_dynamic_error"),
    UC_EDGE_CONTENT_DETECT_RULE_RESULT("UC_EDGE_CONTENT_DETECT_RULE_RESULT", "edge_content_detect_rule_result"),
    UC_SCP_EVENT_FRAMEWORK_RESULT("UC_SCP_EVENT_FRAMEWORK_RESULT", "scp_event_framework_result"),
    UC_FRAMEWORK_SERVICE_ERROR("UC_FRAMEWORK_SERVICE_ERROR", "framework_service_error"),
    UC_CONTENT_DETECT_MONITOR("UC_CONTENT_DETECT_MONITOR", "content_detect_monitor"),
    UC_ONE_KEY_STOP_RESULT("UC_ONE_KEY_STOP_RESULT", "one_key_stop_result"),
    UC_DYNAMIC_VM_RESULT("UC_DYNAMIC_VM_RESULT", "dynamic_vm_result"),
    UC_DYNAMIC_DETECT_RESULT("UC_DYNAMIC_DETECT_RESULT", "dynamic_detect_result"),
    UC_DYNAMIC_TIMER_DETECT("UC_DYNAMIC_TIMER_DETECT", "dynamic_timer_detect"),
    UC_DEVICE_COLOR_INFO("UC_DEVICE_COLOR_INFO", "device_color_info"),
    UC_BOT_DETECTION_FEATURE("UC_BOT_DETECTION_FEATURE", "bot_detection_feature"),
    UC_EDGE_ANTI_FRAUD("UC_EDGE_ANTI_FRAUD", "edge_anti_fraud"),
    UC_MM_ERROR("UC_MM_ERROR", "mm_error"),
    UC_MM_FILE_UPLOAD("UC_MM_FILE_UPLOAD", "mm_file_upload"),
    UC_DTX_ERROR_CODE("UC_DTX_ERROR_CODE", "DTX_error_code"),
    UC_CC_ERROR("UC_CC_ERROR", "cc_error"),
    UC_EDGE_FAST_RISK_CONTROL("UC_EDGE_FAST_RISK_CONTROL", "edge_fast_risk_control"),
    THIRDPART_SERVICE("THIRDPART_SERVICE_ERROR", " thirdpart_service_error"),
    UC_SOFT_TEE_MONITOR("UC_SOFT_TEE_MONITOR", "soft_tee_monitor"),
    RDS_TTM_INFO("UC_TRUSTED_TERMINAL_INFO", "trusted_terminal_info"),
    UC_STORAGE_CHECK_MONITOR("UC_STORAGE_CHECK_MONITOR", "storage_check_monitor"),
    UC_SI_MONITOR("UC_SI_MONITOR", "si_monitor"),
    UC_EDGE_DJY_DYNAMIC_DETECTING("UC_EDGE_DJY_DYNAMIC_DETECTING", "edge_djy_dynamic_detecting");

    private String seedID;
    private String useCaseID;

    x(String str, String str2) {
        this.useCaseID = str;
        this.seedID = str2;
    }

    public String getSeedID() {
        return this.seedID;
    }

    public String getUseCaseID() {
        return this.useCaseID;
    }
}
