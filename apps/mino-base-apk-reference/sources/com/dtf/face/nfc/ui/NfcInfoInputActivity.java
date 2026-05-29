package com.dtf.face.nfc.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.nfc.NfcAdapter;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordService;
import com.dtf.face.nfc.DTFNfcManager;
import com.dtf.face.nfc.NFCConst;
import com.dtf.face.nfc.R;
import com.dtf.face.nfc.ui.dialog.DatePickerDialog;
import com.dtf.face.ui.FaceBaseActivity;
import com.dtf.face.ui.overlay.CommAlertOverlay;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;
import com.dtf.face.utils.StringUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes.dex */
public class NfcInfoInputActivity extends FaceBaseActivity implements View.OnClickListener, TextWatcher {
    private Button btnNextStep;
    private CommAlertOverlay commAlertOverlay;
    private DatePickerDialog datePickerDialog;
    private LinearLayout llBirthday;
    private LinearLayout llValidity;
    NfcAdapter mNfcAdapter;
    private TextView txtBirthday;
    private EditText txtPassportNum;
    private TextView txtValidity;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ToygerConfig.getInstance().setFlowCode("nfcPassportInput");
        setContentView(R.layout.dtf_activity_nfc_input);
        applyCustomUI();
        fixImmersiveStyle();
        setViewClickListener(getNextStepBtn(), getBirthdayLayout(), getValidityLayout(), findViewById(R.id.close_nfc_btn));
        getTxtPassportNum().addTextChangedListener(this);
        RecordService.getInstance().recordEvent(2, "NfcInfoInputActivityOnCreate", new String[0]);
    }

    private void applyCustomUI() {
        TextView textView = (TextView) findViewById(R.id.txt_nfc_input_title);
        if (textView != null) {
            textView.setText(MultiLangUtils.getNFCLanguageValue(this, "configTitle", R.string.dtf_nfc_read_title));
            textView.setTextColor(NFCCustomConfigUtil.getNFCConfig().getConfigTitleColor(this, R.color.dtf_nfc_26));
        }
        TextView textView2 = (TextView) findViewById(R.id.txt_card_no);
        if (textView2 != null) {
            textView2.setText(MultiLangUtils.getNFCLanguageValue(this, "cardNo", R.string.dtf_nfc_card_no));
            textView2.setTextColor(NFCCustomConfigUtil.getNFCConfig().getPassportNoColor(this, R.color.dtf_nfc_333333));
        }
        TextView textView3 = (TextView) findViewById(R.id.txt_birthday_label);
        if (textView3 != null) {
            textView3.setText(MultiLangUtils.getNFCLanguageValue(this, "birthday", R.string.dtf_nfc_birthday));
            textView3.setTextColor(NFCCustomConfigUtil.getNFCConfig().getBirthdayColor(this, R.color.dtf_nfc_333333));
        }
        TextView textView4 = (TextView) findViewById(R.id.txt_valid_date_label);
        if (textView4 != null) {
            textView4.setText(MultiLangUtils.getNFCLanguageValue(this, "validity", R.string.dtf_nfc_validity));
            textView4.setTextColor(NFCCustomConfigUtil.getNFCConfig().getValidityColor(this, R.color.dtf_nfc_333333));
        }
        EditText txtPassportNum = getTxtPassportNum();
        this.txtPassportNum = txtPassportNum;
        if (txtPassportNum != null) {
            txtPassportNum.setHint(MultiLangUtils.getNFCLanguageValue(this, "cardNoHint", R.string.dtf_nfc_card_no_hint));
            this.txtPassportNum.setTextColor(NFCCustomConfigUtil.getNFCConfig().getPassportNoValueColor(this, R.color.dtf_nfc_333333));
            this.txtPassportNum.setHintTextColor(NFCCustomConfigUtil.getNFCConfig().getPassportHintColor(this, R.color.dtf_nfc_999999));
        }
        TextView birthday = getBirthday();
        this.txtBirthday = birthday;
        if (birthday != null) {
            birthday.setHint(MultiLangUtils.getNFCLanguageValue(this, "chooseBirthdayHint", R.string.dtf_nfc_choose_hint));
            this.txtBirthday.setTextColor(NFCCustomConfigUtil.getNFCConfig().getBirthdayValueColor(this, R.color.dtf_nfc_333333));
            this.txtBirthday.setHintTextColor(NFCCustomConfigUtil.getNFCConfig().getBirthdayHintColor(this, R.color.dtf_nfc_999999));
        }
        TextView validity = getValidity();
        this.txtValidity = validity;
        if (validity != null) {
            validity.setHint(MultiLangUtils.getNFCLanguageValue(this, "chooseValidityHint", R.string.dtf_nfc_choose_hint));
            this.txtValidity.setTextColor(NFCCustomConfigUtil.getNFCConfig().getValidityValueColor(this, R.color.dtf_nfc_333333));
            this.txtValidity.setHintTextColor(NFCCustomConfigUtil.getNFCConfig().getValidityHintColor(this, R.color.dtf_nfc_999999));
        }
        Drawable chooseIconBitmap = NFCCustomConfigUtil.getChooseIconBitmap();
        ImageView imageView = (ImageView) findViewById(R.id.iv_choose_birthday);
        if (imageView != null) {
            imageView.setImageDrawable(chooseIconBitmap);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_choose_validity);
        if (imageView2 != null) {
            imageView2.setImageDrawable(chooseIconBitmap);
        }
        Button nextStepBtn = getNextStepBtn();
        this.btnNextStep = nextStepBtn;
        if (nextStepBtn != null) {
            setButtonEnable(nextStepBtn, false);
            this.btnNextStep.setText(MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "nextStep", R.string.dtf_nfc_next_step));
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.iv_back);
        if (imageView3 != null) {
            imageView3.setImageDrawable(NFCCustomConfigUtil.getConfigExitBitmap());
        }
    }

    private CommAlertOverlay getCommAlertOverlay() {
        if (this.commAlertOverlay == null) {
            this.commAlertOverlay = (CommAlertOverlay) findViewById(R.id.message_box_overlay);
        }
        return this.commAlertOverlay;
    }

    private void setButtonEnable(Button button, boolean enable) {
        if (button != null) {
            button.setEnabled(enable);
            Drawable background = button.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(enable ? NFCCustomConfigUtil.getNFCConfig().getNextBtnEnableBgColor(this, ResourceUtil.getResourceID("dtf_color_nfc_main_color")) : NFCCustomConfigUtil.getNFCConfig().getNextBtnDisableBgColor(this, R.color.dtf_nfc_D8));
            }
            button.setEnabled(enable);
            button.setTextColor(enable ? NFCCustomConfigUtil.getNFCConfig().getNextBtnEnableTxtColor(this, R.color.dtf_nfc_color_white) : NFCCustomConfigUtil.getNFCConfig().getNextBtnDisableTxtColor(this, R.color.dtf_nfc_color_white));
        }
    }

    private void setViewClickListener(View... views) {
        for (View view : views) {
            if (view != null) {
                view.setOnClickListener(this);
            }
        }
    }

    public String getTrimText(TextView textView) {
        return textView == null ? "" : textView.getText().toString().trim();
    }

    public boolean isEmpty(String str) {
        return str == null || str.equals("");
    }

    private EditText getTxtPassportNum() {
        if (this.txtPassportNum == null) {
            this.txtPassportNum = (EditText) findViewById(R.id.txt_passport_num);
        }
        return this.txtPassportNum;
    }

    private DatePickerDialog getDatePickerDialog(boolean isBirthDayPicker) {
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, isBirthDayPicker);
        this.datePickerDialog = datePickerDialog;
        return datePickerDialog;
    }

    private LinearLayout getBirthdayLayout() {
        if (this.llBirthday == null) {
            this.llBirthday = (LinearLayout) findViewById(R.id.ll_birthday);
        }
        return this.llBirthday;
    }

    private LinearLayout getValidityLayout() {
        if (this.llValidity == null) {
            this.llValidity = (LinearLayout) findViewById(R.id.ll_validity);
        }
        return this.llValidity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getBirthday() {
        if (this.txtBirthday == null) {
            this.txtBirthday = (TextView) findViewById(R.id.txt_birthday);
        }
        return this.txtBirthday;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getValidity() {
        if (this.txtValidity == null) {
            this.txtValidity = (TextView) findViewById(R.id.txt_valid_date);
        }
        return this.txtValidity;
    }

    private Button getNextStepBtn() {
        if (this.btnNextStep == null) {
            this.btnNextStep = (Button) findViewById(R.id.nfc_next_button);
        }
        return this.btnNextStep;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDateTextview(TextView tv) {
        DatePickerDialog datePickerDialog = this.datePickerDialog;
        if (datePickerDialog == null || tv == null) {
            return;
        }
        if (!StringUtil.isNullorEmpty(datePickerDialog.getSelectedDateString())) {
            tv.setText(this.datePickerDialog.getSelectedDateString());
        }
        checkParams();
    }

    public void checkParams() {
        setButtonEnable(getNextStepBtn(), (isEmpty(getTxtPassportNum().getText().toString().trim()) || isEmpty(getBirthday().getText().toString().trim()) || isEmpty(getValidity().getText().toString().trim())) ? false : true);
    }

    public void showDatePickerDialog(final boolean isBirthDayPiker) {
        DatePickerDialog datePickerDialog = getDatePickerDialog(isBirthDayPiker);
        this.datePickerDialog = datePickerDialog;
        if (datePickerDialog != null) {
            this.datePickerDialog.setDetaultDate((isBirthDayPiker ? getBirthday() : getValidity()).getText().toString());
            this.datePickerDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.dtf.face.nfc.ui.NfcInfoInputActivity.1
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialog) {
                    NfcInfoInputActivity nfcInfoInputActivity = NfcInfoInputActivity.this;
                    nfcInfoInputActivity.updateDateTextview(isBirthDayPiker ? nfcInfoInputActivity.getBirthday() : nfcInfoInputActivity.getValidity());
                }
            });
            this.datePickerDialog.show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.ll_validity) {
            showDatePickerDialog(false);
            return;
        }
        if (id == R.id.ll_birthday) {
            showDatePickerDialog(true);
            return;
        }
        if (id == R.id.nfc_next_button) {
            if (!validityCheck()) {
                CommAlertOverlay commAlertOverlay = getCommAlertOverlay();
                this.commAlertOverlay = commAlertOverlay;
                if (commAlertOverlay != null) {
                    commAlertOverlay.setButtonType(false);
                    this.commAlertOverlay.setTitleColor(NFCCustomConfigUtil.getNFCConfig().getDialogConfigErrTitleColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_title_color));
                    this.commAlertOverlay.setMessageColor(NFCCustomConfigUtil.getNFCConfig().getDialogConfigErrMsgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_msg_color));
                    this.commAlertOverlay.setConfirmColor(NFCCustomConfigUtil.getNFCConfig().getDialogConfigErrConfirmColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_confirm_color));
                    this.commAlertOverlay.setTitleText(MultiLangUtils.getNFCLanguageValue(this, "dialogConfigErrTitle", R.string.dtf_nfc_notice));
                    this.commAlertOverlay.setMessageText(MultiLangUtils.getNFCLanguageValue(this, "dialogConfigErrMsg", R.string.dtf_nfc_input_invalidity_err));
                    this.commAlertOverlay.setConfirmText(MultiLangUtils.getNFCLanguageValue(this, "dialogConfigErrConfirm", R.string.dtf_nfc_sure));
                    this.commAlertOverlay.setCommAlertOverlayListener(new CommAlertOverlay.CommAlertOverlayListener() { // from class: com.dtf.face.nfc.ui.NfcInfoInputActivity.2
                        @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
                        public void onCancel() {
                            NfcInfoInputActivity.this.commAlertOverlay.setVisibility(4);
                        }

                        @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
                        public void onConfirm() {
                            NfcInfoInputActivity.this.commAlertOverlay.setVisibility(4);
                        }
                    });
                    this.commAlertOverlay.setVisibility(0);
                    return;
                }
                return;
            }
            Intent intent = new Intent(this, (Class<?>) NfcReadActivity.class);
            intent.putExtra(NFCConst.INTENT_PARAM_KEY_PASSPORTNUM, getTrimText(getTxtPassportNum()));
            intent.putExtra(NFCConst.INTENT_PARAM_KEY_BIRTHDAY, getTrimText(getBirthday()).replace("-", "").substring(2));
            intent.putExtra(NFCConst.INTENT_PARAM_KEY_VALIDITY, getTrimText(getValidity()).replace("-", "").substring(2));
            intent.putExtra(NFCConst.INTENT_PARAM_KEY_DOCTYPE, NFCConst.DOC_TYPE_PASSPORT);
            startActivityForResult(intent, 0);
            return;
        }
        if (id == R.id.close_nfc_btn) {
            sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_USER_BACK);
            finish();
        }
    }

    public boolean validityCheck() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            if (simpleDateFormat.parse(getBirthday().getText().toString()).compareTo(simpleDateFormat.parse(getValidity().getText().toString())) < 0) {
                return true;
            }
            RecordService.getInstance().recordEvent(2, "Validity is wrong", new String[0]);
            return false;
        } catch (ParseException unused) {
            return true;
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        checkParams();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            finish();
        }
    }

    private void sendErrorCode(String errCode) {
        NFCCustomConfigUtil.getInstance().release();
        ToygerConfig.getInstance().exitFlowVerify(errCode, "");
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_USER_BACK);
        RecordService.getInstance().recordEvent(2, "UserActivelyExits", new String[0]);
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.mNfcAdapter = DTFNfcManager.enableReaderMode(this, null);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        DTFNfcManager.disableReaderMode(this, this.mNfcAdapter);
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        RecordService.getInstance().recordEvent(2, "NfcInfoInputActivityOnDestroy", new String[0]);
    }

    protected void fixImmersiveStyle() {
        View viewFindViewById = findViewById(R.id.dtf_nfc_immersive);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = DisplayUtil.getStatusBarHeightPx(this);
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }
}
