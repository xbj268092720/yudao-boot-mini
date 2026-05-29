package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.PrivateMessageDeliverInfo;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:Delivered")
/* loaded from: classes3.dex */
public class DeliverMessage extends MessageContent {
    public static final Parcelable.Creator<DeliverMessage> CREATOR = new Parcelable.Creator<DeliverMessage>() { // from class: io.rong.message.DeliverMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeliverMessage createFromParcel(Parcel source) {
            return new DeliverMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeliverMessage[] newArray(int size) {
            return new DeliverMessage[size];
        }
    };
    private static final String TAG = "DeliverMessage";
    private List<PrivateMessageDeliverInfo> privateMessageDeliverInfoList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<PrivateMessageDeliverInfo> getMessageDeliverInfoList() {
        return this.privateMessageDeliverInfoList;
    }

    public void setMessageDeliverInfoList(List<PrivateMessageDeliverInfo> privateMessageDeliverInfoList) {
        this.privateMessageDeliverInfoList = privateMessageDeliverInfoList;
    }

    private DeliverMessage() {
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return getDeliverInfoListJSON().toString().getBytes(StandardCharsets.UTF_8);
    }

    public DeliverMessage(Parcel in) {
        setMessageDeliverInfoList(ParcelUtils.readListFromParcel(in, PrivateMessageDeliverInfo.class));
    }

    public DeliverMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
        } else {
            resolveDeliverInfoList(new String(data, StandardCharsets.UTF_8));
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeListToParcel(dest, this.privateMessageDeliverInfoList);
    }

    private JsonArray getDeliverInfoListJSON() {
        if (this.privateMessageDeliverInfoList == null) {
            this.privateMessageDeliverInfoList = new ArrayList();
        }
        JsonArray jsonArray = new JsonArray();
        for (int size = this.privateMessageDeliverInfoList.size() - 1; size >= 0; size--) {
            jsonArray.add(new Gson().toJsonTree(this.privateMessageDeliverInfoList.get(size)).getAsJsonObject());
        }
        return jsonArray;
    }

    private void resolveDeliverInfoList(String jsonStr) {
        try {
            JSONArray jSONArray = new JSONArray(jsonStr);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = new JSONObject(jSONArray.get(i).toString());
                PrivateMessageDeliverInfo privateMessageDeliverInfo = new PrivateMessageDeliverInfo();
                String strOptString = jSONObject.optString("messageUId");
                long jOptLong = jSONObject.optLong("time");
                String strOptString2 = jSONObject.has("targetId") ? jSONObject.optString("targetId") : "";
                String strOptString3 = jSONObject.has("objectName") ? jSONObject.optString("objectName") : "";
                if (this.privateMessageDeliverInfoList == null) {
                    this.privateMessageDeliverInfoList = new ArrayList();
                }
                privateMessageDeliverInfo.setOriginalMsgUId(strOptString);
                privateMessageDeliverInfo.setDeliverTime(jOptLong);
                privateMessageDeliverInfo.setTargetId(strOptString2);
                privateMessageDeliverInfo.setObjectName(strOptString3);
                this.privateMessageDeliverInfoList.add(privateMessageDeliverInfo);
            }
        } catch (JSONException unused) {
            RLog.e(TAG, "resolveDeliverInfoList JSONException");
        }
    }
}
