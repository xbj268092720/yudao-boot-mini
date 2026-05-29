package io.rong.imlib.cloudcontroller;

import com.alipay.sdk.m.y.l;
import io.rong.common.rlog.RLog;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class CloudAndroidConfigModel extends CloudBaseConfigModel {
    private static final String TAG = "CloudAndroidConfigModel";
    private String jsonString;
    private boolean singleProcess = false;
    private boolean isValueChange = false;

    @Override // io.rong.imlib.cloudcontroller.CloudBaseConfigModel
    protected void update(JSONObject jsonObject) {
        String str = TAG;
        RLog.d(str, "update");
        if (jsonObject == null) {
            RLog.d(str, "update error: jsonObject is null");
            return;
        }
        super.update(jsonObject);
        String string = toString();
        decodeJsonObject(jsonObject);
        this.mIsNeedNotify = true;
        this.isValueChange = string.equals(toString());
        if (this.jsonString == null) {
            this.isValueChange = true;
        }
        this.jsonString = jsonObject.toString();
    }

    private void decodeJsonObject(JSONObject jsonObject) {
        if (jsonObject != null && jsonObject.has("singleProcess")) {
            this.singleProcess = jsonObject.optBoolean("singleProcess");
        }
    }

    public String toString() {
        return "ac{singleProcess=" + this.singleProcess + l.d;
    }

    public boolean isSingleProcess() {
        return this.singleProcess;
    }

    public String getJsonString() {
        String str = this.jsonString;
        return str == null ? "" : str;
    }

    public boolean isValueChange() {
        return this.isValueChange;
    }
}
