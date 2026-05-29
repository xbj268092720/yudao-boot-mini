package com.dtf.face.ocr.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.ocr.ui.OCRUIUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;
import ocrverify.k;

/* loaded from: classes.dex */
public class OCRInfoView extends k implements IDTOCRContentFragment.IInfoView {
    public final View.OnClickListener b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = (EditText) OCRInfoView.this.findViewById(view.getId() == R.id.iv_clean_name ? R.id.ocr_identity_info_name : view.getId() == R.id.iv_clean_no ? R.id.ocr_identity_info_idcard : -1);
            if (editText != null) {
                editText.setText("");
            }
        }
    }

    public OCRInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        this.b = aVar;
        TextView textView = (TextView) findViewById(R.id.dtf_ocr_idcard_name_title);
        if (textView != null) {
            textView.setText(MultiLangUtils.getDocLanguageValue(context, R.string.dtf_ocr_idcard_info_certname, "certNameTitle"));
            textView.setTextColor(OCRCustomConfigUtil.getDocConfig().getInfoCertNameColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text));
        }
        TextView textView2 = (TextView) findViewById(R.id.dtf_ocr_idcard_number_title);
        if (textView2 != null) {
            textView2.setText(MultiLangUtils.getDocLanguageValue(context, R.string.dtf_ocr_idcard_info_certno, "certNoTitle"));
            textView2.setTextColor(OCRCustomConfigUtil.getDocConfig().getInfoCertNoColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text));
        }
        TextView textView3 = (TextView) findViewById(R.id.dtf_ocr_identity_recheck_tip);
        if (textView3 != null) {
            textView3.setText(MultiLangUtils.getDocLanguageValue(context, R.string.dtf_ocr_idcard_info_confirm, "resultCheckTips"));
            textView3.setTextColor(OCRCustomConfigUtil.getDocConfig().getInfoNoticeTxtColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_ocr_theme")));
        }
        Drawable oCRInfoCleanIcon = OCRCustomConfigUtil.getOCRInfoCleanIcon();
        View viewFindViewById = findViewById(R.id.iv_clean_name);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(aVar);
            if (oCRInfoCleanIcon != null) {
                OCRUIUtil.setViewDrawable(viewFindViewById, oCRInfoCleanIcon);
            }
        }
        ImageView imageView = (ImageView) findViewById(R.id.iv_clean_no);
        if (imageView != null) {
            imageView.setOnClickListener(aVar);
            OCRUIUtil.setViewDrawable(imageView, oCRInfoCleanIcon);
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_notice_container);
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(OCRCustomConfigUtil.getDocConfig().getInfoNoticeBgColor(ToygerConfig.getInstance().getContext(), "dtf_ocr_notice_bg"));
        }
        View viewFindViewById2 = findViewById(R.id.iv_notice_icon);
        if (viewFindViewById2 != null) {
            Drawable oCRInfoNoticeIcon = OCRCustomConfigUtil.getOCRInfoNoticeIcon();
            if (oCRInfoNoticeIcon == null) {
                viewFindViewById2.setBackgroundResource(ResourceUtil.getResourceID("dtf_ocr_icon_notice"));
            } else {
                OCRUIUtil.setViewDrawable(viewFindViewById2, oCRInfoNoticeIcon);
            }
        }
        EditText editText = (EditText) findViewById(R.id.ocr_identity_info_name);
        if (editText != null) {
            editText.setTextColor(OCRCustomConfigUtil.getDocConfig().getResultCertNameColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text));
            editText.setHintTextColor(OCRCustomConfigUtil.getDocConfig().getInfoHintColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_result_hint));
            editText.setHint(MultiLangUtils.getDocLanguageValue(context, R.string.dtf_ocr_info_name_hint, "certNameHint"));
        }
        EditText editText2 = (EditText) findViewById(R.id.ocr_identity_info_idcard);
        if (editText2 != null) {
            editText2.setTextColor(OCRCustomConfigUtil.getDocConfig().getResultCertNoColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text));
            editText2.setHintTextColor(OCRCustomConfigUtil.getDocConfig().getInfoHintColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_result_hint));
            editText2.setHint(MultiLangUtils.getDocLanguageValue(context, R.string.dtf_ocr_info_no_hint, "certNoHint"));
        }
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.IInfoView
    public OCRInfo getInfo() {
        OCRInfo oCRInfo = new OCRInfo();
        TextView textView = (TextView) findViewById(R.id.ocr_identity_info_name);
        if (textView != null) {
            oCRInfo.certName = textView.getText().toString();
        }
        TextView textView2 = (TextView) findViewById(R.id.ocr_identity_info_idcard);
        if (textView2 != null) {
            oCRInfo.certNo = textView2.getText().toString();
        }
        return oCRInfo;
    }

    @Override // ocrverify.k
    public int getLayoutID() {
        return R.layout.dtf_ocr_section_layout_idcard_infos;
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.IInfoView
    public void setInfo(String str, String str2) {
        TextView textView = (TextView) findViewById(R.id.ocr_identity_info_name);
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) findViewById(R.id.ocr_identity_info_idcard);
        if (textView2 != null) {
            textView2.setText(str2);
        }
    }
}
