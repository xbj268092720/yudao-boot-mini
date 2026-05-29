package io.rong.imlib.cloudcontroller;

import com.alipay.sdk.m.y.l;
import io.rong.common.rlog.RLog;
import org.json.JSONObject;

/* loaded from: classes2.dex */
class CloudMrtrModel extends CloudBaseConfigModel {
    private static final String TAG = "CloudMrtrModel";
    private double mrtrChatroom;
    private double mrtrGroup;
    private double mrtrPrivate;
    private double mrtrUltraGroup;

    CloudMrtrModel() {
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
        this.mIsNeedNotify = true;
    }

    @Override // io.rong.imlib.cloudcontroller.CloudBaseConfigModel
    protected void updateFromString(String conf) {
        RLog.d(TAG, "updateFromString");
        super.updateFromString(conf);
    }

    public String toString() {
        return TAG + ":{mTemporary=" + this.mTemporary + "; mrtrChatroom=" + this.mrtrChatroom + "; mrtrGroup=" + this.mrtrGroup + "; mrtrPrivate=" + this.mrtrPrivate + "; mrtrUltraGroup=" + this.mrtrUltraGroup + l.d;
    }

    private void decodeJsonObject(JSONObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        if (jsonObject.has("chatroom")) {
            this.mrtrChatroom = jsonObject.optDouble("chatroom");
        }
        if (jsonObject.has("group")) {
            this.mrtrGroup = jsonObject.optDouble("group");
        }
        if (jsonObject.has("private")) {
            this.mrtrPrivate = jsonObject.optDouble("private");
        }
        if (jsonObject.has("ultraGroup")) {
            this.mrtrUltraGroup = jsonObject.optDouble("ultraGroup");
        }
    }

    public double getMrtrChatroom() {
        return this.mrtrChatroom;
    }

    public double getMrtrGroup() {
        return this.mrtrGroup;
    }

    public double getMrtrPrivate() {
        return this.mrtrPrivate;
    }

    public double getMrtrUltraGroup() {
        return this.mrtrUltraGroup;
    }
}
