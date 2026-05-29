package io.rong.imlib.filetransfer.sse;

import android.text.TextUtils;
import io.rong.imlib.common.NetUtils;
import io.rong.message.StreamMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SSECommon {
    private static final String PATH = "/v3/message/get_stream.json";

    public static String getRequestUrl(String serverUrl) {
        if (!serverUrl.toLowerCase().startsWith("http://") && !serverUrl.toLowerCase().startsWith("https://")) {
            serverUrl = (NetUtils.isHttpsEnable() ? "https://" : "http://") + serverUrl;
        }
        return serverUrl + PATH;
    }

    public static SSEDataModel parseJson(String jsonString) throws JSONException {
        if (TextUtils.isEmpty(jsonString)) {
            return new SSEDataModel(null, 0, 0);
        }
        JSONObject jSONObject = new JSONObject(jsonString);
        SSEDataModel sSEDataModel = new SSEDataModel();
        sSEDataModel.setContent(jSONObject.optString("content", null));
        sSEDataModel.setCompleteReason(jSONObject.optInt("completeReason", 0));
        sSEDataModel.setStopReason(jSONObject.optInt("stopReason", 0));
        sSEDataModel.setComplete(jSONObject.optBoolean("complete", false));
        return sSEDataModel;
    }

    public static void updateStreamMessage(SSEEventType eventType, StreamMessage streamMessage, SSEDataModel model) throws JSONException {
        if (eventType == SSEEventType.DATA) {
            String content = model.getContent();
            StringBuilder sbAppend = new StringBuilder().append(streamMessage.getContent());
            if (content == null) {
                content = "";
            }
            streamMessage.setContent(sbAppend.append(content).toString());
        }
        streamMessage.setComplete(model.isComplete());
        streamMessage.setSync(model.isComplete());
        streamMessage.setCompleteReason(model.getCompleteReason());
        streamMessage.setStopReason(model.getStopReason());
    }
}
