package io.rong.imlib.location;

import android.content.Context;
import android.content.res.Resources;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IHandler;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.ModuleManager;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.location.RealTimeLocation;
import io.rong.imlib.location.RealTimeLocationConstant;
import io.rong.imlib.location.message.RealTimeLocationJoinMessage;
import io.rong.imlib.location.message.RealTimeLocationQuitMessage;
import io.rong.imlib.location.message.RealTimeLocationStartMessage;
import io.rong.imlib.location.message.RealTimeLocationStatusMessage;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class RealTimeLocationManager implements RealTimeLocation.OnRealTimeLocationQuitListener {
    private static final int DEFALUT_MAX_PERTICIPANT = 5;
    private static final String TAG = "RealTimeLocationManager";
    private static final int TIMEOUT_INTERVAL = 30000;
    private Context mContext;
    private boolean mInitialized;
    private HashMap<String, RealTimeInstance> mInsMap;
    private IRongCoreListener.OnReceiveMessageListener mReceiveMessageListener;
    private List<Class<? extends MessageContent>> mRtMessages;
    private int maxParticipants;
    private String[] supportConversationTypes;

    private RealTimeLocationManager() {
        this.maxParticipants = 5;
        this.supportConversationTypes = null;
        this.mInsMap = new HashMap<>();
        this.mRtMessages = new ArrayList();
        this.mInitialized = false;
    }

    public void init(Context context, IRongCoreListener.OnReceiveMessageListener listener, IHandler stub) {
        RLog.i(TAG, "init " + this.mInitialized);
        if (this.mInitialized) {
            return;
        }
        this.mInitialized = true;
        this.mContext = context;
        this.mRtMessages.add(RealTimeLocationStartMessage.class);
        this.mRtMessages.add(RealTimeLocationJoinMessage.class);
        this.mRtMessages.add(RealTimeLocationQuitMessage.class);
        this.mRtMessages.add(RealTimeLocationStatusMessage.class);
        this.mReceiveMessageListener = listener;
        ModuleManager.addMessageRouter(new ModuleManager.MessageRouter() { // from class: io.rong.imlib.location.RealTimeLocationManager.1
            @Override // io.rong.imlib.ModuleManager.MessageRouter
            public boolean onReceived(Message message, int left, boolean offline, int cmdLeft) {
                boolean zContains = RealTimeLocationManager.this.mRtMessages.contains(message.getContent().getClass());
                long deltaTime = RealTimeLocationManager.this.getDeltaTime(message.getSentTime());
                if (zContains && deltaTime < 30000 && left == 0) {
                    MessageContent content = message.getContent();
                    if (content instanceof RealTimeLocationStartMessage) {
                        RealTimeLocation realTimeLocation = RealTimeLocationManager.this.getRealTimeLocation(message.getConversationType(), message.getTargetId());
                        android.os.Message messageObtain = android.os.Message.obtain();
                        messageObtain.what = 3;
                        messageObtain.obj = message.getSenderUserId();
                        realTimeLocation.sendMessage(messageObtain);
                        return false;
                    }
                    if (content instanceof RealTimeLocationJoinMessage) {
                        RealTimeLocation realTimeLocation2 = RealTimeLocationManager.this.getRealTimeLocation(message.getConversationType(), message.getTargetId());
                        android.os.Message messageObtain2 = android.os.Message.obtain();
                        messageObtain2.what = 4;
                        messageObtain2.obj = message.getSenderUserId();
                        realTimeLocation2.sendMessage(messageObtain2);
                    } else if (content instanceof RealTimeLocationQuitMessage) {
                        RealTimeInstance realTimeInstance = (RealTimeInstance) RealTimeLocationManager.this.mInsMap.get(message.getConversationType().getName() + message.getTargetId());
                        if (realTimeInstance != null && realTimeInstance.realTimeLocation != null) {
                            android.os.Message messageObtain3 = android.os.Message.obtain();
                            messageObtain3.what = 5;
                            messageObtain3.obj = message.getSenderUserId();
                            realTimeInstance.realTimeLocation.sendMessage(messageObtain3);
                        }
                    } else if (content instanceof RealTimeLocationStatusMessage) {
                        RealTimeLocation realTimeLocation3 = RealTimeLocationManager.this.getRealTimeLocation(message.getConversationType(), message.getTargetId());
                        android.os.Message messageObtain4 = android.os.Message.obtain();
                        messageObtain4.what = 6;
                        messageObtain4.obj = message;
                        realTimeLocation3.sendMessage(messageObtain4);
                    }
                }
                return zContains;
            }
        });
        ModuleManager.addConnectivityStateChangedListener(new ModuleManager.ConnectivityStateChangedListener() { // from class: io.rong.imlib.location.RealTimeLocationManager.2
            @Override // io.rong.imlib.ModuleManager.ConnectivityStateChangedListener
            public void onChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus state) {
                if (state != null) {
                    if (state.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.KICKED_OFFLINE_BY_OTHER_CLIENT) || state.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.USER_ABANDON)) {
                        for (RealTimeInstance realTimeInstance : RealTimeLocationManager.this.mInsMap.values()) {
                            if (realTimeInstance.realTimeLocation != null && realTimeInstance.realTimeLocation.getHandler() != null) {
                                realTimeInstance.realTimeLocation.getHandler().sendEmptyMessage(13);
                            }
                        }
                    }
                }
            }
        });
        initResource();
    }

    private void initResource() {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.location.RealTimeLocationManager.3
            @Override // java.lang.Runnable
            public void run() {
                Resources resources = RealTimeLocationManager.this.mContext.getResources();
                try {
                    RealTimeLocationManager realTimeLocationManager = RealTimeLocationManager.this;
                    realTimeLocationManager.maxParticipants = resources.getInteger(resources.getIdentifier("rc_max_realtime_location_participants", "integer", realTimeLocationManager.mContext.getPackageName()));
                } catch (Exception unused) {
                    RealTimeLocationManager.this.maxParticipants = 5;
                }
                try {
                    RealTimeLocationManager realTimeLocationManager2 = RealTimeLocationManager.this;
                    realTimeLocationManager2.supportConversationTypes = resources.getStringArray(resources.getIdentifier("rc_realtime_support_conversation_types", "array", realTimeLocationManager2.mContext.getPackageName()));
                } catch (Exception unused2) {
                    RLog.w(RealTimeLocationManager.TAG, "No conversation type is setup for realtime location.");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getDeltaTime(long sentTime) {
        return (System.currentTimeMillis() - RongCoreClient.getInstance().getDeltaTime()) - sentTime;
    }

    private static class SingletonHolder {
        static RealTimeLocationManager sIns = new RealTimeLocationManager();

        private SingletonHolder() {
        }
    }

    public static RealTimeLocationManager getInstance() {
        return SingletonHolder.sIns;
    }

    @Override // io.rong.imlib.location.RealTimeLocation.OnRealTimeLocationQuitListener
    public void onRealTimeLocationQuit(Conversation.ConversationType type, String targetId) {
        RealTimeInstance realTimeInstance = this.mInsMap.get(type.getName() + targetId);
        if (realTimeInstance != null) {
            realTimeInstance.realTimeLocation.destroy();
            realTimeInstance.realTimeLocation = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RealTimeLocation getRealTimeLocation(Conversation.ConversationType type, String targetId) {
        String str = type.getName() + targetId;
        RealTimeInstance realTimeInstance = this.mInsMap.get(str);
        if (realTimeInstance == null) {
            realTimeInstance = new RealTimeInstance();
            this.mInsMap.put(str, realTimeInstance);
        }
        if (realTimeInstance.realTimeLocation == null) {
            realTimeInstance.realTimeLocation = new RealTimeLocation(this.mContext, type, targetId, this.mReceiveMessageListener);
            realTimeInstance.realTimeLocation.addListener(realTimeInstance.observer);
            realTimeInstance.realTimeLocation.setOnRealTimeLocationQuitListener(this);
        }
        return realTimeInstance.realTimeLocation;
    }

    public int setupRealTimeLocation(Conversation.ConversationType conversationType, String targetId) {
        String str = conversationType.getName() + targetId;
        String[] strArr = this.supportConversationTypes;
        if (strArr != null) {
            for (String str2 : strArr) {
                if (conversationType.getName().equals(str2)) {
                    RealTimeInstance realTimeInstance = this.mInsMap.get(str);
                    if (realTimeInstance == null || realTimeInstance.realTimeLocation == null || realTimeInstance.realTimeLocation.getRealTimeLocationCurrentState().equals(RealTimeLocationConstant.RealTimeLocationStatus.RC_REAL_TIME_LOCATION_STATUS_IDLE)) {
                        return 0;
                    }
                    return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_IS_ON_GOING.getValue();
                }
            }
        } else if (conversationType.equals(Conversation.ConversationType.PRIVATE)) {
            RealTimeInstance realTimeInstance2 = this.mInsMap.get(str);
            if (realTimeInstance2 == null || realTimeInstance2.realTimeLocation == null || realTimeInstance2.realTimeLocation.getRealTimeLocationCurrentState().equals(RealTimeLocationConstant.RealTimeLocationStatus.RC_REAL_TIME_LOCATION_STATUS_IDLE)) {
                return 0;
            }
            return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_IS_ON_GOING.getValue();
        }
        return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_CONVERSATION_NOT_SUPPORT.getValue();
    }

    public int startRealTimeLocation(Conversation.ConversationType type, String targetId) {
        boolean z;
        String str = type.getName() + targetId;
        RLog.i(TAG, "startRealTimeLocation " + str);
        if (this.supportConversationTypes != null || !type.equals(Conversation.ConversationType.PRIVATE)) {
            String[] strArr = this.supportConversationTypes;
            if (strArr != null) {
                z = false;
                for (String str2 : strArr) {
                    if (type.getName().equals(str2)) {
                        z = true;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_CONVERSATION_NOT_SUPPORT.getValue();
            }
        }
        RealTimeInstance realTimeInstance = this.mInsMap.get(str);
        if (realTimeInstance == null) {
            realTimeInstance = new RealTimeInstance();
            this.mInsMap.put(str, realTimeInstance);
        }
        if (realTimeInstance.realTimeLocation == null) {
            realTimeInstance.realTimeLocation = new RealTimeLocation(this.mContext, type, targetId, this.mReceiveMessageListener);
            realTimeInstance.realTimeLocation.addListener(realTimeInstance.observer);
            realTimeInstance.realTimeLocation.setOnRealTimeLocationQuitListener(this);
        }
        realTimeInstance.realTimeLocation.sendMessage(0);
        if (!realTimeInstance.realTimeLocation.gpsIsAvailable()) {
            return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_GPS_DISABLED.getValue();
        }
        return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_SUCCESS.getValue();
    }

    public int joinRealTimeLocation(Conversation.ConversationType type, String targetId) {
        RealTimeInstance realTimeInstance = this.mInsMap.get(type.getName() + targetId);
        String str = TAG;
        RLog.i(str, "joinRealTimeLocation " + type.getName() + targetId);
        if (realTimeInstance == null || realTimeInstance.realTimeLocation == null) {
            RLog.e(str, "joinRealTimeLocation No instance!");
            return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_NOT_INIT.getValue();
        }
        List<String> realTimeLocationParticipants = getRealTimeLocationParticipants(type, targetId);
        if (realTimeLocationParticipants != null && this.maxParticipants <= realTimeLocationParticipants.size()) {
            return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_EXCEED_MAX_PARTICIPANT.getValue();
        }
        realTimeInstance.realTimeLocation.sendMessage(1);
        if (!realTimeInstance.realTimeLocation.gpsIsAvailable()) {
            return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_GPS_DISABLED.getValue();
        }
        return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_SUCCESS.getValue();
    }

    public void quitRealTimeLocation(Conversation.ConversationType type, String targetId) {
        RealTimeInstance realTimeInstance = this.mInsMap.get(type.getName() + targetId);
        RLog.i(TAG, "quitRealTimeLocation " + type.getName() + targetId);
        if (realTimeInstance == null || realTimeInstance.realTimeLocation == null || realTimeInstance.observer == null) {
            return;
        }
        realTimeInstance.realTimeLocation.sendMessage(2);
        realTimeInstance.observer.onParticipantsQuit(targetId);
        realTimeInstance.observer.onStatusChange(RealTimeLocationConstant.RealTimeLocationStatus.RC_REAL_TIME_LOCATION_STATUS_INCOMING);
    }

    public List<String> getRealTimeLocationParticipants(Conversation.ConversationType type, String targetId) {
        RealTimeInstance realTimeInstance = this.mInsMap.get(type.getName() + targetId);
        if (realTimeInstance == null || realTimeInstance.realTimeLocation == null) {
            return Collections.emptyList();
        }
        return realTimeInstance.realTimeLocation.getParticipants();
    }

    public RealTimeLocationConstant.RealTimeLocationStatus getRealTimeLocationCurrentState(Conversation.ConversationType type, String targetId) {
        RealTimeInstance realTimeInstance = this.mInsMap.get(type.getName() + targetId);
        if (realTimeInstance == null || realTimeInstance.realTimeLocation == null) {
            return RealTimeLocationConstant.RealTimeLocationStatus.RC_REAL_TIME_LOCATION_STATUS_IDLE;
        }
        return realTimeInstance.realTimeLocation.getRealTimeLocationCurrentState();
    }

    public void addListener(Conversation.ConversationType type, String targetId, RealTimeLocationObserver observer) {
        RLog.i(TAG, "addListener");
        String str = type.getName() + targetId;
        RealTimeInstance realTimeInstance = this.mInsMap.get(str);
        if (realTimeInstance != null) {
            realTimeInstance.observer = observer;
        } else {
            realTimeInstance = new RealTimeInstance();
            realTimeInstance.observer = observer;
            this.mInsMap.put(str, realTimeInstance);
        }
        if (realTimeInstance.realTimeLocation != null) {
            realTimeInstance.realTimeLocation.addListener(observer);
        }
    }

    public void removeListener(Conversation.ConversationType type, String targetId) {
        RealTimeInstance realTimeInstance = this.mInsMap.get(type.getName() + targetId);
        if (realTimeInstance != null) {
            realTimeInstance.observer = null;
            if (realTimeInstance.realTimeLocation != null) {
                realTimeInstance.realTimeLocation.deleteListener();
            }
        }
    }

    @Deprecated
    public void updateLocation(Conversation.ConversationType type, String targetId, double latitude, double longitude) {
        RealTimeInstance realTimeInstance = this.mInsMap.get(type.getName() + targetId);
        if (realTimeInstance == null || realTimeInstance.realTimeLocation == null) {
            RLog.e(TAG, "getRealTimeLocationCurrentState No instance!");
        } else {
            realTimeInstance.realTimeLocation.updateLocation(latitude, longitude);
        }
    }

    public void updateLocation(Conversation.ConversationType type, String targetId, double latitude, double longitude, RealTimeLocationType realTimeLocationType) {
        RealTimeInstance realTimeInstance = this.mInsMap.get(type.getName() + targetId);
        if (realTimeInstance == null || realTimeInstance.realTimeLocation == null) {
            RLog.e(TAG, "getRealTimeLocationCurrentState No instance!");
        } else {
            realTimeInstance.realTimeLocation.updateLocationWithType(latitude, longitude, realTimeLocationType);
        }
    }

    public boolean isSupportConversationType(Conversation.ConversationType type) {
        String[] strArr = this.supportConversationTypes;
        if (strArr == null) {
            return Conversation.ConversationType.PRIVATE.equals(type);
        }
        for (String str : strArr) {
            if (str != null && str.equals(type.getName())) {
                return true;
            }
        }
        return false;
    }

    private static class RealTimeInstance {
        RealTimeLocationObserver observer;
        RealTimeLocation realTimeLocation;

        private RealTimeInstance() {
        }
    }
}
