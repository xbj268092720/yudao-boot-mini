package io.rong.imlib.cs.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:CsLM")
/* loaded from: classes2.dex */
public class CSLeaveMessage extends MessageContent {
    public static final Parcelable.Creator<CSLeaveMessage> CREATOR = new Parcelable.Creator<CSLeaveMessage>() { // from class: io.rong.imlib.cs.message.CSLeaveMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSLeaveMessage createFromParcel(Parcel source) {
            return new CSLeaveMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSLeaveMessage[] newArray(int size) {
            return new CSLeaveMessage[size];
        }
    };
    private static final String TAG = "CSLeaveMessage";
    private Map<String, String> dataMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CSLeaveMessage() {
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            for (Map.Entry<String, String> entry : this.dataMap.entrySet()) {
                baseJsonObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public CSLeaveMessage(byte[] data) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.dataMap);
    }

    protected CSLeaveMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setDataSet(ParcelUtils.readMapFromParcel(in));
    }

    public void setDataSet(Map<String, String> sourceData) {
        this.dataMap = sourceData;
    }
}
