package com.ypx.imagepicker.helper;

import android.widget.ImageView;
import com.ypx.imagepicker.ImagePicker;
import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.presenter.IPickerPresenter;

/* loaded from: classes2.dex */
public class DetailImageLoadHelper {
    public static void displayDetailImage(boolean z, ImageView imageView, IPickerPresenter iPickerPresenter, ImageItem imageItem) {
        if (iPickerPresenter != null) {
            if (z || ImagePicker.isPreviewWithHighQuality()) {
                iPickerPresenter.displayImage(imageView, imageItem, imageView.getWidth(), false);
            } else {
                iPickerPresenter.displayImage(imageView, imageItem, imageView.getWidth(), imageItem.isOver2KImage());
            }
        }
    }
}
