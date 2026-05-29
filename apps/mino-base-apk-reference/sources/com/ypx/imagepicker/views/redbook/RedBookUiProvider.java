package com.ypx.imagepicker.views.redbook;

import android.content.Context;
import android.graphics.Color;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.ypx.imagepicker.views.PickerUiProvider;
import com.ypx.imagepicker.views.base.PickerControllerView;
import com.ypx.imagepicker.views.base.PickerFolderItemView;
import com.ypx.imagepicker.views.base.PickerItemView;
import com.ypx.imagepicker.views.wx.WXFolderItemView;

/* loaded from: classes2.dex */
public class RedBookUiProvider extends PickerUiProvider {
    @Override // com.ypx.imagepicker.views.PickerUiProvider
    public PickerControllerView getBottomBar(Context context) {
        return null;
    }

    @Override // com.ypx.imagepicker.views.PickerUiProvider
    public PickerControllerView getTitleBar(Context context) {
        return new RedBookTitleBar(context);
    }

    @Override // com.ypx.imagepicker.views.PickerUiProvider
    public PickerItemView getItemView(Context context) {
        return new RedBookItemView(context);
    }

    @Override // com.ypx.imagepicker.views.PickerUiProvider
    public PickerFolderItemView getFolderItemView(Context context) {
        WXFolderItemView wXFolderItemView = (WXFolderItemView) super.getFolderItemView(context);
        wXFolderItemView.setIndicatorColor(SupportMenu.CATEGORY_MASK);
        wXFolderItemView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        wXFolderItemView.setNameTextColor(-1);
        wXFolderItemView.setCountTextColor(Color.parseColor("#50F5f5f5"));
        wXFolderItemView.setDividerColor(Color.parseColor("#50F5f5f5"));
        return wXFolderItemView;
    }
}
