package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageBlockType;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 16, value = "RC:InterceptMsg")
/* loaded from: classes3.dex */
public class BlockMessage extends MessageContent {
    public static final Parcelable.Creator<BlockMessage> CREATOR = new Parcelable.Creator<BlockMessage>() { // from class: io.rong.message.BlockMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlockMessage createFromParcel(Parcel source) {
            return new BlockMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlockMessage[] newArray(int size) {
            return new BlockMessage[size];
        }
    };
    private static final String JSON_KEY_INTERCEPT_TYPE = "interceptType";
    private static final String JSON_KEY_MSG_UID = "msgUId";
    private static final String JSON_KEY_SOURCE_CONTENT = "sourceContent";
    private static final String JSON_KEY_SOURCE_TYPE = "sourceType";
    private static final String TAG = "io.rong.message.BlockMessage";
    private String blockMsgUId;
    private String sourceContent;
    private MessageBlockType messageBlockType = MessageBlockType.UNKNOWN;
    private int sourceType = 0;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getBlockMsgUId())) {
                baseJsonObject.put(JSON_KEY_MSG_UID, getBlockMsgUId());
            }
            baseJsonObject.put(JSON_KEY_INTERCEPT_TYPE, getInterceptType());
            baseJsonObject.put(JSON_KEY_SOURCE_TYPE, getSourceType());
            if (!TextUtils.isEmpty(getSourceContent())) {
                baseJsonObject.put(JSON_KEY_SOURCE_CONTENT, getSourceContent());
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public BlockMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data, StandardCharsets.UTF_8);
        if (TextUtils.isEmpty(str)) {
            RLog.e(TAG, "jsonStr is null or empty!");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has(JSON_KEY_MSG_UID)) {
                setBlockMsgUId(jSONObject.optString(JSON_KEY_MSG_UID));
            }
            if (jSONObject.has(JSON_KEY_INTERCEPT_TYPE)) {
                setInterceptType(MessageBlockType.valueOf(jSONObject.optInt(JSON_KEY_INTERCEPT_TYPE)));
            }
            if (jSONObject.has(JSON_KEY_SOURCE_TYPE)) {
                setSourceType(jSONObject.optInt(JSON_KEY_SOURCE_TYPE));
            }
            if (jSONObject.has(JSON_KEY_SOURCE_CONTENT)) {
                setSourceContent(jSONObject.optString(JSON_KEY_SOURCE_CONTENT));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getBlockMsgUId());
        MessageBlockType messageBlockType = this.messageBlockType;
        if (messageBlockType == null) {
            messageBlockType = MessageBlockType.UNKNOWN;
        }
        ParcelUtils.writeToParcel(dest, Integer.valueOf(messageBlockType.value));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getSourceType()));
        ParcelUtils.writeToParcel(dest, getSourceContent());
    }

    public BlockMessage(Parcel source) {
        super.readFromBaseInfoParcel(source);
        setBlockMsgUId(ParcelUtils.readFromParcel(source));
        setInterceptType(MessageBlockType.valueOf(ParcelUtils.readIntFromParcel(source).intValue()));
        setSourceType(ParcelUtils.readIntFromParcel(source).intValue());
        setSourceContent(ParcelUtils.readFromParcel(source));
    }

    public String getBlockMsgUId() {
        return this.blockMsgUId;
    }

    public void setBlockMsgUId(String blockMsgUId) {
        this.blockMsgUId = blockMsgUId;
    }

    public MessageBlockType getInterceptType() {
        if (this.messageBlockType == null) {
            this.messageBlockType = MessageBlockType.UNKNOWN;
        }
        return this.messageBlockType;
    }

    public void setInterceptType(MessageBlockType type) {
        this.messageBlockType = type;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public String getSourceContent() {
        return this.sourceContent;
    }

    public void setSourceContent(String sourceContent) {
        this.sourceContent = sourceContent;
    }
}
