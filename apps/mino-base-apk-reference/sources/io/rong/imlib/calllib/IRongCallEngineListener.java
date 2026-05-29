package io.rong.imlib.calllib;

/* loaded from: classes2.dex */
public interface IRongCallEngineListener {
    void onApiCallExecuted(String api, int error);

    void onAudioQuality(String mediaId, int quality, short delay, short lost);

    void onAudioVolumeIndication(int totalVolume);

    void onCameraReady();

    void onConnectionInterrupted();

    void onConnectionLost();

    void onError(int err);

    void onFirstLocalVideoFrame(int width, int height, int elapsed);

    void onFirstRemoteVideoDecoded(String mediaId, int width, int height, int elapsed);

    void onFirstRemoteVideoFrame(String mediaId, int width, int height, int elapsed);

    void onJoinChannelSuccess(String channel, String mediaId, int elapsed);

    void onLeaveChannel();

    void onLocalVideoStat(int sentBitrate, int sentFrameRate);

    void onMediaEngineEvent(int code);

    void onNetworkReceiveLost(int lossRate);

    void onNotifyAnswerObserverRequestBecomeNormalUser(String userId, long status);

    void onNotifyDegradeNormalUserToObserver(String hostUid, String userId);

    void onNotifyHostControlUserDevice(String userId, String hostId, int dType, boolean isOpen);

    void onNotifySharingScreen(boolean isSharing);

    void onNotifyUpgradeObserverToNormalUser(String hostUid, String userId);

    void onRefreshRecordingServiceStatus(int status);

    void onRejoinChannelSuccess(String channel, String mediaId, int elapsed);

    void onRemoteVideoStat(String mediaId, int delay, int receivedBitrate, int receivedFrameRate);

    void onRtcStats();

    void onUserJoined(String mediaId, int userType);

    void onUserMuteAudio(String mediaId, boolean muted);

    void onUserMuteVideo(String mediaId, boolean muted);

    void onUserOffline(String mediaId, int reason);

    void onVendorMessage(String mediaId, byte[] data);

    void onVideoStopped();

    void onWarning(int warn);

    void onWhiteBoardURL(String url);
}
