package com.dtf.voice.api;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.dtf.face.log.RecordService;
import com.dtf.voice.constant.SDKConstants;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import wishverify.a;
import wishverify.f;
import wishverify.g;
import wishverify.h;
import wishverify.i;

/* loaded from: classes.dex */
public class VoiceFacade implements IVoiceControl {
    public static final String ZIM_EXT_PARAMS_KEY_BIT = "ext_params_bit_rate";
    public static final String ZIM_EXT_PARAMS_KEY_CHANNEL_COUNT = "ext_params_channel_count";
    public static final String ZIM_EXT_PARAMS_KEY_FILE_PATH = "ext_params_file_path";
    public static final String ZIM_EXT_PARAMS_KEY_MIN_DB = "ext_params_mini_db";
    public static final String ZIM_EXT_PARAMS_KEY_RECORD_MAX_TIME = "ext_params_max_time";
    public static final String ZIM_EXT_PARAMS_KEY_RECORD_MIN_TIME = "ext_params_min_time";
    public static final String ZIM_EXT_PARAMS_KEY_SAMPLE_RATE = "ext_params_sample_rate";
    private IVoiceCallBack callBack;
    private Context context;
    private String zimID;
    private long maxTime = -1;
    private long miniTime = -1;
    private int miniDB = -1;
    private String audioPath = null;
    public f recorder = null;

    public VoiceFacade(Context context) {
        this.context = context != null ? context.getApplicationContext() : context;
    }

    private int covertParamVal(Map<String, String> map, String str, int i) {
        if (map != null && !TextUtils.isEmpty(str)) {
            String str2 = map.get(str);
            if (TextUtils.isEmpty(str2)) {
                return i;
            }
            try {
                return Integer.parseInt(str2);
            } catch (Throwable unused) {
            }
        }
        return i;
    }

