package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:MsgExMsg")
/* loaded from: classes3.dex */
public class MessageExpansionMessage extends MessageContent {
    public static final Parcelable.Creator<MessageExpansionMessage> CREATOR = new Parcelable.Creator<MessageExpansionMessage>() { // from class: io.rong.message.MessageExpansionMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageExpansionMessage createFromParcel(Parcel source) {
            return new MessageExpansionMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageExpansionMessage[] newArray(int size) {
            return new MessageExpansionMessage[size];
        }
    };
    private static final String TAG = "MessageExpansionMessage";
    private String originalMsgUId;
    private boolean removeAllKeys;
    private List<String> removeExpansionKeyList;
    private Map<String, String> updateExpansion;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private MessageExpansionMessage(String originalMsgUId, boolean removeAllKeys) {
        this.originalMsgUId = originalMsgUId;
        this.removeAllKeys = removeAllKeys;
    }

    private MessageExpansionMessage(String originalMsgUId, List<String> removeExpansionKeyList) {
        this.originalMsgUId = originalMsgUId;
        this.removeExpansionKeyList = removeExpansionKeyList;
    }

    private MessageExpansionMessage(String originalMsgUId, Map<String, String> updateExpansion) {
        this.originalMsgUId = originalMsgUId;
        this.updateExpansion = updateExpansion;
    }

    public static MessageExpansionMessage obtain(String originalMsgUId, Map<String, String> updateExpansion) {
        if (originalMsgUId == null) {
            originalMsgUId = "";
        }
        return new MessageExpansionMessage(originalMsgUId, updateExpansion);
    }

    public static MessageExpansionMessage obtain(String originalMsgUId, List<String> removeExpansionKeyList) {
        if (originalMsgUId == null) {
            originalMsgUId = "";
        }
        return new MessageExpansionMessage(originalMsgUId, removeExpansionKeyList);
    }

    public static MessageExpansionMessage obtain(String originalMsgUId, boolean removeAllKeys) {
        if (originalMsgUId == null) {
            originalMsgUId = "";
        }
        return new MessageExpansionMessage(originalMsgUId, removeAllKeys);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getOriginalMsgUId())) {
                baseJsonObject.put("mid", getOriginalMsgUId());
            }
            if (getUpdateExpansion() != null) {
                baseJsonObject.put("put", getExpansionDicJSON());
            }
            baseJsonObject.put("del", getRemoveExpansionKeyJSON());
            baseJsonObject.put("clear", isRemoveAllKeys() ? 1 : 0);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public MessageExpansionMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data, StandardCharsets.UTF_8);
        if (TextUtils.isEmpty(str)) {
            RLog.e(TAG, "MessageExpansionMessage jsonStr is empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("mid")) {
                setOriginalMsgUId(jSONObject.optString("mid"));
            }
            if (jSONObject.has("put")) {
                resolveExpansionDic(jSONObject);
            }
            if (jSONObject.has("del")) {
                resolveExpansionKeyList(jSONObject);
            }
            if (jSONObject.has("clear")) {
                boolean z = true;
                if (jSONObject.optInt("clear") != 1) {
                    z = false;
                }
                setRemoveAllKeys(z);
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    private void resolveExpansionDic(JSONObject jsonObj) {
        try {
            JSONObject jSONObject = new JSONObject(jsonObj.optString("put"));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String strValueOf = String.valueOf(itKeys.next());
                String strOptString = jSONObject.optString(strValueOf);
                if (this.updateExpansion == null) {
                    this.updateExpansion = new HashMap();
                }
                this.updateExpansion.put(strValueOf, strOptString);
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    private void resolveExpansionKeyList(JSONObject jsonObj) throws JSONException {
        JSONArray jSONArray = jsonObj.getJSONArray("del");
        for (int i = 0; i < jSONArray.length(); i++) {
            if (this.removeExpansionKeyList == null) {
                this.removeExpansionKeyList = new ArrayList();
            }
            this.removeExpansionKeyList.add(jSONArray.getString(i));
        }
    }

    private JSONObject getExpansionDicJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.updateExpansion.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private JSONArray getRemoveExpansionKeyJSON() {
        return new JSONArray((Collection) this.removeExpansionKeyList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToBaseInfoParcel(parcel);
        ParcelUtils.writeToParcel(parcel, this.originalMsgUId);
        ParcelUtils.writeToParcel(parcel, this.updateExpansion);
        ParcelUtils.writeListToParcel(parcel, this.removeExpansionKeyList);
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.removeAllKeys ? 1 : 0));
    }

    private MessageExpansionMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setOriginalMsgUId(ParcelUtils.readFromParcel(in));
        setUpdateExpansionDic(ParcelUtils.readMapFromParcel(in));
        setRemoveExpansionKeyList(ParcelUtils.readListFromParcel(in, String.class));
        setRemoveAllKeys(ParcelUtils.readIntFromParcel(in).intValue() == 1);
    }

    public String getOriginalMsgUId() {
        return this.originalMsgUId;
    }

    public void setOriginalMsgUId(String originalMsgUId) {
        this.originalMsgUId = originalMsgUId;
    }

    public Map<String, String> getUpdateExpansion() {
        return this.updateExpansion;
    }

    public void setUpdateExpansionDic(Map<String, String> updateExpansion) {
        this.updateExpansion = updateExpansion;
    }

    public List<String> getRemoveExpansionKeyList() {
        return this.removeExpansionKeyList;
    }

    public void setRemoveExpansionKeyList(List<String> removeExpansionKeyList) {
        this.removeExpansionKeyList = removeExpansionKeyList;
    }

    public boolean isRemoveAllKeys() {
        return this.removeAllKeys;
    }

    public void setRemoveAllKeys(boolean removeAllKeys) {
        this.removeAllKeys = removeAllKeys;
    }
}
