package io.rong.message;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.LibStorageUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, value = "RC:FileMsg")
/* loaded from: classes3.dex */
public class FileMessage extends MediaMessageContent {
    public static final Parcelable.Creator<FileMessage> CREATOR = new Parcelable.Creator<FileMessage>() { // from class: io.rong.message.FileMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileMessage createFromParcel(Parcel source) {
            return new FileMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileMessage[] newArray(int size) {
            return new FileMessage[size];
        }
    };
    private static final String TAG = "FileMessage";
    private long mSize;
    private String mType;
    public int progress;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private FileMessage() {
    }

    private FileMessage(FileInfo file, Uri uri) {
        setLocalPath(uri);
        setName(file.getName());
        setSize(file.getSize());
        setType(file.getType());
    }

    private FileMessage(File file, Uri url) {
        if (url.toString().startsWith(LibStorageUtils.FILE)) {
            setLocalPath(url);
        } else {
            setMediaUrl(url);
        }
        setName(file.getName());
        setSize(file.length());
        String suffix = FileUtils.getSuffix(file.getName());
        if (TextUtils.isEmpty(suffix)) {
            return;
        }
        setType(suffix);
    }

    @Deprecated
    public static FileMessage obtain(Uri url) {
        if (url == null) {
            RLog.e(TAG, "url is null");
            return null;
        }
        if (FileUtils.uriStartWithFile(url)) {
            File file = new File(url.toString().substring(7));
            if (!file.exists() || !file.isFile()) {
                RLog.e(TAG, "file is not exists, url is " + url);
                return null;
            }
            return new FileMessage(file, url);
        }
        if (FileUtils.uriStartWithContent(url)) {
            RLog.e(TAG, "url is content scheme");
            return null;
        }
        return new FileMessage(new File(url.toString()), url);
    }

    public static FileMessage obtain(Context context, Uri url) {
        if (url == null || context == null) {
            RLog.e(TAG, "url or context is null");
            return null;
        }
        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(context, url);
        if (fileInfoByUri != null) {
            return new FileMessage(fileInfoByUri, url);
        }
        return new FileMessage(new File(url.toString()), url);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getName())) {
                baseJsonObject.put("name", getName());
            }
            baseJsonObject.put("size", this.mSize);
            if (!TextUtils.isEmpty(this.mType)) {
                baseJsonObject.put("type", this.mType);
            }
            if (getLocalPath() != null) {
                baseJsonObject.put("localPath", getLocalPath().toString());
            }
            if (getMediaUrl() != null) {
                baseJsonObject.put("fileUrl", getMediaUrl().toString());
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public FileMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("name")) {
                setName(jSONObject.optString("name"));
            }
            if (jSONObject.has("size")) {
                setSize(jSONObject.optLong("size"));
            }
            if (jSONObject.has("type")) {
                setType(jSONObject.optString("type"));
            }
            if (jSONObject.has("localPath")) {
                setLocalPath(Uri.parse(jSONObject.optString("localPath")));
            }
            if (jSONObject.has("fileUrl")) {
                setFileUrl(Uri.parse(jSONObject.optString("fileUrl")));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getName());
        ParcelUtils.writeToParcel(dest, Long.valueOf(getSize()));
        ParcelUtils.writeToParcel(dest, getType());
        ParcelUtils.writeToParcel(dest, getLocalPath());
        ParcelUtils.writeToParcel(dest, getFileUrl());
    }

    public FileMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setName(ParcelUtils.readFromParcel(in));
        setSize(ParcelUtils.readLongFromParcel(in).longValue());
        setType(ParcelUtils.readFromParcel(in));
        setLocalPath((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setFileUrl((Uri) ParcelUtils.readFromParcel(in, Uri.class));
    }

    @Override // io.rong.imlib.model.MessageContent
    public List<String> getSearchableWord() {
        ArrayList arrayList = new ArrayList();
        if (getName() != null) {
            arrayList.add(getName());
        }
        return arrayList;
    }

    public long getSize() {
        return this.mSize;
    }

    public void setSize(long size) {
        this.mSize = size;
    }

    public String getType() {
        return this.mType;
    }

    public void setType(String type) {
        if (!TextUtils.isEmpty(type)) {
            this.mType = type;
        } else {
            this.mType = "bin";
        }
    }

    public Uri getFileUrl() {
        return getMediaUrl();
    }

    public void setFileUrl(Uri uri) {
        setMediaUrl(uri);
    }
}
