package com.dtf.face.nfc.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTFacade;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.config.AndroidDocConfig;
import com.dtf.face.config.Coll;
import com.dtf.face.config.IConstValues;
import com.dtf.face.log.MemoryService;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.BizRequestProxy;
import com.dtf.face.network.callback.ZimValidateCallback;
import com.dtf.face.network.model.NfcInfo;
import com.dtf.face.network.request.ValidateParams;
import com.dtf.face.nfc.DTFNfcManager;
import com.dtf.face.nfc.MurmurHash3;
import com.dtf.face.nfc.NFCConst;
import com.dtf.face.nfc.R;
import com.dtf.face.nfc.factory.VIVO;
import com.dtf.face.nfc.network.NFCPackRequest;
import com.dtf.face.nfc.ui.anim.NfcReadOperationView;
import com.dtf.face.nfc.ui.dialog.NfcReadStatusDialog;
import com.dtf.face.nfc.ui.widget.DtfCenteredImageSpan;
import com.dtf.face.ui.FaceBaseActivity;
import com.dtf.face.ui.ZimActivityLifeCircle;
import com.dtf.face.ui.overlay.CommAlertOverlay;
import com.dtf.face.ui.widget.ToygerWebView;
import com.dtf.face.utils.CountdownUpdater;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;
import com.eidlink.idocr.sdk.EidLinkSEFactory;
import com.eidlink.idocr.sdk.bean.EidlinkInitParams;
import com.eidlink.idocr.sdk.bean.EidlinkResult;
import com.eidlink.idocr.sdk.listener.OnGetResultListener;
import io.rong.imlib.DataBuriedHelper;
import java.util.Map;

/* loaded from: classes.dex */
public class NfcReadActivity extends FaceBaseActivity {
    private String birth;
    private Button btnStartRead;
    private String docType;
    private FrameLayout flBack;
    private FrameLayout flPositionHint;
    private Handler handler;
    protected CountdownUpdater mCountDown;
    private NfcAdapter mNfcAdapter;
    private NfcReadStatusDialog nfcReadStatusDialog;
    private CommAlertOverlay nfcSettingDialog;
    private String passportNum;
    private Tag preTag;
    private String validity;
    private String docInputMode = "";
    private long startListenTime = 0;
    public int retryTime = 3;
    public int countDownTime = 20;
    public boolean readImg = false;
    private boolean isPassPort = true;
    private long onCreateTime = 0;
    public boolean DEVICE_SM = false;
    private final OnGetResultListener mResultListener = new OnGetResultListener() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.9
        long startReadTime;

        @Override // com.eidlink.idocr.sdk.listener.OnGetResultListener
        public void onStart() {
            super.onStart();
            NfcReadActivity.this.preTag = null;
            NfcReadActivity.this.clearCountDown();
            NfcReadActivity.this.setDialogStatus(1);
            RecordService.getInstance().recordEvent(2, "NFCSDKStartCalled", "docType", NfcReadActivity.this.docType);
            this.startReadTime = System.currentTimeMillis();
        }

