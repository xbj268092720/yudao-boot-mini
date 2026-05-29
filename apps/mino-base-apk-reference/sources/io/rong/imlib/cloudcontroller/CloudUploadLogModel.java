package io.rong.imlib.cloudcontroller;

import android.text.TextUtils;
import com.alipay.sdk.m.y.l;
import io.rong.common.rlog.RLog;
import io.rong.message.LogCmdMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class CloudUploadLogModel extends CloudBaseConfigModel {
    private static final String TAG = "CloudUploadLogModel";
    private final List<UploadLogFullTask> mFullList = new ArrayList();
    private final List<UploadLogUidTask> mUidList = new ArrayList();
    private final List<UploadLogContentTask> mContentList = new ArrayList();

    public List<LogCmdMessage> popLogCmdMessageList() {
        ArrayList arrayList = new ArrayList();
        Iterator<UploadLogFullTask> it = this.mFullList.iterator();
        while (it.hasNext()) {
            LogCmdMessage fullMessage = it.next().getFullMessage();
            if (fullMessage != null) {
                arrayList.add(fullMessage);
            }
        }
        this.mFullList.clear();
        return arrayList;
    }

    List<UploadLogUidTask> popUploadLogUidTaskList() {
        ArrayList arrayList = new ArrayList(this.mUidList);
        this.mUidList.clear();
        return arrayList;
    }

    List<UploadLogContentTask> popUploadLogContentTaskList() {
        ArrayList arrayList = new ArrayList(this.mContentList);
        this.mContentList.clear();
        return arrayList;
    }

    @Override // io.rong.imlib.cloudcontroller.CloudBaseConfigModel
    protected void update(JSONObject jsonObject) {
        String str = TAG;
        RLog.d(str, "update");
        if (jsonObject == null) {
            RLog.d(str, "update error: jsonObject is null");
            return;
        }
        super.update(jsonObject);
        decodeJsonObject(jsonObject);
        if (this.mFullList.isEmpty() && this.mUidList.isEmpty() && this.mContentList.isEmpty()) {
            return;
        }
        this.mIsNeedNotify = true;
    }

    @Override // io.rong.imlib.cloudcontroller.CloudBaseConfigModel
    protected void updateFromString(String conf) {
        RLog.d(TAG, "updateFromString");
        super.updateFromString(conf);
    }

    public String toString() {
        return TAG + ":{mTemporary=" + this.mTemporary + "; mEnable=" + this.mEnable + "; mExpire=" + this.mExpire + "; mInterval=" + this.mInterval + l.d;
    }

    private void decodeJsonObject(JSONObject jsonObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jsonObject == null || (jSONArrayOptJSONArray = jsonObject.optJSONArray("tasks")) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.has("objectName") ? jSONObjectOptJSONObject.optString("objectName") : null;
                if (TextUtils.equals(strOptString, "RC:LogCmdMsg")) {
                    addLogCmdMessageTask(jSONObjectOptJSONObject);
                } else if (TextUtils.equals(strOptString, "RC:QueryUidMsg")) {
                    addQueryUidMessageTask(jSONObjectOptJSONObject);
                } else if (TextUtils.equals(strOptString, "RC:QueryContMsg")) {
                    addQueryContentMessageTask(jSONObjectOptJSONObject);
                }
            }
        }
    }

    private void addLogCmdMessageTask(JSONObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        this.mFullList.add(new UploadLogFullTask(jsonObject));
    }

    private void addQueryUidMessageTask(JSONObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        this.mUidList.add(new UploadLogUidTask(jsonObject));
    }

    private void addQueryContentMessageTask(JSONObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        this.mContentList.add(new UploadLogContentTask(jsonObject));
    }
}
