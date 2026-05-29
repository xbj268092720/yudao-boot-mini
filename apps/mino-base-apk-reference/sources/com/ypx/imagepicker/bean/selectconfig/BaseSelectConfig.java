package com.ypx.imagepicker.bean.selectconfig;

import android.content.Context;
import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.bean.MimeType;
import com.ypx.imagepicker.utils.PDateUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public class BaseSelectConfig implements Serializable {
    private boolean isShowCamera;
    private boolean isShowCameraInAllMedia;
    private int maxCount;
    private int minCount;
    private long minVideoDuration = 0;
    private long maxVideoDuration = 1200000000;
    private int columnCount = 4;
    private boolean isVideoSinglePick = true;
    private boolean isShowVideo = true;
    private boolean isShowImage = true;
    private boolean isLoadGif = false;
    private boolean isSinglePickAutoComplete = false;
    private boolean isSinglePickImageOrVideoType = false;
    private Set<MimeType> mimeTypes = MimeType.ofAll();
    private ArrayList<ImageItem> shieldImageList = new ArrayList<>();

    public boolean isShowCameraInAllMedia() {
        return this.isShowCameraInAllMedia;
    }

    public void setShowCameraInAllMedia(boolean z) {
        this.isShowCameraInAllMedia = z;
    }

    public ArrayList<ImageItem> getShieldImageList() {
        return this.shieldImageList;
    }

    public void setShieldImageList(ArrayList<ImageItem> arrayList) {
        this.shieldImageList = arrayList;
    }

    public boolean isSinglePickImageOrVideoType() {
        return this.isSinglePickImageOrVideoType;
    }

    public void setSinglePickImageOrVideoType(boolean z) {
        this.isSinglePickImageOrVideoType = z;
    }

    public int getMinCount() {
        return this.minCount;
    }

    public void setMinCount(int i) {
        this.minCount = i;
    }

    public long getMinVideoDuration() {
        return this.minVideoDuration;
    }

    public void setMinVideoDuration(long j) {
        this.minVideoDuration = j;
    }

    public long getMaxVideoDuration() {
        return this.maxVideoDuration;
    }

    public String getMaxVideoDurationFormat(Context context) {
        return PDateUtil.formatTime(context, Long.valueOf(this.maxVideoDuration));
    }

    public String getMinVideoDurationFormat(Context context) {
        return PDateUtil.formatTime(context, Long.valueOf(this.minVideoDuration));
    }

    public void setMaxVideoDuration(long j) {
        this.maxVideoDuration = j;
    }

    public int getColumnCount() {
        return this.columnCount;
    }

    public void setColumnCount(int i) {
        this.columnCount = i;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public void setMaxCount(int i) {
        this.maxCount = i;
    }

    public boolean isShowCamera() {
        return this.isShowCamera;
    }

    public void setShowCamera(boolean z) {
        this.isShowCamera = z;
    }

    public boolean isVideoSinglePick() {
        return this.isVideoSinglePick;
    }

    public void setVideoSinglePick(boolean z) {
        this.isVideoSinglePick = z;
    }

    public boolean isShowVideo() {
        return this.isShowVideo;
    }

    public void setShowVideo(boolean z) {
        this.isShowVideo = z;
    }

    public boolean isShowImage() {
        return this.isShowImage;
    }

    public boolean isOnlyShowImage() {
        return this.isShowImage && !this.isShowVideo;
    }

    public boolean isOnlyShowVideo() {
        return this.isShowVideo && !this.isShowImage;
    }

    public void setShowImage(boolean z) {
        this.isShowImage = z;
    }

    public boolean isLoadGif() {
        return this.isLoadGif;
    }

    public void setLoadGif(boolean z) {
        this.isLoadGif = z;
    }

    public Set<MimeType> getMimeTypes() {
        return this.mimeTypes;
    }

    public void setMimeTypes(Set<MimeType> set) {
        this.mimeTypes = set;
    }

    public boolean isSinglePickAutoComplete() {
        return this.isSinglePickAutoComplete;
    }

    public void setSinglePickAutoComplete(boolean z) {
        this.isSinglePickAutoComplete = z;
    }

    public boolean isVideoSinglePickAndAutoComplete() {
        return isVideoSinglePick() && isSinglePickAutoComplete();
    }

    public boolean isShieldItem(ImageItem imageItem) {
        ArrayList<ImageItem> arrayList = this.shieldImageList;
        if (arrayList != null && arrayList.size() != 0) {
            Iterator<ImageItem> it = this.shieldImageList.iterator();
            while (it.hasNext()) {
                if (it.next().equals(imageItem)) {
                    return true;
                }
            }
        }
        return false;
    }
}
