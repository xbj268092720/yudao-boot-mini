package io.rong.imlib.cloudcontroller;

import io.rong.message.QueryContentMessage;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* compiled from: UploadLogTask.java */
/* loaded from: classes2.dex */
final class UploadLogContentTask extends BaseUploadLogTask {
    private final QueryContentMessage mQueryContentMessage;

    UploadLogContentTask(JSONObject jsonObject) {
        super(jsonObject);
        this.mQueryContentMessage = new QueryContentMessage(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
    }

    QueryContentMessage getContentMessage() {
        return this.mQueryContentMessage;
    }
}
