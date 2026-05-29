package io.rong.imlib.cloudcontroller;

import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class CloudBaseConfigModel {
    private static final String TAG = "CloudBaseConfigModel";
    protected int mInterval;
    protected boolean mTemporary;
    protected boolean mEnable = true;
    protected int mExpire = -1;
    protected boolean mIsNeedNotify = false;

    protected void update(JSONObject jsonObject) {
        if (jsonObject == null) {
            RLog.d(TAG, "update error: jsonObject is null");
            return;
        }
        try {
            if (jsonObject.has("temporary")) {
                this.mTemporary = jsonObject.getBoolean("temporary");
            }
            if (jsonObject.has("enable")) {
                this.mEnable = jsonObject.getBoolean("enable");
            }
            if (jsonObject.has("expire")) {
                this.mExpire = jsonObject.getInt("expire");
            }
            if (jsonObject.has("interval")) {
                this.mInterval = jsonObject.getInt("interval");
            }
        } catch (JSONException e) {
            e.printStackTrace();
            RLog.d(TAG, "update exception " + Arrays.toString(e.getStackTrace()));
        }
    }

    protected void updateFromString(String conf) {
        if (TextUtils.isEmpty(conf)) {
            RLog.d(TAG, "updateFromString error: conf is empty");
            return;
        }
        try {
            update(new JSONObject(conf));
        } catch (JSONException e) {
            e.printStackTrace();
            RLog.d(TAG, "updateFromString exception : " + Arrays.toString(e.getStackTrace()));
        }
    }

    protected boolean isTemporary() {
        return this.mTemporary;
    }

    protected boolean isNeedNotify() {
        return this.mIsNeedNotify;
    }
}
