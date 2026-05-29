package io.rong.message;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import java.io.File;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, messageHandler = SightMessageHandler.class, value = "RC:SightMsg")
/* loaded from: classes3.dex */
public class SightMessage extends MediaMessageContent {
    public static final Parcelable.Creator<SightMessage> CREATOR = new Parcelable.Creator<SightMessage>() { // from class: io.rong.message.SightMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SightMessage createFromParcel(Parcel source) {
            return new SightMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SightMessage[] newArray(int size) {
            return new SightMessage[size];
        }
    };
    private static final String TAG = "SightMessage";
    private boolean isOriginal;
    private String mBase64;
    private int mDuration;
    private long mSize;
    private Uri mThumbUri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SightMessage() {
    }

    private SightMessage(File localFile, Uri thumbUri, Uri localUri, int duration) {
        setThumbUri(thumbUri);
        setLocalPath(localUri);
        setDuration(duration);
        setName(localFile.getName());
        setSize(localFile.length());
    }

    private SightMessage(FileInfo file, Uri thumbUri, Uri localUri, int duration) {
        setThumbUri(thumbUri);
        setLocalPath(localUri);
        setDuration(duration);
        setName(file.getName());
        setSize(file.getSize());
    }

    public static SightMessage obtain(Uri localUri, int duration) {
        if (FileUtils.uriStartWithFile(localUri)) {
            File file = new File(localUri.toString().substring(7));
            if (file.exists() && file.isFile()) {
                return new SightMessage(file, (Uri) null, localUri, duration);
            }
        }
        RLog.e(TAG, "localUri is not file scheme");
        return null;
    }

    @Deprecated
    public static SightMessage obtain(Uri thumbUri, Uri localUri, int duration) {
        if (FileUtils.uriStartWithFile(localUri)) {
            File file = new File(localUri.toString().substring(7));
            if (file.exists() && file.isFile()) {
                return new SightMessage(file, thumbUri, localUri, duration);
            }
        }
        RLog.e(TAG, "localUri is not file scheme");
        return null;
    }

    public static SightMessage obtain(Context context, Uri localUri, int duration) {
        if (context == null || localUri == null) {
            RLog.e(TAG, "url or context is null");
            return null;
        }
        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(context, localUri);
        if (fileInfoByUri != null) {
            return new SightMessage(fileInfoByUri, (Uri) null, localUri, duration);
        }
        RLog.e(TAG, "localUri is not file or content scheme");
        return null;
    }

    public static SightMessage obtain(Context context, Uri thumbUri, Uri localUri, int duration) {
        if (context == null || localUri == null) {
            RLog.e(TAG, "url or context is null");
            return null;
        }
        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(context, localUri);
        if (fileInfoByUri != null) {
            return new SightMessage(fileInfoByUri, thumbUri, localUri, duration);
        }
        RLog.e(TAG, "localUri is not file or content scheme");
        return null;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(this.mBase64)) {
                baseJsonObject.put("content", this.mBase64);
            } else {
                RLog.d(TAG, "base64 is null");
            }
            if (!TextUtils.isEmpty(getName())) {
                baseJsonObject.put("name", getName());
            }
            baseJsonObject.put("size", this.mSize);
            if (getLocalPath() != null) {
                baseJsonObject.put("localPath", getLocalPath().toString());
            }
            if (getMediaUrl() != null) {
                baseJsonObject.put("sightUrl", getMediaUrl().toString());
            }
            baseJsonObject.put("duration", getDuration());
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public SightMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data, StandardCharsets.UTF_8);
        if (!StringUtils.isStrictValidJson(str)) {
            RLog.e(TAG, "jsonStr is not a valid JSON string.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("name")) {
                setName(jSONObject.optString("name"));
            }
            if (jSONObject.has("size")) {
                setSize(jSONObject.optLong("size"));
            }
            if (jSONObject.has("content")) {
                setBase64(jSONObject.optString("content"));
            }
            if (jSONObject.has("localPath")) {
                setLocalPath(Uri.parse(jSONObject.optString("localPath")));
            }
            if (jSONObject.has("sightUrl")) {
                setMediaUrl(Uri.parse(jSONObject.optString("sightUrl")));
            }
            if (jSONObject.has("duration")) {
                setDuration(jSONObject.optInt("duration"));
            }
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToBaseInfoParcel(parcel);
        ParcelUtils.writeToParcel(parcel, getThumbUri());
        ParcelUtils.writeToParcel(parcel, getLocalPath());
        ParcelUtils.writeToParcel(parcel, getMediaUrl());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getDuration()));
        ParcelUtils.writeToParcel(parcel, getName());
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getSize()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isOriginal() ? 1 : 0));
    }

    public SightMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setThumbUri((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setLocalPath((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setMediaUrl((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setDuration(ParcelUtils.readIntFromParcel(in).intValue());
        setName(ParcelUtils.readFromParcel(in));
        setSize(ParcelUtils.readLongFromParcel(in).longValue());
        this.isOriginal = ParcelUtils.readIntFromParcel(in).intValue() == 1;
    }

    public Uri getThumbUri() {
        return this.mThumbUri;
    }

    public void setThumbUri(Uri thumbUri) {
        this.mThumbUri = thumbUri;
    }

    public void setBase64(String base64) {
        this.mBase64 = base64;
    }

    public String getBase64() {
        return this.mBase64;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public void setDuration(int duration) {
        this.mDuration = duration;
    }

    public long getSize() {
        return this.mSize;
    }

    public void setSize(long size) {
        this.mSize = size;
    }

    public boolean isOriginal() {
        return this.isOriginal;
    }
}
