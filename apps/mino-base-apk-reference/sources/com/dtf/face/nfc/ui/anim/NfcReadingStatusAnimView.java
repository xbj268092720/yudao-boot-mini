package com.dtf.face.nfc.ui.anim;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.dtf.face.nfc.R;
import com.dtf.face.nfc.ui.NFCCustomConfigUtil;

/* loaded from: classes.dex */
public class NfcReadingStatusAnimView extends FrameLayout {
    public NfcReadingStatusAnimView(Context context, AttributeSet attrs) {
        super(context, attrs);
        LayoutInflater.from(context).inflate(R.layout.dtf_layout_anim_reading, this);
        ImageView imageView = (ImageView) findViewById(R.id.iv_anim_bg);
        if (imageView != null) {
            imageView.setBackground(NFCCustomConfigUtil.getReadingAnimBgBitmap());
        }
        BaseSignalView baseSignalView = (BaseSignalView) findViewById(R.id.iv_sign_1);
        BaseSignalView baseSignalView2 = (BaseSignalView) findViewById(R.id.iv_sign_2);
        BaseSignalView baseSignalView3 = (BaseSignalView) findViewById(R.id.iv_sign_3);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(baseSignalView, "alpha", 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f);
        startAnimator(ObjectAnimator.ofFloat(baseSignalView3, "alpha", 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f), ObjectAnimator.ofFloat(baseSignalView2, "alpha", 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f), objectAnimatorOfFloat);
    }

    private void startAnimator(ObjectAnimator... objectAnimators) {
        for (ObjectAnimator objectAnimator : objectAnimators) {
            objectAnimator.setDuration(1000L);
            objectAnimator.setInterpolator(new LinearInterpolator());
            objectAnimator.setRepeatCount(-1);
            objectAnimator.start();
        }
    }
}
