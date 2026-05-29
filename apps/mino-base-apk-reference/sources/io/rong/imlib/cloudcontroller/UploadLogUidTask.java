package io.rong.imlib.cloudcontroller;

import io.rong.message.QueryUidMessage;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* compiled from: UploadLogTask.java */
/* loaded from: classes2.dex */
final class UploadLogUidTask extends BaseUploadLogTask {
    private final QueryUidMessage mQueryUidMessage;

    UploadLogUidTask(JSONObject jsonObject) {
        super(jsonObject);
        this.mQueryUidMessage = new QueryUidMessage(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
    }

    QueryUidMessage getUidMessage() {
        return this.mQueryUidMessage;
    }
}
