package com.dtf.face.nfc.ui.anim;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordService;
import com.dtf.face.nfc.R;
import com.dtf.face.nfc.ui.NFCCustomConfigUtil;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class NfcReadOperationView extends FrameLayout {
    private final SignViewGray graySignalView;
    private final ImageView ivCard;
    private final ImageView ivFinger;
    private final LinearLayout ivReadDialog;
    private final BaseSignalView ivSign1;
    private final BaseSignalView ivSign2;
    private final BaseSignalView ivSign3;
    private final TextView txtAnimCancel;
    private final TextView txtHintTime;
    private final TextView txtReadyToRead;
    private final View viewAnimBg;
    private final View viewGrayBg;

    public NfcReadOperationView(Context context, AttributeSet attrs) {
        super(context, attrs);
        LayoutInflater.from(context).inflate(R.layout.dtf_layout_anim_read_operation, this);
        this.ivSign1 = (BaseSignalView) findViewById(R.id.iv_sign_1);
        this.ivSign2 = (BaseSignalView) findViewById(R.id.iv_sign_2);
        this.ivSign3 = (BaseSignalView) findViewById(R.id.iv_sign_3);
        this.ivFinger = (ImageView) findViewById(R.id.iv_finger);
        this.viewAnimBg = findViewById(R.id.view_anim_read_bg);
        this.ivReadDialog = (LinearLayout) findViewById(R.id.iv_read_dialog);
        this.ivCard = (ImageView) findViewById(R.id.iv_card);
        this.txtHintTime = (TextView) findViewById(R.id.txt_hint_time);
        this.graySignalView = (SignViewGray) findViewById(R.id.iv_sign_gray);
        this.viewGrayBg = findViewById(R.id.view_gray_bg);
        this.txtReadyToRead = (TextView) findViewById(R.id.txt_ready_to_read);
        this.txtAnimCancel = (TextView) findViewById(R.id.txt_cancel);
        applyCustomUI();
        setAnimator();
    }

    private void applyCustomUI() {
        TextView textView = this.txtReadyToRead;
        if (textView != null) {
            textView.setText(MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "readDialogTitle", R.string.dtf_nfc_ready_to_scan));
        }
        TextView textView2 = this.txtAnimCancel;
        if (textView2 != null) {
            textView2.setText(MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "readDialogCancel", R.string.dtf_nfc_cancel));
        }
        ImageView imageView = this.ivFinger;
        if (imageView != null) {
            imageView.setImageDrawable(NFCCustomConfigUtil.getAnimFingerBitmap());
        }
        View view = this.viewAnimBg;
        if (view != null) {
            view.setBackground(NFCCustomConfigUtil.getReadingAnimBgBitmap());
        }
        LinearLayout linearLayout = this.ivReadDialog;
        if (linearLayout != null && (linearLayout.getBackground() instanceof GradientDrawable)) {
            float fDip2px = DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), 8.0f);
            float fDip2px2 = DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), 12.0f);
            DisplayUtil.setViewDrawableStyle(this.ivReadDialog, NFCCustomConfigUtil.getNFCConfig().getReadDialogBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_white), new float[]{fDip2px, fDip2px, fDip2px2, fDip2px2});
        }
        int iDip2px = DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), 15.0f);
        int iDip2px2 = DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), 5.0f);
        int phoneFrameColor = NFCCustomConfigUtil.getNFCConfig().getPhoneFrameColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_df);
        if (this.viewGrayBg != null) {
            float f = iDip2px;
            DisplayUtil.setViewDrawableStyle(this.viewGrayBg, NFCCustomConfigUtil.getNFCConfig().getPhoneBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_ab), new float[]{f, f, f, f}, iDip2px2, phoneFrameColor);
        }
        View viewFindViewById = findViewById(R.id.view_gray_frame);
        if (viewFindViewById != null) {
            float f2 = iDip2px;
            DisplayUtil.setViewDrawableStyle(viewFindViewById, getResources().getColor(R.color.dtf_nfc_transparent), new float[]{f2, f2, f2, f2}, iDip2px2, phoneFrameColor);
        }
        TextView textView3 = this.txtReadyToRead;
        if (textView3 != null) {
            textView3.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadDialogHintColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_333333));
        }
        TextView textView4 = this.txtHintTime;
        if (textView4 != null) {
            textView4.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadDialogHintColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_26));
        }
        TextView textView5 = this.txtAnimCancel;
        if (textView5 != null) {
            textView5.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadDialogBtnTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_333333));
            this.txtAnimCancel.setBackgroundColor(NFCCustomConfigUtil.getNFCConfig().getReadDialogBtnBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_0f));
        }
        Button button = (Button) findViewById(R.id.btn_anim_read);
        if (button != null) {
            button.setText(MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "beginRead", R.string.dtf_nfc_begin_read));
            button.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadBtnTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_white));
            Drawable background = button.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(NFCCustomConfigUtil.getNFCConfig().getReadBtnBgColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_color_nfc_main_color")));
            }
        }
    }

    public void setIsPassport(boolean isPassport) {
        ImageView imageView = this.ivCard;
        if (imageView != null) {
            if (isPassport) {
                imageView.setImageDrawable(NFCCustomConfigUtil.getAnimPassportPortBitmap());
            } else {
                imageView.setImageDrawable(NFCCustomConfigUtil.getAnimIDCardBitmap());
            }
        }
        if (this.txtHintTime != null) {
            String nFCLanguageValue = MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "readDialogHint", R.string.dtf_nfc_put_card_right_here);
            try {
                TextView textView = this.txtHintTime;
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(isPassport ? 10 : 3);
                textView.setText(String.format(nFCLanguageValue, objArr));
            } catch (Throwable th) {
                this.txtHintTime.setText(nFCLanguageValue);
                if (nFCLanguageValue.contains("$d")) {
                    RecordService.getInstance().recordException(th);
                }
            }
        }
    }

    private void setAnimator() {
        float f = -MobileUtil.dp2px(getContext(), 100.0f);
        startAnimator(ObjectAnimator.ofFloat(this.ivFinger, "alpha", 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f), ObjectAnimator.ofFloat(this.ivReadDialog, "alpha", 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f), ObjectAnimator.ofFloat(this.viewGrayBg, "alpha", 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f), ObjectAnimator.ofFloat(this.ivCard, "translationX", 0.0f, 0.0f, 0.0f, f, f, f, f, f), ObjectAnimator.ofFloat(this.ivCard, "translationY", 0.0f, 0.0f, 0.0f, 200.0f, 200.0f, 200.0f, 200.0f, 200.0f), ObjectAnimator.ofFloat(this.ivCard, "alpha", 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f), ObjectAnimator.ofFloat(this.ivSign1, "alpha", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f), ObjectAnimator.ofFloat(this.ivSign2, "alpha", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f), ObjectAnimator.ofFloat(this.ivSign3, "alpha", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f), ObjectAnimator.ofFloat(this.graySignalView, "alpha", 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f));
    }

    private void startAnimator(ObjectAnimator... objectAnimators) {
        for (ObjectAnimator objectAnimator : objectAnimators) {
            objectAnimator.setDuration(3000L);
            objectAnimator.setInterpolator(new LinearInterpolator());
            objectAnimator.setRepeatCount(-1);
            objectAnimator.start();
        }
    }
}
