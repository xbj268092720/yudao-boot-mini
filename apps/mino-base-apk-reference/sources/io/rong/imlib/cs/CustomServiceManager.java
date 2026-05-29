package io.rong.imlib.cs;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IHandler;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.ModuleManager;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.cs.CustomServiceConfig;
import io.rong.imlib.cs.message.CSChangeModeMessage;
import io.rong.imlib.cs.message.CSChangeModeResponseMessage;
import io.rong.imlib.cs.message.CSEvaluateMessage;
import io.rong.imlib.cs.message.CSHandShakeMessage;
import io.rong.imlib.cs.message.CSHandShakeResponseMessage;
import io.rong.imlib.cs.message.CSLeaveMessage;
import io.rong.imlib.cs.message.CSPullEvaluateMessage;
import io.rong.imlib.cs.message.CSPullLeaveMessage;
import io.rong.imlib.cs.message.CSSuspendMessage;
import io.rong.imlib.cs.message.CSTerminateMessage;
import io.rong.imlib.cs.message.CSUpdateMessage;
import io.rong.imlib.cs.model.CSCustomServiceInfo;
import io.rong.imlib.cs.model.CSGroupItem;
import io.rong.imlib.cs.model.CustomServiceMode;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.UserInfo;
import io.rong.message.InformationNotificationMessage;
import io.rong.message.TextMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class CustomServiceManager implements ModuleManager.MessageRouter {
    private static final String TAG = "CustomServiceManager";
    private static CustomServiceManager sIns;
    private List<Class<? extends MessageContent>> csMessages;
    private HashMap<String, CustomServiceProfile> customServiceCache;
    private String failureStr;
    private boolean mInitialized;
    private Handler mainHandler;
    private OnHumanEvaluateListener onHumanEvaluateListener;
    private IRongCoreListener.OnReceiveMessageListener onReceiveMessageListener;
    private String quitStr;

    public interface OnHumanEvaluateListener {
        void onHumanEvaluate(JSONObject evaluateObject);
    }

    private static class CustomServiceProfile {
        WeakReference<ICustomServiceListener> customServiceListener;
        ArrayList<CSGroupItem> groupList;
        CustomServiceMode mode;
        String name;
        String pid;
        String portrait;
        boolean showResolveStatus;
        String sid;
        long time;
        String uid;
        String welcome;

        CustomServiceProfile(ICustomServiceListener listener) {
            this.customServiceListener = new WeakReference<>(listener);
        }
    }

    private CustomServiceManager() {
        this.failureStr = "";
        this.quitStr = "";
        this.csMessages = new ArrayList();
        this.customServiceCache = new HashMap<>();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.mInitialized = false;
    }

    public void init(Context context, IRongCoreListener.OnReceiveMessageListener onReceiveMessageListener, IHandler stub) {
        RLog.i(TAG, "init " + this.mInitialized);
        if (this.mInitialized) {
            return;
        }
        this.mInitialized = true;
        this.csMessages.add(CSHandShakeMessage.class);
        this.csMessages.add(CSHandShakeResponseMessage.class);
        this.csMessages.add(CSChangeModeMessage.class);
        this.csMessages.add(CSChangeModeResponseMessage.class);
        this.csMessages.add(CSSuspendMessage.class);
        this.csMessages.add(CSTerminateMessage.class);
        this.csMessages.add(CSEvaluateMessage.class);
        this.csMessages.add(CSUpdateMessage.class);
        this.csMessages.add(CSPullEvaluateMessage.class);
        this.csMessages.add(CSPullLeaveMessage.class);
        this.csMessages.add(CSLeaveMessage.class);
        this.onReceiveMessageListener = onReceiveMessageListener;
        initResource(context);
        ModuleManager.addMessageRouter(this);
    }

    private void initResource(final Context context) {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    CustomServiceManager.this.failureStr = context.getResources().getString(context.getResources().getIdentifier("rc_init_failed", "string", context.getPackageName()));
                    CustomServiceManager.this.quitStr = context.getResources().getString(context.getResources().getIdentifier("rc_quit_custom_service", "string", context.getPackageName()));
                } catch (Exception e) {
                    RLog.e(CustomServiceManager.TAG, "init ", e);
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03b8  */
    @Override // io.rong.imlib.ModuleManager.MessageRouter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onReceived(Message message, int left, boolean offline, int cmdLeft) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        CustomServiceConfig.CSEvaType cSEvaType;
        CustomServiceConfig.CSLeaveMessageType cSLeaveMessageType;
        boolean zContains = this.csMessages.contains(message.getContent().getClass());
        if (zContains) {
            if (message.getContent() instanceof CSHandShakeResponseMessage) {
                final CSHandShakeResponseMessage cSHandShakeResponseMessage = (CSHandShakeResponseMessage) message.getContent();
                final int code = cSHandShakeResponseMessage.getCode();
                final String msg = cSHandShakeResponseMessage.getMsg();
                String targetId = message.getTargetId();
                final CustomServiceProfile customServiceProfile = this.customServiceCache.get(targetId);
                if (customServiceProfile != null && customServiceProfile.time != 0 && message.getSentTime() >= customServiceProfile.time) {
                    if (code == 0 && customServiceProfile.customServiceListener.get() != null) {
                        this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.2
                            @Override // java.lang.Runnable
                            public void run() {
                                ICustomServiceListener iCustomServiceListener = customServiceProfile.customServiceListener.get();
                                if (iCustomServiceListener != null) {
                                    iCustomServiceListener.onError(code, TextUtils.isEmpty(msg) ? CustomServiceManager.this.failureStr : msg);
                                }
                            }
                        });
                        return true;
                    }
                    customServiceProfile.mode = cSHandShakeResponseMessage.getMode();
                    customServiceProfile.sid = cSHandShakeResponseMessage.getSid();
                    customServiceProfile.uid = cSHandShakeResponseMessage.getUid();
                    customServiceProfile.pid = cSHandShakeResponseMessage.getPid();
                    customServiceProfile.groupList = cSHandShakeResponseMessage.getGroupList();
                    customServiceProfile.showResolveStatus = cSHandShakeResponseMessage.isReportResolveStatus();
                    this.customServiceCache.put(targetId, customServiceProfile);
                    if (customServiceProfile.customServiceListener.get() != null) {
                        final CustomServiceConfig customServiceConfig = new CustomServiceConfig();
                        customServiceConfig.companyName = cSHandShakeResponseMessage.getCompanyName();
                        customServiceConfig.isBlack = cSHandShakeResponseMessage.isBlack();
                        customServiceConfig.msg = cSHandShakeResponseMessage.getMsg();
                        customServiceConfig.companyIcon = cSHandShakeResponseMessage.getCompanyIcon();
                        customServiceConfig.robotSessionNoEva = cSHandShakeResponseMessage.getRobotSessionNoEva() != null && cSHandShakeResponseMessage.getRobotSessionNoEva().equals("1");
                        customServiceConfig.humanEvaluateList = cSHandShakeResponseMessage.getHumanEvaluateList();
                        customServiceConfig.userTipTime = cSHandShakeResponseMessage.getUserTipTime();
                        customServiceConfig.userTipWord = cSHandShakeResponseMessage.getUserTipWord();
                        customServiceConfig.adminTipTime = cSHandShakeResponseMessage.getAdminTipTime();
                        customServiceConfig.adminTipWord = cSHandShakeResponseMessage.getAdminTipWord();
                        customServiceConfig.isDisableLocation = cSHandShakeResponseMessage.isDisableLocation();
                        customServiceConfig.quitSuspendType = CustomServiceConfig.CSQuitSuspendType.valueOf(cSHandShakeResponseMessage.isSuspendWhenQuit());
                        if (cSHandShakeResponseMessage.getEvaType() == 0) {
                            cSEvaType = CustomServiceConfig.CSEvaType.EVA_SEPARATELY;
                        } else {
                            cSEvaType = CustomServiceConfig.CSEvaType.EVA_UNIFIED;
                        }
                        customServiceConfig.evaluateType = cSEvaType;
                        customServiceConfig.evaEntryPoint = CustomServiceConfig.CSEvaEntryPoint.valueOf(cSHandShakeResponseMessage.getEntryPoint());
                        customServiceConfig.isReportResolveStatus = cSHandShakeResponseMessage.isReportResolveStatus();
                        if (cSHandShakeResponseMessage.getLeaveMessageConfigType() == 0) {
                            cSLeaveMessageType = CustomServiceConfig.CSLeaveMessageType.NATIVE;
                        } else {
                            cSLeaveMessageType = CustomServiceConfig.CSLeaveMessageType.WEB;
                        }
                        customServiceConfig.leaveMessageConfigType = cSLeaveMessageType;
                        customServiceConfig.uri = cSHandShakeResponseMessage.getLeaveMessageWebUrl();
                        customServiceConfig.leaveMessageNativeInfo = cSHandShakeResponseMessage.getLeaveMessageNativeInfo();
                        if (cSHandShakeResponseMessage.getAnnounceMsgFlag() == 1) {
                            customServiceConfig.announceMsg = cSHandShakeResponseMessage.getAnnounceMsg();
                        } else {
                            customServiceConfig.announceMsg = "";
                        }
                        if (cSHandShakeResponseMessage.getAnnounceClickFlag() == 1) {
                            customServiceConfig.announceClickUrl = cSHandShakeResponseMessage.getAnnounceClickUrl();
                        } else {
                            customServiceConfig.announceClickUrl = "";
                        }
                        this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.3
                            @Override // java.lang.Runnable
                            public void run() {
                                ICustomServiceListener iCustomServiceListener = customServiceProfile.customServiceListener.get();
                                if (iCustomServiceListener != null) {
                                    iCustomServiceListener.onSuccess(customServiceConfig);
                                }
                            }
                        });
                    }
                    String robotLogo = cSHandShakeResponseMessage.getRobotLogo();
                    String robotName = cSHandShakeResponseMessage.getRobotName();
                    String robotHelloWord = cSHandShakeResponseMessage.getRobotHelloWord();
                    customServiceProfile.welcome = robotHelloWord;
                    customServiceProfile.name = robotName;
                    customServiceProfile.portrait = robotLogo;
                    if (cSHandShakeResponseMessage.getMode().equals(CustomServiceMode.CUSTOM_SERVICE_MODE_ROBOT) || cSHandShakeResponseMessage.getMode().equals(CustomServiceMode.CUSTOM_SERVICE_MODE_ROBOT_FIRST)) {
                        if (!TextUtils.isEmpty(robotHelloWord)) {
                            TextMessage textMessageObtain = TextMessage.obtain(robotHelloWord);
                            if (robotLogo != null) {
                                textMessageObtain.setUserInfo(new UserInfo(targetId, robotName, Uri.parse(robotLogo)));
                            }
                            RongCoreClient.getInstance().insertIncomingMessage(Conversation.ConversationType.CUSTOMER_SERVICE, targetId, targetId, null, textMessageObtain, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.cs.CustomServiceManager.4
                                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                                public void onSuccess(Message message2) {
                                    if (CustomServiceManager.this.onReceiveMessageListener != null) {
                                        CustomServiceManager.this.onReceiveMessageListener.onReceived(message2, 0);
                                    }
                                }

                                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                                public void onError(IRongCoreEnum.CoreErrorCode e) {
                                    RLog.e(CustomServiceManager.TAG, "insertMessage , error code : " + e.getValue());
                                }
                            });
                        }
                        if (customServiceProfile.customServiceListener.get() != null) {
                            this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.5
                                @Override // java.lang.Runnable
                                public void run() {
                                    ICustomServiceListener iCustomServiceListener = customServiceProfile.customServiceListener.get();
                                    if (iCustomServiceListener != null) {
                                        iCustomServiceListener.onModeChanged(cSHandShakeResponseMessage.getMode());
                                    }
                                }
                            });
                        }
                    } else if (cSHandShakeResponseMessage.isRequiredChangMode()) {
                        switchToHumanMode(targetId);
                    } else {
                        this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.6
                            @Override // java.lang.Runnable
                            public void run() {
                                ICustomServiceListener iCustomServiceListener = customServiceProfile.customServiceListener.get();
                                if (iCustomServiceListener != null) {
                                    iCustomServiceListener.onModeChanged(cSHandShakeResponseMessage.getMode());
                                }
                            }
                        });
                    }
                    RLog.d(TAG, cSHandShakeResponseMessage.toString());
                }
                return true;
            }
            if (message.getContent() instanceof CSChangeModeResponseMessage) {
                final CSChangeModeResponseMessage cSChangeModeResponseMessage = (CSChangeModeResponseMessage) message.getContent();
                final CustomServiceProfile customServiceProfile2 = this.customServiceCache.get(message.getTargetId());
                if (customServiceProfile2 != null && customServiceProfile2.customServiceListener.get() != null && customServiceProfile2.time != 0 && message.getSentTime() > customServiceProfile2.time && cSChangeModeResponseMessage.getResult() == 1) {
                    int status = cSChangeModeResponseMessage.getStatus();
                    if (status == 1) {
                        customServiceProfile2.mode = CustomServiceMode.CUSTOM_SERVICE_MODE_HUMAN;
                        this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.7
                            @Override // java.lang.Runnable
                            public void run() {
                                ICustomServiceListener iCustomServiceListener = customServiceProfile2.customServiceListener.get();
                                if (iCustomServiceListener != null) {
                                    iCustomServiceListener.onModeChanged(CustomServiceMode.CUSTOM_SERVICE_MODE_HUMAN);
                                }
                            }
                        });
                    } else if (status != 2) {
                        if (status == 3) {
                            this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.11
                                @Override // java.lang.Runnable
                                public void run() {
                                    String errMsg = cSChangeModeResponseMessage.getErrMsg();
                                    ICustomServiceListener iCustomServiceListener = customServiceProfile2.customServiceListener.get();
                                    if (iCustomServiceListener != null) {
                                        iCustomServiceListener.onError(3, errMsg);
                                    }
                                }
                            });
                        }
                    } else if (customServiceProfile2.mode != null) {
                        if (customServiceProfile2.mode.equals(CustomServiceMode.CUSTOM_SERVICE_MODE_HUMAN)) {
                            customServiceProfile2.mode = CustomServiceMode.CUSTOM_SERVICE_MODE_NO_SERVICE;
                            this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    ICustomServiceListener iCustomServiceListener = customServiceProfile2.customServiceListener.get();
                                    if (iCustomServiceListener != null) {
                                        iCustomServiceListener.onModeChanged(CustomServiceMode.CUSTOM_SERVICE_MODE_NO_SERVICE);
                                    }
                                }
                            });
                        } else if (customServiceProfile2.mode.equals(CustomServiceMode.CUSTOM_SERVICE_MODE_HUMAN_FIRST)) {
                            customServiceProfile2.mode = CustomServiceMode.CUSTOM_SERVICE_MODE_ROBOT_FIRST;
                            this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.9
                                @Override // java.lang.Runnable
                                public void run() {
                                    ICustomServiceListener iCustomServiceListener = customServiceProfile2.customServiceListener.get();
                                    if (iCustomServiceListener != null) {
                                        iCustomServiceListener.onModeChanged(CustomServiceMode.CUSTOM_SERVICE_MODE_ROBOT_FIRST);
                                    }
                                }
                            });
                            if (!TextUtils.isEmpty(customServiceProfile2.welcome)) {
                                TextMessage textMessageObtain2 = TextMessage.obtain(customServiceProfile2.welcome);
                                if (customServiceProfile2.portrait != null) {
                                    textMessageObtain2.setUserInfo(new UserInfo(message.getTargetId(), customServiceProfile2.name, Uri.parse(customServiceProfile2.portrait)));
                                }
                                RongCoreClient.getInstance().insertIncomingMessage(Conversation.ConversationType.CUSTOMER_SERVICE, message.getTargetId(), message.getTargetId(), null, textMessageObtain2, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.cs.CustomServiceManager.10
                                    @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                                    public void onSuccess(Message message2) {
                                        if (CustomServiceManager.this.onReceiveMessageListener != null) {
                                            CustomServiceManager.this.onReceiveMessageListener.onReceived(message2, 0);
                                        }
                                    }

                                    @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                                    public void onError(IRongCoreEnum.CoreErrorCode e) {
                                        RLog.e(CustomServiceManager.TAG, "insertMessage , error code : " + e.getValue());
                                    }
                                });
                            }
                        }
                    }
                    if (this.onHumanEvaluateListener != null && !TextUtils.isEmpty(cSChangeModeResponseMessage.getEvaluation())) {
                        JSONObject jSONObject2 = null;
                        try {
                            jSONObject = new JSONObject(cSChangeModeResponseMessage.getEvaluation());
                            try {
                                if (jSONObject.has("evaluation") && (jSONArray = jSONObject.optJSONObject("evaluation").getJSONArray("satisfaction")) != null && jSONArray.length() > 0) {
                                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
                                    if (jSONObjectOptJSONObject.has("isQuestionFlag")) {
                                        customServiceProfile2.showResolveStatus = jSONObjectOptJSONObject.optInt("isQuestionFlag", 0) == 1;
                                    }
                                }
                            } catch (JSONException e) {
                                e = e;
                                jSONObject2 = jSONObject;
                                RLog.e(TAG, "onReceive ", e);
                                jSONObject = jSONObject2;
                                this.onHumanEvaluateListener.onHumanEvaluate(jSONObject);
                                return true;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                        }
                        this.onHumanEvaluateListener.onHumanEvaluate(jSONObject);
                    }
                }
                return true;
            }
            if (message.getContent() instanceof CSTerminateMessage) {
                CSTerminateMessage cSTerminateMessage = (CSTerminateMessage) message.getContent();
                final CustomServiceProfile customServiceProfile3 = this.customServiceCache.get(message.getTargetId());
                if (customServiceProfile3 != null && customServiceProfile3.customServiceListener.get() != null && cSTerminateMessage.getsid().equals(customServiceProfile3.sid) && customServiceProfile3.time != 0 && message.getSentTime() > customServiceProfile3.time) {
                    if (cSTerminateMessage.getCode() == 0) {
                        final String msg2 = cSTerminateMessage.getMsg();
                        this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.12
                            @Override // java.lang.Runnable
                            public void run() {
                                ICustomServiceListener iCustomServiceListener = customServiceProfile3.customServiceListener.get();
                                if (iCustomServiceListener != null) {
                                    iCustomServiceListener.onQuit(TextUtils.isEmpty(msg2) ? CustomServiceManager.this.quitStr : msg2);
                                }
                            }
                        });
                    } else {
                        customServiceProfile3.mode = CustomServiceMode.CUSTOM_SERVICE_MODE_ROBOT_FIRST;
                        this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.13
                            @Override // java.lang.Runnable
                            public void run() {
                                ICustomServiceListener iCustomServiceListener = customServiceProfile3.customServiceListener.get();
                                if (iCustomServiceListener != null) {
                                    iCustomServiceListener.onModeChanged(CustomServiceMode.CUSTOM_SERVICE_MODE_ROBOT_FIRST);
                                }
                            }
                        });
                    }
                }
                return true;
            }
            if (message.getContent() instanceof CSUpdateMessage) {
                CSUpdateMessage cSUpdateMessage = (CSUpdateMessage) message.getContent();
                final CustomServiceProfile customServiceProfile4 = this.customServiceCache.get(message.getTargetId());
                if (customServiceProfile4 != null && customServiceProfile4.time != 0 && message.getSentTime() > customServiceProfile4.time) {
                    customServiceProfile4.sid = cSUpdateMessage.getSid();
                    String serviceStatus = cSUpdateMessage.getServiceStatus();
                    serviceStatus.hashCode();
                    switch (serviceStatus.hashCode()) {
                        case 49:
                            if (!serviceStatus.equals("1")) {
                                z = -1;
                                break;
                            }
                            break;
                        case 50:
                            if (serviceStatus.equals("2")) {
                                z = true;
                                break;
                            }
                            break;
                        case 51:
                            if (serviceStatus.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                                z = 2;
                                break;
                            }
                            break;
                    }
                    switch (z) {
                        case false:
                            customServiceProfile4.mode = CustomServiceMode.CUSTOM_SERVICE_MODE_ROBOT;
                            this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.14
                                @Override // java.lang.Runnable
                                public void run() {
                                    ICustomServiceListener iCustomServiceListener = customServiceProfile4.customServiceListener.get();
                                    if (iCustomServiceListener != null) {
                                        iCustomServiceListener.onModeChanged(CustomServiceMode.CUSTOM_SERVICE_MODE_ROBOT);
                                    }
                                }
                            });
                            break;
                        case true:
                            customServiceProfile4.mode = CustomServiceMode.CUSTOM_SERVICE_MODE_HUMAN;
                            this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.15
                                @Override // java.lang.Runnable
                                public void run() {
                                    ICustomServiceListener iCustomServiceListener = customServiceProfile4.customServiceListener.get();
                                    if (iCustomServiceListener != null) {
                                        iCustomServiceListener.onModeChanged(CustomServiceMode.CUSTOM_SERVICE_MODE_HUMAN);
                                    }
                                }
                            });
                            break;
                        case true:
                            customServiceProfile4.mode = CustomServiceMode.CUSTOM_SERVICE_MODE_NO_SERVICE;
                            this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.16
                                @Override // java.lang.Runnable
                                public void run() {
                                    ICustomServiceListener iCustomServiceListener = customServiceProfile4.customServiceListener.get();
                                    if (iCustomServiceListener != null) {
                                        iCustomServiceListener.onModeChanged(CustomServiceMode.CUSTOM_SERVICE_MODE_NO_SERVICE);
                                    }
                                }
                            });
                            break;
                    }
                }
                return true;
            }
            if (message.getContent() instanceof CSPullEvaluateMessage) {
                final CSPullEvaluateMessage cSPullEvaluateMessage = (CSPullEvaluateMessage) message.getContent();
                final CustomServiceProfile customServiceProfile5 = this.customServiceCache.get(message.getTargetId());
                if (customServiceProfile5 != null && customServiceProfile5.time != 0 && message.getSentTime() > customServiceProfile5.time) {
                    customServiceProfile5.sid = cSPullEvaluateMessage.getMsgId();
                    this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.17
                        @Override // java.lang.Runnable
                        public void run() {
                            ICustomServiceListener iCustomServiceListener = customServiceProfile5.customServiceListener.get();
                            if (iCustomServiceListener != null) {
                                iCustomServiceListener.onPullEvaluation(cSPullEvaluateMessage.getMsgId());
                            }
                        }
                    });
                }
                return true;
            }
            if (message.getContent() instanceof CSPullLeaveMessage) {
                return false;
            }
        }
        return zContains;
    }

    private static class SingletonHolder {
        static CustomServiceManager sIns = new CustomServiceManager();

        private SingletonHolder() {
        }
    }

    public static CustomServiceManager getInstance() {
        return SingletonHolder.sIns;
    }

    public void startCustomService(final String kefuId, final ICustomServiceListener listener, CSCustomServiceInfo customServiceInfo) {
        if (TextUtils.isEmpty(kefuId)) {
            RLog.e(TAG, "startCustomService kefuId should not be null!");
            return;
        }
        HashMap<String, CustomServiceProfile> map = this.customServiceCache;
        if (map != null && map.get(kefuId) != null) {
            this.customServiceCache.remove(kefuId);
        }
        if (customServiceInfo == null) {
            customServiceInfo = new CSCustomServiceInfo.Builder().build();
        }
        CSHandShakeMessage cSHandShakeMessage = new CSHandShakeMessage();
        cSHandShakeMessage.setCustomInfo(customServiceInfo);
        CustomServiceProfile customServiceProfile = new CustomServiceProfile(listener);
        HashMap<String, CustomServiceProfile> map2 = this.customServiceCache;
        if (map2 != null) {
            map2.put(kefuId, customServiceProfile);
        }
        try {
            RongCoreClient.getInstance().sendMessage(Message.obtain(kefuId, Conversation.ConversationType.CUSTOMER_SERVICE, cSHandShakeMessage), null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.cs.CustomServiceManager.18
                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onAttached(Message message) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onSuccess(Message message) {
                    CustomServiceProfile customServiceProfile2 = (CustomServiceProfile) CustomServiceManager.this.customServiceCache.get(kefuId);
                    if (customServiceProfile2 != null) {
                        customServiceProfile2.time = message.getSentTime();
                    }
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    ICustomServiceListener iCustomServiceListener;
                    CustomServiceProfile customServiceProfile2 = (CustomServiceProfile) CustomServiceManager.this.customServiceCache.get(kefuId);
                    if (customServiceProfile2 == null || (iCustomServiceListener = customServiceProfile2.customServiceListener.get()) == null) {
                        return;
                    }
                    iCustomServiceListener.onError(coreErrorCode.getValue(), CustomServiceManager.this.failureStr);
                }
            });
        } catch (Exception e) {
            RLog.e(TAG, "startCustomService ", e);
        }
    }

    public void sendChangeModelMessage(final String kefuId, String groupId) {
        if (TextUtils.isEmpty(kefuId)) {
            RLog.e(TAG, "sendChangeModelMessage kefuId should not be null!");
        } else {
            if (!this.customServiceCache.containsKey(kefuId)) {
                RLog.e(TAG, "sendChangeModelMessage " + kefuId + " is not started yet!");
                return;
            }
            CustomServiceProfile customServiceProfile = this.customServiceCache.get(kefuId);
            RongCoreClient.getInstance().sendMessage(Conversation.ConversationType.CUSTOMER_SERVICE, kefuId, CSChangeModeMessage.obtain(customServiceProfile.sid, customServiceProfile.uid, customServiceProfile.pid, groupId), null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.cs.CustomServiceManager.19
                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onAttached(Message message) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onSuccess(Message message) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    RongCoreClient.getInstance().insertOutgoingMessage(Conversation.ConversationType.CUSTOMER_SERVICE, kefuId, null, InformationNotificationMessage.obtain("No manual online"), null);
                }
            });
        }
    }

    public void switchToHumanMode(String kefuId) {
        if (TextUtils.isEmpty(kefuId)) {
            RLog.e(TAG, "switchToHumanMode kefuId should not be null!");
            return;
        }
        if (!this.customServiceCache.containsKey(kefuId)) {
            RLog.e(TAG, "switchToHumanMode " + kefuId + " is not started yet!");
            return;
        }
        final CustomServiceProfile customServiceProfile = this.customServiceCache.get(kefuId);
        if (customServiceProfile.groupList != null && !customServiceProfile.groupList.isEmpty()) {
            this.mainHandler.post(new Runnable() { // from class: io.rong.imlib.cs.CustomServiceManager.20
                @Override // java.lang.Runnable
                public void run() {
                    ICustomServiceListener iCustomServiceListener = customServiceProfile.customServiceListener.get();
                    if (iCustomServiceListener == null || customServiceProfile.groupList == null || customServiceProfile.groupList.isEmpty()) {
                        return;
                    }
                    iCustomServiceListener.onSelectGroup(customServiceProfile.groupList);
                }
            });
        } else {
            sendChangeModelMessage(kefuId, null);
        }
    }

    public void evaluateCustomService(String kefuId, boolean isRobotResolved, String knowledgeId) {
        int value;
        if (TextUtils.isEmpty(kefuId)) {
            RLog.e(TAG, "evaluateCustomService kefuId should not be null!");
            return;
        }
        if (!this.customServiceCache.containsKey(kefuId)) {
            RLog.e(TAG, "evaluateCustomService " + kefuId + " is not started yet!");
            return;
        }
        CustomServiceProfile customServiceProfile = this.customServiceCache.get(kefuId);
        CSEvaluateMessage.Builder builder = new CSEvaluateMessage.Builder();
        if (TextUtils.isEmpty(knowledgeId)) {
            knowledgeId = customServiceProfile.sid;
        }
        CSEvaluateMessage.Builder builderType = builder.sid(knowledgeId).pid(customServiceProfile.pid).uid(customServiceProfile.uid).type(EvaluateType.EVALUATE_ROBOT.getValue());
        if (isRobotResolved) {
            value = CustomServiceConfig.CSEvaSolveStatus.RESOLVED.getValue();
        } else {
            value = CustomServiceConfig.CSEvaSolveStatus.UNRESOLVED.getValue();
        }
        RongCoreClient.getInstance().sendMessage(Conversation.ConversationType.CUSTOMER_SERVICE, kefuId, builderType.setSolveStatus(value).build(), null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.cs.CustomServiceManager.21
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RLog.e(CustomServiceManager.TAG, "evaluateCustomService onError " + coreErrorCode);
            }
        });
    }

    public void evaluateCustomService(String kefuId, int source, CustomServiceConfig.CSEvaSolveStatus solveStatus, String suggest, String dialogId) {
        if (TextUtils.isEmpty(kefuId) || solveStatus == null) {
            RLog.e(TAG, "evaluateCustomService kefuId or solveStatus should not be null!");
            return;
        }
        if (!this.customServiceCache.containsKey(kefuId)) {
            RLog.e(TAG, "evaluateCustomService " + kefuId + " is not started yet!");
            return;
        }
        CustomServiceProfile customServiceProfile = this.customServiceCache.get(kefuId);
        int value = !customServiceProfile.showResolveStatus ? -1 : solveStatus.getValue();
        CSEvaluateMessage.Builder builder = new CSEvaluateMessage.Builder();
        if (TextUtils.isEmpty(dialogId)) {
            dialogId = customServiceProfile.sid;
        }
        RongCoreClient.getInstance().sendMessage(Conversation.ConversationType.CUSTOMER_SERVICE, kefuId, builder.sid(dialogId).pid(customServiceProfile.pid).uid(customServiceProfile.uid).source(source).setSolveStatus(value).suggest(suggest).type(EvaluateType.EVALUATE_HUMAN.getValue()).build(), null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.cs.CustomServiceManager.22
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message) {
                RLog.d(CustomServiceManager.TAG, "onSuccess.");
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RLog.e(CustomServiceManager.TAG, "evaluateCustomService onError " + coreErrorCode);
            }
        });
    }

    public void evaluateCustomService(String kefuId, int source, CustomServiceConfig.CSEvaSolveStatus solveStatus, String tagtext, String suggest, String dialogId, String extra) {
        EvaluateType evaluateType;
        if (TextUtils.isEmpty(kefuId) || solveStatus == null) {
            RLog.e(TAG, "evaluateCustomService kefuId or solveStatus should not be null!");
            return;
        }
        if (!this.customServiceCache.containsKey(kefuId)) {
            RLog.e(TAG, "evaluateCustomService " + kefuId + " is not started yet!");
            return;
        }
        CustomServiceProfile customServiceProfile = this.customServiceCache.get(kefuId);
        CSEvaluateMessage.Builder builder = new CSEvaluateMessage.Builder();
        if (customServiceProfile.mode == CustomServiceMode.CUSTOM_SERVICE_MODE_HUMAN || customServiceProfile.mode == CustomServiceMode.CUSTOM_SERVICE_MODE_HUMAN_FIRST) {
            evaluateType = EvaluateType.EVALUATE_HUMAN;
        } else {
            evaluateType = EvaluateType.EVALUATE_ROBOT;
        }
        int value = !customServiceProfile.showResolveStatus ? -1 : solveStatus.getValue();
        if (TextUtils.isEmpty(dialogId)) {
            dialogId = customServiceProfile.sid;
        }
        RongCoreClient.getInstance().sendMessage(Conversation.ConversationType.CUSTOMER_SERVICE, kefuId, builder.sid(dialogId).pid(customServiceProfile.pid).uid(customServiceProfile.uid).source(source).setSolveStatus(value).tablets(tagtext).suggest(suggest).type(evaluateType.getValue()).extra(extra).build(), null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.cs.CustomServiceManager.23
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message) {
                RLog.d(CustomServiceManager.TAG, "onSuccess.");
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RLog.e(CustomServiceManager.TAG, "evaluateCustomService onError " + coreErrorCode);
            }
        });
    }

    public void leaveMessageToCustomService(String kefuId, Map<String, String> contentMap, final IRongCoreCallback.OperationCallback operationCallback) {
        CSLeaveMessage cSLeaveMessage = new CSLeaveMessage();
        cSLeaveMessage.setDataSet(contentMap);
        RongCoreClient.getInstance().sendMessage(Conversation.ConversationType.CUSTOMER_SERVICE, kefuId, cSLeaveMessage, null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.cs.CustomServiceManager.24
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message) {
                IRongCoreCallback.OperationCallback operationCallback2 = operationCallback;
                if (operationCallback2 != null) {
                    operationCallback2.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCoreCallback.OperationCallback operationCallback2 = operationCallback;
                if (operationCallback2 != null) {
                    operationCallback2.onError(coreErrorCode);
                }
            }
        });
    }

    public void stopCustomService(String kefuId) {
        if (TextUtils.isEmpty(kefuId)) {
            RLog.e(TAG, "stopCustomService kefuId should not be null!");
            return;
        }
        if (!this.customServiceCache.containsKey(kefuId)) {
            RLog.e(TAG, "stopCustomService " + kefuId + " is not started yet!");
            return;
        }
        CustomServiceProfile customServiceProfile = this.customServiceCache.get(kefuId);
        RongCoreClient.getInstance().sendMessage(Conversation.ConversationType.CUSTOMER_SERVICE, kefuId, CSSuspendMessage.obtain(customServiceProfile.sid, customServiceProfile.uid, customServiceProfile.pid), null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.cs.CustomServiceManager.25
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RLog.e(CustomServiceManager.TAG, "stopCustomService onError " + coreErrorCode);
            }
        });
        this.customServiceCache.remove(kefuId);
    }

    private enum EvaluateType {
        EVALUATE_ROBOT(0),
        EVALUATE_HUMAN(1);

        int value;

        EvaluateType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }

    public void setHumanEvaluateListener(OnHumanEvaluateListener listener) {
        this.onHumanEvaluateListener = listener;
    }
}
