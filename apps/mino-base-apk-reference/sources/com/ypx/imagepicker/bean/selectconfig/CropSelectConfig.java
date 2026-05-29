package com.ypx.imagepicker.bean.selectconfig;

import com.ypx.imagepicker.bean.ImageItem;

/* loaded from: classes2.dex */
public class CropSelectConfig extends BaseSelectConfig {
    private boolean assignGapState = false;
    private ImageItem firstImageItem;

    public CropSelectConfig() {
        setSinglePickImageOrVideoType(true);
    }

    public ImageItem getFirstImageItem() {
        return this.firstImageItem;
    }

    public void setFirstImageItem(ImageItem imageItem) {
        this.firstImageItem = imageItem;
    }

    public boolean hasFirstImageItem() {
        ImageItem imageItem = this.firstImageItem;
        return imageItem != null && imageItem.width > 0 && this.firstImageItem.height > 0;
    }

    public boolean isAssignGapState() {
        return this.assignGapState;
    }

    public void setAssignGapState(boolean z) {
        this.assignGapState = z;
    }
}
