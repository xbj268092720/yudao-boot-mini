package io.rong.message;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, messageHandler = ImageMessageHandler.class, value = "RC:ImgMsg")
/* loaded from: classes3.dex */
public class ImageMessage extends MediaMessageContent {
    public static final Parcelable.Creator<ImageMessage> CREATOR = new Parcelable.Creator<ImageMessage>() { // from class: io.rong.message.ImageMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageMessage createFromParcel(Parcel source) {
            return new ImageMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageMessage[] newArray(int size) {
            return new ImageMessage[size];
        }
    };
    private static final String TAG = "ImageMessage";
    private String mBase64;
    private boolean mIsFull;
    private Uri mThumUri;
    private boolean mUpLoadExp;
    private int thumHeight;
    private int thumWidth;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Deprecated
    public ImageMessage() {
        this.mUpLoadExp = false;
    }

    private ImageMessage(Uri localUri) {
        this(localUri, localUri);
    }

    private ImageMessage(Uri thumbUri, Uri localUri) {
        this(thumbUri, localUri, false);
    }

    private ImageMessage(Uri localUri, boolean original) {
        this(localUri, localUri, original);
    }

    private ImageMessage(Uri thumbUri, Uri localUri, boolean original) {
        this.mUpLoadExp = false;
        setThumUri(thumbUri);
        setLocalPath(localUri);
        setIsFull(original);
    }

    @Deprecated
    public static ImageMessage obtain() {
        return new ImageMessage();
    }

    public static ImageMessage obtain(Uri localUri) {
        return new ImageMessage(localUri);
    }

    public static ImageMessage obtain(Uri localUri, boolean isFull) {
        return new ImageMessage(localUri, isFull);
    }

    @Deprecated
    public static ImageMessage obtain(Uri thumUri, Uri localUri) {
        return new ImageMessage(thumUri, localUri);
    }

    @Deprecated
    public static ImageMessage obtain(Uri thumUri, Uri localUri, boolean isFull) {
        return new ImageMessage(thumUri, localUri, isFull);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (getName() != null) {
                baseJsonObject.put("name", getName());
            }
            if (!TextUtils.isEmpty(getBase64())) {
                baseJsonObject.put("content", getBase64());
            } else {
                RLog.d(TAG, "The thumbnail is empty. Check the address where the image message was constructed.");
            }
            if (getMediaUrl() != null) {
                baseJsonObject.put("imageUri", getMediaUrl().toString());
            }
            if (getLocalUri() != null) {
                baseJsonObject.put("localPath", getLocalUri().toString());
            }
            if (getThumWidth() != 0) {
                baseJsonObject.put("thumWidth", getThumWidth());
            }
            if (getThumHeight() != 0) {
                baseJsonObject.put("thumHeight", getThumHeight());
            }
            if (isUpLoadExp()) {
                baseJsonObject.put("exp", true);
            }
            baseJsonObject.put("isFull", isFull());
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes();
    }

    public ImageMessage(byte[] data) {
        this.mUpLoadExp = false;
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data);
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
            if (jSONObject.has("imageUri")) {
                String strOptString = jSONObject.optString("imageUri");
                if (!TextUtils.isEmpty(strOptString)) {
                    setRemoteUri(Uri.parse(strOptString));
                }
            }
            if (jSONObject.has("localPath")) {
                setLocalPath(Uri.parse(jSONObject.optString("localPath")));
            }
            if (jSONObject.has("content")) {
                setBase64(jSONObject.optString("content"));
            }
            if (jSONObject.has("exp")) {
                setUpLoadExp(true);
            }
            if (jSONObject.has("isFull")) {
                setIsFull(jSONObject.optBoolean("isFull"));
            } else if (jSONObject.has("full")) {
                setIsFull(jSONObject.optBoolean("full"));
            }
            if (jSONObject.has("thumWidth")) {
                setThumWidth(jSONObject.optInt("thumWidth"));
            }
            if (jSONObject.has("thumHeight")) {
                setThumHeight(jSONObject.optInt("thumHeight"));
            }
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToBaseInfoParcel(parcel);
        ParcelUtils.writeToParcel(parcel, getLocalPath());
        ParcelUtils.writeToParcel(parcel, getMediaUrl());
        ParcelUtils.writeToParcel(parcel, getThumUri());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isFull() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, getName());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getThumWidth()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getThumHeight()));
    }

    public ImageMessage(Parcel in) {
        this.mUpLoadExp = false;
        super.readFromBaseInfoParcel(in);
        setLocalPath((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setMediaUrl((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setThumUri((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setIsFull(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setName(ParcelUtils.readFromParcel(in));
        setThumWidth(ParcelUtils.readIntFromParcel(in).intValue());
        setThumHeight(ParcelUtils.readIntFromParcel(in).intValue());
    }

    public void setIsFull(boolean isFull) {
        this.mIsFull = isFull;
    }

    public Uri getThumUri() {
        return this.mThumUri;
    }

    public void setThumUri(Uri thumUri) {
        this.mThumUri = thumUri;
    }

    public boolean isFull() {
        return this.mIsFull;
    }

    public Uri getRemoteUri() {
        return getMediaUrl();
    }

    public void setRemoteUri(Uri remoteUri) {
        setMediaUrl(remoteUri);
    }

    public String getBase64() {
        return this.mBase64;
    }

    public void setBase64(String base64) {
        this.mBase64 = base64;
    }

    public boolean isUpLoadExp() {
        return this.mUpLoadExp;
    }

    public void setUpLoadExp(boolean upLoadExp) {
        this.mUpLoadExp = upLoadExp;
    }

    public Uri getLocalUri() {
        return getLocalPath();
    }

    public void setLocalUri(Uri localUri) {
        setLocalPath(localUri);
    }

    public int getThumWidth() {
        return this.thumWidth;
    }

    void setThumWidth(int thumWidth) {
        this.thumWidth = thumWidth;
    }

    public int getThumHeight() {
        return this.thumHeight;
    }

    void setThumHeight(int thumHeight) {
        this.thumHeight = thumHeight;
    }
}
