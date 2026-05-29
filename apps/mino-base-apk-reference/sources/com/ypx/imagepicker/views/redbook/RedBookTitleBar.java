package com.ypx.imagepicker.views.redbook;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.ypx.imagepicker.R;
import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.bean.ImageSet;
import com.ypx.imagepicker.bean.selectconfig.BaseSelectConfig;
import com.ypx.imagepicker.utils.PCornerUtils;
import com.ypx.imagepicker.views.base.PickerControllerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class RedBookTitleBar extends PickerControllerView {
    private ImageView mArrowImg;
    private TextView mTvNext;
    private TextView mTvSelectNum;
    private TextView mTvTitle;

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public View getCanClickToIntentPreviewView() {
        return null;
    }

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public boolean isAddInParent() {
        return true;
    }

    public RedBookTitleBar(Context context) {
        super(context);
    }

    public RedBookTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RedBookTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public int getViewHeight() {
        return dp(55.0f);
    }

    public void setImageSetArrowIconID(int i) {
        this.mArrowImg.setImageDrawable(getResources().getDrawable(i));
    }

    @Override // com.ypx.imagepicker.views.base.PBaseLayout
    protected int getLayoutId() {
        return R.layout.picker_redbook_titlebar;
    }

    @Override // com.ypx.imagepicker.views.base.PBaseLayout
    protected void initView(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.mBackImg);
        this.mTvTitle = (TextView) view.findViewById(R.id.mTvSetName);
        this.mArrowImg = (ImageView) view.findViewById(R.id.mArrowImg);
        this.mTvNext = (TextView) view.findViewById(R.id.mTvNext);
        TextView textView = (TextView) view.findViewById(R.id.mTvSelectNum);
        this.mTvSelectNum = textView;
        textView.setVisibility(8);
        setImageSetArrowIconID(R.mipmap.picker_arrow_down);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.ypx.imagepicker.views.redbook.RedBookTitleBar.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                RedBookTitleBar.this.onBackPressed();
            }
        });
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        imageView.setColorFilter(-1);
        this.mArrowImg.setColorFilter(-1);
        this.mTvTitle.setTextColor(-1);
        this.mTvNext.setTextColor(-1);
        this.mTvNext.setBackground(PCornerUtils.cornerDrawable(Color.parseColor("#50B0B0B0"), dp(30.0f)));
        this.mTvNext.setText(getContext().getString(R.string.picker_str_title_right));
    }

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public View getCanClickToCompleteView() {
        return this.mTvNext;
    }

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public View getCanClickToToggleFolderListView() {
        return this.mTvTitle;
    }

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public void setTitle(String str) {
        this.mTvTitle.setText(str);
    }

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public void onTransitImageSet(boolean z) {
        if (z) {
            this.mArrowImg.setRotation(180.0f);
        } else {
            this.mArrowImg.setRotation(0.0f);
        }
    }

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public void onImageSetSelected(ImageSet imageSet) {
        this.mTvTitle.setText(imageSet.name);
    }

    @Override // com.ypx.imagepicker.views.base.PickerControllerView
    public void refreshCompleteViewState(ArrayList<ImageItem> arrayList, BaseSelectConfig baseSelectConfig) {
        if (arrayList != null && arrayList.size() == 0) {
            this.mTvNext.setEnabled(false);
            this.mTvNext.setBackground(PCornerUtils.cornerDrawable(Color.parseColor("#50B0B0B0"), dp(30.0f)));
            this.mTvSelectNum.setVisibility(8);
        } else {
            this.mTvNext.setEnabled(true);
            this.mTvNext.setBackground(PCornerUtils.cornerDrawable(getThemeColor(), dp(30.0f)));
        }
    }
}
