package com.dtf.face.nfc.ui.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.nfc.R;
import com.dtf.face.nfc.ui.NFCCustomConfigUtil;
import com.dtf.face.nfc.ui.NfcReadActivity;
import com.dtf.face.nfc.ui.anim.NfcReadingStatusAnimView;
import com.dtf.face.utils.MultiLangUtils;

/* loaded from: classes.dex */
public class NfcReadStatusDialog extends FrameLayout {
    private Button btnCancel;
    private int countDowntime;
    private ImageView ivReadStatus;
    private NfcReadActivity mActivity;
    private NfcReadingStatusAnimView nfcReadingStatusAnimView;
    private TextView txtResult;
    private TextView txtSecondCount;
    private TextView txtTitle;

    public NfcReadStatusDialog(Context context, AttributeSet animatorSet) {
        super(context, animatorSet);
        LayoutInflater.from(context).inflate(R.layout.dtf_dialog_nfc_read, this);
    }

    public void init(NfcReadActivity nfcReadActivity, int countDowntime) {
        this.mActivity = nfcReadActivity;
        this.countDowntime = countDowntime;
        applyCustomUI();
        Button button = this.btnCancel;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.nfc.ui.dialog.NfcReadStatusDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (NfcReadStatusDialog.this.mActivity != null) {
                        NfcReadStatusDialog.this.mActivity.readCancel();
                    }
                    NfcReadStatusDialog.this.setVisibility(4);
                }
            });
        }
    }

    private void applyCustomUI() {
        View viewFindViewById = findViewById(R.id.rl_dialog);
        if (viewFindViewById != null) {
            float fDip2px = DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), 8.0f);
            DisplayUtil.setViewDrawableStyle(viewFindViewById, NFCCustomConfigUtil.getNFCConfig().getReadDialogBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_white), new float[]{fDip2px, fDip2px, 0.0f, 0.0f});
        }
        TextView textView = (TextView) findViewById(R.id.txt_title);
        if (textView != null) {
            textView.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadDialogTitleColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_333333));
            textView.setText(MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "readDialogTitle", R.string.dtf_nfc_ready_to_scan));
        }
        Button cancelBtn = getCancelBtn();
        this.btnCancel = cancelBtn;
        if (cancelBtn != null) {
            cancelBtn.setText(MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "readDialogCancel", R.string.dtf_nfc_cancel));
            this.btnCancel.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadDialogBtnTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_333333));
            this.btnCancel.setBackgroundColor(NFCCustomConfigUtil.getNFCConfig().getReadDialogBtnBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_0f));
        }
    }

    private NfcReadingStatusAnimView getNfcReadingStatusAnimView() {
        if (this.nfcReadingStatusAnimView == null) {
            this.nfcReadingStatusAnimView = (NfcReadingStatusAnimView) findViewById(R.id.view_anim);
        }
        return this.nfcReadingStatusAnimView;
    }

    private void setReadStatusImg(Drawable drawable) {
        ImageView readStatusImg = getReadStatusImg();
        this.ivReadStatus = readStatusImg;
        if (readStatusImg != null) {
            readStatusImg.setImageDrawable(drawable);
        }
    }

    private ImageView getReadStatusImg() {
        if (this.ivReadStatus == null) {
            this.ivReadStatus = (ImageView) findViewById(R.id.iv_read_status);
        }
        return this.ivReadStatus;
    }

    private TextView getTitle() {
        if (this.txtTitle == null) {
            this.txtTitle = (TextView) findViewById(R.id.txt_title);
        }
        return this.txtTitle;
    }

    private Button getCancelBtn() {
        if (this.btnCancel == null) {
            this.btnCancel = (Button) findViewById(R.id.btn_cancel);
        }
        return this.btnCancel;
    }

    private TextView getSecondCount() {
        if (this.txtSecondCount == null) {
            this.txtSecondCount = (TextView) findViewById(R.id.txt_time_count);
        }
        return this.txtSecondCount;
    }

    private TextView getReadResult() {
        if (this.txtResult == null) {
            this.txtResult = (TextView) findViewById(R.id.txt_read_result);
        }
        return this.txtResult;
    }

    private void setTextViewText(TextView textView, String txt, int txtColor) {
        if (textView != null) {
            textView.setText(txt);
            textView.setTextColor(txtColor);
        }
    }

    public void setViewVisibility(View view, int visibility) {
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public void setDialogStatus(int status) {
        setDialogStatus(status, "");
    }

    public void setDialogStatus(int status, String errMsg) {
        String nFCLanguageValue;
        if (status < 2) {
            TextView secondCount = getSecondCount();
            if (status == 1) {
                nFCLanguageValue = MultiLangUtils.getNFCLanguageValue(this.mActivity, "readDialogReadingHint", R.string.dtf_nfc_reading_do_not_move);
            } else {
                nFCLanguageValue = String.format(MultiLangUtils.getNFCLanguageValue(this.mActivity, "readDialogHint", R.string.dtf_nfc_put_card_right_here), Integer.valueOf(this.countDowntime));
            }
            setTextViewText(secondCount, nFCLanguageValue, NFCCustomConfigUtil.getNFCConfig().getReadDialogReadingMsgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_333333));
        } else if (status == 2) {
            setReadStatusImg(NFCCustomConfigUtil.getReadDialogSuccessIconBitmap());
            setTextViewText(getReadResult(), MultiLangUtils.getNFCLanguageValue(this.mActivity, "readDialogSuccess", R.string.dtf_nfc_read_success), NFCCustomConfigUtil.getNFCConfig().getReadDialogSuccessMsgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_333333));
        } else {
            setReadStatusImg(NFCCustomConfigUtil.getReadDialogErrIconBitmap());
            setTextViewText(getReadResult(), errMsg, NFCCustomConfigUtil.getNFCConfig().getReadDialogMsgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_333333));
        }
        boolean z = status < 2;
        setViewVisibility(getCancelBtn(), z ? 0 : 4);
        setViewVisibility(getSecondCount(), z ? 0 : 4);
        setViewVisibility(getReadResult(), z ? 4 : 0);
        setViewVisibility(getTitle(), z ? 0 : 4);
        setViewVisibility(getNfcReadingStatusAnimView(), z ? 0 : 4);
        setViewVisibility(getReadStatusImg(), z ? 4 : 0);
    }
}
