package io.rong.imlib.calllib;

import android.content.Context;
import android.view.SurfaceView;

/* loaded from: classes2.dex */
public interface IRongCallEngine {
    void answerDegradeNormalUserToObserver(String hostId);

    int answerHostControlUserDevice(String userID, int dType, boolean isOpen, boolean isAccept);

    int answerUpgradeObserverToNormalUser(String userID, boolean isAccept);

    int complain(String callId, String description);

    void create(Context context, String vendorKey, IRongCallEngineListener engineListener);

    SurfaceView createRendererView(Context context);

    void destroy();

    int disableVideo();

    int enableAudioVolumeIndication(int interval, int smooth);

    int enableVideo();

    String getCallId();

    int getServerRecordingStatus();

    boolean isSpeakerphoneEnabled();

    int joinChannel(String key, String channelName, String optionalInfo, String mediaId);

    int leaveChannel();

    void monitorBluetoothHeadsetEvent(boolean monitor);

    void monitorConnectionEvent(boolean monitor);

    void monitorHeadsetEvent(boolean monitor);

    int muteAllRemoteAudioStreams(boolean muted);

    int muteAllRemoteVideoStreams(boolean muted);

    int muteLocalAudioStream(boolean muted);

    int muteLocalVideoStream(boolean muted);

    int muteRemoteAudioStream(String mediaId, boolean muted);

    int muteRemoteVideoStream(String mediaId, boolean muted);

    int rate(String callId, int rating, String description);

    int requestNormalUser();

    int requestWhiteBoard();

    int setChannelProfile(int profile);

    int setEnableSpeakerphone(boolean enabled);

    int setLocalRenderMode(int mode);

    int setLogFile(String filePath);

    int setLogFilter(int filter);

    int setRemoteRenderMode(String mediaId, int mode);

    int setSpeakerphoneVolume(int volume);

    void setUserType(int type);

    int setVideoProfile(int profile);

    void setupLocalVideo(SurfaceView localVideo);

    void setupRemoteVideo(SurfaceView remoteVideo, String mediaId);

    int startAudioRecording(String filePath);

    int startEchoTest();

    int startPreview();

    int startServerRecording(String key);

    int stopAudioRecording();

    int stopEchoTest();

    int stopPreview();

    int stopServerRecording(String key);

    int switchCamera();

    void switchView(String mediaId1, String mediaId2);
}
