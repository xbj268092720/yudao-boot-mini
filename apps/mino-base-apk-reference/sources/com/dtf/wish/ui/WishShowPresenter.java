package com.dtf.wish.ui;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.config.VoiceConfig;
import com.dtf.face.config.WishConfig;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.callback.ZimValidateCallback;
import com.dtf.face.network.request.ValidateParams;
import com.dtf.face.request.VerifyContent;
import com.dtf.face.request.VerifyTask;
import com.dtf.face.request.impl.FaceValidateCallBack;
import com.dtf.face.ui.toyger.FaceShowPresenter;
import com.dtf.face.ui.toyger.IWishPresenter;
import com.dtf.face.utils.CountdownUpdater;
import com.dtf.face.utils.FileUtil;
import com.dtf.face.utils.MiscUtil;
import com.dtf.voice.api.IVoiceCallBack;
import com.dtf.voice.api.VoiceFacade;
import com.dtf.voice.api.VoiceResponse;
import com.dtf.voice.constant.SDKConstants;
import com.dtf.wish.R;
import com.dtf.wish.api.IDTWishFragment;
import com.dtf.wish.api.WishResponse;
import com.dtf.wish.evidence.EvidenceService;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import wishverify.i;
import wishverify.j;
import wishverify.q;
import wishverify.y;
import wishverify.z;

