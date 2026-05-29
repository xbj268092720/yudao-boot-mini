package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:HDiv")
/* loaded from: classes3.dex */
public class HistoryDividerMessage extends MessageContent {
    public static final Parcelable.Creator<HistoryDividerMessage> CREATOR = new Parcelable.Creator<HistoryDividerMessage>() { // from class: io.rong.message.HistoryDividerMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryDividerMessage createFromParcel(Parcel source) {
            return new HistoryDividerMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryDividerMessage[] newArray(int size) {
            return new HistoryDividerMessage[size];
        }
    };
    private static final String TAG = "NewMessageDivider";
    private String content;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private HistoryDividerMessage() {
    }

    public static HistoryDividerMessage obtain(String content) {
        HistoryDividerMessage historyDividerMessage = new HistoryDividerMessage();
        historyDividerMessage.content = content;
        return historyDividerMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("content", this.content);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public HistoryDividerMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data, StandardCharsets.UTF_8);
        if (!StringUtils.isStrictValidJson(str)) {
            RLog.e(TAG, "jsonStr is not a valid JSON string.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            setContent(jSONObject.optString("content"));
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.content);
    }

    public HistoryDividerMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.content = ParcelUtils.readFromParcel(in);
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
