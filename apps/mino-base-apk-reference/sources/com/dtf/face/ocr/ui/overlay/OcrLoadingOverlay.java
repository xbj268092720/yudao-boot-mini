package com.dtf.face.ocr.ui.overlay;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.utils.MultiLangUtils;

/* loaded from: classes.dex */
public class OcrLoadingOverlay extends FrameLayout {
    public OcrLoadingOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setClickable(true);
        LayoutInflater.from(context).inflate(R.layout.dtf_ocr_section_layout_loading, this);
        ImageView imageView = (ImageView) findViewById(R.id.img_ocr_loading);
        if (imageView != null) {
            Bitmap oCRLivenessLoadingBitmap = OCRCustomConfigUtil.getOCRLivenessLoadingBitmap();
            if (oCRLivenessLoadingBitmap == null) {
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                rotateAnimation.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                rotateAnimation.setRepeatCount(-1);
                rotateAnimation.setFillAfter(true);
                imageView.setAnimation(rotateAnimation);
            } else {
                imageView.setImageBitmap(oCRLivenessLoadingBitmap);
            }
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.fl_loading);
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(OCRCustomConfigUtil.getDocConfig().getLivenessLoadingBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text));
        }
        setLoadingText(MultiLangUtils.getDocLanguageValue(getContext(), R.string.dtf_ocr_idcard_identity_loading, "identityLoadingMsg"));
    }

    public void setLoadingText(String str) {
        TextView textView = (TextView) findViewById(R.id.ocr_loading_tips);
        if (textView != null) {
            textView.setText(str);
            textView.setTextColor(OCRCustomConfigUtil.getDocConfig().getLivenessLoadingMsgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_white));
        }
    }
}
