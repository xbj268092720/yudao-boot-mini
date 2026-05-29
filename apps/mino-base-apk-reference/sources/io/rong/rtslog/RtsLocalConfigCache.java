package io.rong.rtslog;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class RtsLocalConfigCache {
    private SharedPreferences preferences = null;

    public String readConfigCache(Context context, String appKey) {
        SharedPreferences sharedPreferences = getSharedPreferences(context, appKey);
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString(RtsLogConst.SP_KEY_RTSLOG_UPLOAD_CONFIG, RtsLogConst.CONFIG_DEFAULT_TIMING_UPLOAD_CONFIG);
    }

    public SharedPreferences getSharedPreferences(Context context, String appKey) {
        if (context == null) {
            return null;
        }
        if (this.preferences == null) {
            this.preferences = context.getSharedPreferences(RtsLogConst.SP_RTS_LOG_FILE_NAME_PREFIX + appKey, 0);
        }
        return this.preferences;
    }

    public void pushSharedPreferences(Context context, String appKey, String configJson) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(configJson) || (sharedPreferences = getSharedPreferences(context, appKey)) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(RtsLogConst.SP_KEY_RTSLOG_UPLOAD_CONFIG, configJson);
        editorEdit.apply();
    }
}
