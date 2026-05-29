package com.ypx.imagepicker.bean;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.ypx.imagepicker.utils.PBitmapUtils;
import com.ypx.imagepicker.widget.cropimage.Info;
import io.agora.utils2.internal.CommonUtility;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class ImageItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<ImageItem> CREATOR = new Parcelable.Creator<ImageItem>() { // from class: com.ypx.imagepicker.bean.ImageItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageItem createFromParcel(Parcel parcel) {
            return new ImageItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageItem[] newArray(int i) {
            return new ImageItem[i];
        }
    };
    private static final long serialVersionUID = 3429291195776736078L;
    private int cropMode;
    private Info cropRestoreInfo;
    private String cropUrl;
    public String displayName;
    public long duration;
    public String durationFormat;
    public int height;
    public long id;
    private String imageFilterPath;
    public boolean isOriginalImage;
    private boolean isPress;
    private boolean isSelect;
    private boolean isVideo;
    public String mimeType;
    public String path;
    private int selectIndex;
    public long time;
    public String timeFormat;
    private String uriPath;
    private String videoImageUri;
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageItem() {
        this.isVideo = false;
        this.isOriginalImage = true;
        this.imageFilterPath = "";
        this.isSelect = false;
        this.isPress = false;
        this.selectIndex = -1;
        this.cropMode = ImageCropMode.ImageScale_FILL;
    }

    public static ImageItem withPath(Context context, String str) {
        Uri videoContentUri;
        ImageItem imageItem = new ImageItem();
        imageItem.path = str;
        if (imageItem.isUriPath()) {
            Uri uri = Uri.parse(str);
            imageItem.setUriPath(uri.toString());
            String mimeTypeFromUri = PBitmapUtils.getMimeTypeFromUri((Activity) context, uri);
            imageItem.mimeType = mimeTypeFromUri;
            if (mimeTypeFromUri != null && imageItem.isImage()) {
                imageItem.setVideo(MimeType.isVideo(imageItem.mimeType));
                if (imageItem.isImage()) {
                    int[] imageWidthHeight = PBitmapUtils.getImageWidthHeight(context, uri);
                    imageItem.width = imageWidthHeight[0];
                    imageItem.height = imageWidthHeight[1];
                }
            }
        } else {
            String mimeTypeFromPath = PBitmapUtils.getMimeTypeFromPath(imageItem.path);
            imageItem.mimeType = mimeTypeFromPath;
            if (mimeTypeFromPath != null) {
                imageItem.setVideo(MimeType.isVideo(mimeTypeFromPath));
                if (imageItem.isImage()) {
                    videoContentUri = PBitmapUtils.getImageContentUri(context, str);
                    int[] imageWidthHeight2 = PBitmapUtils.getImageWidthHeight(str);
                    imageItem.width = imageWidthHeight2[0];
                    imageItem.height = imageWidthHeight2[1];
                } else {
                    videoContentUri = PBitmapUtils.getVideoContentUri(context, str);
                    imageItem.duration = PBitmapUtils.getLocalVideoDuration(str);
                }
                if (videoContentUri != null) {
                    imageItem.setUriPath(videoContentUri.toString());
                }
            }
        }
        return imageItem;
    }

    protected ImageItem(Parcel parcel) {
        this.isVideo = false;
        this.isOriginalImage = true;
        this.imageFilterPath = "";
        this.isSelect = false;
        this.isPress = false;
        this.selectIndex = -1;
        this.cropMode = ImageCropMode.ImageScale_FILL;
        this.id = parcel.readLong();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.time = parcel.readLong();
        this.duration = parcel.readLong();
        this.mimeType = parcel.readString();
        this.timeFormat = parcel.readString();
        this.durationFormat = parcel.readString();
        this.isVideo = parcel.readByte() != 0;
        this.videoImageUri = parcel.readString();
        this.imageFilterPath = parcel.readString();
        this.path = parcel.readString();
        this.uriPath = parcel.readString();
        this.cropUrl = parcel.readString();
        this.isSelect = parcel.readByte() != 0;
        this.isPress = parcel.readByte() != 0;
        this.selectIndex = parcel.readInt();
        this.cropMode = parcel.readInt();
        this.cropRestoreInfo = (Info) parcel.readParcelable(Info.class.getClassLoader());
        this.isOriginalImage = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeLong(this.time);
        parcel.writeLong(this.duration);
        parcel.writeString(this.mimeType);
        parcel.writeString(this.timeFormat);
        parcel.writeString(this.durationFormat);
        parcel.writeByte(this.isVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.videoImageUri);
        parcel.writeString(this.imageFilterPath);
        parcel.writeString(this.path);
        parcel.writeString(this.uriPath);
        parcel.writeString(this.cropUrl);
        parcel.writeByte(this.isSelect ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPress ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.selectIndex);
        parcel.writeInt(this.cropMode);
        parcel.writeParcelable(this.cropRestoreInfo, i);
        parcel.writeByte(this.isOriginalImage ? (byte) 1 : (byte) 0);
    }

    public Info getCropRestoreInfo() {
        return this.cropRestoreInfo;
    }

    public void setCropRestoreInfo(Info info) {
        this.cropRestoreInfo = info;
    }

    public String getVideoImageUri() {
        String str = this.videoImageUri;
        if (str == null || str.length() == 0) {
            return this.path;
        }
        return this.videoImageUri;
    }

    public void setVideoImageUri(String str) {
        this.videoImageUri = str;
    }

    public String getImageFilterPath() {
        String str = this.imageFilterPath;
        if (str == null || str.length() == 0) {
            return this.path;
        }
        return this.imageFilterPath;
    }

    public void setImageFilterPath(String str) {
        this.imageFilterPath = str;
    }

    public boolean isOriginalImage() {
        return this.isOriginalImage;
    }

    public void setOriginalImage(boolean z) {
        this.isOriginalImage = z;
    }

    public String getLastImageFilterPath() {
        return this.imageFilterPath;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public long getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getDurationFormat() {
        return this.durationFormat;
    }

    public void setDurationFormat(String str) {
        this.durationFormat = str;
    }

    public void setVideo(boolean z) {
        this.isVideo = z;
    }

    public boolean isGif() {
        return MimeType.isGif(this.mimeType);
    }

    public boolean isLongImage() {
        return getWidthHeightRatio() > 5.0f || ((double) getWidthHeightRatio()) < 0.2d;
    }

    public boolean isVideo() {
        return this.isVideo;
    }

    public boolean isImage() {
        return !this.isVideo;
    }

    public int getCropMode() {
        return this.cropMode;
    }

    public void setCropMode(int i) {
        this.cropMode = i;
    }

    public String getCropUrl() {
        return this.cropUrl;
    }

    public void setCropUrl(String str) {
        this.cropUrl = str;
    }

    public int getSelectIndex() {
        return this.selectIndex;
    }

    public void setSelectIndex(int i) {
        this.selectIndex = i;
    }

    public boolean isPress() {
        return this.isPress;
    }

    public void setPress(boolean z) {
        this.isPress = z;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public String getTimeFormat() {
        return this.timeFormat;
    }

    public void setTimeFormat(String str) {
        this.timeFormat = str;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public boolean isUriPath() {
        String str = this.path;
        return str != null && str.contains(CommonUtility.PREFIX_URI);
    }

    public Uri getUri() {
        String str = this.uriPath;
        if (str != null && str.length() > 0) {
            return Uri.parse(this.uriPath);
        }
        if (isUriPath()) {
            return Uri.parse(this.path);
        }
        return PBitmapUtils.getContentUri(this.mimeType, this.id);
    }

    public float getWidthHeightRatio() {
        int i = this.height;
        if (i == 0) {
            return 1.0f;
        }
        return (this.width * 1.0f) / (i * 1.0f);
    }

    public int getWidthHeightType() {
        if (getWidthHeightRatio() > 1.02f) {
            return 1;
        }
        return getWidthHeightRatio() < 0.98f ? -1 : 0;
    }

    public boolean equals(Object obj) {
        String str = this.path;
        if (str == null) {
            return false;
        }
        try {
            String str2 = ((ImageItem) obj).path;
            if (str2 == null) {
                return false;
            }
            return str.equalsIgnoreCase(str2);
        } catch (ClassCastException e) {
            e.printStackTrace();
            return super.equals(obj);
        }
    }

    public void setUriPath(String str) {
        this.uriPath = str;
    }

    public ImageItem copy() {
        ImageItem imageItem = new ImageItem();
        imageItem.path = this.path;
        imageItem.isVideo = this.isVideo;
        imageItem.duration = this.duration;
        imageItem.height = this.height;
        imageItem.width = this.width;
        imageItem.cropMode = this.cropMode;
        imageItem.cropUrl = this.cropUrl;
        imageItem.durationFormat = this.durationFormat;
        imageItem.id = this.id;
        imageItem.isPress = false;
        imageItem.isSelect = false;
        imageItem.cropRestoreInfo = this.cropRestoreInfo;
        imageItem.isOriginalImage = this.isOriginalImage;
        return imageItem;
    }

    public boolean isOver2KImage() {
        return this.width > 3000 || this.height > 3000;
    }

    public boolean isEmpty() {
        String str;
        String str2 = this.path;
        return (str2 == null || str2.length() == 0) && ((str = this.uriPath) == null || str.length() == 0);
    }
}
