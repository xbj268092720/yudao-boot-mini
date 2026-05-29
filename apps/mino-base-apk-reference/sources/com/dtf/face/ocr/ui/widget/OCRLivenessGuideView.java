package com.dtf.face.ocr.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.utils.MultiLangUtils;
import ocrverify.k;

/* loaded from: classes.dex */
public class OCRLivenessGuideView extends k {
    public OCRLivenessGuideView(Context context, AttributeSet attributeSet) {
        Bitmap livenessGuideImg;
        super(context, attributeSet);
        TextView textView = (TextView) findViewById(R.id.dtf_ocr_goto_liveness_title);
        if (textView != null) {
            textView.setText(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_face_name, "livenessTips"));
            textView.setTextColor(OCRCustomConfigUtil.getDocConfig().getLivenessTipsColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text));
        }
        TextView textView2 = (TextView) findViewById(R.id.dtf_ocr_goto_liveness_message);
        if (textView2 != null) {
            textView2.setText(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_take_photo_tips, "livenessMsg"));
            textView2.setTextColor(OCRCustomConfigUtil.getDocConfig().getLivenessMsgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_liveness_hint));
        }
        ImageView imageView = (ImageView) findViewById(R.id.iv_liveness_guide);
        if (imageView == null || (livenessGuideImg = OCRCustomConfigUtil.getLivenessGuideImg()) == null) {
            return;
        }
        imageView.setImageBitmap(livenessGuideImg);
    }

    @Override // ocrverify.k
    public int getLayoutID() {
        return R.layout.dtf_layout_liveness_guide;
    }
}
