package com.ypx.imagepicker.views.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.ypx.imagepicker.R;
import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.bean.selectconfig.BaseSelectConfig;
import com.ypx.imagepicker.helper.DetailImageLoadHelper;
import com.ypx.imagepicker.presenter.IPickerPresenter;
import com.ypx.imagepicker.utils.PViewSizeUtils;
import com.ypx.imagepicker.utils.PickerFileProvider;
import com.ypx.imagepicker.views.PickerUiConfig;
import com.ypx.imagepicker.widget.cropimage.CropImageView;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class PreviewControllerView extends PBaseLayout {
    public abstract View getCompleteView();

    public abstract void initData(BaseSelectConfig baseSelectConfig, IPickerPresenter iPickerPresenter, PickerUiConfig pickerUiConfig, ArrayList<ImageItem> arrayList);

    public abstract void onPageSelected(int i, ImageItem imageItem, int i2);

    public abstract void setStatusBar();

    public abstract void singleTap();

    public PreviewControllerView(Context context) {
        super(context);
    }

    public PreviewControllerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PreviewControllerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public View getItemView(Fragment fragment, final ImageItem imageItem, IPickerPresenter iPickerPresenter) {
        if (imageItem == null) {
            return new View(fragment.getContext());
        }
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        CropImageView cropImageView = new CropImageView(getContext());
        cropImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        cropImageView.setBounceEnable(true);
        cropImageView.enable();
        cropImageView.setShowImageRectLine(false);
        cropImageView.setCanShowTouchLine(false);
        cropImageView.setMaxScale(7.0f);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        cropImageView.setLayoutParams(layoutParams);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.addView(cropImageView);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(getResources().getDrawable(R.mipmap.picker_icon_video));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(PViewSizeUtils.dp(getContext(), 80.0f), PViewSizeUtils.dp(getContext(), 80.0f));
        imageView.setLayoutParams(layoutParams2);
        layoutParams2.addRule(13);
        relativeLayout.addView(imageView, layoutParams2);
        if (imageItem.isVideo()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        cropImageView.setOnClickListener(new View.OnClickListener() { // from class: com.ypx.imagepicker.views.base.PreviewControllerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (imageItem.isVideo()) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addFlags(268435456);
                    intent.addFlags(1);
                    Uri uri = imageItem.getUri();
                    if (uri == null) {
                        uri = PickerFileProvider.getUriForFile((Activity) PreviewControllerView.this.getContext(), new File(imageItem.path));
                    }
                    intent.setDataAndType(uri, "video/*");
                    PreviewControllerView.this.getContext().startActivity(intent);
                    return;
                }
                PreviewControllerView.this.singleTap();
            }
        });
        DetailImageLoadHelper.displayDetailImage(false, cropImageView, iPickerPresenter, imageItem);
        return relativeLayout;
    }
}
