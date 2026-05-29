package com.dtf.face.ocr.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.utils.MultiLangUtils;

/* loaded from: classes.dex */
public class PhotoSourceChooseOverlay extends FrameLayout implements IDTOCRContentFragment.IPhotoSourceChooseView {
    public IDTOCRContentFragment.IPhotoSourceChooseView.PhotoSourceChooseClickListener a;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoSourceChooseOverlay.this.setVisibility(8);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IDTOCRContentFragment.IPhotoSourceChooseView.PhotoSourceChooseClickListener photoSourceChooseClickListener = PhotoSourceChooseOverlay.this.a;
            if (photoSourceChooseClickListener != null) {
                photoSourceChooseClickListener.onTakePhotoClick();
                PhotoSourceChooseOverlay.this.setVisibility(8);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IDTOCRContentFragment.IPhotoSourceChooseView.PhotoSourceChooseClickListener photoSourceChooseClickListener = PhotoSourceChooseOverlay.this.a;
            if (photoSourceChooseClickListener != null) {
                photoSourceChooseClickListener.onChoosePhotoFromAlbum();
                PhotoSourceChooseOverlay.this.setVisibility(8);
            }
        }
    }

    public PhotoSourceChooseOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = null;
        setClickable(true);
        LayoutInflater.from(context).inflate(R.layout.dtf_layout_ocr_photo_source_choose, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_container);
        if (linearLayout != null) {
            float fDip2px = DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), 8.0f);
            DisplayUtil.setViewDrawableStyle(linearLayout, OCRCustomConfigUtil.getDocConfig().getOcrActionSheetMaskColor(context, R.color.dtf_ocr_white), new float[]{fDip2px, fDip2px, 0.0f, 0.0f});
        }
        TextView textView = (TextView) findViewById(R.id.txt_cancel);
        if (textView != null) {
            textView.setText(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_photo_source_choose_cancel, "chooseCancel"));
            textView.setTextColor(OCRCustomConfigUtil.getDocConfig().getChooseCancelColor(context, R.color.dtf_ocr_choose_photo_source_cancel_txt));
            textView.setOnClickListener(new a());
        }
        TextView textView2 = (TextView) findViewById(R.id.txt_take_photo);
        if (textView2 != null) {
            textView2.setText(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_take_photo, "chooseTakePhoto"));
            textView2.setTextColor(OCRCustomConfigUtil.getDocConfig().getChooseTakePhotoColor(context, R.color.dtf_ocr_choose_photo_source_txt));
            textView2.setOnClickListener(new b());
        }
        TextView textView3 = (TextView) findViewById(R.id.txt_choose_photo);
        if (textView3 != null) {
            textView3.setText(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_choose_photo_from_album, "chooseFromAlbum"));
            textView3.setTextColor(OCRCustomConfigUtil.getDocConfig().getChooseFromAlbumColor(context, R.color.dtf_ocr_choose_photo_source_txt));
            textView3.setOnClickListener(new c());
        }
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.IPhotoSourceChooseView
    public void setPhotoSourceChooseClickListener(IDTOCRContentFragment.IPhotoSourceChooseView.PhotoSourceChooseClickListener photoSourceChooseClickListener) {
        this.a = photoSourceChooseClickListener;
    }
}
