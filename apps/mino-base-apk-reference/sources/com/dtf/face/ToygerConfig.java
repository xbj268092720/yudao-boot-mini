package com.dtf.face;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.api.IDTLoadingFragment;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.AndroidDocConfig;
import com.dtf.face.config.Coll;
import com.dtf.face.config.CustomUIConfig;
import com.dtf.face.config.IConstValues;
import com.dtf.face.config.NavigatePage;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.config.Protocol;
import com.dtf.face.config.ProtocolContent;
import com.dtf.face.config.SDKAction;
import com.dtf.face.config.SceneEnv;
import com.dtf.face.config.SolutionConfig;
import com.dtf.face.config.WishConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.model.NetworkEnv;
import com.dtf.face.security.SecurityExt;
import com.dtf.face.ui.BaseDTUIListener;
import com.dtf.face.ui.ZimActivityLifeCircle;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.InputStreamUtils;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.ModelDownloadUtil;
import com.dtf.face.verify.IFlowCheck;
import com.dtf.face.verify.IOcrResultCallback;
import com.dtf.face.verify.IVerifyResultCallBack;
import com.dtf.toyger.base.face.ToygerFaceAlgorithmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class ToygerConfig {
    private static ToygerConfig sConfig;
    private OSSConfig aliyunOssConfig;
    private Protocol androidClientProtocol;
    private String apdidDeviceToken;
    private boolean chameleonFrameEnable;
    private Context context;
    private CustomUIConfig customUIConfig;
    private String customerLan;
    private Class<? extends IDTFragment> elemeFragmentClz;
    private IFlowCheck flowCheck;
    private String guardToken;
    private boolean isLand;
    private JSONObject jsonCustomGuideConfig;
    private String mainBucketName;
    private String metaInfo;
    private NetworkEnv networkEnv;
    private List<byte[]> ocrBitmaps;
    private IOcrResultCallback ocrResultCallback;
    private int optionalImageCount;
    private String previewTrace;
    private String rareIdNumber;
    private String rareName;
    private IVerifyResultCallBack resultCallBack;
    private WeakReference<Context> startContext;
    private Class<? extends IDTFragment> uiCustomFragment;
    private IDTUIListener uiCustomListener;
    private Class<? extends IDTLoadingFragment> uiCustomLoadingFragment;
    private boolean useMsgBox;
    private String verifyKind;
    private WishConfig wishConfig;
    private Class<? extends IDTFragment> wishFragmentClz;
    private Class wishPresenterClz;
    private String zimId;
    private BaseDTUIListener baseDTUIListener = new BaseDTUIListener();
    private int timeoutFoInit = 20;
    private int timeoutForVerify = 20;
    private boolean needEncryption = true;
    private AtomicBoolean hasExit = new AtomicBoolean(false);
    private boolean isClientOpenVideo = false;
    private boolean isServerOpenVideo = false;
    private Map<String, String> retCodeMessageMap = new HashMap();
    private boolean enableImmersive = false;
    private int needNearFar = -1;
    private String finalBucket = "";
    private long ossExpires = -1;
    private boolean okHttpOpt = false;
    private String flowCode = "";
    private String nfcReadCount = "0";
    private String multifactorTotal = "0";
    private String multifactorCurrent = "0";
    private String ocrFlowCode = "";
    private long loadingStartTime = 0;
    private String product = ToygerConst.PRODUCT_ANT;

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ToygerConfig.this.resultCallBack != null) {
                ToygerConfig.this.resultCallBack.sendResAndExit(this.a, this.b);
            }
        }
    }

    private ToygerConfig() {
    }

    public static ToygerConfig getInstance() {
        if (sConfig == null) {
            synchronized (ToygerConfig.class) {
                if (sConfig == null) {
                    sConfig = new ToygerConfig();
                }
            }
        }
        return sConfig;
    }

    public void addCodeMessage(String str, String str2) {
        if (str != null) {
            this.retCodeMessageMap.put(str, str2);
        }
    }

    public String buildCustomUIConfig(int i, String str) {
        RecordService.getInstance().recordEvent(2, "customContent", "type", "ui", "paramType", String.valueOf(i));
        CustomUIConfig customConfig = CustomConfigUtil.setCustomConfig(i, str);
        if (customConfig.isValid()) {
            this.customUIConfig = customConfig;
        }
        return customConfig.getErrMsg();
    }

    public void exitFlowVerify(String str, String str2) {
        if (ToygerConst.ZcodeConstants.ZCODE_NET_MODEL_DOWNLOAD_FAILED.equals(str)) {
            ModelDownloadUtil.cleanLocalModel(getInstance().getContext());
        }
        RecordService.getInstance().recordEvent(2, "sendErrorCode", RecordConst.LOG_ERR_CODE, str);
        if (!RecordService.NEED_FILE_LOG) {
            RecordService.getInstance().flush(true);
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            new Handler(Looper.getMainLooper()).post(new a(str, str2));
            return;
        }
        IVerifyResultCallBack iVerifyResultCallBack = this.resultCallBack;
        if (iVerifyResultCallBack != null) {
            iVerifyResultCallBack.sendResAndExit(str, str2);
        }
    }

    public boolean expiredCheck(String str, String str2, long j, String str3) {
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !str.equalsIgnoreCase(getZimId())) {
            RecordService recordService = RecordService.getInstance();
            String[] strArr = new String[8];
            strArr[0] = "certifyId";
            z = true;
            strArr[1] = str;
            strArr[2] = "actionName";
            strArr[3] = str2;
            strArr[4] = "cost";
            strArr[5] = String.valueOf(j);
            strArr[6] = RecordConst.LOG_ERR_MSG;
            if (TextUtils.isEmpty(str3)) {
                str3 = "NULL";
            }
            strArr[7] = str3;
            recordService.recordEvent(4, "expiredCertification", strArr);
        }
        return z;
    }

    public OSSConfig getAliyunOssConfig() {
        return this.aliyunOssConfig;
    }

    public AndroidClientConfig getAndroidClientConfig() {
        ProtocolContent protocolContent;
        Protocol protocol = this.androidClientProtocol;
        if (protocol == null || (protocolContent = protocol.protocolContent) == null) {
            return null;
        }
        return protocolContent.androidClientConfig;
    }

    public AndroidDocConfig getAndroidDocConfig() {
        ProtocolContent protocolContent;
        Protocol protocol = this.androidClientProtocol;
        if (protocol == null || (protocolContent = protocol.protocolContent) == null) {
            return null;
        }
        return protocolContent.docConfig;
    }

    public String getApdidDeviceToken() {
        return this.apdidDeviceToken;
    }

    public IDTUIListener getBaseDTUIListener() {
        return this.baseDTUIListener;
    }

    public int getCaptureFrameLimit() {
        Coll coll;
        int captureFrameLimit;
        AndroidClientConfig androidClientConfig = getAndroidClientConfig();
        if (androidClientConfig == null || (coll = androidClientConfig.getColl()) == null || (captureFrameLimit = coll.getCaptureFrameLimit()) <= 0) {
            return 30;
        }
        return Math.max(captureFrameLimit, 10);
    }

    public NavigatePage getClientNavigatePage() {
        ProtocolContent protocolContent;
        AndroidClientConfig androidClientConfig;
        Protocol protocol = this.androidClientProtocol;
        if (protocol == null || (protocolContent = protocol.protocolContent) == null) {
            return null;
        }
        SolutionConfig solutionConfig = protocolContent.solutionConfig;
        NavigatePage navigatePage = solutionConfig != null ? solutionConfig.navi : null;
        return (navigatePage != null || (androidClientConfig = protocolContent.androidClientConfig) == null) ? navigatePage : androidClientConfig.getNavi();
    }

    public ProtocolContent getClientProtocolContent() {
        Protocol protocol = this.androidClientProtocol;
        if (protocol != null) {
            return protocol.protocolContent;
        }
        return null;
    }

    public Context getContext() {
        if (this.context == null) {
            setContext(ZimActivityLifeCircle.getInstance().getTopActivity());
            if (!this.hasExit.getAndSet(true)) {
                exitFlowVerify(ToygerConst.ZcodeConstants.ZCODE_CONTEXT_IS_NULL, null);
            }
        }
        return this.context;
    }

    public CustomUIConfig getCustomUIConfig() {
        return this.customUIConfig;
    }

    public String getCustomerLan() {
        if (this.customerLan == null) {
            this.customerLan = MobileUtil.getSystemLanguageWithoutRegion();
        }
        return this.customerLan;
    }

    public AndroidDocConfig getDocConfig() {
        ProtocolContent protocolContent;
        AndroidDocConfig androidDocConfig;
        Protocol protocol = this.androidClientProtocol;
        if (protocol == null || (protocolContent = protocol.protocolContent) == null || (androidDocConfig = protocolContent.docConfig) == null) {
            return null;
        }
        return androidDocConfig;
    }

    public OSSConfig getDtOssConfig() {
        ProtocolContent protocolContent;
        Protocol protocol = this.androidClientProtocol;
        if (protocol == null || (protocolContent = protocol.protocolContent) == null) {
            return null;
        }
        return protocolContent.dtOSSConfig;
    }

    public Class<? extends IDTFragment> getElemeFragmentClz() {
        return this.elemeFragmentClz;
    }

    public String getFinalBucket() {
        return this.finalBucket;
    }

    public String getFlowCode() {
        if (TextUtils.isEmpty(this.flowCode)) {
            this.flowCode = "init";
        }
        return this.flowCode;
    }

    public String getGuardToken() {
        String strUpdateGuardToken = updateGuardToken();
        this.guardToken = strUpdateGuardToken;
        return strUpdateGuardToken;
    }

    public JSONObject getJsonCustomGuideConfig() {
        return this.jsonCustomGuideConfig;
    }

    public long getLoadingStartTime() {
        return this.loadingStartTime;
    }

    public String getMainBucketName() {
        return this.mainBucketName;
    }

    public String getMetaInfo() {
        updateToken();
        return this.metaInfo;
    }

    public String getMultifactorCurrent() {
        return this.multifactorCurrent;
    }

    public String getMultifactorTotal() {
        return this.multifactorTotal;
    }

    public NetworkEnv getNetworkEnv() {
        return this.networkEnv;
    }

    public String getNfcReadCount() {
        return this.nfcReadCount;
    }

    public OSSConfig getOSSConfig() {
        OSSConfig oSSConfig = this.aliyunOssConfig;
        if (oSSConfig != null) {
            return oSSConfig;
        }
        OSSConfig dtOssConfig = getDtOssConfig();
        if (dtOssConfig != null) {
            this.mainBucketName = dtOssConfig.BucketName;
        }
        return dtOssConfig;
    }

    public List<byte[]> getOcrBitmaps() {
        return this.ocrBitmaps;
    }

    public IOcrResultCallback getOcrResultCallback() {
        return this.ocrResultCallback;
    }

    public int getOptionalImageCount() {
        return this.optionalImageCount;
    }

    public long getOssExpires() {
        SceneEnv sceneEnv;
        long j = this.ossExpires;
        if (j != -1) {
            return j;
        }
        AndroidClientConfig androidClientConfig = getAndroidClientConfig();
        if (androidClientConfig != null && (sceneEnv = androidClientConfig.getSceneEnv()) != null) {
            try {
                long j2 = Long.parseLong(sceneEnv.sysTime);
                if (j2 != 0) {
                    this.ossExpires = (j2 / 1000) + 900;
                } else {
                    RecordService.getInstance().recordEvent(3, "ossExpiresException", RecordConst.LOG_ERR_MSG, "sysTime is null");
                }
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(3, "ossExpiresException", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            }
        }
        return this.ossExpires;
    }

    public String getPreviewTrace() {
        return this.previewTrace;
    }

    public String getRareIdNumber() {
        return this.rareIdNumber;
    }

    public String getRareName() {
        return this.rareName;
    }

    public String getRetMessageSub(String str) {
        String str2;
        if (str.startsWith(ToygerConst.ZcodeConstants.ZCODE_VERIFY_FAIL_PREFIX)) {
            str = str.replace(ToygerConst.ZcodeConstants.ZCODE_VERIFY_FAIL_PREFIX, "");
        }
        String serverRetMessageSub = getInstance().getServerRetMessageSub(str);
        if (!TextUtils.isEmpty(serverRetMessageSub)) {
            return serverRetMessageSub;
        }
        try {
            JSONObject object = JSONObject.parseObject(InputStreamUtils.input2String(this.context.getResources().getAssets().open("dtf_code_config.json")));
            if (object.containsKey(str)) {
                str2 = object.getString(str) + "（" + str + ")";
            } else {
                if (!object.containsKey(str + "-Android")) {
                    RecordService.getInstance().recordEvent(4, "errConfigParseError", "msg", str + "'s reason is not exist.");
                    return serverRetMessageSub;
                }
                str2 = object.getString(str + "-Android") + "（" + str + ")";
            }
            return str2;
        } catch (Throwable unused) {
            return serverRetMessageSub;
        }
    }

    public String getServerRetMessageSub(String str) {
        return this.retCodeMessageMap.get(str);
    }

    public Context getStartContext() {
        WeakReference<Context> weakReference = this.startContext;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public String getSuitableType() {
        HashMap<String, String> map;
        AndroidClientConfig androidClientConfig = getAndroidClientConfig();
        return (androidClientConfig == null || (map = androidClientConfig.suitable) == null || !map.containsKey(IConstValues.SUITABLE_TYPE_KEY)) ? "0" : androidClientConfig.suitable.get(IConstValues.SUITABLE_TYPE_KEY);
    }

    public int getTimeoutFoInit() {
        return this.timeoutFoInit;
    }

    public int getTimeoutForVerify() {
        return this.timeoutForVerify;
    }

    public Class<? extends IDTLoadingFragment> getUiCustomFaceloadingFragment() {
        return this.uiCustomLoadingFragment;
    }

    public Class<? extends IDTFragment> getUiCustomFragment() {
        return this.uiCustomFragment;
    }

    public IDTUIListener getUiCustomListener() {
        return this.uiCustomListener;
    }

    public WishConfig getWishConfig() {
        return this.wishConfig;
    }

    public Class<? extends IDTFragment> getWishFragmentClz() {
        return this.wishFragmentClz;
    }

    public Class getWishPresenterClz() {
        return this.wishPresenterClz;
    }

    public String getZimId() {
        return this.zimId;
    }

    public boolean gotoNextFlow(Context context, String str, String str2, Map<String, Object> map) {
        IFlowCheck iFlowCheck = this.flowCheck;
        if (iFlowCheck != null) {
            return iFlowCheck.gotoNextFlow(context, str, str2, map);
        }
        return false;
    }

    public void initNeedEncryption() {
        AndroidClientConfig androidClientConfig = getAndroidClientConfig();
        if (androidClientConfig == null || androidClientConfig.getUpload() == null) {
            return;
        }
        this.needEncryption = !androidClientConfig.getUpload().encryptionDegrade;
    }

    public boolean isAntDigital() {
        return this.product.equals(ToygerConst.PRODUCT_ANT);
    }

    public boolean isChameleonFrameEnable() {
        return this.chameleonFrameEnable;
    }

    public boolean isClientOpenVideo() {
        return this.isClientOpenVideo;
    }

    public boolean isElemUI() {
        AndroidClientConfig androidClientConfig = getAndroidClientConfig();
        return androidClientConfig != null && androidClientConfig.getUi() == 993;
    }

    public boolean isEnableImmersive() {
        return this.enableImmersive;
    }

    public boolean isForceUseOss() {
        OSSConfig oSSConfig = this.aliyunOssConfig;
        return oSSConfig != null && oSSConfig.useOSSAsPossible;
    }

    public boolean isLand() {
        return this.isLand;
    }

    public boolean isNFCMode() {
        ProtocolContent protocolContent;
        AndroidDocConfig androidDocConfig;
        Protocol protocol = this.androidClientProtocol;
        return (protocol == null || (protocolContent = protocol.protocolContent) == null || (androidDocConfig = protocolContent.docConfig) == null || androidDocConfig.getColl() == null || !ToygerConst.TOYGER_NFC.equals(this.androidClientProtocol.protocolContent.docConfig.getColl().opType)) ? false : true;
    }

    public boolean isNeedEncryption() {
        return this.needEncryption;
    }

    public boolean isNeedNearFar() {
        AndroidClientConfig androidClientConfig;
        JSONObject algorithm;
        if (this.needNearFar == -1 && (androidClientConfig = getInstance().getAndroidClientConfig()) != null && (algorithm = androidClientConfig.getAlgorithm()) != null) {
            JSONArray jSONArray = algorithm.getJSONArray("liveness_combination");
            if (jSONArray == null || !jSONArray.contains(ToygerFaceAlgorithmConfig.ZFACE_NEARFAR_LIVENESS)) {
                this.needNearFar = 0;
            } else {
                this.needNearFar = 1;
            }
        }
        return this.needNearFar == 1;
    }

    public boolean isOcrEnabled() {
        ArrayList<SDKAction> sdkActionList;
        AndroidClientConfig androidClientConfig = getAndroidClientConfig();
        if (androidClientConfig != null && (sdkActionList = androidClientConfig.getSdkActionList()) != null && sdkActionList.size() > 0) {
            Iterator<SDKAction> it = sdkActionList.iterator();
            while (it.hasNext()) {
                if ("ocr".equalsIgnoreCase(it.next().actionName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isOkHttpOpt() {
        return this.okHttpOpt;
    }

    public boolean isServerOpenVideo() {
        return this.isServerOpenVideo;
    }

    public boolean isUseMsgBox() {
        return this.useMsgBox;
    }

    public boolean needVideoEvidence() {
        return this.isClientOpenVideo || isServerOpenVideo();
    }

    public void release() {
        this.flowCheck = null;
        this.ocrResultCallback = null;
        this.ocrBitmaps = null;
        this.resultCallBack = null;
        this.uiCustomListener = null;
        this.customUIConfig = null;
        this.customerLan = null;
        this.jsonCustomGuideConfig = null;
        this.uiCustomLoadingFragment = null;
        this.uiCustomFragment = null;
        this.wishConfig = null;
        CustomConfigUtil.reset();
        this.retCodeMessageMap.clear();
        try {
            WeakReference<Context> weakReference = this.startContext;
            if (weakReference != null) {
                weakReference.clear();
            }
        } catch (Throwable unused) {
        }
        ClientConfigUtil.reset();
        this.isServerOpenVideo = false;
        this.enableImmersive = false;
        this.zimId = "";
        this.needNearFar = -1;
        this.ossExpires = -1L;
        this.previewTrace = null;
        this.flowCode = "";
        this.nfcReadCount = "0";
        this.multifactorTotal = "0";
        this.multifactorCurrent = "0";
        this.ocrFlowCode = "";
        this.loadingStartTime = 0L;
        this.aliyunOssConfig = null;
    }

    public void setAliyunOssConfig(OSSConfig oSSConfig) {
        this.mainBucketName = oSSConfig.BucketName;
        this.aliyunOssConfig = oSSConfig;
    }

    public void setAndroidClientProtocol(Protocol protocol) {
        ProtocolContent protocolContent;
        this.ossExpires = -1L;
        this.androidClientProtocol = protocol;
        if (protocol != null && (protocolContent = protocol.protocolContent) != null) {
            AndroidClientConfig androidClientConfig = protocolContent.androidClientConfig;
            if (androidClientConfig == null || TextUtils.isEmpty(androidClientConfig.token)) {
                FaceDataFrameInfo.info_cache = this.androidClientProtocol.protocolContent.token;
            } else {
                FaceDataFrameInfo.info_cache = this.androidClientProtocol.protocolContent.androidClientConfig.token;
            }
        }
        simpleFlagsDetect();
    }

    public void setApdidDeviceToken(String str) {
        this.apdidDeviceToken = str;
    }

    public void setChameleonFrameEnable(boolean z) {
        this.chameleonFrameEnable = z;
    }

    public void setClientOpenVideo(boolean z) {
        this.isClientOpenVideo = z;
    }

    public ToygerConfig setContext(Context context) {
        if (this.context == null && context != null) {
            this.context = context.getApplicationContext();
        }
        return this;
    }

    public void setCustomUIConfig(CustomUIConfig customUIConfig) {
        this.customUIConfig = customUIConfig;
    }

    public ToygerConfig setCustomerLan(String str) {
        this.customerLan = str;
        return this;
    }

    public void setElemeFragmentClz(Class<? extends IDTFragment> cls) {
        this.elemeFragmentClz = cls;
    }

    public void setEnableImmersive(boolean z) {
        this.enableImmersive = z;
    }

    public void setFinalBucket(String str) {
        this.finalBucket = str;
    }

    public ToygerConfig setFlowCheck(IFlowCheck iFlowCheck) {
        this.flowCheck = iFlowCheck;
        return this;
    }

    public void setFlowCode(String str) {
        this.flowCode = str;
    }

    public void setJsonCustomGuideConfig(JSONObject jSONObject) {
        if (this.jsonCustomGuideConfig == null) {
            this.jsonCustomGuideConfig = new JSONObject();
        }
        this.jsonCustomGuideConfig.putAll(jSONObject);
    }

    public void setLand(boolean z) {
        this.isLand = z;
    }

    public void setLoadingStartTime(long j) {
        if (this.loadingStartTime == 0) {
            this.loadingStartTime = j;
        }
    }

    public ToygerConfig setMetaInfo(String str) {
        this.metaInfo = str;
        return this;
    }

    public void setMultifactorCurrent(String str) {
        this.multifactorCurrent = str;
    }

    public void setMultifactorTotal(String str) {
        this.multifactorTotal = str;
    }

    public void setNetworkEnv(NetworkEnv networkEnv) {
        this.networkEnv = networkEnv;
    }

    public void setNfcReadCount(String str) {
        this.nfcReadCount = str;
    }

    public void setOcrBitmaps(List<byte[]> list) {
        this.ocrBitmaps = list;
    }

    public ToygerConfig setOcrResultCallback(IOcrResultCallback iOcrResultCallback) {
        this.ocrResultCallback = iOcrResultCallback;
        return this;
    }

    public void setOkHttpOpt(boolean z) {
        this.okHttpOpt = z;
    }

    public void setOptionalImageCount(int i) {
        this.optionalImageCount = i;
    }

    public void setPreviewTrace(String str) {
        this.previewTrace = str;
    }

    public void setProduct(String str) {
        this.product = str;
        RecordService.getInstance().resetLogFilePath();
    }

    public void setRareIdNumber(String str) {
        this.rareIdNumber = str;
    }

    public void setRareName(String str) {
        this.rareName = str;
    }

    public ToygerConfig setResultCallBack(IVerifyResultCallBack iVerifyResultCallBack) {
        this.resultCallBack = iVerifyResultCallBack;
        return this;
    }

    public ToygerConfig setServerOpenVideo(boolean z) {
        this.isServerOpenVideo = z;
        return this;
    }

    public void setStartContext(Context context) {
        WeakReference<Context> weakReference = this.startContext;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.startContext = new WeakReference<>(context);
    }

    public void setSuitableType(String str) {
        AndroidClientConfig androidClientConfig = getAndroidClientConfig();
        if (androidClientConfig != null) {
            androidClientConfig.suitable.put(IConstValues.SUITABLE_TYPE_KEY, str);
        }
    }

    public void setTimeoutFoInit(int i) {
        if (i > 0) {
            this.timeoutFoInit = i;
        }
    }

    public void setTimeoutForVerify(int i) {
        if (i > 0) {
            this.timeoutForVerify = i;
        }
    }

    public ToygerConfig setUiCustomFaceloadingFragment(Class<? extends IDTLoadingFragment> cls) {
        this.uiCustomLoadingFragment = cls;
        if (cls != null) {
            RecordService.getInstance().recordEvent(2, "customContent", "type", "guide", "msg", cls.getName());
        }
        return this;
    }

    public void setUiCustomFragment(Class<? extends IDTFragment> cls) {
        this.uiCustomFragment = cls;
        if (cls != null) {
            RecordService.getInstance().recordEvent(2, "customContent", "type", "liveness", "msg", cls.getName());
        }
    }

    public void setUiCustomListener(IDTUIListener iDTUIListener) {
        this.uiCustomListener = iDTUIListener;
    }

    public void setUseMsgBox(boolean z) {
        this.useMsgBox = z;
    }

    public ToygerConfig setVerifyKind(String str) {
        this.verifyKind = str;
        return this;
    }

    public void setWishConfig(WishConfig wishConfig) {
        if (wishConfig != null) {
            CustomConfigUtil.reset();
        }
        this.wishConfig = wishConfig;
    }

    public void setWishFragmentClz(Class<? extends IDTFragment> cls) {
        this.wishFragmentClz = cls;
    }

    public void setWishPresenterClz(Class cls) {
        this.wishPresenterClz = cls;
    }

    public void setZimId(String str) {
        this.zimId = str;
    }

    public void simpleFlagsDetect() {
        AndroidClientConfig androidClientConfig = getAndroidClientConfig();
        if (androidClientConfig == null) {
            SgomInfoManager.setSimpleFlagsDetect(true);
            return;
        }
        JSONObject simpleFlags = androidClientConfig.getSimpleFlags();
        if (simpleFlags == null || !simpleFlags.containsKey("enable") || simpleFlags.getBooleanValue("enable")) {
            SgomInfoManager.setSimpleFlagsDetect(true);
        } else {
            SgomInfoManager.setSimpleFlagsDetect(false);
        }
    }

    public String updateGuardToken() {
        String deviceToken = SecurityExt.getDeviceToken(this.zimId);
        if (deviceToken != null && !deviceToken.isEmpty()) {
            this.guardToken = deviceToken;
        }
        return this.guardToken;
    }

    public String updateToken() {
        String guardToken = getGuardToken();
        if (!TextUtils.isEmpty(this.metaInfo)) {
            try {
                JSONObject object = JSONObject.parseObject(this.metaInfo);
                object.put("guardToken", (Object) guardToken);
                this.metaInfo = object.toJSONString();
            } catch (Throwable unused) {
            }
        }
        return guardToken;
    }

    public boolean expiredCheck(String str, String str2, long j) {
        return expiredCheck(str, str2, j, null);
    }
}