    public static String getMetaInfo(Context context) {
        VoiceMetaInfo voiceMetaInfo = new VoiceMetaInfo();
        voiceMetaInfo.setVoiceSdkVersion("1.0.0");
        voiceMetaInfo.setDeviceType(Constant.SDK_OS);
        try {
            voiceMetaInfo.setAppName(context.getPackageName());
            voiceMetaInfo.setAppVersion(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
        } catch (Throwable unused) {
        }
        voiceMetaInfo.setOsVersion(Build.VERSION.RELEASE);
        try {
            return JSON.toJSONString(voiceMetaInfo);
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static void install(Context context) {
    }

    public static void recordEvent(String str, String... strArr) {
        try {
            RecordService.getInstance().recordEvent(2, str, strArr);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendResponse(VoiceResponse voiceResponse, String str) {
        if (voiceResponse == null) {
            voiceResponse = new VoiceResponse();
            voiceResponse.code = 1001;
        }
        if (TextUtils.isEmpty(voiceResponse.reason)) {
            voiceResponse.reason = str;
        }
        voiceResponse.msg = this.zimID;
        recordEvent(SDKConstants.VOICE_FACADE, "type", "voiceResponse", "response", voiceResponse.toString());
        IVoiceCallBack iVoiceCallBack = this.callBack;
        if (iVoiceCallBack != null) {
            iVoiceCallBack.onVoiceResponse(voiceResponse);
        }
    }

    @Override // com.dtf.voice.api.IVoiceControl
    public void cancelRecord() throws IllegalStateException {
        recordEvent(SDKConstants.VOICE_FACADE, "type", "cancelRecord");
        f fVar = this.recorder;
        if (fVar != null) {
            h hVar = (h) fVar;
            if (hVar.a != null) {
                hVar.k.set(true);
                hVar.i.set(false);
                hVar.j.set(false);
                hVar.l.removeCallbacksAndMessages(null);
                hVar.m.quit();
                hVar.f = 0L;
                if (hVar.a.getState() == 1) {
                    try {
                        hVar.a.stop();
                    } catch (IllegalStateException e) {
                        recordEvent(SDKConstants.VOICE_FACADE, "type", "onError", "exception", RecordService.getStackTraceString(e));
                    }
                }
                hVar.a.release();
                hVar.h.interrupt();
                g gVar = hVar.q;
                if (gVar != null) {
                    gVar.onStopRecord();
                }
            }
        }
    }

    public void destroy() {
        this.context = null;
        this.callBack = null;
        this.recorder = null;
    }

    public g getCallBack() {
        return new g() { // from class: com.dtf.voice.api.VoiceFacade.1
            public int maxDb = 0;
            public long dbLevelMatchDuration = -1;
            public long durationMills = 0;
            private volatile boolean innerExit = false;

            private VoiceResponse getVoiceResponse(String str, File file, long j) {
                String str2;
                if (VoiceFacade.this.maxTime < 0 || VoiceFacade.this.maxTime >= j) {
                    str2 = null;
                } else {
                    i.a(file);
                    str2 = SDKConstants.ZCodeConstants.RECORDER_TIME_LONG;
                }
                if (VoiceFacade.this.miniDB > 0 && str2 == null && this.maxDb < VoiceFacade.this.miniDB) {
                    i.a(file);
                    str2 = SDKConstants.ZCodeConstants.RECORDER_VOLUME_QUITE;
                }
                if (VoiceFacade.this.miniTime >= 0 && str2 == null && VoiceFacade.this.miniTime > j - this.dbLevelMatchDuration) {
                    i.a(file);
                    str2 = SDKConstants.ZCodeConstants.RECORDER_TIME_SHORT;
                }
                if (str2 == null) {
                    str2 = str;
                }
                VoiceResponse voiceResponse = new VoiceResponse();
                voiceResponse.voiceContent = file != null ? file.getAbsolutePath() : null;
                voiceResponse.voiceMD5 = null;
                voiceResponse.durationMills = j;
                voiceResponse.maxDbLevel = this.maxDb;
                voiceResponse.dbLevelMatchDurationMills = this.dbLevelMatchDuration;
                voiceResponse.code = SDKConstants.ZCodeConstants.ZCODE_RECORD_SUCCESS.equals(str2) ? 1000 : 1001;
                if (str2 != null && !str2.equals(str)) {
                    voiceResponse.reason = str2;
                }
                return voiceResponse;
            }

            public boolean canBeginRecord() {
                return true;
            }

            @Override // wishverify.g
            public void onError(a aVar) throws IllegalStateException {
                VoiceFacade.recordEvent(SDKConstants.VOICE_FACADE, "type", "onError", "exception", RecordService.getStackTraceString(aVar));
                VoiceFacade.this.sendResponse(null, aVar.a());
                this.innerExit = true;
                VoiceFacade.this.stopRecord();
                VoiceFacade.this.destroy();
            }

            @Override // wishverify.g
            public void onFinishRecord(String str, File file, long j) {
                VoiceFacade.recordEvent(SDKConstants.VOICE_FACADE, "type", "onFinishRecord");
                if (VoiceFacade.this.context == null || VoiceFacade.this.callBack == null || VoiceFacade.this.recorder == null || this.innerExit) {
                    i.a(file);
                } else {
                    VoiceFacade.this.sendResponse(getVoiceResponse(str, file, j), str);
                }
            }

            public void onPauseRecord() {
            }

            @Override // wishverify.g
            public void onRecordProgress(long j, int i) {
                this.maxDb = i;
                this.durationMills = j;
                if (this.dbLevelMatchDuration > 0 || i < VoiceFacade.this.miniDB) {
                    return;
                }
                this.dbLevelMatchDuration = j;
            }

            public void onResumeRecord() {
            }

            @Override // wishverify.g
            public void onStartRecord() {
            }

            @Override // wishverify.g
            public void onStopRecord() {
            }
        };
    }

    public f provideAudioRecorder(String str) {
        str.hashCode();
        if (str.equals(SDKConstants.FORMAT_WAV)) {
            return new h();
        }
        return null;
    }

    public IVoiceControl startRecord(String str, Map<String, String> map, IVoiceCallBack iVoiceCallBack) throws IllegalStateException, IOException {
        this.callBack = iVoiceCallBack;
        this.zimID = str;
        int iCovertParamVal = covertParamVal(map, ZIM_EXT_PARAMS_KEY_CHANNEL_COUNT, 1);
        int iCovertParamVal2 = covertParamVal(map, ZIM_EXT_PARAMS_KEY_SAMPLE_RATE, 16000);
        int iCovertParamVal3 = covertParamVal(map, ZIM_EXT_PARAMS_KEY_BIT, 16);
        this.miniDB = covertParamVal(map, ZIM_EXT_PARAMS_KEY_MIN_DB, 0);
        this.maxTime = covertParamVal(map, ZIM_EXT_PARAMS_KEY_RECORD_MAX_TIME, -1) * 1000;
        this.miniTime = covertParamVal(map, ZIM_EXT_PARAMS_KEY_RECORD_MIN_TIME, -1) * 1000;
        if (map != null) {
            this.audioPath = map.get(ZIM_EXT_PARAMS_KEY_FILE_PATH);
        }
        if (this.audioPath == null) {
            this.audioPath = this.context.getCacheDir().getAbsolutePath() + "/" + System.currentTimeMillis() + ".wav";
        }
        try {
            new File(this.audioPath).createNewFile();
            f fVarProvideAudioRecorder = provideAudioRecorder(SDKConstants.FORMAT_WAV);
            this.recorder = fVarProvideAudioRecorder;
            ((h) fVarProvideAudioRecorder).q = getCallBack();
            ((h) this.recorder).a(this.audioPath, iCovertParamVal, iCovertParamVal2, iCovertParamVal3);
            return this;
        } catch (IOException unused) {
            sendResponse(null, SDKConstants.ZCodeConstants.INVALID_OUTPUT_FILE);
            return null;
        }
    }

    @Override // com.dtf.voice.api.IVoiceControl
    public void stopRecord() throws IllegalStateException {
        recordEvent(SDKConstants.VOICE_FACADE, "type", "stopRecord");
        f fVar = this.recorder;
        if (fVar != null) {
            ((h) fVar).c();
        }
    }
}
