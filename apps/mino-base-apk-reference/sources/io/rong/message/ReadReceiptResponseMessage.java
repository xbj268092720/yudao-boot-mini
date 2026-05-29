package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:RRRspMsg")
/* loaded from: classes3.dex */
public class ReadReceiptResponseMessage extends MessageContent {
    public static final Parcelable.Creator<ReadReceiptResponseMessage> CREATOR = new Parcelable.Creator<ReadReceiptResponseMessage>() { // from class: io.rong.message.ReadReceiptResponseMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptResponseMessage createFromParcel(Parcel source) {
            return new ReadReceiptResponseMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptResponseMessage[] newArray(int size) {
            return new ReadReceiptResponseMessage[size];
        }
    };
    private static final String RECEIPT_MAP = "receiptMessageDic";
    private static final String TAG = "ReadReceiptResponseMessage";
    private HashMap<String, ArrayList<String>> mReceiptMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReadReceiptResponseMessage(HashMap<String, ArrayList<String>> receiptMap) {
        this.mReceiptMap = receiptMap;
    }

    public ReadReceiptResponseMessage(List<Message> messageList) {
        if (messageList == null) {
            return;
        }
        this.mReceiptMap = new HashMap<>();
        for (Message message : messageList) {
            String senderUserId = message.getSenderUserId();
            String uId = message.getUId();
            ArrayList<String> arrayList = this.mReceiptMap.get(senderUserId);
            arrayList = arrayList == null ? new ArrayList<>() : arrayList;
            if (!arrayList.contains(uId)) {
                arrayList.add(uId);
                this.mReceiptMap.put(senderUserId, arrayList);
            }
        }
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap<String, ArrayList<String>> map = this.mReceiptMap;
            if (map != null) {
                for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {
                    ArrayList<String> value = entry.getValue();
                    if (value != null) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<String> it = value.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                        jSONObject.put(entry.getKey(), jSONArray);
                    }
                }
                baseJsonObject.put(RECEIPT_MAP, jSONObject);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public ReadReceiptResponseMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has(RECEIPT_MAP)) {
                this.mReceiptMap = new HashMap<>();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(RECEIPT_MAP);
                if (jSONObjectOptJSONObject == null) {
                    RLog.e(TAG, "receiptMessageDic is null ");
                    return;
                }
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String string = itKeys.next().toString();
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(string);
                    if (jSONArrayOptJSONArray != null) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i));
                        }
                        this.mReceiptMap.put(string, arrayList);
                    }
                }
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.mReceiptMap);
    }

    public ReadReceiptResponseMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.mReceiptMap = (HashMap) ParcelUtils.readMapFromParcel(in);
    }

    public Set<String> getSenderIdSet() {
        HashMap<String, ArrayList<String>> map = this.mReceiptMap;
        if (map == null) {
            return Collections.emptySet();
        }
        return map.keySet();
    }

    public ArrayList<String> getMessageUIdListBySenderId(String senderId) {
        HashMap<String, ArrayList<String>> map = this.mReceiptMap;
        if (map == null) {
            return new ArrayList<>();
        }
        return map.get(senderId);
    }
}