/* loaded from: classes.dex */
public class WishShowPresenter extends FaceShowPresenter implements IVoiceCallBack, IDTWishFragment.IWishCallBack, IWishPresenter {
    private static final int REQUEST_MEDIA_PROJECTION = 1001;
    public static boolean sHasShowPermissionToast = false;
    private IDTWishFragment.Wish currentWish;
    private List<IDTWishFragment.Item> currentWishItems;
    private MediaProjectionManager mediaProjectionManager;
    public VerifyTask verifyTask;
    private IDTWishFragment.WishContent wishContent;
    public IWishPresenter.IWishControlCallback wishControlCallback;
    private CountdownUpdater wishCountDown;
    public IDTWishFragment wishFragment;
    public j wishRecordControl;
    public boolean isResumeFromPermissionRequest = false;
    public z wishItemStatusTrace = new z();
    public y evidenceStatus = new y();
    public String wishWorkPath = null;
    public boolean isWishStatusEnable = false;
    private Object wishVerifyWait = new Object();
    private int currentWishIndex = 0;
    private int currentItemIndex = 0;
    private final List<String> voiceAudioFileIds = new ArrayList();
    private final List<String> videoFileIds = new ArrayList();
    private Runnable disableWishStatusCheck = new Runnable() { // from class: com.dtf.wish.ui.WishShowPresenter.1
        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            if (WishShowPresenter.this.wishCountDown != null) {
                WishShowPresenter.this.wishCountDown.cleanup();
                WishShowPresenter.this.wishCountDown = null;
            }
            j jVar = WishShowPresenter.this.wishRecordControl;
            q qVar = jVar.b;
            if (qVar != null) {
                qVar.a();
            }
            VoiceFacade voiceFacade = jVar.a;
            if (voiceFacade != null) {
                voiceFacade.cancelRecord();
            }
            WishShowPresenter.this.wishFragment.onWishStatusDisable();
            WishShowPresenter.this.onWishReset();
            if (WishShowPresenter.this.wishItemStatusTrace.g) {
                WishShowPresenter.this.showErrorMsg(SDKConstants.ZCodeConstants.ZCODE_NO_FACE_DETECT);
            }
        }
    };
    private Runnable enableWishStatusCheck = new Runnable() { // from class: com.dtf.wish.ui.WishShowPresenter.2
        @Override // java.lang.Runnable
        public void run() {
            WishShowPresenter.this.wishFragment.onWishStatusEnable();
        }
    };
    private Runnable isWishAllFinish = new Runnable() { // from class: com.dtf.wish.ui.WishShowPresenter.3
        /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            boolean z;
            y yVar = WishShowPresenter.this.evidenceStatus;
            synchronized (yVar) {
                if (yVar.c) {
                    z = yVar.d;
                }
            }
            if (z) {
                WishShowPresenter.this.sendErrorCode("Z5120");
            }
        }
    };

    /* renamed from: com.dtf.wish.ui.WishShowPresenter$9, reason: invalid class name */
    public class AnonymousClass9 implements CountdownUpdater.Callback {
        public final /* synthetic */ IDTWishFragment.Item val$item;

        public AnonymousClass9(IDTWishFragment.Item item) {
            this.val$item = item;
        }

        @Override // com.dtf.face.utils.CountdownUpdater.Callback
        public void onCountDownUpdate(final int i) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                WishShowPresenter.this.uiControlHandler.post(new Runnable() { // from class: com.dtf.wish.ui.WishShowPresenter.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass9.this.onCountDownUpdate(i);
                    }
                });
            } else {
                WishShowPresenter.this.wishFragment.onTimeChanged(i, this.val$item.getTime());
            }
        }

        @Override // com.dtf.face.utils.CountdownUpdater.Callback
        public void onCountdownCompleted() throws IllegalStateException {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                WishShowPresenter.this.uiControlHandler.post(new Runnable() { // from class: com.dtf.wish.ui.WishShowPresenter.9.2
                    @Override // java.lang.Runnable
                    public void run() throws IllegalStateException {
                        AnonymousClass9.this.onCountdownCompleted();
                    }
                });
                return;
            }
            j jVar = WishShowPresenter.this.wishRecordControl;
            q qVar = jVar.b;
            if (qVar != null) {
                qVar.a();
            }
            VoiceFacade voiceFacade = jVar.a;
            if (voiceFacade != null) {
                voiceFacade.cancelRecord();
            }
            WishShowPresenter.this.wishItemStatusTrace.a();
            WishShowPresenter.this.wishFragment.onWishItemReset();
            WishShowPresenter.this.showErrorMsg(SDKConstants.ZCodeConstants.ZCODE_RECORDER_TIME_OUT);
        }
    }

    public WishShowPresenter() {
        RecordService.getInstance().recordEvent(2, "wishBegin", new String[0]);
    }

    private boolean beginRecordAndTimeUpdate() {
        this.wishControlCallback.setCanHandleHighQualityImage(true);
        IDTWishFragment.Item item = this.currentWishItems.get(this.currentItemIndex);
        CountdownUpdater countdownUpdater = this.wishCountDown;
        if (countdownUpdater != null) {
            countdownUpdater.cleanup();
            this.wishCountDown = null;
        }
        this.wishCountDown = CountdownUpdater.startCountDown(item.getTime(), new AnonymousClass9(item));
        return true;
    }

    private synchronized void checkNextWishItem() {
        if (this.wishItemStatusTrace.c && this.wishItemStatusTrace.d) {
            this.wishItemStatusTrace.d = false;
            int i = this.currentItemIndex + 1;
            this.currentItemIndex = i;
            if (i < this.currentWishItems.size()) {
                this.wishFragment.onWishItemCompleted(this.currentItemIndex - 1);
                this.wishFragment.onWishItemVerify(this.currentItemIndex);
            } else {
                if (this.wishContent.getWishes().size() > 1) {
                    this.currentItemIndex = 0;
                    int i2 = this.currentWishIndex + 1;
                    this.currentWishIndex = i2;
                    if (i2 >= this.wishContent.getWishes().size()) {
                        onWishComplete();
                        return;
                    }
                    this.wishFragment.onWishItemCompleted(this.currentWishItems.size() - 1);
                    IDTWishFragment.Wish wish = this.wishContent.getWishes().get(this.currentWishIndex);
                    this.currentWish = wish;
                    this.currentWishItems = wish.getContent();
                    this.wishFragment.onWishVerify(this.currentWishIndex);
                    return;
                }
                onWishComplete();
            }
            ToygerConfig.getInstance().setMultifactorCurrent(String.valueOf(this.currentItemIndex));
        }
    }

    private boolean isCurrentStatusHasFace(int i) {
        if (this.pageStatus != 0) {
            return false;
        }
        return i == 12 || i == 17 || i == 0 || i == 10;
    }

    private boolean needScreenEvidence() {
        return (this.wishControlCallback.getWishConfig() == null || this.wishControlCallback.getWishConfig().controlConfig == null || !this.wishControlCallback.getWishConfig().controlConfig.screenEvidence) ? false : true;
    }

    private void onWishComplete() {
        VoiceConfig voiceConfig = this.wishControlCallback.getVoiceConfig();
        if (voiceConfig != null && voiceConfig.getColl() != null) {
            if (voiceConfig.getColl().minTime * 1000 > this.evidenceStatus.b) {
                showErrorMsg(SDKConstants.ZCodeConstants.RECORDER_TIME_SHORT);
                onItemReset();
                return;
            } else if (voiceConfig.getColl().maxTime * 1000 < this.evidenceStatus.b) {
                showErrorMsg(SDKConstants.ZCodeConstants.RECORDER_TIME_LONG);
                onItemReset();
                return;
            }
        }
        this.wishFragment.onWishItemCompleted(this.currentWishItems.size() - 1);
        y yVar = this.evidenceStatus;
        synchronized (yVar) {
            yVar.f = true;
        }
        this.wishControlCallback.onWishComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to find 'out' block for switch in B:42:0x0096. Please report as an issue. */
    public void showErrorMsg(String str) {
        String string;
        String string2;
        int i;
        String string3;
        String string4;
        final String str2;
        int i2;
        String string5;
        String string6;
        string = getString(R.string.dtf_wish_message_box_title_failed);
        string2 = getString(R.string.dtf_wish_dlg_retry);
        str.hashCode();
        str.hashCode();
        switch (str) {
            case "Z1029":
                i = R.string.dtf_wish_message_box_message_screen_not_support;
                string3 = getString(i);
                string4 = getString(R.string.dtf_wish_dlg_exit);
                str2 = str;
                break;
            case "Z1031":
                i = R.string.dtf_wish_message_box_message_permission_not_granted;
                string3 = getString(i);
                string4 = getString(R.string.dtf_wish_dlg_exit);
                str2 = str;
                break;
            case "Z7006":
                i2 = R.string.dtf_wish_dlg_short_time;
                string5 = getString(i2);
                str2 = str;
                String str3 = string5;
                string4 = string2;
                string3 = str3;
                break;
            case "Z7007":
                i2 = R.string.dtf_wish_dlg_long_time;
                string5 = getString(i2);
                str2 = str;
                String str32 = string5;
                string4 = string2;
                string3 = str32;
                break;
            case "Z7008":
                i2 = R.string.dtf_wish_dlg_low_volume;
                string5 = getString(i2);
                str2 = str;
                String str322 = string5;
                string4 = string2;
                string3 = str322;
                break;
            case "Z7009":
                i2 = R.string.dtf_wish_dlg_no_lip_movement;
                string5 = getString(i2);
                str2 = str;
                String str3222 = string5;
                string4 = string2;
                string3 = str3222;
                break;
            case "Z7012":
                i2 = R.string.dtf_wish_dlg_no_face;
                string5 = getString(i2);
                str2 = str;
                String str32222 = string5;
                string4 = string2;
                string3 = str32222;
                break;
            case "Z7013":
                string = getString(R.string.dtf_wish_message_box_title_time_out);
                string5 = String.format(getString(R.string.dtf_wish_dlg_timeout), Integer.valueOf(this.currentWishItems.get(this.currentItemIndex).getTime()));
                str2 = str;
                String str322222 = string5;
                string4 = string2;
                string3 = str322222;
                break;
            case "Z7015":
                string6 = getString(R.string.dtf_wish_dlg_resource_occupy);
                string4 = getString(R.string.dtf_wish_dlg_exit);
                str2 = ToygerConst.ZcodeConstants.ZCODE_AUDIO_OPEN_FAILED;
                string3 = string6;
                break;
            default:
                string6 = getString(R.string.dtf_wish_dlg_default_error);
                string4 = string2;
                str2 = ToygerConst.ZcodeConstants.ZCODE_USER_BACK;
                string3 = string6;
                break;
        }
        final boolean z = ToygerConst.ZcodeConstants.ZCODE_SCREEN_RECORD_NOT_SUPPORT.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NO_SCREEN_PERMISSION.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_AUDIO_OPEN_FAILED.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_USER_BACK.equals(str2);
        RecordService.getInstance().recordEvent(2, "recordFinish", "type", this.currentWish.getWishMode().getType(), "taskName", this.currentWishItems.get(this.currentWishIndex).getQuestion(), "taskIndex", this.currentWishIndex + "|" + this.currentItemIndex, "isSuccess", "false", Constant.IN_KEY_REASON, string3);
        showMessageBox(string, string3, string4, null, str2, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.wish.ui.WishShowPresenter.8
            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onCancel() {
            }

            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onOK() {
                if (z) {
                    WishShowPresenter.this.sendErrorCode(str2);
                }
                RecordService.getInstance().recordEvent(2, "recordRetry", "taskName", ((IDTWishFragment.Item) WishShowPresenter.this.currentWishItems.get(WishShowPresenter.this.currentWishIndex)).getQuestion(), "taskIndex", WishShowPresenter.this.currentWishIndex + "|" + WishShowPresenter.this.currentItemIndex);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean showExitWishConfirmDlg() {
        return showMessageBox(getString(R.string.dtf_wish_dlg_exit_title), getString(R.string.dtf_wish_dlg_exit_msg), getString(R.string.dtf_wish_dlg_exit_cancel), getString(R.string.dtf_wish_dlg_exit), ToygerConst.ZcodeConstants.ZCODE_USER_BACK, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.wish.ui.WishShowPresenter.5
            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onCancel() {
                RecordService.getInstance().recordEvent(2, "userBack", "type", "pressCloseButton");
                WishShowPresenter.this.sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_USER_BACK);
            }

            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onOK() {
                RecordService.getInstance().recordEvent(2, "recordRetry", "taskName", ((IDTWishFragment.Item) WishShowPresenter.this.currentWishItems.get(WishShowPresenter.this.currentWishIndex)).getQuestion(), "taskIndex", WishShowPresenter.this.currentWishIndex + "|" + WishShowPresenter.this.currentItemIndex);
            }
        });
    }

    @Override // com.dtf.wish.api.IDTWishFragment.IWishCallBack
    public boolean endRecordWish() throws IllegalStateException {
        z zVar = this.wishItemStatusTrace;
        zVar.b = false;
        zVar.c = true;
        CountdownUpdater countdownUpdater = this.wishCountDown;
        if (countdownUpdater == null) {
            return true;
        }
        countdownUpdater.cleanup();
        this.wishCountDown = null;
        j jVar = this.wishRecordControl;
        jVar.e.getClass();
        System.currentTimeMillis();
        if (!jVar.h) {
            VoiceFacade voiceFacade = jVar.a;
            if (voiceFacade != null) {
                voiceFacade.stopRecord();
            }
        } else if (jVar.b != null) {
            jVar.e.h = true;
            jVar.b.a();
        }
        checkNextWishItem();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001a  */
    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void generateOSSContent(byte[] bArr, OSSConfig oSSConfig) {
        boolean z;
        if (oSSConfig == null) {
            return;
        }
        List<VoiceResponse> list = this.evidenceStatus.a;
        if (list != null) {
            synchronized (this.wishVerifyWait) {
                y yVar = this.evidenceStatus;
                synchronized (yVar) {
                    if (yVar.e) {
                        z = yVar.f;
                    }
                }
                if (!z) {
                    RecordService.getInstance().recordEvent(2, "wishLifeCycle", "type", "generateOSSContent wait");
                    try {
                        this.wishVerifyWait.wait(20000L);
                    } catch (InterruptedException unused) {
                    }
                    RecordService.getInstance().recordEvent(2, "wishLifeCycle", "type", "generateOSSContent wait end");
                }
            }
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) instanceof WishResponse) {
                    this.videoFileIds.add("/" + oSSConfig.BucketName + "/" + (oSSConfig.FileNamePrefix + "_wish_video_" + i + ".mp4"));
                }
                String str = oSSConfig.FileNamePrefix + "_wish_voice_" + i + ".wav";
                this.verifyContent.addUploadContent(6, oSSConfig.BucketName, str, MiscUtil.readFileContent(list.get(i).voiceContent), ToygerConfig.getInstance().getAliyunOssConfig(), false);
                this.voiceAudioFileIds.add("/" + oSSConfig.BucketName + "/" + str);
            }
        }
        for (int i2 = 0; i2 < this.videoFileIds.size(); i2++) {
            this.verifyContent.addExtraContent(7, oSSConfig.BucketName, oSSConfig.FileNamePrefix + "_wish_video_" + i2 + ".mp4", MiscUtil.readFileContent(((WishResponse) this.evidenceStatus.a.get(i2)).evidenceContent), ToygerConfig.getInstance().getAliyunOssConfig(), false);
        }
        super.generateOSSContent(bArr, oSSConfig);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    public ValidateParams generateVerifyContent() {
        ValidateParams validateParamsGenerateVerifyContent = super.generateVerifyContent();
        validateParamsGenerateVerifyContent.setVoiceAudioFileIds(this.voiceAudioFileIds).setScreenVideoFileIds(this.videoFileIds);
        return validateParamsGenerateVerifyContent;
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    public IDTFragment.ICloseCallBack getCloseCallBack() {
        return new IDTFragment.ICloseCallBack() { // from class: com.dtf.wish.ui.WishShowPresenter.4
            @Override // com.dtf.face.api.IDTFragment.ICloseCallBack
            public void onBack() {
            }

            @Override // com.dtf.face.api.IDTFragment.ICloseCallBack
            public void onClose() {
                WishShowPresenter.this.showExitWishConfirmDlg();
            }
        };
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    public String getPromptTitle(int i, Bundle bundle) {
        return (i == 17 || i == 0) ? getString(R.string.dtf_stack_time) : super.getPromptTitle(i, bundle);
    }

    public String getString(int i) {
        return this.mActivity.getString(i);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    public ZimValidateCallback getValidateCallback() {
        return new FaceValidateCallBack() { // from class: com.dtf.wish.ui.WishShowPresenter.6
            @Override // com.dtf.face.request.impl.FaceValidateCallBack, com.dtf.face.request.VerifyTask.VerifyCallBack
            public boolean onContentUploadFailed(VerifyTask verifyTask, List<Pair<Integer, String>> list) {
                Object obj;
                for (Pair<Integer, String> pair : list) {
                    if (pair != null && (obj = pair.second) != null && ((String) obj).contains("_wish_voice_")) {
                        return true;
                    }
                }
                return false;
            }

            @Override // com.dtf.face.request.impl.FaceValidateCallBack, com.dtf.face.request.VerifyTask.VerifyCallBack
            public void onContentUploadSuccess() {
                super.onContentUploadSuccess();
                if (WishShowPresenter.this.videoFileIds.size() <= 0) {
                    FileUtil.deleteDirChildren(WishShowPresenter.this.wishWorkPath);
                    return;
                }
                VerifyTask verifyTask = WishShowPresenter.this.verifyTask;
                if (verifyTask != null) {
                    verifyTask.uploadOSSExtraContent();
                }
            }

            @Override // com.dtf.face.request.impl.FaceValidateCallBack, com.dtf.face.request.VerifyTask.VerifyCallBack
            public boolean onExtraContentUploadFailed() {
                onExtraContentUploadSuccess();
                return true;
            }

            @Override // com.dtf.face.request.impl.FaceValidateCallBack, com.dtf.face.request.VerifyTask.VerifyCallBack
            public void onExtraContentUploadSuccess() {
                y yVar = WishShowPresenter.this.evidenceStatus;
                synchronized (yVar) {
                    yVar.d = true;
                }
                WishShowPresenter wishShowPresenter = WishShowPresenter.this;
                wishShowPresenter.uiControlHandler.removeCallbacks(wishShowPresenter.isWishAllFinish);
                WishShowPresenter wishShowPresenter2 = WishShowPresenter.this;
                wishShowPresenter2.uiControlHandler.post(wishShowPresenter2.isWishAllFinish);
                FileUtil.deleteDirChildren(WishShowPresenter.this.wishWorkPath);
            }

            @Override // com.dtf.face.request.impl.FaceValidateCallBack
            public void sendErrorCode(String str, String str2) {
                WishShowPresenter.this.sendErrorCode(str, str2);
            }
        };
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    public VerifyTask getVerifyTask(boolean z) {
        VerifyContent verifyContent;
        VerifyTask verifyTask = super.getVerifyTask(z);
        this.verifyTask = verifyTask;
        if (z && verifyTask != null && (verifyContent = verifyTask.verifyContent) != null) {
            verifyContent.setUploadExtraSameTime(true);
        }
        return this.verifyTask;
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter, com.dtf.face.ui.toyger.IPresenter
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1001) {
            this.isResumeFromPermissionRequest = true;
            if (i2 != -1) {
                showErrorMsg(ToygerConst.ZcodeConstants.ZCODE_NO_SCREEN_PERMISSION);
                return;
            }
            j jVar = this.wishRecordControl;
            String strA = i.a(this.wishWorkPath, this.currentWishIndex, this.currentItemIndex, ToygerConst.TOYGER_VERIFY_FILE_EXT_MP4);
            String strA2 = i.a(this.wishWorkPath, this.currentWishIndex, this.currentItemIndex, SDKConstants.FORMAT_WAV);
            jVar.getClass();
            Intent intent2 = new Intent(jVar.f, (Class<?>) EvidenceService.class);
            intent2.setAction("ACTION_INIT");
            intent2.putExtra("INTENT_RESULT_CODE", i2);
            int i3 = jVar.j;
            if (i3 == 0) {
                int i4 = jVar.f.getResources().getDisplayMetrics().widthPixels;
                jVar.j = i4;
                if (i4 > 720) {
                    jVar.j = 720;
                }
                i3 = jVar.j;
            }
            intent2.putExtra("INTENT_WIDTH", i3);
            int i5 = jVar.k;
            if (i5 == 0) {
                DisplayMetrics displayMetrics = jVar.f.getResources().getDisplayMetrics();
                int i6 = displayMetrics.heightPixels;
                jVar.k = i6;
                int i7 = displayMetrics.widthPixels;
                if (i7 > 720) {
                    jVar.k = (int) (((i6 * 1.0f) * 720.0f) / i7);
                }
                i5 = jVar.k;
            }
            intent2.putExtra("INTENT_HEIGHT", i5);
            intent2.putExtra("INTENT_VIDEO_PATH", strA);
            intent2.putExtra("INTENT_AUDIO_PATH", strA2);
            VoiceConfig voiceConfig = jVar.l.getVoiceConfig();
            if (voiceConfig != null && voiceConfig.getColl() != null) {
                intent2.putExtra("INTENT_AUDIO_CHANNEL_COUNT", voiceConfig.getColl().channelNum);
                intent2.putExtra("INTENT_AUDIO_BIT_RATE", voiceConfig.getColl().sampleBit);
                intent2.putExtra("INTENT_AUDIO_SAMPLE_RATE", voiceConfig.getColl().sampleFreq);
                intent2.putExtra("INTENT_AUDIO_MINI_DB", voiceConfig.getColl().minDb);
            }
            intent2.putExtra("INTENT_FAST_MODE", true);
            jVar.d = true;
            intent2.putExtras(intent);
            jVar.f.bindService(intent2, jVar.c, 1);
            jVar.e.e = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042  */
    @Override // com.dtf.face.ui.toyger.FaceShowPresenter, com.dtf.face.ui.toyger.IPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(IDTFragment iDTFragment, Activity activity) {
        String str;
        super.onCreate(iDTFragment, activity);
        IDTWishFragment iDTWishFragment = (IDTWishFragment) this.mBizFragment;
        this.wishFragment = iDTWishFragment;
        iDTWishFragment.setWishTriggerCallBack(this);
        if (activity == null) {
            str = null;
        } else {
            str = activity.getCacheDir().getAbsolutePath() + File.separator + "Wish";
            File file = new File(str);
            if (!file.exists() && !file.mkdir()) {
            }
        }
        this.wishWorkPath = str;
        if (TextUtils.isEmpty(str)) {
            sendErrorCode("Z7001");
        } else {
            FileUtil.deleteDirChildren(this.wishWorkPath);
        }
        j jVar = new j(activity, this.wishItemStatusTrace, this, needScreenEvidence());
        this.wishRecordControl = jVar;
        IWishPresenter.IWishControlCallback iWishControlCallback = this.wishControlCallback;
        if (iWishControlCallback != null) {
            jVar.l = iWishControlCallback;
        }
        RecordService.getInstance().recordEvent(2, "wishLifeCycle", "type", "onCreate");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // com.dtf.face.ui.toyger.FaceShowPresenter, com.dtf.face.ui.toyger.IPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() throws IllegalStateException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        RecordService.getInstance().recordEvent(2, "wishLifeCycle", "type", "onDestroy");
        y yVar = this.evidenceStatus;
        synchronized (yVar) {
            z = yVar.c;
        }
        if (z) {
            y yVar2 = this.evidenceStatus;
            synchronized (yVar2) {
                z4 = yVar2.d;
            }
            if (z4) {
                RecordService.getInstance().recordEvent(2, "wishFinish", "verifySuccess", String.valueOf(true), "evidenceSuccess", String.valueOf(true));
            } else {
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[8];
                strArr[0] = "verifySuccess";
                y yVar3 = this.evidenceStatus;
                synchronized (yVar3) {
                    z2 = yVar3.c;
                }
                strArr[1] = String.valueOf(z2);
                strArr[2] = "evidenceSuccess";
                y yVar4 = this.evidenceStatus;
                synchronized (yVar4) {
                    z3 = yVar4.d;
                }
                strArr[3] = String.valueOf(z3);
                strArr[4] = "taskName";
                strArr[5] = this.currentWishItems.get(this.currentWishIndex).getQuestion();
                strArr[6] = "taskIndex";
                strArr[7] = this.currentWishIndex + "|" + this.currentItemIndex;
                recordService.recordEvent(2, "wishFinish", strArr);
            }
        }
        j jVar = this.wishRecordControl;
        q qVar = jVar.b;
        if (qVar != null) {
            qVar.cancelRecord();
        }
        VoiceFacade voiceFacade = jVar.a;
        if (voiceFacade != null) {
            voiceFacade.cancelRecord();
        }
        if (jVar.b != null) {
            try {
                jVar.f.unbindService(jVar.c);
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
            jVar.b = null;
        }
        super.onDestroy();
    }

    public void onItemReset() {
        int i = this.currentItemIndex - 1;
        this.currentItemIndex = i;
        this.wishFragment.onWishItemVerify(i);
        y yVar = this.evidenceStatus;
        synchronized (yVar) {
            if (yVar.a.size() > 0) {
                yVar.b -= yVar.a.remove(r1.size() - 1).durationMills;
            }
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter, com.dtf.face.ui.toyger.IPresenter
    public void onPause() {
        this.pageStatus = 1;
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter, com.dtf.face.ui.toyger.IPresenter
    public void onResume() {
        if (this.isResumeFromPermissionRequest || this.pageStatus == 1) {
            this.pageStatus = 0;
        } else {
            super.onResume();
            if (needScreenEvidence() && !this.wishItemStatusTrace.e) {
                RecordService.getInstance().recordEvent(2, "wishLifeCycle", "status", "Screen permission not granted");
                ArrayList arrayList = new ArrayList();
                arrayList.add("media_projection");
                IDTUIListener uiCustomListener = ToygerConfig.getInstance().getUiCustomListener();
                if ((uiCustomListener == null || !uiCustomListener.onPermissionRequest(this.mActivity, arrayList, ToygerConst.TOYGER_WISH)) && !sHasShowPermissionToast && ToygerConfig.getInstance().getBaseDTUIListener().onPermissionRequest(this.mActivity, arrayList, ToygerConst.TOYGER_WISH)) {
                    sHasShowPermissionToast = true;
                }
                if (this.mediaProjectionManager == null) {
                    this.mediaProjectionManager = (MediaProjectionManager) this.mActivity.getApplicationContext().getSystemService("media_projection");
                }
                this.mActivity.startActivityForResult(this.mediaProjectionManager.createScreenCaptureIntent(), 1001);
            }
        }
        this.isResumeFromPermissionRequest = false;
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter, com.dtf.face.ui.toyger.IPresenter
    public void onViewAttach(IDTFragment iDTFragment, Activity activity) {
        IDTWishFragment.WishContent wishContent;
        IDTWishFragment.WishMode wishMode;
        super.onViewAttach(iDTFragment, activity);
        if (this.wishControlCallback == null) {
            RecordService.getInstance().recordEvent(2, "wishLifeCycle", "type", "wishControlCallback null");
            sendErrorCode("Z7001");
            return;
        }
        RecordService.getInstance().recordEvent(2, "wishLifeCycle", "type", "onViewAttach");
        if (this.wishControlCallback.getWishConfig() != null) {
            List<WishConfig.WishContent> list = this.wishControlCallback.getWishConfig().wishContent;
            if (list != null) {
                wishContent = new IDTWishFragment.WishContent();
                ArrayList arrayList = new ArrayList();
                wishContent.setWishes(arrayList);
                for (WishConfig.WishContent wishContent2 : list) {
                    IDTWishFragment.Wish wish = new IDTWishFragment.Wish();
                    wish.setWishTitle(wishContent2.recognizeTypeName);
                    if (!TextUtils.isEmpty(wishContent2.recognizeType)) {
                        String str = wishContent2.recognizeType;
                        str.hashCode();
                        str.hashCode();
                        switch (str) {
                            case "registerMode":
                                ToygerConfig.getInstance().setFlowCode("multifactorRegisterRecorde");
                                wishMode = IDTWishFragment.WishMode.REGISTER_MODE;
                                break;
                            case "qaMode":
                                ToygerConfig.getInstance().setFlowCode("multifactorQARecorde");
                                wishMode = IDTWishFragment.WishMode.QA_MODE;
                                break;
                            case "codeMode":
                                ToygerConfig.getInstance().setFlowCode("multifactorRegisterRecorde");
                                wishMode = IDTWishFragment.WishMode.CODE_MODE;
                                break;
                            case "readMode":
                                ToygerConfig.getInstance().setFlowCode("multifactorReadRecorde");
                                wishMode = IDTWishFragment.WishMode.FOLLOW_READ_MODE;
                                break;
                        }
                        wish.setWishMode(wishMode);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (WishConfig.WishItem wishItem : wishContent2.content) {
                        IDTWishFragment.Item item = new IDTWishFragment.Item();
                        item.setAnswerType(wishItem.answerType).setQuestion(wishItem.question).setAnswerTitle(wishItem.answerTitle).setTime(wishItem.time);
                        arrayList2.add(item);
                    }
                    wish.setContent(arrayList2);
                    ToygerConfig.getInstance().setMultifactorTotal(String.valueOf(arrayList2.size()));
                    arrayList.add(wish);
                }
            } else {
                wishContent = null;
            }
            this.wishContent = wishContent;
            this.wishFragment.onWishContentUpdate(wishContent);
            onWishReset();
        }
    }

    @Override // com.dtf.voice.api.IVoiceCallBack
    public void onVoiceResponse(final VoiceResponse voiceResponse) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.uiControlHandler.postAtFrontOfQueue(new Runnable() { // from class: com.dtf.wish.ui.WishShowPresenter.7
                @Override // java.lang.Runnable
                public void run() {
                    WishShowPresenter.this.onVoiceResponse(voiceResponse);
                }
            });
            return;
        }
        if (voiceResponse == null || "Z7001".equals(voiceResponse.reason)) {
            return;
        }
        if (!SDKConstants.ZCodeConstants.ZCODE_RECORDER_OCCUPY.equals(voiceResponse.reason) && this.wishItemStatusTrace.a <= 0) {
            voiceResponse.reason = SDKConstants.ZCodeConstants.RECORDER_LIP_CHECK_FAILED;
        }
        String str = voiceResponse.reason;
        if (str == null || SDKConstants.ZCodeConstants.ZCODE_RECORDER_INIT_ERROR.equals(str)) {
            sendErrorCode("Z7001");
            return;
        }
        if (this.wishRecordControl.d) {
            if (!SDKConstants.ZCodeConstants.RECORDER_FAST_CHECK.equals(voiceResponse.msg)) {
                y yVar = this.evidenceStatus;
                synchronized (yVar) {
                    yVar.e = true;
                }
                synchronized (this.wishVerifyWait) {
                    if (this.evidenceStatus.a()) {
                        RecordService.getInstance().recordEvent(2, "wishLifeCycle", "type", "CanGotoVerify");
                        this.wishVerifyWait.notifyAll();
                    }
                }
                return;
            }
            y yVar2 = this.evidenceStatus;
            synchronized (yVar2) {
                yVar2.e = false;
            }
        }
        if (SDKConstants.ZCodeConstants.ZCODE_RECORD_SUCCESS.equals(voiceResponse.reason)) {
            this.wishItemStatusTrace.d = true;
        }
        if (!this.wishItemStatusTrace.d) {
            showErrorMsg(voiceResponse.reason);
            this.wishFragment.onWishItemReset();
            return;
        }
        y yVar3 = this.evidenceStatus;
        synchronized (yVar3) {
            yVar3.a.add(voiceResponse);
            yVar3.b += voiceResponse.durationMills;
        }
        RecordService.getInstance().recordEvent(2, "recordFinish", "type", this.currentWish.getWishMode().getType(), "taskName", this.currentWishItems.get(this.currentWishIndex).getQuestion(), "taskIndex", this.currentWishIndex + "|" + this.currentItemIndex, "recordSize", String.valueOf(this.evidenceStatus.a.size()), "isSuccess", "true");
        checkNextWishItem();
    }

    public void onWishReset() {
        this.wishItemStatusTrace.a();
        y yVar = this.evidenceStatus;
        yVar.a.clear();
        yVar.b = 0L;
        yVar.c = false;
        yVar.d = false;
        yVar.f = false;
        yVar.e = true;
        this.currentWishIndex = 0;
        this.currentItemIndex = 0;
        ToygerConfig.getInstance().setMultifactorCurrent(String.valueOf(this.currentItemIndex));
        IDTWishFragment.Wish wish = this.wishContent.getWishes().get(this.currentWishIndex);
        this.currentWish = wish;
        this.currentWishItems = wish.getContent();
        this.wishFragment.onWishVerify(this.currentWishIndex);
        this.wishFragment.onWishItemVerify(this.currentItemIndex);
        this.wishFragment.onWishItemReset();
        FileUtil.deleteDirChildren(this.wishWorkPath);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    public void retryFaceScan() {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sendErrorCode(String str, String str2) {
        boolean z;
        if ("Z5120".equals(str)) {
            y yVar = this.evidenceStatus;
            synchronized (yVar) {
                if (yVar.c) {
                    z = yVar.d;
                }
            }
            if (!z && this.videoFileIds.size() > 0) {
                y yVar2 = this.evidenceStatus;
                synchronized (yVar2) {
                    yVar2.c = true;
                }
                this.uiControlHandler.removeCallbacks(this.isWishAllFinish);
                this.uiControlHandler.post(this.isWishAllFinish);
                return;
            }
        }
        super.sendErrorCode(str, str2);
    }

    @Override // com.dtf.face.ui.toyger.IWishPresenter
    public void setWishControlCallback(IWishPresenter.IWishControlCallback iWishControlCallback) {
        this.wishControlCallback = iWishControlCallback;
        j jVar = this.wishRecordControl;
        if (jVar != null) {
            jVar.l = iWishControlCallback;
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowPresenter
    public void showFaceTips(int i, int i2, Bundle bundle) {
        super.showFaceTips(i, i2, bundle);
        boolean z = true;
        if (bundle != null) {
            if (this.wishItemStatusTrace.a <= 0 && bundle.getBoolean(ToygerConst.TOYGER_UI_MSG_LIP_MOVEMENT)) {
                z zVar = this.wishItemStatusTrace;
                zVar.getClass();
                zVar.a = System.currentTimeMillis();
            }
            int i3 = bundle.getInt(ToygerConst.TOYGER_UI_FACE_ID, -1);
            if (this.wishItemStatusTrace.i == -1) {
                this.wishItemStatusTrace.i = i3;
            } else if (this.wishItemStatusTrace.i != i3) {
                this.wishControlCallback.setCanHandleHighQualityImage(false);
                this.isWishStatusEnable = false;
                z zVar2 = this.wishItemStatusTrace;
                if (this.currentItemIndex <= 0 && !zVar2.b) {
                    z = false;
                }
                zVar2.g = z;
                this.uiControlHandler.removeCallbacks(this.disableWishStatusCheck);
                this.uiControlHandler.removeCallbacks(this.enableWishStatusCheck);
                this.uiControlHandler.post(this.disableWishStatusCheck);
                this.wishItemStatusTrace.i = i3;
                return;
            }
        }
        if (isCurrentStatusHasFace(i)) {
            if (this.isWishStatusEnable) {
                return;
            }
            this.isWishStatusEnable = true;
            this.uiControlHandler.removeCallbacks(this.disableWishStatusCheck);
            this.uiControlHandler.removeCallbacks(this.enableWishStatusCheck);
            this.uiControlHandler.postDelayed(this.enableWishStatusCheck, 500L);
            return;
        }
        if (this.isWishStatusEnable) {
            this.wishControlCallback.setCanHandleHighQualityImage(false);
            z zVar3 = this.wishItemStatusTrace;
            if (this.currentItemIndex <= 0 && !zVar3.b) {
                z = false;
            }
            zVar3.g = z;
            this.isWishStatusEnable = false;
            this.uiControlHandler.removeCallbacks(this.disableWishStatusCheck);
            this.uiControlHandler.removeCallbacks(this.enableWishStatusCheck);
            this.uiControlHandler.postDelayed(this.disableWishStatusCheck, 200L);
        }
    }

    @Override // com.dtf.wish.api.IDTWishFragment.IWishCallBack
    public boolean startRecordWish() throws IllegalStateException, IOException {
        q qVar;
        if (this.isWishStatusEnable && this.currentItemIndex != this.currentWishItems.size()) {
            z zVar = this.wishItemStatusTrace;
            if ((zVar.f && !zVar.b) || zVar.h) {
                j jVar = this.wishRecordControl;
                String strA = i.a(this.wishWorkPath, this.currentWishIndex, this.currentItemIndex, SDKConstants.FORMAT_WAV);
                String strA2 = i.a(this.wishWorkPath, this.currentWishIndex, this.currentItemIndex, ToygerConst.TOYGER_VERIFY_FILE_EXT_MP4);
                z zVar2 = jVar.e;
                zVar2.b = true;
                zVar2.c = false;
                zVar2.d = false;
                z zVar3 = jVar.e;
                zVar3.a = -1L;
                System.currentTimeMillis();
                zVar3.h = false;
                if (!jVar.h) {
                    VoiceFacade.install(jVar.f);
                    jVar.a = new VoiceFacade(jVar.f);
                    VoiceConfig voiceConfig = jVar.l.getVoiceConfig();
                    HashMap map = new HashMap();
                    if (voiceConfig != null && voiceConfig.getColl() != null) {
                        map.put(VoiceFacade.ZIM_EXT_PARAMS_KEY_CHANNEL_COUNT, String.valueOf(voiceConfig.getColl().channelNum));
                        map.put(VoiceFacade.ZIM_EXT_PARAMS_KEY_SAMPLE_RATE, String.valueOf(voiceConfig.getColl().sampleFreq));
                        map.put(VoiceFacade.ZIM_EXT_PARAMS_KEY_BIT, String.valueOf(voiceConfig.getColl().sampleBit));
                        map.put(VoiceFacade.ZIM_EXT_PARAMS_KEY_MIN_DB, String.valueOf(voiceConfig.getColl().minDb));
                        map.put(VoiceFacade.ZIM_EXT_PARAMS_KEY_FILE_PATH, strA);
                    }
                    jVar.a.startRecord(jVar.l.getBizId(), map, jVar.g);
                } else if (jVar.e.e && (qVar = jVar.b) != null) {
                    qVar.a(strA2, strA);
                }
                RecordService.getInstance().recordEvent(2, "recordBegin", "type", this.currentWish.getWishMode().getType(), "taskName", this.currentWishItems.get(this.currentWishIndex).getQuestion(), "taskIndex", this.currentWishIndex + "|" + this.currentItemIndex);
                beginRecordAndTimeUpdate();
                return true;
            }
        }
        return false;
    }
}
