package com.ypx.imagepicker.views.base;

import android.content.Context;
import android.util.AttributeSet;
import com.ypx.imagepicker.bean.ImageSet;
import com.ypx.imagepicker.presenter.IPickerPresenter;

/* loaded from: classes2.dex */
public abstract class PickerFolderItemView extends PBaseLayout {
    public abstract void displayCoverImage(ImageSet imageSet, IPickerPresenter iPickerPresenter);

    public abstract int getItemHeight();

    public abstract void loadItem(ImageSet imageSet);

    public PickerFolderItemView(Context context) {
        super(context);
    }

    public PickerFolderItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PickerFolderItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
