package io.rong.imlib.location.base;

import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.location.RealTimeLocationConstant;
import io.rong.imlib.location.RealTimeLocationManager;
import io.rong.imlib.location.RealTimeLocationObserver;
import io.rong.imlib.location.RealTimeLocationType;
import io.rong.imlib.location.base.RongLocationClient;
import io.rong.imlib.model.Conversation;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class RongLocationClientImpl extends RongLocationClient {
    private static final String TAG = "RongLocationClient";

    private RongLocationClientImpl() {
    }

    private static class SingletonHolder {
        static RongLocationClientImpl sInstance = new RongLocationClientImpl();

        private SingletonHolder() {
        }
    }

    public static RongLocationClientImpl getInstanceForInterior() {
        return SingletonHolder.sInstance;
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public RealTimeLocationConstant.RealTimeLocationErrorCode getRealTimeLocation(Conversation.ConversationType conversationType, String targetId) {
        if (conversationType == null || targetId == null) {
            RLog.e(TAG, "getRealTimeLocation Type or id is null!");
            return null;
        }
        return RealTimeLocationConstant.RealTimeLocationErrorCode.valueOf(RealTimeLocationManager.getInstance().setupRealTimeLocation(conversationType, targetId));
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public RealTimeLocationConstant.RealTimeLocationErrorCode startRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId) {
        if (conversationType == null || targetId == null) {
            RLog.e(TAG, "startRealTimeLocation Type or id is null!");
            return null;
        }
        if (!IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED.equals(RongCoreClient.getInstance().getCurrentConnectionStatus())) {
            RLog.e(TAG, "startRealTimeLocation must be connected!");
            return RealTimeLocationConstant.RealTimeLocationErrorCode.RC_REAL_TIME_LOCATION_START_FAILURE;
        }
        return RealTimeLocationConstant.RealTimeLocationErrorCode.valueOf(RealTimeLocationManager.getInstance().startRealTimeLocation(conversationType, targetId));
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public RealTimeLocationConstant.RealTimeLocationErrorCode joinRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId) {
        if (conversationType == null || targetId == null) {
            RLog.e(TAG, "joinRealTimeLocation Type or id is null!");
            return null;
        }
        return RealTimeLocationConstant.RealTimeLocationErrorCode.valueOf(RealTimeLocationManager.getInstance().joinRealTimeLocation(conversationType, targetId));
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public RealTimeLocationConstant.RealTimeLocationStatus getRealTimeLocationCurrentState(Conversation.ConversationType conversationType, String targetId) {
        if (conversationType == null || targetId == null) {
            RLog.e(TAG, "getRealTimeLocationCurrentState Type or id is null!");
            return RealTimeLocationConstant.RealTimeLocationStatus.RC_REAL_TIME_LOCATION_STATUS_IDLE;
        }
        return RealTimeLocationManager.getInstance().getRealTimeLocationCurrentState(conversationType, targetId);
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public void updateRealTimeLocationStatus(Conversation.ConversationType conversationType, String targetId, double latitude, double longitude, RealTimeLocationType realTimeLocationType) {
        if (conversationType == null || targetId == null) {
            RLog.e(TAG, "updateRealTimeLocationStatus Type or id is null!");
        } else {
            RealTimeLocationManager.getInstance().updateLocation(conversationType, targetId, latitude, longitude, realTimeLocationType);
        }
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public void quitRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId) {
        if (conversationType == null || targetId == null) {
            RLog.e(TAG, "quitRealTimeLocation Type or id is null!");
        } else {
            RealTimeLocationManager.getInstance().quitRealTimeLocation(conversationType, targetId);
        }
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public List<String> getRealTimeLocationParticipants(Conversation.ConversationType conversationType, String targetId) {
        if (conversationType == null || targetId == null || RealTimeLocationManager.getInstance() == null) {
            RLog.e(TAG, "getRealTimeLocationParticipants Type or id is null!");
            return Collections.emptyList();
        }
        return RealTimeLocationManager.getInstance().getRealTimeLocationParticipants(conversationType, targetId);
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public void addRealTimeLocationListener(final Conversation.ConversationType conversationType, final String targetId, final RongLocationClient.RealTimeLocationListener listener) {
        if (conversationType == null || targetId == null || RealTimeLocationManager.getInstance() == null) {
            RLog.e(TAG, "addRealTimeLocationListener Type or id is null!");
        } else {
            RealTimeLocationManager.getInstance().addListener(conversationType, targetId, new RealTimeLocationObserver() { // from class: io.rong.imlib.location.base.RongLocationClientImpl.1
                @Override // io.rong.imlib.location.RealTimeLocationObserver
                public void onStatusChange(final RealTimeLocationConstant.RealTimeLocationStatus status) {
                    ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.location.base.RongLocationClientImpl.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (listener != null) {
                                listener.onStatusChange(status);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.location.RealTimeLocationObserver
                public void onReceiveLocation(final double latitude, final double longitude, final String userId) {
                    ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.location.base.RongLocationClientImpl.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (listener != null) {
                                listener.onReceiveLocation(latitude, longitude, userId);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.location.RealTimeLocationObserver
                public void onReceiveLocationWithType(final double latitude, final double longitude, final RealTimeLocationType type, final String userId) {
                    ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.location.base.RongLocationClientImpl.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (listener != null) {
                                listener.onReceiveLocationWithType(latitude, longitude, type, userId);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.location.RealTimeLocationObserver
                public void onParticipantsJoin(final String userId) {
                    ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.location.base.RongLocationClientImpl.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            if (listener != null) {
                                listener.onParticipantsJoin(userId);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.location.RealTimeLocationObserver
                public void onParticipantsQuit(final String userId) {
                    ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.location.base.RongLocationClientImpl.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            if (listener != null) {
                                listener.onParticipantsQuit(userId);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.location.RealTimeLocationObserver
                public void onError(final RealTimeLocationConstant.RealTimeLocationErrorCode errorCode) {
                    ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.location.base.RongLocationClientImpl.1.6
                        @Override // java.lang.Runnable
                        public void run() {
                            if (listener != null) {
                                listener.onError(errorCode);
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // io.rong.imlib.location.base.RongLocationClient
    public void removeRealTimeLocationObserver(final Conversation.ConversationType conversationType, final String targetId) {
        if (conversationType == null || targetId == null) {
            RLog.e(TAG, "removeRealTimeLocationObserver Type or id is null!");
        } else {
            RealTimeLocationManager.getInstance().removeListener(conversationType, targetId);
        }
    }
}
