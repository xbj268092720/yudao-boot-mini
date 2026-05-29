package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ReadReceiptInfo implements Parcelable {
    public static final Parcelable.Creator<ReadReceiptInfo> CREATOR = new Parcelable.Creator<ReadReceiptInfo>() { // from class: io.rong.imlib.model.ReadReceiptInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptInfo createFromParcel(Parcel source) {
            return new ReadReceiptInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptInfo[] newArray(int size) {
            return new ReadReceiptInfo[size];
        }
    };
    private static final String TAG = "ReadReceiptInfo";
    private boolean hasRespond;
    private boolean isReadReceiptMessage;
    private HashMap<String, Long> respondUserIdList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isReceiptRequestMessage", this.isReadReceiptMessage);
            jSONObject.put("hasRespond", this.hasRespond);
            HashMap<String, Long> map = this.respondUserIdList;
            if (map != null && !map.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Long> entry : this.respondUserIdList.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue().longValue());
                }
                jSONObject.put("userIdList", jSONObject2);
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
        return jSONObject;
    }

    public ReadReceiptInfo() {
        this.respondUserIdList = new HashMap<>();
    }

    public ReadReceiptInfo(String jsonString) throws JSONException {
        this.respondUserIdList = new HashMap<>();
        if (TextUtils.isEmpty(jsonString)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            if (jSONObject.has("isReceiptRequestMessage")) {
                this.isReadReceiptMessage = jSONObject.optBoolean("isReceiptRequestMessage");
            }
            if (jSONObject.has("hasRespond")) {
                this.hasRespond = jSONObject.optBoolean("hasRespond");
            }
            if (jSONObject.has("userIdList")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("userIdList");
                HashMap<String, Long> map = new HashMap<>();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, Long.valueOf(jSONObject2.optLong(next)));
                }
                this.respondUserIdList = map;
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    public boolean isReadReceiptMessage() {
        return this.isReadReceiptMessage;
    }

    public void setIsReadReceiptMessage(boolean isReadReceiptMessage) {
        this.isReadReceiptMessage = isReadReceiptMessage;
    }

    public boolean hasRespond() {
        return this.hasRespond;
    }

    public void setHasRespond(boolean hasRespond) {
        this.hasRespond = hasRespond;
    }

    public HashMap<String, Long> getRespondUserIdList() {
        return this.respondUserIdList;
    }

    public void setRespondUserIdList(HashMap<String, Long> respondUserIdList) {
        this.respondUserIdList = respondUserIdList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.isReadReceiptMessage ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.hasRespond ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, this.respondUserIdList);
    }

    public ReadReceiptInfo(Parcel in) {
        this.respondUserIdList = new HashMap<>();
        setIsReadReceiptMessage(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setHasRespond(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setRespondUserIdList((HashMap) ParcelUtils.readMapFromParcel(in));
    }
}
