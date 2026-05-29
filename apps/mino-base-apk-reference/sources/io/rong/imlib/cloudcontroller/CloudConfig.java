package io.rong.imlib.cloudcontroller;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.SharedPreferencesUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
final class CloudConfig {
    private static final String TAG = "CloudConfig";
    private long mLastUpdateTimestamp;
    private long mTimestamp = 0;
    private final CloudConfigModel mCcModel = new CloudConfigModel();
    private final CloudMrtrModel mMrtrModel = new CloudMrtrModel();
    private final CloudUploadLogModel mUploadLogModel = new CloudUploadLogModel();
    private final CloudAndroidConfigModel mAndroidConfigModel = new CloudAndroidConfigModel();
    private final List<WeakReference<CloudConfigurationListener>> mWeakCcListenerList = new CopyOnWriteArrayList();
    private final List<WeakReference<CloudConfigurationListener>> mWeakMrtrListenerList = new CopyOnWriteArrayList();
    private final List<WeakReference<CloudConfigurationListener>> mWeakUploadListenerList = new CopyOnWriteArrayList();

    CloudConfig() {
    }

    void loadCached(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = getSharedPreferences(context)) == null) {
            return;
        }
        this.mTimestamp = sharedPreferences.getLong("timestamp", 0L);
        this.mLastUpdateTimestamp = sharedPreferences.getLong("last_update_timestamp", 0L);
        this.mCcModel.updateFromString(sharedPreferences.getString(CloudGlobalMacro.CategoryCloudConfigKey, ""));
        if (this.mCcModel.isNeedNotify()) {
            notifyCc(this.mCcModel);
        }
        this.mMrtrModel.updateFromString(sharedPreferences.getString(CloudGlobalMacro.CategoryMrtrKey, ""));
        if (this.mMrtrModel.isNeedNotify()) {
            notifyMrtr(this.mMrtrModel);
        }
        this.mUploadLogModel.updateFromString(sharedPreferences.getString(CloudGlobalMacro.CategoryUploadLogKey, ""));
        if (this.mUploadLogModel.isNeedNotify()) {
            notifyUploadLog(this.mUploadLogModel);
        }
        this.mAndroidConfigModel.updateFromString(sharedPreferences.getString(CloudGlobalMacro.CATEGORY_ANDROID_CONFIG, ""));
        if (this.mAndroidConfigModel.isNeedNotify()) {
            notifyAndroidConfig(this.mAndroidConfigModel);
        }
    }

    String loadCachedConfig(Context context, String key, String appKey) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = getSharedPreferences(context, appKey)) == null) ? "" : sharedPreferences.getString(key, "");
    }

    long getTimestamp() {
        return this.mTimestamp;
    }

    boolean isEnable() {
        return this.mCcModel.mEnable;
    }

    boolean isExpired() {
        boolean z = System.currentTimeMillis() - this.mLastUpdateTimestamp >= ((long) this.mCcModel.mExpire);
        RLog.d(TAG, "isExpired : ".concat(z ? "true" : "false"));
        return z;
    }

    boolean cloudRefresh() {
        if (!this.mCcModel.mEnable) {
            RLog.d(TAG, "cloudRefresh stop : mCcModel is disable");
            return false;
        }
        return isExpired();
    }

    void addConfigurationListener(String categoryKey, CloudConfigurationListener listener) {
        if (TextUtils.isEmpty(categoryKey) || listener == null) {
            RLog.d(TAG, "addConfigurationListener error : categoryKey or listener is null");
            return;
        }
        RLog.d(TAG, "addConfigurationListener : categoryKey = " + categoryKey);
        if (CloudGlobalMacro.CategoryCloudConfigKey.equals(categoryKey)) {
            addOneListener(this.mWeakCcListenerList, listener);
        } else if (CloudGlobalMacro.CategoryUploadLogKey.equals(categoryKey)) {
            addOneListener(this.mWeakUploadListenerList, listener);
        } else if (CloudGlobalMacro.CategoryMrtrKey.equals(categoryKey)) {
            addOneListener(this.mWeakMrtrListenerList, listener);
        }
    }

    void removeConfigurationListener(String categoryKey, CloudConfigurationListener listener) {
        if (TextUtils.isEmpty(categoryKey) || listener == null) {
            RLog.d(TAG, "removeConfigurationListener error : categoryKey or listener is null");
            return;
        }
        RLog.d(TAG, "removeConfigurationListener : categoryKey = " + categoryKey);
        if (CloudGlobalMacro.CategoryCloudConfigKey.equals(categoryKey)) {
            removeOneListener(this.mWeakCcListenerList, listener);
        } else if (CloudGlobalMacro.CategoryUploadLogKey.equals(categoryKey)) {
            removeOneListener(this.mWeakUploadListenerList, listener);
        } else if (CloudGlobalMacro.CategoryMrtrKey.equals(categoryKey)) {
            removeOneListener(this.mWeakMrtrListenerList, listener);
        }
    }

    void updateConfig(String conf) {
        JSONObject jSONObjectOptJSONObject;
        String str = TAG;
        RLog.d(str, "updateConfig ");
        if (TextUtils.isEmpty(conf)) {
            RLog.d(str, "updateConfig error : conf is null");
            return;
        }
        try {
            jSONObjectOptJSONObject = new JSONObject(conf).optJSONObject("data");
        } catch (JSONException e) {
            RLog.d(TAG, "updateConfig analyses error " + Arrays.toString(e.getStackTrace()));
        }
        if (jSONObjectOptJSONObject == null) {
            RLog.d(str, "updateConfig error : dataObject is null");
            return;
        }
        this.mTimestamp = jSONObjectOptJSONObject.optLong("timestamp", 0L);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(CloudGlobalMacro.CategoryCloudConfigKey);
        if (jSONObjectOptJSONObject2 != null) {
            this.mCcModel.update(jSONObjectOptJSONObject2);
            if (this.mCcModel.isNeedNotify()) {
                notifyCc(this.mCcModel);
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(CloudGlobalMacro.CategoryMrtrKey);
        if (jSONObjectOptJSONObject3 != null) {
            this.mMrtrModel.update(jSONObjectOptJSONObject3);
            notifyMrtr(this.mMrtrModel);
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(CloudGlobalMacro.CategoryUploadLogKey);
        if (jSONObjectOptJSONObject4 != null) {
            this.mUploadLogModel.update(jSONObjectOptJSONObject4);
            if (this.mUploadLogModel.isNeedNotify()) {
                notifyUploadLog(this.mUploadLogModel);
            }
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject(CloudGlobalMacro.CATEGORY_ANDROID_CONFIG);
        if (jSONObjectOptJSONObject5 != null) {
            this.mAndroidConfigModel.update(jSONObjectOptJSONObject5);
            if (this.mAndroidConfigModel.isNeedNotify()) {
                notifyUploadLog(this.mAndroidConfigModel);
            }
        }
        saveConfig(jSONObjectOptJSONObject2, jSONObjectOptJSONObject3, jSONObjectOptJSONObject4, jSONObjectOptJSONObject5);
        RLog.d(TAG, this.mCcModel + " " + this.mUploadLogModel + " " + this.mAndroidConfigModel);
    }

    private void saveConfig(JSONObject ccObj, JSONObject mrtrObject, JSONObject uploadLogObj, JSONObject androidConfigObj) {
        SharedPreferences sharedPreferences = getSharedPreferences(CloudController.getContext());
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        long j = this.mTimestamp;
        if (j > 0) {
            editorEdit.putLong("timestamp", j);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLastUpdateTimestamp = jCurrentTimeMillis;
        editorEdit.putLong("last_update_timestamp", jCurrentTimeMillis);
        if (!this.mCcModel.isTemporary() && ccObj != null) {
            editorEdit.putString(CloudGlobalMacro.CategoryCloudConfigKey, ccObj.toString());
        }
        if (!this.mMrtrModel.isTemporary() && mrtrObject != null) {
            editorEdit.putString(CloudGlobalMacro.CategoryMrtrKey, mrtrObject.toString());
        }
        if (!this.mUploadLogModel.isTemporary() && uploadLogObj != null) {
            editorEdit.putString(CloudGlobalMacro.CategoryUploadLogKey, uploadLogObj.toString());
        }
        if (!this.mAndroidConfigModel.isTemporary() && androidConfigObj != null) {
            editorEdit.putString(CloudGlobalMacro.CATEGORY_ANDROID_CONFIG, androidConfigObj.toString());
        }
        editorEdit.apply();
    }

    private SharedPreferences getSharedPreferences(Context context) {
        return getSharedPreferences(context, CloudController.getAppKey());
    }

    private SharedPreferences getSharedPreferences(Context context, String appKey) {
        if (TextUtils.isEmpty(appKey)) {
            return null;
        }
        return SharedPreferencesUtils.get(context, "rc_cloud_config_" + appKey, 0);
    }

    private void addOneListener(List<WeakReference<CloudConfigurationListener>> mWeakListenerList, CloudConfigurationListener listener) {
        for (int i = 0; i < mWeakListenerList.size(); i++) {
            WeakReference<CloudConfigurationListener> weakReference = mWeakListenerList.get(i);
            if (weakReference != null && weakReference.get() == listener) {
                RLog.d(TAG, "addOneListener error : listener is already exist");
                return;
            }
        }
        RLog.d(TAG, "addOneListener did add listener");
        mWeakListenerList.add(new WeakReference<>(listener));
    }

    private void removeOneListener(List<WeakReference<CloudConfigurationListener>> mWeakListenerList, CloudConfigurationListener listener) {
        if (mWeakListenerList.isEmpty()) {
            RLog.d(TAG, "removeOneListener error : listenerList is empty");
            return;
        }
        for (int i = 0; i < mWeakListenerList.size(); i++) {
            WeakReference<CloudConfigurationListener> weakReference = mWeakListenerList.get(i);
            if (weakReference != null && weakReference.get() == listener) {
                RLog.d(TAG, "removeOneListener did remove listener");
                mWeakListenerList.remove(i);
                return;
            }
        }
    }

    private void notifyCc(CloudBaseConfigModel model) {
        doNotify(CloudGlobalMacro.CategoryCloudConfigKey, model, this.mWeakCcListenerList);
    }

    private void notifyUploadLog(CloudBaseConfigModel model) {
        doNotify(CloudGlobalMacro.CategoryUploadLogKey, model, this.mWeakUploadListenerList);
    }

    private void notifyMrtr(CloudBaseConfigModel model) {
        doNotify(CloudGlobalMacro.CategoryMrtrKey, model, this.mWeakMrtrListenerList);
    }

    private void notifyAndroidConfig(CloudBaseConfigModel model) {
        doNotify(CloudGlobalMacro.CATEGORY_ANDROID_CONFIG, model, this.mWeakMrtrListenerList);
    }

    private void doNotify(String categoryKey, CloudBaseConfigModel model, List<WeakReference<CloudConfigurationListener>> mWeakListenerList) {
        CloudConfigurationListener cloudConfigurationListener;
        if (mWeakListenerList.isEmpty()) {
            RLog.d(TAG, "notify error : listener is empty");
            return;
        }
        for (int i = 0; i < mWeakListenerList.size(); i++) {
            WeakReference<CloudConfigurationListener> weakReference = mWeakListenerList.get(i);
            if (weakReference != null && (cloudConfigurationListener = weakReference.get()) != null) {
                cloudConfigurationListener.onConfigurationChanged(categoryKey, model);
            }
        }
    }
}
