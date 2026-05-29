package io.rong.imlib.location.base;

import io.rong.imlib.location.RealTimeLocationConstant;
import io.rong.imlib.location.RealTimeLocationType;
import io.rong.imlib.model.Conversation;
import java.util.List;

/* loaded from: classes.dex */
public abstract class RongLocationClient {

    public interface RealTimeLocationListener {
        void onError(RealTimeLocationConstant.RealTimeLocationErrorCode errorCode);

        void onParticipantsJoin(String userId);

        void onParticipantsQuit(String userId);

        void onReceiveLocation(double latitude, double longitude, String userId);

        void onReceiveLocationWithType(double latitude, double longitude, RealTimeLocationType type, String userId);

        void onStatusChange(RealTimeLocationConstant.RealTimeLocationStatus status);
    }

    public abstract void addRealTimeLocationListener(final Conversation.ConversationType conversationType, final String targetId, final RealTimeLocationListener listener);

    public abstract RealTimeLocationConstant.RealTimeLocationErrorCode getRealTimeLocation(Conversation.ConversationType conversationType, String targetId);

    public abstract RealTimeLocationConstant.RealTimeLocationStatus getRealTimeLocationCurrentState(Conversation.ConversationType conversationType, String targetId);

    public abstract List<String> getRealTimeLocationParticipants(Conversation.ConversationType conversationType, String targetId);

    public abstract RealTimeLocationConstant.RealTimeLocationErrorCode joinRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId);

    public abstract void quitRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId);

    public abstract void removeRealTimeLocationObserver(final Conversation.ConversationType conversationType, final String targetId);

    public abstract RealTimeLocationConstant.RealTimeLocationErrorCode startRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId);

    public abstract void updateRealTimeLocationStatus(Conversation.ConversationType conversationType, String targetId, double latitude, double longitude, RealTimeLocationType realTimeLocationType);

    public static RongLocationClient getInstance() {
        return RongLocationClientImpl.getInstanceForInterior();
    }
}
