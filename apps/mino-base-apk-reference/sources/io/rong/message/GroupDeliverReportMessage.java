package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.GroupMessageDeliverInfo;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:DRMsg")
/* loaded from: classes3.dex */
public class GroupDeliverReportMessage extends MessageContent {
    public static final Parcelable.Creator<GroupDeliverReportMessage> CREATOR = new Parcelable.Creator<GroupDeliverReportMessage>() { // from class: io.rong.message.GroupDeliverReportMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupDeliverReportMessage createFromParcel(Parcel source) {
            return new GroupDeliverReportMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupDeliverReportMessage[] newArray(int size) {
            return new GroupDeliverReportMessage[size];
        }
    };
    private static final String TAG = "GroupDeliverReportMessage";
    private List<GroupMessageDeliverInfo> deliverList;
    private int groupTotalCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private GroupDeliverReportMessage() {
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("tmn", this.groupTotalCount);
            baseJsonObject.put("dl", getDeliverListJSON());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public GroupDeliverReportMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("tmn")) {
                this.groupTotalCount = jSONObject.optInt("tmn");
            }
            this.deliverList = new ArrayList();
            if (jSONObject.has("dl")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dl");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    GroupMessageDeliverInfo groupMessageDeliverInfo = new GroupMessageDeliverInfo();
                    if (jSONObjectOptJSONObject.has("msgId")) {
                        groupMessageDeliverInfo.setMessageUId(jSONObjectOptJSONObject.optString("msgId"));
                    }
                    if (jSONObjectOptJSONObject.has("drn")) {
                        groupMessageDeliverInfo.setDeliverCount(jSONObjectOptJSONObject.optInt("drn"));
                    }
                    this.deliverList.add(groupMessageDeliverInfo);
                }
            }
        } catch (JSONException unused) {
            RLog.e(TAG, "resolveDeliverInfoList JSONException");
        }
    }

    private JSONArray getDeliverListJSON() throws JSONException {
        if (this.deliverList == null) {
            this.deliverList = new ArrayList();
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (GroupMessageDeliverInfo groupMessageDeliverInfo : this.deliverList) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("drn", groupMessageDeliverInfo.getDeliverCount());
                jSONObject.put("msgId", groupMessageDeliverInfo.getMessageUId());
                jSONArray.put(jSONObject);
            }
            return jSONArray;
        } catch (JSONException e) {
            e.printStackTrace();
            return new JSONArray();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.groupTotalCount));
        ParcelUtils.writeListToParcel(dest, this.deliverList);
    }

    public GroupDeliverReportMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.groupTotalCount = ParcelUtils.readIntFromParcel(in).intValue();
        setDeliverList(ParcelUtils.readListFromParcel(in, GroupMessageDeliverInfo.class));
    }

    public int getGroupTotalCount() {
        return this.groupTotalCount;
    }

    public void setGroupTotalCount(int groupTotalCount) {
        this.groupTotalCount = groupTotalCount;
    }

    public List<GroupMessageDeliverInfo> getDeliverList() {
        return this.deliverList;
    }

    public void setDeliverList(List<GroupMessageDeliverInfo> deliverList) {
        this.deliverList = deliverList;
    }
}
