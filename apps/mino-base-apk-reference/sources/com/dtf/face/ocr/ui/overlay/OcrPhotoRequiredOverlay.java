package com.dtf.face.ocr.ui.overlay;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.ui.custom.DocConfig;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class OcrPhotoRequiredOverlay extends FrameLayout {
    public IDTUICallBack.MessageBoxCallBack a;
    public final ImageView b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OcrPhotoRequiredOverlay.this.setVisibility(4);
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ IDTUICallBack.MessageBoxCallBack a;

        public b(IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
            this.a = messageBoxCallBack;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a != null) {
                OcrPhotoRequiredOverlay.this.setVisibility(4);
                this.a.onOK();
            }
        }
    }

    public OcrPhotoRequiredOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setClickable(true);
        LayoutInflater.from(context).inflate(getLayoutId(), this);
        ImageView imageView = (ImageView) findViewById(R.id.ocr_identity_error_page_close);
        this.b = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new a());
        }
    }

    public void a(boolean z, String str) {
        Context context;
        int i;
        String str2;
        if (!z) {
            a(false, MultiLangUtils.getDocLanguageValue(getContext(), R.string.dtf_ocr_take_requirements, "takeRequireTitle"), "", "", "", this.a);
            return;
        }
        String docLanguageValue = MultiLangUtils.getDocLanguageValue(getContext(), R.string.dtf_ocr_idcard_identity_error, "dialogIdentityFailTitle");
        String docLanguageValue2 = MultiLangUtils.getDocLanguageValue(getContext(), R.string.dtf_ocr_idcard_photo_unsatisfied, "dialogIdentityFailRequireTitle");
        String docLanguageValue3 = MultiLangUtils.getDocLanguageValue(getContext(), R.string.dtf_ocr_idcard_photo_unsatisfied_tips, "dialogIdentityFailRequireMsg");
        if (OCRConst.SOURCE_CAMERA.equals(str)) {
            context = getContext();
            i = R.string.dtf_ocr_idcard_re_take_photo;
            str2 = "dialogIdentityFailRetry";
        } else {
            context = getContext();
            i = R.string.dtf_ocr_idcard_re_upload;
            str2 = "dialogIdentityFailReUpload";
        }
        a(true, docLanguageValue, docLanguageValue2, docLanguageValue3, MultiLangUtils.getDocLanguageValue(context, i, str2), this.a);
    }

    public void a(boolean z, String str, String str2, String str3, String str4, IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
        ImageView imageView = (ImageView) findViewById(R.id.img_ocr_identity_take_photo_require);
        if (imageView != null) {
            Bitmap oCRIdentifyFailImgBitmap = z ? OCRCustomConfigUtil.getOCRIdentifyFailImgBitmap() : OCRCustomConfigUtil.getOCRRequireImgBitmap();
            if (oCRIdentifyFailImgBitmap != null) {
                imageView.setImageBitmap(oCRIdentifyFailImgBitmap);
            } else {
                imageView.setImageResource(MultiLangUtils.needChinese() ? R.mipmap.dtf_ocr_take_photo_require : R.mipmap.dtf_ocr_take_photo_require_en);
            }
        }
        if (this.b != null) {
            Bitmap oCRIdentifyFailCloseIcon = z ? OCRCustomConfigUtil.getOCRIdentifyFailCloseIcon() : OCRCustomConfigUtil.getOCRRequireCloseIcon();
            if (oCRIdentifyFailCloseIcon != null) {
                this.b.setImageBitmap(oCRIdentifyFailCloseIcon);
            }
        }
        TextView textView = (TextView) findViewById(R.id.dtf_ocr_identity_error_title);
        if (textView != null) {
            textView.setText(str);
            DocConfig docConfig = OCRCustomConfigUtil.getDocConfig();
            Context context = ToygerConfig.getInstance().getContext();
            int i = R.color.dtf_ocr_black_text;
            textView.setTextColor(z ? docConfig.getDialogIdentifyFailTitleColor(context, i) : docConfig.getTakeRequestTitleColor(context, i));
        }
        View viewFindViewById = findViewById(R.id.ll_identify_err);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
        if (z) {
            TextView textView2 = (TextView) findViewById(R.id.dtf_ocr_identity_error_request_title);
            if (textView2 != null) {
                textView2.setText(str2);
                textView2.setTextColor(OCRCustomConfigUtil.getDocConfig().getDialogIdentifyFailTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text));
            }
            TextView textView3 = (TextView) findViewById(R.id.dtf_ocr_identity_error_request_tips);
            if (textView3 != null) {
                textView3.setText(str3);
                textView3.setTextColor(OCRCustomConfigUtil.getDocConfig().getDialogIdentifyFailHintColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_gray_text));
            }
            TextView textView4 = (TextView) findViewById(R.id.ocr_identity_error_retry);
            if (textView4 != null) {
                textView4.setText(str4);
                textView4.setTextColor(ResourceUtil.getResourceID("dtf_ocr_theme"));
                textView4.setTextColor(OCRCustomConfigUtil.getDocConfig().getDialogIdentifyFailConfirmColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_ocr_theme")));
                textView4.setOnClickListener(new b(messageBoxCallBack));
            }
        }
    }

    public int getLayoutId() {
        return R.layout.dtf_ocr_section_layout_photo_required;
    }

    public void setOnClickListener(IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
        this.a = messageBoxCallBack;
    }
}