        @Override // com.eidlink.idocr.sdk.listener.OnGetResultListener
        public void onSuccess(EidlinkResult result) {
            Drawable loadingIconBitmap;
            if (NfcReadActivity.this.DEVICE_SM) {
                NfcReadActivity.this.disableReaderMode();
            }
            LinearLayout linearLayout = (LinearLayout) NfcReadActivity.this.findViewById(R.id.toyger_face_eye_loading_page);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                TextView textView = (TextView) NfcReadActivity.this.findViewById(R.id.process_loading_text);
                if (textView != null) {
                    textView.setText(MultiLangUtils.getNFCLanguageValue(NfcReadActivity.this, "verifyLoading", R.string.dtf_face_processing));
                    textView.setTextColor(NFCCustomConfigUtil.getNFCConfig().getLoadingTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_face_submit_txt_color));
                }
                ImageView imageView = (ImageView) NfcReadActivity.this.findViewById(R.id.iv_custom_icon);
                if (imageView != null && (loadingIconBitmap = NFCCustomConfigUtil.getLoadingIconBitmap()) != null) {
                    View viewFindViewById = NfcReadActivity.this.findViewById(R.id.loading_view);
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(8);
                    }
                    imageView.setVisibility(0);
                    imageView.setImageDrawable(loadingIconBitmap);
                }
            }
            RecordService.getInstance().recordEvent(2, "NFCSDKSuccessfullyCalled", "docType", NfcReadActivity.this.docType, "reqId", result.reqId, "nfc_listen_cost", String.valueOf(System.currentTimeMillis() - NfcReadActivity.this.startListenTime), "nfc_read_cost", String.valueOf(System.currentTimeMillis() - this.startReadTime));
            NfcReadActivity.this.doVerify(result);
            NfcReadActivity.this.setDialogStatus(2);
            NfcReadActivity.this.dismissDialog(true);
        }

        @Override // com.eidlink.idocr.sdk.listener.OnGetResultListener
        public void onFailed(int code, String msg, String biz_id) {
            NfcReadActivity.this.preTag = null;
            if (NfcReadActivity.this.DEVICE_SM) {
                NfcReadActivity.this.disableReaderMode();
                NfcReadActivity.this.handler.postDelayed(new Runnable() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NfcReadActivity.this.enableReadModel();
                    }
                }, 3000L);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - NfcReadActivity.this.startListenTime;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.startReadTime;
            NfcReadActivity nfcReadActivity = NfcReadActivity.this;
            nfcReadActivity.setDialogStatus(3, nfcReadActivity.codeToMsg(code));
            NfcReadActivity.this.dismissDialog(false, code);
            RecordService.getInstance().recordEvent(2, "NFCSDKFailedCalled", "code", Integer.toString(code), "msg", msg, "docType", NfcReadActivity.this.docType, "biz_id", biz_id, "nfc_listen_cost", String.valueOf(jCurrentTimeMillis), "nfc_read_cost", String.valueOf(jCurrentTimeMillis2));
        }
    };

    public static void initEid(final Context context, AndroidDocConfig.Eidlink eidlink) {
        if (eidlink == null) {
            RecordService.getInstance().recordEvent(4, "Eidlink init Error", RecordConst.LOG_ERR_MSG, "eidlink is null");
            ToygerConfig.getInstance().exitFlowVerify(ToygerConst.ZcodeConstants.ZCODE_NFC_PROTOCOL_ERROR, "");
            return;
        }
        try {
            NFCConst.eid = EidLinkSEFactory.getEidLinkSE(new EidlinkInitParams(context, eidlink.getAppid(), eidlink.getIp(), Integer.parseInt(eidlink.getPort2()), Integer.parseInt(eidlink.getEnvCode())));
            if (NFCConst.eid == null) {
                RecordService.getInstance().recordEvent(4, "eid is null", RequestParameters.POSITION, "onCreate");
                ToygerConfig.getInstance().exitFlowVerify(ToygerConst.ZcodeConstants.ZCODE_NFC_PROTOCOL_ERROR, "");
            }
        } catch (Exception e) {
            RecordService.getInstance().recordEvent(4, "Eidlink init Error", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(e));
        }
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ToygerConfig.getInstance().setFlowCode("nfcRead");
        if (Build.BRAND.equals("samsung")) {
            this.DEVICE_SM = true;
        }
        this.onCreateTime = System.currentTimeMillis();
        setContentView(R.layout.dtf_activity_nfc_read);
        applyCustomUI();
        RecordService.getInstance().recordEvent(2, "NfcReadActivityOnCreate", new String[0]);
        fixImmersiveStyle();
        AndroidDocConfig androidDocConfig = ToygerConfig.getInstance().getAndroidDocConfig();
        if (androidDocConfig == null) {
            RecordService.getInstance().recordEvent(4, "androidDocConfig_err", RecordConst.LOG_ERR_MSG, "androidDocConfig is null");
            ToygerConfig.getInstance().exitFlowVerify(ToygerConst.ZcodeConstants.ZCODE_NFC_PROTOCOL_ERROR, "");
        } else {
            initEid(this, androidDocConfig.getEidlink());
            Coll coll = androidDocConfig.getColl();
            if (coll != null) {
                this.docType = coll.docType;
                this.docInputMode = coll.docInputMode;
                this.retryTime = coll.retry;
                this.readImg = Boolean.parseBoolean(coll.readImg);
                this.countDownTime = coll.time;
            }
            boolean zEquals = NFCConst.DOC_TYPE_PASSPORT.equals(this.docType);
            this.isPassPort = zEquals;
            if (zEquals) {
                try {
                    NFCConst.eid.setHttpReadTravelPort(Integer.parseInt(androidDocConfig.getEidlink().getPort()));
                } catch (Exception e) {
                    RecordService.getInstance().recordEvent(4, "Eidlink init Error", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(e));
                }
            }
            NfcReadOperationView nfcReadOperationView = (NfcReadOperationView) findViewById(R.id.fl_animation);
            if (nfcReadOperationView != null) {
                nfcReadOperationView.setIsPassport(this.isPassPort);
            }
        }
        this.handler = new Handler();
        Button button = (Button) findViewById(R.id.btn_start_read);
        this.btnStartRead = button;
        if (button != null) {
            button.setText(MultiLangUtils.getNFCLanguageValue(this, "beginRead", R.string.dtf_nfc_begin_read));
            this.btnStartRead.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadBtnTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_white));
            Drawable background = this.btnStartRead.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(NFCCustomConfigUtil.getNFCConfig().getReadBtnBgColor(this, ResourceUtil.getResourceID("dtf_color_nfc_main_color")));
            }
            this.btnStartRead.setOnClickListener(new AnonymousClass1());
        }
        Intent intent = getIntent();
        this.passportNum = intent.getStringExtra(NFCConst.INTENT_PARAM_KEY_PASSPORTNUM);
        this.birth = intent.getStringExtra(NFCConst.INTENT_PARAM_KEY_BIRTHDAY);
        this.validity = intent.getStringExtra(NFCConst.INTENT_PARAM_KEY_VALIDITY);
        FrameLayout flBack = getFlBack();
        this.flBack = flBack;
        if (flBack != null) {
            flBack.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    NfcReadActivity.this.onBackPressed();
                }
            });
        }
        ImageView imageView = (ImageView) findViewById(R.id.iv_back);
        if (imageView != null) {
            imageView.setImageDrawable((this.isPassPort && NFCConst.DOC_INPUT_MODE_MANUAL.equals(this.docInputMode)) ? NFCCustomConfigUtil.getReadBackIconBitmap() : NFCCustomConfigUtil.getReadExitIconBitmap());
        }
        this.flPositionHint = (FrameLayout) findViewById(R.id.fl_nfc_position_hint_container);
        try {
            TextView textView = (TextView) findViewById(R.id.txt_position_check_hint);
            if (textView != null) {
                SpannableString spannableString = new SpannableString(MultiLangUtils.getNFCLanguageValue(this, "positionCheckHint", R.string.dtf_nfc_position_check_hint) + " .");
                int length = spannableString.length() - 1;
                int i = length + 1;
                Drawable positionEntryDrawable = NFCCustomConfigUtil.getPositionEntryDrawable();
                if (positionEntryDrawable != null) {
                    int iDip2px = DisplayUtil.dip2px(this, 17.0f);
                    positionEntryDrawable.setBounds(0, 0, iDip2px, iDip2px);
                    spannableString.setSpan(new DtfCenteredImageSpan(positionEntryDrawable), length, i, 17);
                }
                spannableString.setSpan(new ClickableSpan() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.3
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View widget) {
                        if (NfcReadActivity.this.flPositionHint != null) {
                            NfcReadActivity.this.flPositionHint.setVisibility(0);
                        }
                    }
                }, length, i, 17);
                textView.setText(spannableString);
                textView.setHighlightColor(0);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.close_webview);
            if (frameLayout != null) {
                frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        if (NfcReadActivity.this.flPositionHint != null) {
                            NfcReadActivity.this.flPositionHint.setVisibility(8);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        ToygerWebView toygerWebView = (ToygerWebView) findViewById(R.id.webView_nfc_position_hint);
        if (toygerWebView != null) {
            toygerWebView.resumeTimers();
            Uri.Builder builderBuildUpon = Uri.parse("https://render.alipay.com/p/yuyan/180020010001208736/nfcLocationExample.html").buildUpon();
            builderBuildUpon.appendQueryParameter(IConstValues.LANGUAGE, MultiLangUtils.needSimpleChinese() ? IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH : IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_EN).appendQueryParameter(IConstValues.PHONE_MODEL, Build.MODEL);
            String string = builderBuildUpon.toString();
            toygerWebView.loadUrl(string);
            RecordService.getInstance().recordEvent(2, "nfcPositionPage", "url", string);
        }
    }

    /* renamed from: com.dtf.face.nfc.ui.NfcReadActivity$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            NfcReadActivity.this.startListenTime = System.currentTimeMillis();
            NfcReadActivity.this.btnStartRead.setEnabled(false);
            NFCConst.REAL_TRY_TIME++;
            ToygerConfig.getInstance().setNfcReadCount(String.valueOf(NFCConst.REAL_TRY_TIME));
            if (NfcReadActivity.this.nfcPermissionCheck()) {
                if (NfcReadActivity.this.nfcReadCheck()) {
                    if (NfcReadActivity.this.nfcSettingDialog != null) {
                        NfcReadActivity.this.nfcSettingDialog.setVisibility(8);
                    }
                    NfcReadActivity nfcReadActivity = NfcReadActivity.this;
                    nfcReadActivity.mCountDown = CountdownUpdater.startCountDown(nfcReadActivity.countDownTime, new CountdownUpdater.Callback() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.1.1
                        @Override // com.dtf.face.utils.CountdownUpdater.Callback
                        public void onCountDownUpdate(int i) {
                        }

                        @Override // com.dtf.face.utils.CountdownUpdater.Callback
                        public void onCountdownCompleted() {
                            NfcReadActivity.this.runOnUiThread(new Runnable() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.1.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    RecordService.getInstance().recordEvent(2, "WaitTimeOut", "cost", String.valueOf(System.currentTimeMillis() - NfcReadActivity.this.startListenTime));
                                    NfcReadActivity.this.setDialogStatus(4, NFCConst.REAL_TRY_TIME > NfcReadActivity.this.retryTime ? MultiLangUtils.getNFCLanguageValue(NfcReadActivity.this, "readDialogOutOfLimit", R.string.dtf_nfc_read_time_out_exit) : MultiLangUtils.getNFCLanguageValue(NfcReadActivity.this, "readDialogTimeOut", R.string.dtf_nfc_read_time_out));
                                }
                            });
                            NfcReadActivity.this.dismissDialog(false);
                        }
                    });
                    NfcReadActivity nfcReadActivity2 = NfcReadActivity.this;
                    nfcReadActivity2.nfcReadStatusDialog = nfcReadActivity2.getNfcReadStatusDialog();
                    if (NfcReadActivity.this.nfcReadStatusDialog != null && NfcReadActivity.this.nfcReadStatusDialog.getVisibility() != 0) {
                        NfcReadActivity.this.btnStartRead.setEnabled(true);
                        NfcReadActivity.this.nfcReadStatusDialog.setVisibility(0);
                        NfcReadActivity.this.nfcReadStatusDialog.setDialogStatus(0);
                    }
                    if (NfcReadActivity.this.preTag == null) {
                        NfcReadActivity.this.enableReadModel();
                        return;
                    } else {
                        NfcReadActivity nfcReadActivity3 = NfcReadActivity.this;
                        nfcReadActivity3.readCard(nfcReadActivity3.preTag);
                        return;
                    }
                }
                NfcReadActivity.this.showNfcReadPermissionDialog();
                return;
            }
            NfcReadActivity nfcReadActivity4 = NfcReadActivity.this;
            nfcReadActivity4.nfcSettingDialog = nfcReadActivity4.getNfcSettingDialog();
            NfcReadActivity.this.nfcSettingDialog.setMessageText(MultiLangUtils.getNFCLanguageValue(NfcReadActivity.this, "openNFCAndRetry", R.string.dtf_nfc_open_nfc_and_retry));
            NfcReadActivity.this.nfcSettingDialog.setVisibility(0);
            NfcReadActivity.this.btnStartRead.setEnabled(false);
            NfcReadActivity.this.flBack.setEnabled(false);
        }
    }

    private void applyCustomUI() {
        TextView textView = (TextView) findViewById(R.id.txt_title);
        if (textView != null) {
            textView.setText(MultiLangUtils.getNFCLanguageValue(this, "readTitle", R.string.dtf_nfc_read_title));
            textView.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadTitleColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_26));
        }
        TextView textView2 = (TextView) findViewById(R.id.txt_hint);
        if (textView2 != null) {
            textView2.setText(MultiLangUtils.getNFCLanguageValue(this, "readHint", R.string.dtf_nfc_read_hint));
            textView2.setTextColor(NFCCustomConfigUtil.getNFCConfig().getReadHintColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_3D));
        }
        TextView textView3 = (TextView) findViewById(R.id.txt_position_hint);
        if (textView3 != null) {
            textView3.setText(MultiLangUtils.getNFCLanguageValue(this, "positionHint", R.string.dtf_nfc_position_hint));
            textView3.setTextColor(NFCCustomConfigUtil.getNFCConfig().getPositionHintColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_position_hint));
        }
        TextView textView4 = (TextView) findViewById(R.id.txt_position_check_hint);
        if (textView4 != null) {
            textView4.setTextColor(NFCCustomConfigUtil.getNFCConfig().getPositionCheckHintColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_position_hint));
        }
        ImageView imageView = (ImageView) findViewById(R.id.iv_close_webview);
        if (imageView != null) {
            imageView.setImageDrawable(NFCCustomConfigUtil.getPositionCloseIconDrawable(R.mipmap.dtf_face_black_close));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableReadModel() {
        if (this.handler == null) {
            this.handler = new Handler();
        }
        this.handler.postDelayed(new Runnable() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.5
            @Override // java.lang.Runnable
            public void run() {
                if (NfcReadActivity.this.nfcPermissionCheck()) {
                    return;
                }
                NfcReadActivity nfcReadActivity = NfcReadActivity.this;
                nfcReadActivity.nfcSettingDialog = nfcReadActivity.getNfcSettingDialog();
                if (NfcReadActivity.this.nfcSettingDialog != null) {
                    NfcReadActivity.this.nfcSettingDialog.setVisibility(0);
                }
            }
        }, 1000L);
        this.mNfcAdapter = DTFNfcManager.enableReaderMode(this, new NfcAdapter.ReaderCallback() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.6
            @Override // android.nfc.NfcAdapter.ReaderCallback
            public void onTagDiscovered(final Tag tag) {
                NfcReadActivity.this.preTag = tag;
                if (NfcReadActivity.this.nfcReadStatusDialog == null || NfcReadActivity.this.nfcReadStatusDialog.getVisibility() != 0) {
                    return;
                }
                NfcReadActivity.this.readCard(tag);
            }
        });
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        enableReadModel();
    }

    public FrameLayout getFlBack() {
        if (this.flBack == null) {
            this.flBack = (FrameLayout) findViewById(R.id.close_nfc_btn);
        }
        return this.flBack;
    }

    public void setDialogStatus(int status) {
        NfcReadStatusDialog nfcReadStatusDialog = getNfcReadStatusDialog();
        if (nfcReadStatusDialog != null) {
            nfcReadStatusDialog.setDialogStatus(status, "");
        }
    }

    public void setDialogStatus(int status, String msg) {
        NfcReadStatusDialog nfcReadStatusDialog = getNfcReadStatusDialog();
        if (nfcReadStatusDialog != null) {
            nfcReadStatusDialog.setDialogStatus(status, msg);
        }
    }

    public void readCancel() {
        clearCountDown();
        outOfTimeCheck();
        RecordService.getInstance().recordEvent(2, "nfcReadCancel", "cost", String.valueOf(System.currentTimeMillis() - this.startListenTime));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        FrameLayout frameLayout = this.flPositionHint;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            this.flPositionHint.setVisibility(8);
            return;
        }
        super.onBackPressed();
        if (this.isPassPort && this.docInputMode.equals(NFCConst.DOC_INPUT_MODE_MANUAL)) {
            finish();
        } else {
            RecordService.getInstance().recordEvent(2, "UserActivelyExits", new String[0]);
            sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_USER_BACK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean nfcPermissionCheck() {
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(this);
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean nfcReadCheck() {
        return VIVO.isReaderModeEnabled();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        NfcReadStatusDialog nfcReadStatusDialog = this.nfcReadStatusDialog;
        if (nfcReadStatusDialog != null) {
            nfcReadStatusDialog.setVisibility(4);
        }
        if (ZimActivityLifeCircle.getInstance().hasVerifyActivity()) {
            CommAlertOverlay nfcSettingDialog = getNfcSettingDialog();
            this.nfcSettingDialog = nfcSettingDialog;
            if (nfcSettingDialog != null) {
                nfcSettingDialog.setVisibility(8);
            }
        }
        disableReaderMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disableReaderMode() {
        DTFNfcManager.disableReaderMode(this, this.mNfcAdapter);
    }

    public NfcReadStatusDialog getNfcReadStatusDialog() {
        if (this.nfcReadStatusDialog == null) {
            this.nfcReadStatusDialog = (NfcReadStatusDialog) findViewById(R.id.dialog_read_status);
        }
        this.nfcReadStatusDialog.init(this, this.isPassPort ? 10 : 3);
        return this.nfcReadStatusDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readCard(Tag tag) {
        if (NFCConst.eid == null) {
            RecordService.getInstance().recordEvent(4, "eid is null", RequestParameters.POSITION, "readCard");
            sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_NFC_PROTOCOL_ERROR);
        } else if (this.isPassPort) {
            NFCConst.eid.readTravel(tag, this.passportNum, this.birth, this.validity, this.readImg, this.mResultListener);
        } else {
            NFCConst.eid.setReadCount(1);
            NFCConst.eid.readIDCard(tag, this.mResultListener);
        }
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onDestroy() {
        RecordService.getInstance().recordEvent(2, "NfcReadActivityOnDestroy", "cost", String.valueOf(System.currentTimeMillis() - this.onCreateTime));
        if (NFCConst.eid != null) {
            NFCConst.eid.release();
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(null);
            this.handler.removeMessages(0);
        }
        NFCCustomConfigUtil.getInstance().release();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialog(boolean isSuccess) {
        dismissDialog(isSuccess, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialog(final boolean isSuccess, final int code) {
        this.handler.postDelayed(new Runnable() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.7
            @Override // java.lang.Runnable
            public void run() {
                if (NfcReadActivity.this.nfcReadStatusDialog == null || NfcReadActivity.this.nfcReadStatusDialog.getVisibility() != 0) {
                    return;
                }
                NfcReadActivity.this.nfcReadStatusDialog.setVisibility(4);
                if (isSuccess) {
                    return;
                }
                if (code == -53001) {
                    if (NfcReadActivity.this.docInputMode.equals(NFCConst.DOC_INPUT_MODE_MANUAL)) {
                        NfcReadActivity.this.finish();
                        return;
                    } else {
                        NfcReadActivity.this.SendResponseAndExit(ToygerConst.ZcodeConstants.ZCODE_NFC_SPECIFIED_PARAMETERS_ERROR);
                        return;
                    }
                }
                NfcReadActivity.this.outOfTimeCheck();
            }
        }, isSuccess ? ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS : 3000L);
    }

    public void outOfTimeCheck() {
        this.btnStartRead.setEnabled(true);
        if (NFCConst.REAL_TRY_TIME > this.retryTime) {
            RecordService.getInstance().recordEvent(2, "MaximumRetryLimit", new String[0]);
            SendResponseAndExit(ToygerConst.ZcodeConstants.ZCODE_NFC_ITME_OUT);
        }
    }

    public void doVerify(EidlinkResult result) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ValidateParams validateParamsGenerateVerifyContent = generateVerifyContent(result);
        final String zimId = validateParamsGenerateVerifyContent.getZimId();
        Map<String, Object> mapPackageNfcVerify = NFCPackRequest.packageNfcVerify(validateParamsGenerateVerifyContent, new ZimValidateCallback() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.8
            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onSuccess() {
                if (ToygerConfig.getInstance().expiredCheck(zimId, "nfcVerify", System.currentTimeMillis() - jCurrentTimeMillis)) {
                    return;
                }
                RecordService.getInstance().recordEvent(2, "netVerifyRes", "status", DataBuriedHelper.SUCCESS, "verify", DataBuriedHelper.SUCCESS);
                NfcReadActivity.this.SendResponseAndExit("Z5120");
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onValidateFail(String retCodeSub, String retMessageSub, String srvRes) {
                RecordService.getInstance().recordEvent(2, "netVerifyRes", "status", DataBuriedHelper.SUCCESS, "verify", "false", "msg", "Nfc onValidateFail, retCodeSub=" + retCodeSub + " retMessageSub=" + retMessageSub + " srvRes=" + srvRes);
                if (ToygerConfig.getInstance().expiredCheck(zimId, "nfcVerify", System.currentTimeMillis() - jCurrentTimeMillis)) {
                    return;
                }
                NfcReadActivity.this.SendResponseAndExit(ToygerConst.ZcodeConstants.ZCODE_VERIFY_FAIL_PREFIX + retCodeSub);
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onServerError(String code, String errMsg) {
                RecordService.getInstance().recordEvent(4, "netVerifyRes", "status", "fail", "msg", "Server Internal onError, code=" + code + " errMsg=" + errMsg);
                if (ToygerConfig.getInstance().expiredCheck(zimId, "nfcVerify", System.currentTimeMillis() - jCurrentTimeMillis)) {
                    return;
                }
                NfcReadActivity.this.SendResponseAndExit(code);
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onNextVerify(int code, String data) {
                if (ToygerConfig.getInstance().expiredCheck(zimId, "nfcVerify", System.currentTimeMillis() - jCurrentTimeMillis)) {
                    return;
                }
                NfcReadActivity.this.SendResponseAndExit(code + "");
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onError(String code, String errMsg) {
                RecordService.getInstance().recordEvent(4, "netVerifyRes", "status", "fail", "msg", "Nfc onError, code=" + code + " errMsg=" + errMsg);
                if (ToygerConfig.getInstance().expiredCheck(zimId, "nfcVerify", System.currentTimeMillis() - jCurrentTimeMillis)) {
                    return;
                }
                if (ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT.equals(code)) {
                    NfcReadActivity.this.SendResponseAndExit(ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT);
                } else {
                    NfcReadActivity.this.SendResponseAndExit(ToygerConst.ZcodeConstants.ZCODE_NET_VERIFY_ERROR);
                }
            }
        });
        NFCPackRequest.packageValidate(mapPackageNfcVerify);
        MemoryService.getInstance().trigger("nfcVerify");
        BizRequestProxy.getInstance().zimNfcVerify(mapPackageNfcVerify, (APICallback) mapPackageNfcVerify.get("callback"));
    }

    private void sendErrorCode(String errCode) {
        ToygerConfig.getInstance().exitFlowVerify(errCode, "");
    }

    protected ValidateParams generateVerifyContent(EidlinkResult result) {
        String zimId = ToygerConfig.getInstance().getZimId();
        RecordService.getInstance().recordEvent(2, "startNFCNetVerify", "status", "start net verify");
        NfcInfo nfcInfo = new NfcInfo();
        nfcInfo.reqId = result.reqId;
        String str = ToygerConfig.getInstance().getClientProtocolContent().token + result.reqId;
        byte[] bytes = str.getBytes();
        nfcInfo.sign = Integer.toString(MurmurHash3.murmurhash3x8632(bytes, 0, bytes.length, str.length()));
        ValidateParams validateParams = new ValidateParams();
        validateParams.setZimId(zimId).setNfcInfo(nfcInfo).setContext(this).setPubKey(getPublicKey()).setMetaInfo(ToygerConfig.getInstance().getMetaInfo()).setProtocolContent(ToygerConfig.getInstance().getClientProtocolContent()).setRetry(NFCConst.REAL_TRY_TIME - 1).setAppidToken(ToygerConfig.getInstance().getApdidDeviceToken());
        return validateParams;
    }

    public String getPublicKey() {
        return MiscUtil.readAssetsFile(ToygerConfig.getInstance().getContext(), ToygerConst.TOYGER_PUBLIC_KEY_NAME);
    }

    public void clearCountDown() {
        CountdownUpdater countdownUpdater = this.mCountDown;
        if (countdownUpdater != null) {
            countdownUpdater.cleanup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String codeToMsg(int code) {
        switch (code) {
            case -990011:
            case -99010:
            case -99008:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogNFCServiceError", R.string.dtf_nfc_read_error);
            case -99098:
            case -99002:
            case -99001:
            case -93006:
            case -91006:
            case -91001:
            case -54003:
            case -35001:
            case -31006:
            case -13012:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogErrorAndRetry", R.string.dtf_nfc_read_error_and_retry);
            case -99016:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogDocNotSupported", R.string.dtf_nfc_doc_not_supported);
            case -93009:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogNFCDisable", R.string.dtf_nfc_not_open);
            case -93008:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogDeviceNotSupported", R.string.dtf_nfc_unsurpported);
            case -93005:
            case -91007:
            case -91005:
            case -31001:
            case -22003:
            case -20005:
            case -20004:
            case -20003:
            case -20002:
            case -20001:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogCheckNetworkAndRetry", R.string.dtf_nfc_check_network_and_retry);
            case -93003:
            case -93001:
            case -1:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogCardMove", R.string.dtf_nfc_do_not_move_and_retry);
            case -93002:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogWrongDoc", R.string.dtf_nfc_doc_type_is_wrong);
            case -53002:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogDeviceNFCError", R.string.dtf_nfc_reset_and_retry);
            case -53001:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogDocConfigError", R.string.dtf_nfc_error_info);
            default:
                return MultiLangUtils.getNFCLanguageValue(this, "readDialogErrorAndRetry", R.string.dtf_nfc_read_error_and_retry);
        }
    }

    public CommAlertOverlay getNfcSettingDialog() {
        CommAlertOverlay commAlertOverlay = getCommAlertOverlay();
        this.nfcSettingDialog = commAlertOverlay;
        commAlertOverlay.setTitleText(MultiLangUtils.getNFCLanguageValue(this, "dialogNFCPermissionTitle", R.string.dtf_nfc_is_close));
        this.nfcSettingDialog.setMessageText(MultiLangUtils.getNFCLanguageValue(this, "dialogNFCPermissionMsg", R.string.dtf_nfc_open_nfc_and_retry));
        this.nfcSettingDialog.setConfirmText(MultiLangUtils.getNFCLanguageValue(this, "dialogNFCPermissionConfirm", R.string.dtf_nfc_sure));
        this.nfcSettingDialog.setCancelText(MultiLangUtils.getNFCLanguageValue(this, "dialogNFCPermissionCancel", R.string.dtf_nfc_cancel));
        this.nfcSettingDialog.setTitleColor(NFCCustomConfigUtil.getNFCConfig().getDialogNFCPermissionTitleColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_title_color));
        this.nfcSettingDialog.setMessageColor(NFCCustomConfigUtil.getNFCConfig().getDialogNFCPermissionMsgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_msg_color));
        this.nfcSettingDialog.setCancelColor(NFCCustomConfigUtil.getNFCConfig().getDialogNFCPermissionCancelColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_cancel_color));
        this.nfcSettingDialog.setConfirmColor(NFCCustomConfigUtil.getNFCConfig().getDialogNFCPermissionConfirmColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_confirm_color));
        return this.nfcSettingDialog;
    }

    public void showNfcReadPermissionDialog() {
        CommAlertOverlay commAlertOverlay = getCommAlertOverlay();
        this.nfcSettingDialog = commAlertOverlay;
        commAlertOverlay.setMessageText(MultiLangUtils.getNFCLanguageValue(this, "dialogVivoReadCardMsg", R.string.dtf_nfc_vivo_read_card_not_open));
        this.nfcSettingDialog.setTitleColor(NFCCustomConfigUtil.getNFCConfig().getDialogNFCReadPermissionTitleColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_title_color));
        this.nfcSettingDialog.setMessageColor(NFCCustomConfigUtil.getNFCConfig().getDialogNFCReadPermissionMsgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_msg_color));
        this.nfcSettingDialog.setCancelColor(NFCCustomConfigUtil.getNFCConfig().getDialogNFCReadPermissionCancelColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_cancel_color));
        this.nfcSettingDialog.setConfirmColor(NFCCustomConfigUtil.getNFCConfig().getDialogNFCReadPermissionConfirmColor(ToygerConfig.getInstance().getContext(), R.color.dtf_dialog_confirm_color));
        this.nfcSettingDialog.setVisibility(0);
        this.btnStartRead.setEnabled(false);
        this.flBack.setEnabled(false);
    }

    public CommAlertOverlay getCommAlertOverlay() {
        if (this.nfcSettingDialog == null) {
            CommAlertOverlay commAlertOverlay = (CommAlertOverlay) findViewById(R.id.message_box_overlay);
            this.nfcSettingDialog = commAlertOverlay;
            commAlertOverlay.setCommAlertOverlayListener(new CommAlertOverlay.CommAlertOverlayListener() { // from class: com.dtf.face.nfc.ui.NfcReadActivity.10
                @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
                public void onCancel() {
                    NfcReadActivity.this.SendResponseAndExit(ToygerConst.ZcodeConstants.ZCODE_NO_NFC_PERMISSION);
                }

                @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
                public void onConfirm() {
                    NfcReadActivity.this.btnStartRead.setEnabled(true);
                    NfcReadActivity nfcReadActivity = NfcReadActivity.this;
                    nfcReadActivity.flBack = nfcReadActivity.getFlBack();
                    if (NfcReadActivity.this.flBack != null) {
                        NfcReadActivity.this.flBack.setEnabled(true);
                    }
                    NfcReadActivity.this.startActivity(new Intent("android.settings.NFC_SETTINGS"));
                }
            });
        }
        return this.nfcSettingDialog;
    }

    public void SendResponseAndExit(String errCode) {
        sendErrorCode(errCode);
        setResult(-1);
        finish();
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
