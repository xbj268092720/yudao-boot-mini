package com.ypx.imagepicker.bean.selectconfig;

import com.ypx.imagepicker.bean.ImageItem;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class MultiSelectConfig extends CropConfig {
    private boolean isCanEditPic;
    private boolean isDefaultOriginal;
    private boolean isShowOriginalCheckBox;
    private boolean isCanPreviewVideo = true;
    private boolean isPreview = true;
    private int selectMode = 1;
    private ArrayList<ImageItem> lastImageList = new ArrayList<>();

    public boolean isPreview() {
        return this.isPreview;
    }

    public void setPreview(boolean z) {
        this.isPreview = z;
    }

    public ArrayList<ImageItem> getLastImageList() {
        return this.lastImageList;
    }

    public void setLastImageList(ArrayList<ImageItem> arrayList) {
        this.lastImageList = arrayList;
    }

    public int getSelectMode() {
        return this.selectMode;
    }

    public void setSelectMode(int i) {
        this.selectMode = i;
    }

    public boolean isShowOriginalCheckBox() {
        return this.isShowOriginalCheckBox;
    }

    public void setShowOriginalCheckBox(boolean z) {
        this.isShowOriginalCheckBox = z;
    }

    public boolean isDefaultOriginal() {
        return this.isDefaultOriginal;
    }

    public void setDefaultOriginal(boolean z) {
        this.isDefaultOriginal = z;
    }

    public boolean isCanEditPic() {
        return this.isCanEditPic;
    }

    public void setCanEditPic(boolean z) {
        this.isCanEditPic = z;
    }

    public boolean isLastItem(ImageItem imageItem) {
        ArrayList<ImageItem> arrayList = this.lastImageList;
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        return this.lastImageList.contains(imageItem);
    }

    public boolean isCanPreviewVideo() {
        return this.isCanPreviewVideo;
    }

    public void setCanPreviewVideo(boolean z) {
        this.isCanPreviewVideo = z;
    }
}
