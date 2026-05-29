package io.rong.message.custommessage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.message.MediaMessageContent;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CustomMediaMessageContent extends MediaMessageContent implements ICustomMessageContent {
    public static final Parcelable.Creator<CustomMediaMessageContent> CREATOR = new Parcelable.Creator<CustomMediaMessageContent>() { // from class: io.rong.message.custommessage.CustomMediaMessageContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CustomMediaMessageContent createFromParcel(Parcel source) {
            return new CustomMediaMessageContent(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CustomMediaMessageContent[] newArray(int size) {
            return new CustomMediaMessageContent[size];
        }
    };
    private static final String KEY_LOCAL_PATH = "localPath";
    private static final String KEY_REMOTE_URL = "remoteUrl";
    private static final String TAG = "CustomMediaMessage";
    private final HashMap<String, Object> fields = new HashMap<>();
    private String objectName;
    private List<String> searchableWords;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private CustomMediaMessageContent() {
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (getLocalPath() != null) {
                baseJsonObject.put(KEY_LOCAL_PATH, getLocalPath().toString());
            }
            if (getMediaUrl() != null) {
                baseJsonObject.put(KEY_REMOTE_URL, getMediaUrl().toString());
            }
            CustomMessageContentUtils.putSearchableWordsToJson(baseJsonObject, this.searchableWords);
            CustomMessageContentUtils.putFieldsToJson(baseJsonObject, getFields(), BASE_KEYS);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        try {
            return baseJsonObject.toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            RLog.e(TAG, "UnsupportedEncodingException ", e2);
            return null;
        }
    }

    public CustomMediaMessageContent(byte[] data) {
        String str;
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            str = new String(data, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "UnsupportedEncodingException ", e);
            str = null;
        }
        if (str == null) {
            RLog.e(TAG, "jsonStr is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has(KEY_LOCAL_PATH)) {
                setLocalPath(Uri.parse(jSONObject.optString(KEY_LOCAL_PATH)));
            }
            if (jSONObject.has(KEY_REMOTE_URL)) {
                setMediaUrl(Uri.parse(jSONObject.optString(KEY_REMOTE_URL)));
            }
            setSearchableWords(CustomMessageContentUtils.parseSearchableWordsFromJson(jSONObject));
            setFields(CustomMessageContentUtils.parseFieldsFromJson(jSONObject, BASE_KEYS));
        } catch (JSONException e2) {
            RLog.e(TAG, "JSONException " + e2.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getFields());
        ParcelUtils.writeToParcel(dest, getSearchableWord());
        ParcelUtils.writeToParcel(dest, getObjectName());
        ParcelUtils.writeToParcel(dest, getLocalPath());
        ParcelUtils.writeToParcel(dest, getMediaUrl());
    }

    public CustomMediaMessageContent(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setFields(ParcelUtils.readMapFromParcel(in));
        setSearchableWords(ParcelUtils.readListFromParcel(in, String.class));
        setObjectName(ParcelUtils.readFromParcel(in));
        setLocalPath((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setMediaUrl((Uri) ParcelUtils.readFromParcel(in, Uri.class));
    }

    @Override // io.rong.imlib.model.MessageContent
    public List<String> getSearchableWord() {
        List<String> list = this.searchableWords;
        return list != null ? list : new ArrayList();
    }

    @Override // io.rong.message.custommessage.ICustomMessageContent
    public CustomMessageType type() {
        return CustomMessageType.MEDIA;
    }

    public void setFields(Map<String, Object> fields) {
        if (fields == null || fields.isEmpty()) {
            return;
        }
        this.fields.putAll(fields);
    }

    public HashMap<String, Object> getFields() {
        return this.fields;
    }

    public void setSearchableWords(List<String> searchableWords) {
        this.searchableWords = searchableWords;
    }

    @Override // io.rong.message.custommessage.ICustomMessageContent
    public String getObjectName() {
        return this.objectName;
    }

    @Override // io.rong.message.custommessage.ICustomMessageContent
    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }
}
