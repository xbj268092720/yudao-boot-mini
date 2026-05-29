package com.dtf.face.ocr.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.ocr.ui.OCRUIUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;
import ocrverify.k;

/* loaded from: classes.dex */
public class OCRPhotoView extends k implements IDTOCRContentFragment.ICardPhotoView {
    public IDTOCRContentFragment.ICardPhotoView.IClickListener b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final Drawable f;
    public final Drawable g;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IDTOCRContentFragment.ICardPhotoView.IClickListener iClickListener = OCRPhotoView.this.b;
            if (iClickListener != null) {
                iClickListener.onCardClick();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IDTOCRContentFragment.ICardPhotoView.IClickListener iClickListener = OCRPhotoView.this.b;
            if (iClickListener != null) {
                iClickListener.onRequireClick();
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ View a;

        public c(OCRPhotoView oCRPhotoView, View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            layoutParams.height = (int) (this.a.getWidth() * 0.60655737f);
            this.a.setLayoutParams(layoutParams);
        }
    }

    public OCRPhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ImageView imageView = (ImageView) findViewById(R.id.ocr_take_photo_img_content);
        if (imageView != null) {
            imageView.setOnClickListener(new a());
        }
        TextView textView = (TextView) findViewById(R.id.ocr_take_photo_require_button);
        this.c = textView;
        if (textView != null) {
            textView.setOnClickListener(new b());
            textView.setTextColor(OCRCustomConfigUtil.getDocConfig().getTakeRequestColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_ocr_theme")));
        }
        TextView textView2 = (TextView) findViewById(R.id.ocr_take_photo_top_tips);
        this.d = textView2;
        if (textView2 != null) {
            textView2.setTextColor(OCRCustomConfigUtil.getDocConfig().getInfoTipsColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text));
        }
        TextView textView3 = (TextView) findViewById(R.id.ocr_take_photo_bottom_tips);
        this.e = textView3;
        if (textView3 != null) {
            textView3.setTextColor(OCRCustomConfigUtil.getDocConfig().getBottomTipsColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_gray_text));
        }
        View viewFindViewById = findViewById(R.id.ocr_take_photo_take_button);
        if (viewFindViewById != null) {
            OCRUIUtil.setViewDrawable(viewFindViewById, OCRCustomConfigUtil.getChooseEnterIconBitmap());
        }
        this.f = OCRCustomConfigUtil.getOCRFrontDefaultBitmap();
        this.g = OCRCustomConfigUtil.getOCRBackDefaultBitmap();
    }

    @Override // ocrverify.k
    public int getLayoutID() {
        return R.layout.dtf_ocr_section_layout_photo;
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.ICardPhotoView
    public void setCardPhoto(boolean z, Bitmap bitmap) {
        Drawable drawable;
        int i;
        View viewFindViewById = findViewById(R.id.ocr_take_photo_img_content);
        if (viewFindViewById != null) {
            if (bitmap == null) {
                if (z) {
                    drawable = this.f;
                    i = R.mipmap.dtf_ocr_idcard_front_default;
                } else {
                    drawable = this.g;
                    i = R.mipmap.dtf_ocr_idcad_back_default;
                }
                OCRUIUtil.setViewDrawable(viewFindViewById, drawable, i);
            } else if (viewFindViewById instanceof ImageView) {
                ((ImageView) viewFindViewById).setImageBitmap(bitmap);
            } else {
                viewFindViewById.setBackground(new BitmapDrawable(ToygerConfig.getInstance().getContext().getResources(), bitmap));
            }
            viewFindViewById.post(new c(this, viewFindViewById));
        }
        if (bitmap == null) {
            String docLanguageValue = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), z ? R.string.dtf_ocr_top_tips_front : R.string.dtf_ocr_top_tips_back, z ? "frontInfoTips" : "backInfoTips");
            String docLanguageValue2 = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), z ? R.string.dtf_ocr_bottom_tips_front : R.string.dtf_ocr_bottom_tips_back, z ? "frontInfoBottomTips" : "backInfoBottomTips");
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(docLanguageValue);
            }
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setText(docLanguageValue2);
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setText(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_take_requirements, "takeRequireTxt"));
            }
        }
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.ICardPhotoView
    public void setOnClickListener(IDTOCRContentFragment.ICardPhotoView.IClickListener iClickListener) {
        this.b = iClickListener;
    }
}
