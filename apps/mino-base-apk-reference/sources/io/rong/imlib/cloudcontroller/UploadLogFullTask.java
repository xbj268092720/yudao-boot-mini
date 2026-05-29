package io.rong.imlib.cloudcontroller;

import io.rong.message.LogCmdMessage;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* compiled from: UploadLogTask.java */
/* loaded from: classes2.dex */
final class UploadLogFullTask extends BaseUploadLogTask {
    private final LogCmdMessage mLogCmdMessage;

    UploadLogFullTask(JSONObject jsonObject) {
        super(jsonObject);
        LogCmdMessage logCmdMessage = new LogCmdMessage(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
        this.mLogCmdMessage = logCmdMessage;
        logCmdMessage.setCloudControl(true);
    }

    LogCmdMessage getFullMessage() {
        return this.mLogCmdMessage;
    }
}
