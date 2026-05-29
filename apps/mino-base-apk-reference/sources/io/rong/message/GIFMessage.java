package io.rong.message;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.FileUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, messageHandler = GIFMessageHandler.class, value = "RC:GIFMsg")
/* loaded from: classes3.dex */
public class GIFMessage extends MediaMessageContent {
    public static final Parcelable.Creator<GIFMessage> CREATOR = new Parcelable.Creator<GIFMessage>() { // from class: io.rong.message.GIFMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GIFMessage createFromParcel(Parcel source) {
            return new GIFMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GIFMessage[] newArray(int size) {
            return new GIFMessage[size];
        }
    };
    private static final String TAG = "GIFMessage";
    private long gifDataSize;
    private int height;
    private boolean mUpLoadExp;
    private int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private GIFMessage(Uri path) {
        this.mUpLoadExp = false;
        setLocalUri(path);
    }

    public static GIFMessage obtain(Uri localUri) {
        if (FileUtils.isValidateLocalUri(localUri)) {
            return new GIFMessage(localUri);
        }
        RLog.e(TAG, "localUri error uri is" + localUri);
        return null;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (getMediaUrl() != null) {
                baseJsonObject.put("remoteUrl", getMediaUrl().toString());
            }
            if (getLocalPath() != null) {
                baseJsonObject.put("localPath", getLocalPath().toString());
            }
            if (this.mUpLoadExp) {
                baseJsonObject.put("exp", true);
            }
            if (!TextUtils.isEmpty(getName())) {
                baseJsonObject.put("name", getName());
            }
            baseJsonObject.put("width", getWidth());
            baseJsonObject.put("height", getHeight());
            baseJsonObject.put("gifDataSize", getGifDataSize());
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes();
    }

    public GIFMessage(byte[] data) {
        this.mUpLoadExp = false;
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("remoteUrl")) {
                String strOptString = jSONObject.optString("remoteUrl");
                if (!TextUtils.isEmpty(strOptString)) {
                    setRemoteUri(Uri.parse(strOptString));
                }
            }
            if (jSONObject.has("localPath")) {
                setLocalUri(Uri.parse(jSONObject.optString("localPath")));
            }
            if (jSONObject.has("exp")) {
                setUpLoadExp(true);
            }
            if (jSONObject.has("width")) {
                setWidth(jSONObject.optInt("width"));
            }
            if (jSONObject.has("height")) {
                setHeight(jSONObject.optInt("height"));
            }
            if (jSONObject.has("gifDataSize")) {
                setGifDataSize(jSONObject.optInt("gifDataSize"));
            }
            if (jSONObject.has("name")) {
                setName(jSONObject.optString("name"));
            }
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToBaseInfoParcel(parcel);
        ParcelUtils.writeToParcel(parcel, this.mUpLoadExp ? (byte) 1 : (byte) 0);
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getWidth()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getHeight()));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getGifDataSize()));
        ParcelUtils.writeToParcel(parcel, getName());
        ParcelUtils.writeToParcel(parcel, getLocalPath());
        ParcelUtils.writeToParcel(parcel, getRemoteUri());
    }

    protected GIFMessage(Parcel in) {
        this.mUpLoadExp = false;
        super.readFromBaseInfoParcel(in);
        this.mUpLoadExp = in.readByte() != 0;
        this.width = in.readInt();
        this.height = in.readInt();
        this.gifDataSize = in.readLong();
        setName(in.readString());
        setLocalUri((Uri) in.readParcelable(Uri.class.getClassLoader()));
        setRemoteUri((Uri) in.readParcelable(Uri.class.getClassLoader()));
    }

    public void setUpLoadExp(boolean upLoadExp) {
        this.mUpLoadExp = upLoadExp;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public long getGifDataSize() {
        return this.gifDataSize;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setGifDataSize(long gifDataSize) {
        this.gifDataSize = gifDataSize;
    }

    public Uri getLocalUri() {
        return getLocalPath();
    }

    public void setLocalUri(Uri localUri) {
        setLocalPath(localUri);
    }

    public Uri getRemoteUri() {
        return getMediaUrl();
    }

    public void setRemoteUri(Uri remoteUri) {
        setMediaUrl(remoteUri);
    }
}
