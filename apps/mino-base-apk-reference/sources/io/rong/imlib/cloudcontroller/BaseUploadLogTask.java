package io.rong.imlib.cloudcontroller;

import org.json.JSONObject;

/* compiled from: UploadLogTask.java */
/* loaded from: classes2.dex */
abstract class BaseUploadLogTask {
    private String mUserId;

    protected BaseUploadLogTask(JSONObject jsonObject) {
        this.mUserId = "";
        if (jsonObject.has("userId")) {
            this.mUserId = jsonObject.optString("userId", "");
        }
    }

    protected String getUserId() {
        return this.mUserId;
    }
}
