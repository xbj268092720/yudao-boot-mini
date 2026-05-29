package io.rong.imlib.cloudcontroller;

import com.alipay.sdk.m.y.l;
import com.google.android.gms.common.util.GmsVersion;
import io.rong.common.rlog.RLog;
import org.json.JSONObject;

/* loaded from: classes2.dex */
final class CloudConfigModel extends CloudBaseConfigModel {
    private static final String TAG = "CloudConfigModel";

    protected CloudConfigModel() {
        this.mTemporary = false;
        this.mEnable = true;
        this.mExpire = GmsVersion.VERSION_PARMESAN;
        this.mInterval = 600000;
    }

    @Override // io.rong.imlib.cloudcontroller.CloudBaseConfigModel
    protected void update(JSONObject jsonObject) {
        String str = TAG;
        RLog.d(str, "update");
        if (jsonObject == null) {
            RLog.d(str, "update error: jsonObject is null");
            return;
        }
        boolean z = this.mTemporary;
        boolean z2 = this.mEnable;
        int i = this.mExpire;
        int i2 = this.mInterval;
        super.update(jsonObject);
        if (z2 == this.mEnable && z == this.mTemporary && i == this.mExpire && i2 == this.mInterval) {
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
}
