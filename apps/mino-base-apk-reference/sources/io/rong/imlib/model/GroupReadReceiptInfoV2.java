package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class GroupReadReceiptInfoV2 implements Parcelable {
    public static final Parcelable.Creator<GroupReadReceiptInfoV2> CREATOR = new Parcelable.Creator<GroupReadReceiptInfoV2>() { // from class: io.rong.imlib.model.GroupReadReceiptInfoV2.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupReadReceiptInfoV2 createFromParcel(Parcel source) {
            return new GroupReadReceiptInfoV2(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupReadReceiptInfoV2[] newArray(int size) {
            return new GroupReadReceiptInfoV2[size];
        }
    };
    private static final String TAG = "io.rong.imlib.model.GroupReadReceiptInfoV2";
    private boolean hasRespond;
    private int readCount;
    private List<GroupMessageReader> respondUserIdList;
    private int totalCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hasRespond", this.hasRespond);
            List<GroupMessageReader> list = this.respondUserIdList;
            if (list != null && !list.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                for (GroupMessageReader groupMessageReader : this.respondUserIdList) {
                    if (groupMessageReader != null) {
                        jSONObject2.put(groupMessageReader.getUserId(), groupMessageReader.getReadTime());
                    }
                }
                jSONObject.put("userIdList", jSONObject2);
            }
            jSONObject.put("readCount", this.readCount);
            jSONObject.put("totalCount", this.totalCount);
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
        return jSONObject;
    }

    public GroupReadReceiptInfoV2() {
        this.respondUserIdList = new ArrayList();
    }

    public GroupReadReceiptInfoV2(String jsonString) throws JSONException {
        this.respondUserIdList = new ArrayList();
        if (TextUtils.isEmpty(jsonString)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            if (jSONObject.has("hasRespond")) {
                this.hasRespond = jSONObject.optBoolean("hasRespond");
            }
            if (jSONObject.has("userIdList")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("userIdList");
                if (this.respondUserIdList == null) {
                    this.respondUserIdList = new ArrayList();
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    long jOptLong = jSONObject2.optLong(next);
                    GroupMessageReader groupMessageReader = new GroupMessageReader();
                    groupMessageReader.setUserId(next);
                    groupMessageReader.setReadTime(jOptLong);
                    this.respondUserIdList.add(groupMessageReader);
                }
            }
            if (jSONObject.has("readCount")) {
                this.readCount = jSONObject.optInt("readCount");
            }
            if (jSONObject.has("totalCount")) {
                this.totalCount = jSONObject.optInt("totalCount");
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    public boolean hasRespond() {
        return this.hasRespond;
    }

    public void setHasRespond(boolean hasRespond) {
        this.hasRespond = hasRespond;
    }

    public List<GroupMessageReader> getRespondUserIdList() {
        return this.respondUserIdList;
    }

    public void setRespondUserIdList(List<GroupMessageReader> respondUserIdList) {
        this.respondUserIdList = respondUserIdList;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.hasRespond ? 1 : 0));
        ParcelUtils.writeListToParcel(parcel, this.respondUserIdList);
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.readCount));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.totalCount));
    }

    public GroupReadReceiptInfoV2(Parcel in) {
        this.respondUserIdList = new ArrayList();
        setHasRespond(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setRespondUserIdList(ParcelUtils.readListFromParcel(in, GroupMessageReader.class));
        setReadCount(ParcelUtils.readIntFromParcel(in).intValue());
        setTotalCount(ParcelUtils.readIntFromParcel(in).intValue());
    }

    public String toString() {
        return "ReadReceiptInfo{, hasRespond=" + this.hasRespond + ", respondUserIdList=" + this.respondUserIdList + ", readCount=" + this.readCount + ", totalCount=" + this.totalCount + '}';
    }
}
