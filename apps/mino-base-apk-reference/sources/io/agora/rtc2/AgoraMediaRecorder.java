package io.agora.rtc2;

import io.agora.rtc2.internal.RtcEngineImpl;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class AgoraMediaRecorder {
    public static final int CONTAINER_MP4 = 1;
    public static final int RECORDER_REASON_CONFIG_CHANGED = 4;
    public static final int RECORDER_REASON_NONE = 0;
    public static final int RECORDER_REASON_NO_STREAM = 2;
    public static final int RECORDER_REASON_OVER_MAX_DURATION = 3;
    public static final int RECORDER_REASON_WRITE_FAILED = 1;
    public static final int RECORDER_STATE_ERROR = -1;
    public static final int RECORDER_STATE_START = 2;
    public static final int RECORDER_STATE_STOP = 3;
    public static final int STREAM_TYPE_AUDIO = 1;
    public static final int STREAM_TYPE_BOTH = 3;
    public static final int STREAM_TYPE_VIDEO = 2;
    String mChannelId;
    WeakReference<RtcEngineImpl> mEngineReference;
    boolean mIsLocal = false;
    RecorderStreamInfo mStreamInfo;

    public static class MediaRecorderConfiguration {
        public int channel_num;
        public int containerFormat;
        public int fps;
        public int height;
        public int maxDurationMs;
        public int recorderInfoUpdateInterval;
        public int sample_rate;
        public String storagePath;
        public int streamType;
        public int videoSourceType;
        public int width;

        public MediaRecorderConfiguration(String storagePath, int containerFormat, int streamType, int maxDurationMs, int recorderInfoUpdateInterval) {
            this.storagePath = storagePath;
            this.containerFormat = containerFormat;
            this.streamType = streamType;
            this.maxDurationMs = maxDurationMs;
            this.recorderInfoUpdateInterval = recorderInfoUpdateInterval;
            this.width = 1280;
            this.height = 720;
            this.fps = 30;
            this.sample_rate = 48000;
            this.channel_num = 1;
            this.videoSourceType = 0;
        }

        public MediaRecorderConfiguration(String storagePath, int containerFormat, int streamType, int maxDurationMs, int recorderInfoUpdateInterval, int width, int height, int fps, int sample_rate, int channel_num, int videoSourceType) {
            this.storagePath = storagePath;
            this.containerFormat = containerFormat;
            this.streamType = streamType;
            this.maxDurationMs = maxDurationMs;
            this.recorderInfoUpdateInterval = recorderInfoUpdateInterval;
            this.width = width;
            this.height = height;
            this.fps = fps;
            this.sample_rate = sample_rate;
            this.channel_num = channel_num;
            this.videoSourceType = videoSourceType;
        }
    }

    public AgoraMediaRecorder(RtcEngineImpl engine, RecorderStreamInfo info) {
        this.mEngineReference = new WeakReference<>(engine);
        this.mStreamInfo = info;
        if (info.channelId == null) {
            this.mStreamInfo.channelId = "";
        }
    }

    static String getChannelId(RecorderStreamInfo info) {
        if (info != null) {
            return info.channelId;
        }
        return null;
    }

    static int getStreamType(RecorderStreamInfo info) {
        if (info != null) {
            return info.recorderStreamType;
        }
        return 0;
    }

    static int getUserId(RecorderStreamInfo info) {
        if (info != null) {
            return info.uid;
        }
        return 0;
    }

    public void release() {
        RtcEngineImpl rtcEngineImpl;
        WeakReference<RtcEngineImpl> weakReference = this.mEngineReference;
        if (weakReference != null && (rtcEngineImpl = weakReference.get()) != null) {
            rtcEngineImpl.releaseRecorder(getChannelId(this.mStreamInfo), getUserId(this.mStreamInfo), true);
        }
        this.mEngineReference = null;
    }

    public int setMediaRecorderObserver(IMediaRecorderCallback callback) {
        RtcEngineImpl rtcEngineImpl;
        WeakReference<RtcEngineImpl> weakReference = this.mEngineReference;
        if (weakReference != null && (rtcEngineImpl = weakReference.get()) != null) {
            return rtcEngineImpl.setMediaRecorderObserver(callback, getUserId(this.mStreamInfo), getChannelId(this.mStreamInfo), true, getStreamType(this.mStreamInfo));
        }
        this.mEngineReference = null;
        return -7;
    }

    public int startRecording(MediaRecorderConfiguration config) {
        RtcEngineImpl rtcEngineImpl;
        WeakReference<RtcEngineImpl> weakReference = this.mEngineReference;
        if (weakReference != null && (rtcEngineImpl = weakReference.get()) != null) {
            return rtcEngineImpl.startRecording(config.storagePath, config.containerFormat, config.streamType, config.maxDurationMs, config.recorderInfoUpdateInterval, getUserId(this.mStreamInfo), getChannelId(this.mStreamInfo), true, getStreamType(this.mStreamInfo), config.width, config.height, config.fps, config.sample_rate, config.channel_num, config.videoSourceType);
        }
        this.mEngineReference = null;
        return -7;
    }

    public int stopRecording() {
        RtcEngineImpl rtcEngineImpl;
        WeakReference<RtcEngineImpl> weakReference = this.mEngineReference;
        if (weakReference != null && (rtcEngineImpl = weakReference.get()) != null) {
            return rtcEngineImpl.stopRecording(getChannelId(this.mStreamInfo), getUserId(this.mStreamInfo), true, getStreamType(this.mStreamInfo));
        }
        this.mEngineReference = null;
        return -7;
    }
}
