package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:BurnNoticeMsg")
/* loaded from: classes3.dex */
public class DestructionCmdMessage extends MessageContent {
    public static final Parcelable.Creator<DestructionCmdMessage> CREATOR = new Parcelable.Creator<DestructionCmdMessage>() { // from class: io.rong.message.DestructionCmdMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DestructionCmdMessage createFromParcel(Parcel source) {
            return new DestructionCmdMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DestructionCmdMessage[] newArray(int size) {
            return new DestructionCmdMessage[size];
        }
    };
    private static final String TAG = "DestructionCmdMessage";
    private List<String> burnMessageUIds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DestructionCmdMessage() {
        this.burnMessageUIds = new ArrayList();
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("burnMessageUIds", new JSONArray((Collection) this.burnMessageUIds));
            return baseJsonObject.toString().getBytes();
        } catch (JSONException unused) {
            return new byte[0];
        }
    }

    public DestructionCmdMessage(byte[] data) throws JSONException {
        this.burnMessageUIds = new ArrayList();
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            JSONArray jSONArray = jSONObject.getJSONArray("burnMessageUIds");
            for (int i = 0; i < jSONArray.length(); i++) {
                this.burnMessageUIds.add(jSONArray.optString(i));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "DestructionCmdMessage", e);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        dest.writeList(this.burnMessageUIds);
    }

    private DestructionCmdMessage(Parcel parcel) {
        this.burnMessageUIds = new ArrayList();
        super.readFromBaseInfoParcel(parcel);
        this.burnMessageUIds = parcel.readArrayList(getClass().getClassLoader());
    }

    public List<String> getBurnMessageUIds() {
        return this.burnMessageUIds;
    }

    public void setBurnMessageUIds(List<String> burnMessageUIds) {
        if (burnMessageUIds == null) {
            return;
        }
        this.burnMessageUIds = burnMessageUIds;
    }

    public void addBurnMessageUId(String uid) {
        this.burnMessageUIds.add(uid);
    }
}
