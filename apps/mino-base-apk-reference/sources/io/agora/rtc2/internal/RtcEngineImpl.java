package io.agora.rtc2.internal;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.projection.MediaProjection;
import android.net.wifi.WifiManager;
import android.opengl.EGL14;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import io.agora.base.VideoFrame;
import io.agora.base.internal.BuildConfig;
import io.agora.base.internal.video.EglBase10;
import io.agora.base.internal.video.EglBase14;
import io.agora.mediaplayer.IMediaPlayer;
import io.agora.mediaplayer.IMediaPlayerAudioFrameObserver;
import io.agora.mediaplayer.IMediaPlayerCacheManager;
import io.agora.mediaplayer.IMediaPlayerObserver;
import io.agora.mediaplayer.IMediaPlayerVideoFrameObserver;
import io.agora.mediaplayer.data.MediaPlayerSource;
import io.agora.mediaplayer.data.MediaStreamInfo;
import io.agora.rtc2.AgoraMediaRecorder;
import io.agora.rtc2.ChannelMediaOptions;
import io.agora.rtc2.ClientRoleOptions;
import io.agora.rtc2.Constants;
import io.agora.rtc2.DataStreamConfig;
import io.agora.rtc2.DeviceInfo;
import io.agora.rtc2.DirectCdnStreamingMediaOptions;
import io.agora.rtc2.EchoTestConfiguration;
import io.agora.rtc2.EncodedVideoTrackOptions;
import io.agora.rtc2.ExtensionInfo;
import io.agora.rtc2.IAudioEffectManager;
import io.agora.rtc2.IAudioEncodedFrameObserver;
import io.agora.rtc2.IAudioFrameObserver;
import io.agora.rtc2.IDirectCdnStreamingEventHandler;
import io.agora.rtc2.IH265Transcoder;
import io.agora.rtc2.IH265TranscoderObserver;
import io.agora.rtc2.IMediaRecorderCallback;
import io.agora.rtc2.IMetadataObserver;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.LeaveChannelOptions;
import io.agora.rtc2.LocalAudioMixerConfiguration;
import io.agora.rtc2.LocalTranscoderConfiguration;
import io.agora.rtc2.RecorderStreamInfo;
import io.agora.rtc2.RtcConnection;
import io.agora.rtc2.RtcEngineConfig;
import io.agora.rtc2.RtcEngineInternal;
import io.agora.rtc2.ScreenCaptureParameters;
import io.agora.rtc2.SimulcastConfig;
import io.agora.rtc2.SimulcastStreamConfig;
import io.agora.rtc2.SpatialAudioParams;
import io.agora.rtc2.UserInfo;
import io.agora.rtc2.audio.AdvancedAudioOptions;
import io.agora.rtc2.audio.AgoraRhythmPlayerConfig;
import io.agora.rtc2.audio.AudioTrackConfig;
import io.agora.rtc2.audio.IAudioSpectrumObserver;
import io.agora.rtc2.internal.RtcEngineMessage;
import io.agora.rtc2.live.LiveTranscoding;
import io.agora.rtc2.proxy.LocalAccessPointConfiguration;
import io.agora.rtc2.video.AgoraFocalLengthInfo;
import io.agora.rtc2.video.AgoraImage;
import io.agora.rtc2.video.AgoraVideoFrame;
import io.agora.rtc2.video.BeautyOptions;
import io.agora.rtc2.video.CameraCapturerConfiguration;
import io.agora.rtc2.video.ChannelMediaInfo;
import io.agora.rtc2.video.ChannelMediaRelayConfiguration;
import io.agora.rtc2.video.CodecCapInfo;
import io.agora.rtc2.video.ColorEnhanceOptions;
import io.agora.rtc2.video.ContentInspectConfig;
import io.agora.rtc2.video.EncodedVideoFrameInfo;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import io.agora.rtc2.video.FaceShapeBeautyOptions;
import io.agora.rtc2.video.FilterEffectOptions;
import io.agora.rtc2.video.IFaceInfoObserver;
import io.agora.rtc2.video.IVideoEncodedFrameObserver;
import io.agora.rtc2.video.IVideoFrameObserver;
import io.agora.rtc2.video.ImageTrackOptions;
import io.agora.rtc2.video.LowLightEnhanceOptions;
import io.agora.rtc2.video.SegmentationProperty;
import io.agora.rtc2.video.SnapshotConfig;
import io.agora.rtc2.video.VideoCanvas;
import io.agora.rtc2.video.VideoDenoiserOptions;
import io.agora.rtc2.video.VideoEncoderConfiguration;
import io.agora.rtc2.video.VideoSubscriptionOptions;
import io.agora.rtc2.video.VirtualBackgroundSource;
import io.agora.rtc2.video.WatermarkOptions;
import io.agora.utils2.internal.Connectivity;
import io.agora.utils2.internal.Logging;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes2.dex */
public class RtcEngineImpl extends RtcEngineInternal implements IAudioEffectManager {
    public static final String TAG = "RtcEngine";
    private static boolean sLibLoaded = false;
    private WeakReference<Context> mContext;
    private long mNativeHandle;
    private static ConcurrentHashMap<String, ExtensionLoadState> mLoadedExtensions = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<AgoraMediaRecorder, Pair<String, Object>> mMediaRecorders = new ConcurrentHashMap<>();
    private static final String[] PRELOAD_EXTENSIONS = {"agora_clear_vision_extension", "agora_segmentation_extension", "agora_screen_capture_extension", "agora_audio_beauty_extension", "agora_spatial_audio_extension", "agora_video_decoder_extension", "agora_video_encoder_extension", "agora_video_av1_decoder_extension", "agora_video_av1_encoder_extension", "agora_content_inspect_extension", "agora_video_quality_analyzer_extension", "agora_face_detection_extension", "agora_ai_noise_suppression_extension", "agora_ai_noise_suppression_ll_extension", "agora_ai_echo_cancellation_extension", "agora_ai_echo_cancellation_ll_extension", "agora_metakit_extension", "agora_face_capture_extension", "agora_lip_sync_extension", "agora_rtm_loader_extension", "agora_portrait_rhythm_extension"};
    static String nativeLibraryName = "agora-rtc-sdk";
    static String nativeLibraryPrefix = "lib";
    static String nativeLibrarySurffix = ".so";
    private int mExSourceAudioSampleRate = 0;
    private int mExSourceAudioChannels = 0;
    private int mExSinkAudioSampleRate = 0;
    private int mExSinkAudioChannels = 0;
    private int mPushVideoFrameInvalidCnt = 0;
    private final ConcurrentHashMap<IRtcEngineEventHandler, RtcEngineEventHandlerProxy> mRtcHandlers = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Pair<String, Object>, ArrayList<RtcEngineEventHandlerProxy>> mRtcExHandlerMap = new ConcurrentHashMap<>();
    private WifiManager.WifiLock mWifiLock = null;

    private enum ExtensionLoadState {
        LOADED,
        LOAD_FAIL
    }

    private static class InitResult {
        private long nativeHandle;
        private int retVal;

        public InitResult(int retVal, long nativeHandle) {
            this.retVal = retVal;
            this.nativeHandle = nativeHandle;
        }
    }

    public RtcEngineImpl(RtcEngineConfig config) throws Exception {
        this.mNativeHandle = 0L;
        this.mContext = null;
        if (config.mAutoRegisterAgoraExtensions) {
            config.mExtensionList.addAll(Arrays.asList(PRELOAD_EXTENSIONS));
        }
        for (String str : config.mExtensionList) {
            Logging.i(TAG, "load extension: " + str);
            safeLoadLibrary(config.mNativeLibPath, str);
        }
        this.mContext = new WeakReference<>(config.mContext);
        addHandler(config.mEventHandler);
        InitResult initResult = (InitResult) nativeObjectInit(config);
        if (initResult.retVal != 0) {
            throw new IllegalArgumentException(String.format(Locale.getDefault(), "cannot initialize Agora Rtc Engine, error=%d", Integer.valueOf(Math.abs(initResult.retVal))));
        }
        this.mNativeHandle = initResult.nativeHandle;
    }

    private void addHandlerExKey(Pair<String, Object> key, IRtcEngineEventHandler handler) {
        ArrayList<RtcEngineEventHandlerProxy> arrayList = this.mRtcExHandlerMap.get(key);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<RtcEngineEventHandlerProxy> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            RtcEngineEventHandlerProxy next = it.next();
            if (next.getHandler() == handler) {
                arrayList.remove(next);
                break;
            }
        }
        arrayList.add(new RtcEngineEventHandlerProxy(handler));
        this.mRtcExHandlerMap.put(key, arrayList);
    }

    private boolean checkRelayConfiguration(ChannelMediaRelayConfiguration relayConfiguration) {
        if (relayConfiguration == null || relayConfiguration.getSrcChannelMediaInfo() == null || relayConfiguration.getDestChannelMediaInfos() == null || relayConfiguration.getDestChannelMediaInfos().isEmpty()) {
            return false;
        }
        for (ChannelMediaInfo channelMediaInfo : relayConfiguration.getDestChannelMediaInfos().values()) {
            if (channelMediaInfo == null || TextUtils.isEmpty(channelMediaInfo.getChannelName())) {
                return false;
            }
        }
        return true;
    }

    private void doMonitorSystemEvent(Context context) {
        WifiManager.WifiLock wifiLock;
        if (Connectivity.getNetworkType(context) == 2 && (wifiLock = this.mWifiLock) != null) {
            wifiLock.acquire();
            Logging.i(TAG, "hp connection mode detected");
        }
    }

    private void doStopMonitorSystemEvent() {
        WifiManager.WifiLock wifiLock = this.mWifiLock;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.mWifiLock.release();
        Logging.i(TAG, "hp connection mode ended");
    }

    private static String formatString(String format, Object... args) {
        return String.format(Locale.US, format, args);
    }

    static String getChannelId(RtcConnection connection) {
        if (connection != null) {
            return connection.channelId;
        }
        return null;
    }

    static String getNativeLibFullPath(String path, String name) {
        String str = nativeLibraryPrefix + name + nativeLibrarySurffix;
        if (TextUtils.isEmpty(path)) {
            return str;
        }
        return (path.endsWith(File.separator) ? new StringBuilder().append(path) : new StringBuilder().append(path).append(File.separator)).append(str).toString();
    }

    private int[] getRect(Rect src) {
        if (src == null) {
            return null;
        }
        return new int[]{src.left, src.top, src.right - src.left, src.bottom - src.top};
    }

    private int[] getRect(WatermarkOptions.Rectangle src) {
        int[] iArr = new int[4];
        if (src != null) {
            iArr[0] = src.x;
            iArr[1] = src.y;
            iArr[2] = src.width;
            iArr[3] = src.height;
        }
        return iArr;
    }

    static int getUserId(RtcConnection connection) {
        if (connection != null) {
            return connection.localUid;
        }
        return 0;
    }

    public static synchronized boolean initializeNativeLibs() {
        return initializeNativeLibs(null);
    }

    public static synchronized boolean initializeNativeLibs(String libPath) {
        if (!sLibLoaded) {
            for (int i = 0; i < BuildConfig.so_list.size(); i++) {
                boolean zSafeLoadLibrary = safeLoadLibrary(libPath, BuildConfig.so_list.get(i));
                sLibLoaded = zSafeLoadLibrary;
                if (!zSafeLoadLibrary) {
                    return zSafeLoadLibrary;
                }
            }
            sLibLoaded = safeLoadLibrary(libPath, nativeLibraryName);
        }
        return sLibLoaded;
    }

    private native int nativeAddVideoWatermark(long nativeRtcEngineAndroid, String url, boolean visibleInPreivew, int[] lrect, int[] prect);

    private native int nativeAddVideoWatermarkEx(long nativeRtcEngineAndroid, String url, boolean visibleInPreivew, int[] lrect, int[] prect, String channelId, int localUid);

    private native int nativeAdjustAudioMixingPlayoutVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeAdjustAudioMixingPublishVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeAdjustAudioMixingVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeAdjustCustomAudioPlayoutVolume(long nativeRtcEngineAndroid, int sourceId, int volume);

    private native int nativeAdjustCustomAudioPublishVolume(long nativeRtcEngineAndroid, int sourceId, int volume);

    private native int nativeAdjustPlaybackSignalVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeAdjustRecordingSignalVolume(long nativeRtcEngineAndroid, int volume, String channelId, int localUid);

    private native int nativeAdjustUserPlaybackSignalVolume(long nativeRtcEngineAndroid, int uid, int volume, String channelId, int localUid);

    private native int nativeClearVideoWatermarkEx(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeClearVideoWatermarks(long nativeRtcEngineAndroid);

    private native int nativeComplain(long nativeRtcEngineAndroid, String callId, String description);

    private native int nativeConfigRhythmPlayer(long nativeRtcEngineAndroid, AgoraRhythmPlayerConfig config);

    private native int nativeCreateCustomAudioTrack(long nativeRtcEngineAndroid, int type, boolean enableLocalPlayback, boolean enableAudioProcessing);

    private native int nativeCreateCustomEncodedVideoTrack(long nativeRtcEngineAndroid, EncodedVideoTrackOptions encodedOpt);

    private native int nativeCreateCustomVideoTrack(long nativeRtcEngineAndroid);

    private native int nativeCreateDataStream(long nativeRtcEngineAndroid, boolean reliable, boolean ordered, String channelId, int localUid);

    private native int nativeCreateDataStream2(long nativeRtcEngineAndroid, boolean ordered, boolean syncWithAudio, String channelId, int localUid);

    private native int nativeCreateH265Transcoder(long nativeRtcEngineAndroid);

    private native int nativeCreateMediaPlayer(long nativeRtcEngineAndroid);

    private static native int nativeDestroy(long handle);

    private native int nativeDestroyCustomAudioTrack(long nativeRtcEngineAndroid, int audioTrackId);

    private native int nativeDestroyCustomEncodedVideoTrack(long nativeRtcEngineAndroid, int videoTrackId);

    private native int nativeDestroyCustomVideoTrack(long nativeRtcEngineAndroid, int videoTrackId);

    private native int nativeDisableAudioSpectrumMonitor(long nativeRtcEngineAndroid);

    private native int nativeDisableVideo(long nativeRtcEngineAndroid);

    private native int nativeEnableAudio(long nativeRtcEngineAndroid, boolean enable);

    private native int nativeEnableAudioSpectrumMonitor(long nativeRtcEngineAndroid, int intervalInMS);

    private native int nativeEnableAudioVolumeIndication(long nativeRtcEngineAndroid, int interval, int smooth, boolean reportVad, String channelId, int localUid);

    private native int nativeEnableContentInspect(long nativeRtcEngineAndroid, boolean enabled, byte[] config, String channelId, int localUid);

    private native int nativeEnableCustomAudioLocalPlayback(long nativeRtcEngineAndroid, int sourceId, boolean enabled);

    private native int nativeEnableDualStreamModeEx(long nativeRtcEngineAndroid, boolean enabled, SimulcastStreamConfig streamConfig, String channelId, int localUid);

    private native int nativeEnableEncryption(long nativeRtcEngineAndroid, boolean enabled, int encryptionMode, String encryptionKey, byte[] encryptionKdfSalt, boolean datastreamEncryptionEnabled);

    private native int nativeEnableEncryptionEx(long nativeRtcEngineAndroid, boolean enabled, int encryptionMode, String encryptionKey, byte[] encryptionKdfSalt, boolean datastreamEncryptionEnabled, String channelId, int localUid);

    private native int nativeEnableExtension(long nativeRtcEngineAndroid, String provider, String extension, boolean enable, int sourceType);

    private native int nativeEnableExtension2(long nativeRtcEngineAndroid, String provider, String extension, boolean enable, int sourceType, int remoteUid, String channelId, int localUid);

    private native int nativeEnableExternalAudioSourceLocalPlayback(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableFaceDetection(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableInEarMonitoring(long nativeRtcEngineAndroid, boolean enabled, int includeAudioFilters);

    private native int nativeEnableInstantMediaRendering(long nativeRtcEngineAndroid);

    private native int nativeEnableLocalAudio(long nativeRtcEngineAndroid, boolean enable);

    private native int nativeEnableLocalVideo(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableSoundPositionIndication(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableSpatialAudio(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableVideo(long nativeRtcEngineAndroid);

    private native int nativeEnableVideoImageSource(long nativeRtcEngineAndroid, boolean enabled, String imageUrl, int fps, int mirrorMode);

    private native int nativeEnableVirtualBackground(long nativeRtcEngineAndroid, boolean enabled, int backgroundSourceType, int color, String source, int blurDegree, int modelType, float greenCapacity, int sourceType);

    private native int nativeEnableVoiceAITuner(long nativeRtcEngineAndroid, boolean enabled, int type);

    private native DeviceInfo nativeGetAudioDeviceInfo(long nativeRtcEngineAndroid);

    private native int nativeGetAudioMixingCurrentPosition(long nativeRtcEngineAndroid);

    private native int nativeGetAudioMixingDuration(long nativeRtcEngineAndroid);

    private native int nativeGetAudioMixingPlayoutVolume(long nativeRtcEngineAndroid);

    private native int nativeGetAudioMixingPublishVolume(long nativeRtcEngineAndroid);

    private native int nativeGetAudioTrackCount(long nativeRtcEngineAndroid);

    private native String nativeGetCallId(long nativeRtcEngineAndroid);

    private native String nativeGetCallIdEx(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native boolean nativeGetCameraAutoFocusFaceModeSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraExposurePositionSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraExposureSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraFaceDetectSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraFocusSupported(long nativeRtcEngineAndroid);

    private native float nativeGetCameraMaxZoomFactor(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraTorchSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraZoomSupported(long nativeRtcEngineAndroid);

    private native int nativeGetConnectionState(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native long nativeGetCurrentMonotonicTimeInMs(long nativeRtcEngineAndroid);

    private native int nativeGetEffectCurrentPosition(long nativeRtcEngineAndroid, int soundId);

    private native int nativeGetEffectDuration(long nativeRtcEngineAndroid, String filePath);

    private native double nativeGetEffectsVolume(long nativeRtcEngineAndroid);

    public static native String nativeGetErrorDescription(int err);

    private native String nativeGetExtensionProperty(long nativeRtcEngineAndroid, String provider, String extension, String key, int sourceType);

    private native String nativeGetExtensionProperty2(long nativeRtcEngineAndroid, String provider, String extension, String key, int sourceType, int remoteUid, String channelId, int localUid);

    private native FaceShapeAreaOptions nativeGetFaceShapeAreaOptions(long nativeRtcEngineAndroid, int area, int sourceType);

    private native FaceShapeBeautyOptions nativeGetFaceShapeBeautyOptions(long nativeRtcEngineAndroid, int sourceType);

    public static native String nativeGetMediaEngineVersion();

    private native long nativeGetMediaPlayer(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeGetNetworkType(long nativeRtcEngineAndroid);

    private native long nativeGetNtpWallTimeInMs(long nativeRtcEngineAndroid);

    private native String nativeGetParameter(long nativeRtcEngineAndroid, String parameter, String args);

    private native String nativeGetParameters(long nativeRtcEngineAndroid, String parameters);

    private native String nativeGetProfile(long nativeRtcEngineAndroid);

    private native long nativeGetRtcEngine(long nativeRtcEngineAndroid);

    public static native String nativeGetSdkVersion();

    private native int nativeGetUserInfoByUid(long nativeRtcEngineAndroid, int uid, UserInfo userInfo);

    private native int nativeGetUserInfoByUidEx(long nativeRtcEngineAndroid, int uid, UserInfo info, String channelId, int localUid);

    private native int nativeGetUserInfoByUserAccount(long nativeRtcEngineAndroid, String userAccount, UserInfo info);

    private native int nativeGetUserInfoByUserAccountEx(long nativeRtcEngineAndroid, String userAccount, UserInfo info, String channelId, int localUid);

    private native int nativeGetVolumeOfEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativeH265TranscoderEnableTranscode(long nativeRtcEngineAndroid, String token, String channel, int uid);

    private native int nativeH265TranscoderQueryChannel(long nativeRtcEngineAndroid, String token, String originChannal, int uid);

    private native int nativeH265TranscoderRegisterObserver(long nativeRtcEngineAndroid, IH265TranscoderObserver observer);

    private native int nativeH265TranscoderTriggerTranscode(long nativeRtcEngineAndroid, String token, String channel, int uid);

    private native int nativeH265TranscoderUnregisterObserver(long nativeRtcEngineAndroid, IH265TranscoderObserver observer);

    private native int nativeInitMediaPlayerCacheManager(long nativeRtcEngineAndroid);

    private native boolean nativeIsFeatureAvailableOnDevice(long nativeRtcEngineAndroid, int type);

    private native boolean nativeIsSpeakerphoneEnabled(long nativeRtcEngineAndroid);

    private native int nativeJoinChannel(long nativeRtcEngineAndroid, String token, String channelID, String info, int uid);

    private native int nativeJoinChannel2(long nativeRtcEngineAndroid, String token, String channelID, int uid, ChannelMediaOptions options);

    private native int nativeJoinChannelEx(long nativeRtcEngineAndroid, String token, String channelID, int uid, ChannelMediaOptions options);

    private native int nativeJoinChannelWithUserAccount(long nativeRtcEngineAndroid, String token, String channelId, String userAccount, ChannelMediaOptions options);

    private native int nativeJoinChannelWithUserAccountEx(long nativeRtcEngineAndroid, String token, String channelId, String userAccount, ChannelMediaOptions options);

    private native int nativeLeaveChannel(long nativeRtcEngineAndroid, LeaveChannelOptions options);

    private native int nativeLeaveChannelEx(long nativeRtcEngineAndroid, String channelId, int uid, LeaveChannelOptions options);

    private native int nativeLeaveChannelWithUserAccountEx(long nativeRtcEngineAndroid, String channelId, String userId, LeaveChannelOptions options);

    private native int nativeLoadExtensionProvider(long nativeRtcEngineAndroid, String path);

    private native String nativeMakeQualityReportUrl(long nativeRtcEngineAndroid, String channel, String listenerUid, String speakerUid, int format);

    private native int nativeMediaPlayerAdjustPlayoutVolume(long nativeRtcEngineAndroid, int sourceId, int volume);

    private native int nativeMediaPlayerAdjustPublishSignalVolume(long nativeRtcEngineAndroid, int sourceId, int volume);

    private native int nativeMediaPlayerChangePlaybackSpeed(long nativeRtcEngineAndroid, int sourceId, int speed);

    private native int nativeMediaPlayerDestroy(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerEnableAutoRemoveCache(long nativeRtcEngineAndroid, boolean enable);

    private native int nativeMediaPlayerEnableAutoSwitchAgoraCDN(long nativeRtcEngineAndroid, int sourceId, boolean enable);

    private native int nativeMediaPlayerGetAgoraCDNLineCount(long nativeRtcEngineAndroid, int sourceId);

    private native String nativeMediaPlayerGetCacheDir(long nativeRtcEngineAndroid);

    private native int nativeMediaPlayerGetCacheFileCount(long nativeRtcEngineAndroid);

    private native int nativeMediaPlayerGetCurrentAgoraCDNIndex(long nativeRtcEngineAndroid, int sourceId);

    private native long nativeMediaPlayerGetDuration(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetMaxCacheFileCount(long nativeRtcEngineAndroid);

    private native long nativeMediaPlayerGetMaxCacheFileSize(long nativeRtcEngineAndroid);

    private native boolean nativeMediaPlayerGetMute(long nativeRtcEngineAndroid, int sourceId);

    private native long nativeMediaPlayerGetPlayPosition(long nativeRtcEngineAndroid, int sourceId);

    private native String nativeMediaPlayerGetPlaySrc(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetPlayoutVolume(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetPublishSignalVolume(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetState(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetStreamCount(long nativeRtcEngineAndroid, int sourceId);

    private native MediaStreamInfo nativeMediaPlayerGetStreamInfo(long nativeRtcEngineAndroid, int sourceId, int index);

    private native int nativeMediaPlayerMute(long nativeRtcEngineAndroid, int sourceId, boolean muted);

    private native int nativeMediaPlayerOpen(long nativeRtcEngineAndroid, int sourceId, String url, long startPos);

    private native int nativeMediaPlayerOpenWithAgoraCDNSrc(long nativeRtcEngineAndroid, int sourceId, String src, long startPos);

    private native int nativeMediaPlayerOpenWithSource(long nativeRtcEngineAndroid, int sourceId, MediaPlayerSource source);

    private native int nativeMediaPlayerPause(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerPlay(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerPlayPreloadedSrc(long nativeRtcEngineAndroid, int sourceId, String src);

    private native int nativeMediaPlayerPreloadSrc(long nativeRtcEngineAndroid, int sourceId, String src, long startPos);

    private native int nativeMediaPlayerRegisterAudioFrameObserver(long nativeRtcEngineAndroid, int sourceId, IMediaPlayerAudioFrameObserver receiver, int mode);

    private native int nativeMediaPlayerRegisterPlayerObserver(long nativeRtcEngineAndroid, int sourceId, IMediaPlayerObserver playerObserver);

    private native int nativeMediaPlayerRegisterVideoFrameObserver(long nativeRtcEngineAndroid, int sourceId, IMediaPlayerVideoFrameObserver observer);

    private native int nativeMediaPlayerRemoveAllCaches(long nativeRtcEngineAndroid);

    private native int nativeMediaPlayerRemoveCacheByUri(long nativeRtcEngineAndroid, String uri);

    private native int nativeMediaPlayerRemoveOldCache(long nativeRtcEngineAndroid);

    private native int nativeMediaPlayerRenewAgoraCDNSrcToken(long nativeRtcEngineAndroid, int sourceId, String token, long ts);

    private native int nativeMediaPlayerResume(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerSeek(long nativeRtcEngineAndroid, int sourceId, long newPos);

    private native int nativeMediaPlayerSelectAudioTrack(long nativeRtcEngineAndroid, int sourceId, int index);

    private native int nativeMediaPlayerSelectInternalSubtitle(long nativeRtcEngineAndroid, int sourceId, int index);

    private native int nativeMediaPlayerSelectMultiAudioTrack(long nativeRtcEngineAndroid, int sourceId, int playoutTrackIndex, int publishTrackIndex);

    private native int nativeMediaPlayerSetAudioDualMonoMode(long nativeRtcEngineAndroid, int sourceId, int mode);

    private native int nativeMediaPlayerSetAudioPitch(long nativeRtcEngineAndroid, int sourceId, int pitch);

    private native int nativeMediaPlayerSetCacheDir(long nativeRtcEngineAndroid, String path);

    private native int nativeMediaPlayerSetExternalSubtitle(long nativeRtcEngineAndroid, int sourceId, String url);

    private native int nativeMediaPlayerSetLoopCount(long nativeRtcEngineAndroid, int sourceId, int loopCount);

    private native int nativeMediaPlayerSetMaxCacheFileCount(long nativeRtcEngineAndroid, int count);

    private native int nativeMediaPlayerSetMaxCacheFileSize(long nativeRtcEngineAndroid, long cacheSize);

    private native int nativeMediaPlayerSetPlayerOption(long nativeRtcEngineAndroid, int sourceId, String key, int value);

    private native int nativeMediaPlayerSetPlayerOptionString(long nativeRtcEngineAndroid, int sourceId, String key, String value);

    private native int nativeMediaPlayerSetRenderMode(long nativeRtcEngineAndroid, int sourceId, int mode);

    private native int nativeMediaPlayerSetSpatialAudioParams(long nativeRtcEngineAndroid, int sourceId, SpatialAudioParams params);

    private native int nativeMediaPlayerSetView(long nativeRtcEngineAndroid, int sourceId, View videoView);

    private native int nativeMediaPlayerStop(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerSwitchAgoraCDNLineByIndex(long nativeRtcEngineAndroid, int sourceId, int index);

    private native int nativeMediaPlayerSwitchAgoraCDNSrc(long nativeRtcEngineAndroid, int sourceId, String src, boolean syncPts);

    private native int nativeMediaPlayerSwitchSrc(long nativeRtcEngineAndroid, int sourceId, String src, boolean syncPts);

    private native int nativeMediaPlayerTakeScreenshot(long nativeRtcEngineAndroid, int sourceId, String filename);

    private native int nativeMediaPlayerUnRegisterPlayerObserver(long nativeRtcEngineAndroid, int sourceId, IMediaPlayerObserver playerObserver);

    private native int nativeMediaPlayerUnloadSrc(long nativeRtcEngineAndroid, int sourceId, String src);

    private native int nativeMuteAllRemoteAudioStreams(long nativeRtcEngineAndroid, boolean mute, String channelId, int localUid);

    private native int nativeMuteAllRemoteVideoStreams(long nativeRtcEngineAndroid, boolean muted, String channelId, int localUid);

    private native int nativeMuteLocalAudioStream(long nativeRtcEngineAndroid, boolean mute, String channelId, int localUid);

    private native int nativeMuteLocalVideoStream(long nativeRtcEngineAndroid, boolean muted, String channelId, int localUid);

    private native int nativeMuteRecordingSignal(long nativeRtcEngineAndroid, boolean muted, String channelId, int localUid);

    private native int nativeMuteRemoteAudioStream(long nativeRtcEngineAndroid, int uid, boolean mute, String channelId, int localUid);

    private native int nativeMuteRemoteVideoStream(long nativeRtcEngineAndroid, int uid, boolean muted, String channelId, int localUid);

    private native Object nativeObjectInit(RtcEngineConfig config);

    private native int nativePauseAllChannelMediaRelay(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativePauseAllEffects(long nativeRtcEngineAndroid);

    private native int nativePauseAudio(long nativeRtcEngineAndroid);

    private native int nativePauseAudioMixing(long nativeRtcEngineAndroid);

    private native int nativePauseEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativePlayAllEffects(long nativeRtcEngineAndroid, int loopCount, double pitch, double pan, double gain, boolean publish);

    private native int nativePlayEffectWithFilePath(long nativeRtcEngineAndroid, int soundId, String filePath, int loopCount, double pitch, double pan, double gain, boolean publish, int startPos);

    private native int nativePreloadChannel(long nativeRtcEngineAndroid, String token, String channelID, int uid);

    private native int nativePreloadChannelWithUserAccount(long nativeRtcEngineAndroid, String token, String channelID, String userAccount);

    private native int nativePreloadEffect(long nativeRtcEngineAndroid, int soundId, String filePath, int startPos);

    private native int nativePullAudioFrame(long nativeRtcEngineAndroid, ByteBuffer data, int length, int sampleRate, int channel);

    private native int nativePushExternalAgoraVideoFrame(long nativeRtcEngineAndroid, int format, byte[] buffer, int stride, int height, int cropLeft, int cropTop, int cropRight, int cropBottom, int rotation, long timestamp, EGLContext eglContext10, android.opengl.EGLContext eglContext14, long textureid, float[] matrix, int alphaStitchMode, int videoTrackId);

    private native int nativePushExternalAudioFrameRawData(long nativeRtcEngineAndroid, ByteBuffer data, long timestamp, int sampleRate, int bytesPerSample, int channels, int trackId);

    private native int nativePushExternalEncodedVideoFrame(long nativeRtcEngineAndroid, ByteBuffer data, EncodedVideoFrameInfo frameInfo, int videoTrackId);

    private native AgoraFocalLengthInfo[] nativeQueryCameraFocalLengthCapability(long nativeRtcEngineAndroid);

    private native CodecCapInfo[] nativeQueryCodecCapability(long nativeRtcEngineAndroid);

    private native int nativeQueryDeviceScore(long nativeRtcEngineAndroid);

    private native int nativeQueryScreenCaptureCapability(long nativeRtcEngineAndroid);

    private native int nativeRate(long nativeRtcEngineAndroid, String callId, int rating, String description);

    private native int nativeRecordCreateEngineTimeStamp(long nativeRtcEngineAndroid, long startTs, long endTs);

    private native int nativeRegisterAudioFrameObserver(long nativeRtcEngineAndroid, IAudioFrameObserver receiver);

    private native int nativeRegisterAudioSpectrumObserver(long nativeRtcEngineAndroid, IAudioSpectrumObserver observer);

    private native int nativeRegisterExtension(long nativeRtcEngineAndroid, String provider, String extension, int sourceType);

    private native int nativeRegisterFaceInfoObserver(long nativeRtcEngineAndroid, IFaceInfoObserver receiver);

    private native int nativeRegisterLocalUserAccount(long nativeRtcEngineAndroid, String appId, String userAccount);

    private native int nativeRegisterMediaMetadataObserver(long nativeRtcEngineAndroid, Object observer, int type);

    private native int nativeRegisterMediaPlayerAudioSpectrumObserver(long nativeRtcEngineAndroid, int sourceId, IAudioSpectrumObserver observer, int intervalInMS);

    private native int nativeRegisterVideoEncodedFrameObserver(long nativeRtcEngineAndroid, IVideoEncodedFrameObserver receiver);

    private native int nativeRegisterVideoFrameObserver(long nativeRtcEngineAndroid, IVideoFrameObserver ob);

    private native int nativeReleaseRecorder(long nativeRtcEngineAndroid, int uid, String channelId, boolean isLocal);

    private native int nativeRenewToken(long nativeRtcEngineAndroid, String token);

    private native int nativeResumeAllChannelMediaRelay(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeResumeAllEffects(long nativeRtcEngineAndroid);

    private native int nativeResumeAudio(long nativeRtcEngineAndroid);

    private native int nativeResumeAudioMixing(long nativeRtcEngineAndroid);

    private native int nativeResumeEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativeSelectAudioTrack(long nativeRtcEngineAndroid, int audioIndex);

    private native int nativeSendAudioMetadata(long nativeRtcEngineAndroid, byte[] data, String channelId, int localUid);

    private native int nativeSendCustomReportMessage(long nativeRtcEngineAndroid, String id, String category, String event, String label, int value, String channelId, int localUid);

    private native int nativeSendStreamMessage(long nativeRtcEngineAndroid, int streamId, byte[] data, String channelId, int localUid);

    private native int nativeSetAVSyncSource(long nativeRtcEngineAndroid, String channelId, int uid);

    private native int nativeSetAdvancedAudioOptions(long nativeRtcEngineAndroid, int audioprocessingchannels);

    private native int nativeSetApiCallMode(long nativeRtcEngineAndroid, int syncCallTimeout);

    private native int nativeSetAudioEffectParameters(long nativeRtcEngineAndroid, int preset, int param1, int param2);

    private native int nativeSetAudioEffectPreset(long nativeRtcEngineAndroid, int preset);

    private native int nativeSetAudioMixingDualMonoMode(long nativeRtcEngineAndroid, int mode);

    private native int nativeSetAudioMixingPitch(long nativeRtcEngineAndroid, int pitch);

    private native int nativeSetAudioMixingPlaybackSpeed(long nativeRtcEngineAndroid, int speed);

    private native int nativeSetAudioMixingPosition(long nativeRtcEngineAndroid, int pos);

    private native int nativeSetAudioProfile(long nativeRtcEngineAndroid, int profile);

    private native int nativeSetAudioProfileScenario(long nativeRtcEngineAndroid, int profile, int scenario);

    private native int nativeSetAudioScenario(long nativeRtcEngineAndroid, int scenario);

    private native int nativeSetBeautyEffectOptions(long nativeRtcEngineAndroid, boolean enable, int contrast, float lightening, float smoothness, float redness, float sharpness, int sourceType);

    private native int nativeSetCameraAutoFocusFaceModeEnabled(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeSetCameraCapturerConfiguration(long nativeRtcEngineAndroid, CameraCapturerConfiguration config);

    private native int nativeSetCameraExposureFactor(long nativeRtcEngineAndroid, int factor);

    private native int nativeSetCameraExposurePosition(long nativeRtcEngineAndroid, float positionXinView, float positionYinView);

    private native int nativeSetCameraFocusPositionInPreview(long nativeRtcEngineAndroid, float positionX, float positionY);

    private native int nativeSetCameraTorchOn(long nativeRtcEngineAndroid, boolean isOn);

    private native int nativeSetCameraZoomFactor(long nativeRtcEngineAndroid, float factor);

    private native int nativeSetChannelProfile(long nativeRtcEngineAndroid, int profile);

    private native int nativeSetClientRole(long nativeRtcEngineAndroid, int role, Object options);

    private native int nativeSetCloudProxy(long nativeRtcEngineAndroid, int proxyType);

    private native int nativeSetColorEnhanceOptions(long nativeRtcEngineAndroid, boolean enable, float strength, float skinProtect, int sourceType);

    private native int nativeSetDefaultAudioRoutetoSpeakerphone(long nativeRtcEngineAndroid, boolean defaultToSpeaker);

    private native int nativeSetDirectCdnStreamingAudioConfiguration(long nativeRtcEngineAndroid, int profile);

    private native int nativeSetDirectCdnStreamingVideoConfiguration(long nativeRtcEngineAndroid, int width, int height, int frameRate, int bitrate, int minBitrate, int orientationMode, int mirrorMode, int degradationPrefer);

    private native int nativeSetDualStreamModeEx(long nativeRtcEngineAndroid, int mode, SimulcastStreamConfig streamConfig, String channelId, int localUid);

    private native int nativeSetEarMonitoringAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int mode, int samplesPerCall);

    private native int nativeSetEffectPosition(long nativeRtcEngineAndroid, int soundId, int pos);

    private native int nativeSetEffectsVolume(long nativeRtcEngineAndroid, double volume);

    private native int nativeSetEnableSpeakerphone(long nativeRtcEngineAndroid, boolean speakerOn);

    private native int nativeSetExtensionProperty(long nativeRtcEngineAndroid, String provider, String extension, String key, String value, int sourceType);

    private native int nativeSetExtensionProperty2(long nativeRtcEngineAndroid, String provider, String extension, String key, String value, int sourceType, int remoteUid, String channelId, int localUid);

    private native int nativeSetExtensionProviderProperty(long nativeRtcEngineAndroid, String provider, String key, String value);

    private native int nativeSetExternalAudioSink(long nativeRtcEngineAndroid, boolean enabled, int sampleRate, int channels);

    private native int nativeSetExternalAudioSource(long nativeRtcEngineAndroid, boolean enabled, int sampleRate, int channels, boolean localPlayback, boolean publish);

    private native int nativeSetExternalMediaProjection(long nativeRtcEngineAndroid, MediaProjection projection);

    private native int nativeSetExternalRemoteEglContext(long nativeRtcEngineAndroid, Object eglContext);

    private native int nativeSetExternalVideoSource(long nativeRtcEngineAndroid, boolean enabled, boolean useTexture, int sourceType, EncodedVideoTrackOptions opt);

    private native int nativeSetFaceShapeAreaOptions(long nativeRtcEngineAndroid, int area, int intensity, int sourceType);

    private native int nativeSetFaceShapeBeautyOptions(long nativeRtcEngineAndroid, boolean enable, int style, int intensity, int sourceType);

    private native int nativeSetFilterEffectOptions(long nativeRtcEngineAndroid, boolean enable, String path, float strength, int sourceType);

    private native int nativeSetHeadphoneEQParameters(long nativeRtcEngineAndroid, int lowGain, int highGain);

    private native int nativeSetHeadphoneEQPreset(long nativeRtcEngineAndroid, int preset);

    private native int nativeSetHighPriorityUserList(long nativeRtcEngineAndroid, int[] uidList, int option, String channelId, int uid);

    private native int nativeSetInEarMonitoringVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeSetLocalAccessPoint(long nativeRtcEngineAndroid, ArrayList<String> ips, ArrayList<String> domains, String verified_domain, int mode, Object customCofig, boolean disableAut);

    private native int nativeSetLocalRenderMode(long nativeRtcEngineAndroid, int renderMode, int mirrorMode);

    private native int nativeSetLocalVideoMirrorMode(long nativeRtcEngineAndroid, int mirrorMode);

    private native int nativeSetLocalVoiceEqualization(long nativeRtcEngineAndroid, int bandFrequency, int bandGain);

    private native int nativeSetLocalVoiceFormant(long nativeRtcEngineAndroid, double formantRatio);

    private native int nativeSetLocalVoicePitch(long nativeRtcEngineAndroid, double pitch);

    private native int nativeSetLocalVoiceReverb(long nativeRtcEngineAndroid, int reverbKey, int value);

    private native int nativeSetLogFile(long nativeRtcEngineAndroid, String filePath);

    private native int nativeSetLogFileSize(long nativeRtcEngineAndroid, long fileSizeInKBytes);

    private native int nativeSetLogFilter(long nativeRtcEngineAndroid, int filter);

    private native int nativeSetLogLevel(long nativeRtcEngineAndroid, int level);

    private native int nativeSetLowlightEnhanceOptions(long nativeRtcEngineAndroid, boolean enable, int mode, int level, int sourceType);

    private native int nativeSetMediaRecorderObserver(long nativeRtcEngineAndroid, Object observer, int uid, String channelId, boolean isLocal, int streamtype);

    private native int nativeSetMixedAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int samplesPerCall);

    private native int nativeSetParameters(long nativeRtcEngineAndroid, String parameters);

    private native int nativeSetParametersEx(long nativeRtcEngineAndroid, String parameters, String channelId, int localUid);

    private native int nativeSetPlaybackAudioFrameBeforeMixingParameters(long nativeRtcEngineAndroid, int sampleRate, int channel);

    private native int nativeSetPlaybackAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int mode, int samplesPerCall);

    private native int nativeSetProfile(long nativeRtcEngineAndroid, String profile, boolean merge);

    private native int nativeSetRecordingAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int mode, int samplesPerCall);

    private native int nativeSetRemoteDefaultVideoStreamType(long nativeRtcEngineAndroid, int streamType);

    private native int nativeSetRemoteRenderMode(long nativeRtcEngineAndroid, int uid, int renderMode, int mirrorMode, String channelId, int localUid);

    private native int nativeSetRemoteSubscribeFallbackOption(long nativeRtcEngineAndroid, int option);

    private native int nativeSetRemoteUserPriority(long nativeRtcEngineAndroid, int uid, int userPriority);

    private native int nativeSetRemoteUserSpatialAudioParams(long nativeRtcEngineAndroid, int uid, SpatialAudioParams params, String channelId, int localUid);

    private native int nativeSetRemoteVideoStreamType(long nativeRtcEngineAndroid, int uid, int streamType, String channelId, int localUid);

    private native int nativeSetRemoteVideoSubscriptionOptions(long nativeRtcEngineAndroid, int uid, VideoSubscriptionOptions options, String channelId, int localUid);

    private native int nativeSetRemoteVoicePosition(long nativeRtcEngineAndroid, int uid, double pan, double gain, String channelId, int localUid);

    private native int nativeSetRouteInCommunicationMode(long nativeRtcEngineAndroid, int route);

    private native int nativeSetScreenCaptureScenario(long nativeRtcEngineAndroid, int type);

    private native int nativeSetSimulcastConfigEx(long nativeRtcEngineAndroid, SimulcastConfig.StreamLayerConfig[] configs, String channelId, int localUid);

    private native int nativeSetSubscribeAudioBlacklist(long nativeRtcEngineAndroid, int[] uidList, String channelId, int uid);

    private native int nativeSetSubscribeAudioWhitelist(long nativeRtcEngineAndroid, int[] uidList, String channelId, int uid);

    private native int nativeSetSubscribeVideoBlacklist(long nativeRtcEngineAndroid, int[] uidList, String channelId, int uid);

    private native int nativeSetSubscribeVideoWhitelist(long nativeRtcEngineAndroid, int[] uidList, String channelId, int uid);

    private native int nativeSetVideoDenoiserOptions(long nativeRtcEngineAndroid, boolean enable, int mode, int level, int sourceType);

    private native int nativeSetVideoEncoderConfiguration(long nativeRtcEngineAndroid, int width, int height, int frameRate, int bitrate, int minBitrate, int orientationMode, int mirrorMode, int degradationPrefer, int compressionPreference, int encodingPreference, boolean encodeAlpha, int codecType, String channelId, int localUid);

    private native int nativeSetVoiceBeautifierParameters(long nativeRtcEngineAndroid, int preset, int param1, int param2);

    private native int nativeSetVoiceBeautifierPreset(long nativeRtcEngineAndroid, int preset);

    private native int nativeSetVoiceConversionParameters(long nativeRtcEngineAndroid, int preset, int param1, int param2);

    private native int nativeSetVoiceConversionPreset(long nativeRtcEngineAndroid, int preset);

    private native int nativeSetVolumeOfEffect(long nativeRtcEngineAndroid, int soundId, double volume);

    private native int nativeSetupAudioAttributeContext(long nativeRtcEngineAndroid, AudioAttributes audioAttrContext);

    private native int nativeSetupLocalVideo(long nativeRtcEngineAndroid, View view, SurfaceTexture st, int renderMode, int mirrorMode, int sourceType, int mediaPlayerId, int[] rect, int setupMode, boolean enableAlphaMask, int position, int backgroundColor);

    private native int nativeSetupRemoteVideo(long nativeRtcEngineAndroid, View view, SurfaceTexture st, int renderMode, int mirrorMode, int uid, int subviewUid, int[] rect, int setupMode, boolean enableAlphaMask, String channelId, int localUid, int backgroundColor);

    private native int nativeStartAudioMixing(long nativeRtcEngineAndroid, String filePath, boolean loopback, int cycle, int startPos);

    private native int nativeStartAudioRecording(long nativeRtcEngineAndroid, String filePath, int quality);

    private native int nativeStartAudioRecording2(long nativeRtcEngineAndroid, String filePath, boolean codec, int sampleRate, int fileRecordOption, int quality, int channel);

    private native int nativeStartCameraCapture(long nativeRtcEngineAndroid, int sourceType, CameraCapturerConfiguration config);

    private native int nativeStartDirectCdnStreaming(long nativeRtcEngineAndroid, Object eventHandler, String publishUrl, DirectCdnStreamingMediaOptions options);

    private native int nativeStartEchoTestWithConfig(long nativeRtcEngineAndroid, View view, boolean ea, boolean ev, String token, String channelId, int intervalInSeconds);

    private native int nativeStartLastmileProbeTest(long nativeRtcEngineAndroid, boolean probeUplink, boolean probeDownlink, int expectedUplinkBitrate, int expectedDownlinkBitrate);

    private native int nativeStartLocalAudioMixer(long nativeRtcEngineAndroid, byte[] config);

    private native int nativeStartLocalVideoTranscoder(long nativeRtcEngineAndroid, byte[] config);

    private native int nativeStartMediaRenderingTracing(long nativeRtcEngineAndroid);

    private native int nativeStartMediaRenderingTracingEx(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeStartOrUpdateChannelMediaRelay(long nativeRtcEngineAndroid, ChannelMediaInfo srcInfo, final ChannelMediaInfo[] descInfos, String channelId, int localUid);

    private native int nativeStartPlaybackDeviceTest(long nativeRtcEngineAndroid, String audioFileName);

    private native int nativeStartPreview(long nativeRtcEngineAndroid);

    private native int nativeStartPreviewForSourceType(long nativeRtcEngineAndroid, int sourceType);

    private native int nativeStartRecording(long nativeRtcEngineAndroid, String path, int containerFormat, int streamType, int maxDuration, int interval, int uid, String channelId, boolean isLocal, int stream_type, int width, int height, int fps, int sample_rate, int channel_num, int videoSourceType);

    private native int nativeStartRecordingDeviceTest(long nativeRtcEngineAndroid, int indicationInterval);

    private native int nativeStartRhythmPlayer(long nativeRtcEngineAndroid, String sound1, String sound2, AgoraRhythmPlayerConfig config);

    private native int nativeStartRtmpStreamWithTranscoding(long nativeRtcEngineAndroid, String url, byte[] transcoding, String channelId, int localUid);

    private native int nativeStartRtmpStreamWithoutTranscoding(long nativeRtcEngineAndroid, String url, String channelId, int localUid);

    private native int nativeStartScreenCapture(long nativeRtcEngineAndroid, ScreenCaptureParameters parameters);

    private native int nativeStopAllEffects(long nativeRtcEngineAndroid);

    private native int nativeStopAudioMixing(long nativeRtcEngineAndroid);

    private native int nativeStopAudioRecording(long nativeRtcEngineAndroid);

    private native int nativeStopCameraCapture(long nativeRtcEngineAndroid, int sourceType);

    private native int nativeStopChannelMediaRelay(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeStopDirectCdnStreaming(long nativeRtcEngineAndroid);

    private native int nativeStopEchoTest(long nativeRtcEngineAndroid);

    private native int nativeStopEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativeStopLastmileProbeTest(long nativeRtcEngineAndroid);

    private native int nativeStopLocalAudioMixer(long nativeRtcEngineAndroid);

    private native int nativeStopLocalVideoTranscoder(long nativeRtcEngineAndroid);

    private native int nativeStopPlaybackDeviceTest(long nativeRtcEngineAndroid);

    private native int nativeStopPreview(long nativeRtcEngineAndroid);

    private native int nativeStopPreviewForSourceType(long nativeRtcEngineAndroid, int sourceType);

    private native int nativeStopRecording(long nativeRtcEngineAndroid, int uid, String channelId, boolean isLocal, int stream_type);

    private native int nativeStopRecordingDeviceTest(long nativeRtcEngineAndroid);

    private native int nativeStopRhythmPlayer(long nativeRtcEngineAndroid);

    private native int nativeStopRtmpStream(long nativeRtcEngineAndroid, String url, String channelId, int localUid);

    private native int nativeStopScreenCapture(long nativeRtcEngineAndroid);

    private native int nativeSwitchCamera(long nativeRtcEngineAndroid);

    private native int nativeSwitchCameraId(long nativeRtcEngineAndroid, String cameraId);

    private native int nativeTakeSnapshot(long nativeRtcEngineAndroid, int uid, String filePath, String channelId, int localUid);

    private native int nativeTakeSnapshot2(long nativeRtcEngineAndroid, int uid, String filePath, int position, String channelId, int localUid);

    private native int nativeUnRegisterAudioSpectrumObserver(long nativeRtcEngineAndroid, IAudioSpectrumObserver observer);

    private native int nativeUnRegisterMediaPlayerAudioSpectrumObserver(long nativeRtcEngineAndroid, int sourceId, IAudioSpectrumObserver observer);

    private native int nativeUnloadAllEffects(long nativeRtcEngineAndroid);

    private native int nativeUnloadEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativeUnregisterMediaMetadataObserver(long nativeRtcEngineAndroid, Object observer, int type);

    private native int nativeUpdateChannelMediaOptions(long nativeRtcEngineAndroid, ChannelMediaOptions options, String channelId, int localUid);

    private native int nativeUpdateDirectCdnStreamingMediaOptions(long nativeRtcEngineAndroid, DirectCdnStreamingMediaOptions options);

    private native int nativeUpdateLocalAudioMixerConfiguration(long nativeRtcEngineAndroid, byte[] config);

    private native int nativeUpdateLocalTranscoderConfiguration(long nativeRtcEngineAndroid, byte[] config);

    private native int nativeUpdatePreloadChannelToken(long nativeRtcEngineAndroid, String token);

    private native int nativeUpdateRtmpTranscoding(long nativeRtcEngineAndroid, byte[] transcoding, String channelId, int localUid);

    private native int nativeUpdateScreenCaptureParameters(long nativeRtcEngineAndroid, ScreenCaptureParameters parameters);

    private native String nativeUploadLogFile(long nativeRtcEngineAndroid);

    private native int nativeWriteLog(long nativeRtcEngineAndroid, int level, String log);

    private native int nativeregisterAudioEncodedFrameObserver(long nativeRtcEngineAndroid, IAudioEncodedFrameObserver observer, int postionType, int encodingType);

    private native int nativesetAINSMode(long nativeRtcEngineAndroid, boolean enabled, int mode);

    private native int nativesetLocalRenderTargetFps(long nativeRtcEngineAndroid, int sourceType, int targetFps);

    private native int nativesetRemoteRenderTargetFps(long nativeRtcEngineAndroid, int targetFps);

    private native int nativesetVideoQoEPreference(long nativeRtcEngineAndroid, int qoePreference);

    private native int nativesetVideoScenario(long nativeRtcEngineAndroid, int scenario);

    private void onLogEvent(int level, String message) {
    }

    public static synchronized boolean preloadExtensions() {
        return preloadExtensions("", null);
    }

    public static synchronized boolean preloadExtensions(String libPath, String[] extensions) {
        String[] strArr = PRELOAD_EXTENSIONS;
        if (extensions == null || extensions.length <= 0) {
            extensions = strArr;
        }
        boolean zSafeLoadLibrary = false;
        for (String str : extensions) {
            Logging.i(TAG, "load extension: " + str);
            zSafeLoadLibrary = safeLoadLibrary(libPath, str);
            if (!zSafeLoadLibrary) {
                return zSafeLoadLibrary;
            }
        }
        return zSafeLoadLibrary;
    }

    private static boolean safeLoadLibrary(String path, String name) {
        String message;
        boolean z = false;
        try {
            if (TextUtils.isEmpty(path)) {
                System.loadLibrary(name);
            } else {
                System.load(getNativeLibFullPath(path, name));
            }
            z = true;
            message = null;
        } catch (NullPointerException e) {
            message = e.getMessage();
        } catch (SecurityException e2) {
            message = e2.getMessage();
        } catch (Exception e3) {
            message = e3.getMessage();
        } catch (UnsatisfiedLinkError e4) {
            message = e4.getMessage();
        }
        if (!z) {
            Log.i(TAG, "failed to load library " + name + " from " + path + " msg: " + message);
        }
        return z;
    }

    private int setParameter(String key, int value) {
        return setParameters(formatString("{\"%s\":%d}", key, Integer.valueOf(value)));
    }

    private int setParameter(String key, String value) {
        return setParameters(formatString("{\"%s\":\"%s\"}", key, value));
    }

    private int setParameter(String key, boolean value) {
        return setParameters(formatString("{\"%s\":%b}", key, Boolean.valueOf(value)));
    }

    private int setParameterObject(String key, String value) {
        return setParameters(formatString("{\"%s\":%s}", key, value));
    }

    private int setUidCompatibleMode(boolean enabled) {
        return setParameter("rtc.api.set_uid_compatible_mode", enabled);
    }

    private static String toStringUserId(int uid) {
        return RtcEngineMessage.toStringUserId(uid);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int validatePushExternalVideoFrame(AgoraVideoFrame frame) {
        int i;
        int i2;
        int i3;
        int i4;
        if (frame == null) {
            return -2;
        }
        if (frame.format == 10 || frame.format == 11) {
            return 0;
        }
        if (frame.buf == null || frame.buf.length == 0) {
            return -2;
        }
        if (frame.format != 1) {
            if (frame.format == 2 || frame.format == 4) {
                i = (((frame.stride * frame.height) * 4) - frame.cropRight) - (frame.cropBottom * frame.stride);
            } else if (frame.format == 3) {
                i2 = frame.stride % 2 == 0 ? frame.stride : frame.stride + 1;
                i3 = (frame.stride * frame.height) + (((frame.height + 1) / 2) * i2);
                i4 = frame.cropRight;
            } else {
                if (frame.format != 16) {
                    return -2;
                }
                int i5 = (frame.stride + 1) / 2;
                i = (((frame.stride * frame.height) + ((frame.height * i5) * 2)) - ((frame.cropRight + 1) / 2)) - (frame.cropBottom * i5);
            }
            return frame.buf.length >= i ? -2 : 0;
        }
        i2 = (frame.stride + 1) / 2;
        i3 = (frame.stride * frame.height) + (((frame.height + 1) / 2) * i2 * 2);
        i4 = (frame.cropRight + 1) / 2;
        i = (i3 - i4) - (((frame.cropBottom + 1) / 2) * i2);
        if (frame.buf.length >= i) {
        }
    }

    private boolean validateVideoRendererView(VideoCanvas canvas) {
        if (canvas == null) {
            return false;
        }
        if (canvas.view == null && canvas.surfaceTexture == null) {
            return true;
        }
        return canvas.view != null ? (canvas.view instanceof SurfaceView) || (canvas.view instanceof TextureView) : canvas.surfaceTexture instanceof SurfaceTexture;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized void addHandler(IRtcEngineEventHandler handler) {
        if (handler != null) {
            this.mRtcHandlers.put(handler, new RtcEngineEventHandlerProxy(handler));
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized void addHandlerEx(IRtcEngineEventHandler handler, RtcConnection connection) {
        if (handler == null || connection == null) {
            return;
        }
        addHandlerExKey(Pair.create(getChannelId(connection), Integer.valueOf(getUserId(connection))), handler);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int addVideoWatermark(AgoraImage watermark) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (watermark != null && !TextUtils.isEmpty(watermark.url)) {
            WatermarkOptions watermarkOptions = new WatermarkOptions();
            String str = watermark.url;
            watermarkOptions.visibleInPreview = false;
            watermarkOptions.positionInLandscapeMode = new WatermarkOptions.Rectangle(watermark.x, watermark.y, watermark.width, watermark.height);
            watermarkOptions.positionInPortraitMode = watermarkOptions.positionInLandscapeMode;
            return addVideoWatermark(str, watermarkOptions);
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int addVideoWatermark(String watermarkUrl, WatermarkOptions options) {
        return addVideoWatermarkEx(watermarkUrl, options, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int addVideoWatermarkEx(String watermarkUrl, WatermarkOptions options, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (watermarkUrl != null && !TextUtils.isEmpty(watermarkUrl) && options != null) {
            int[] rect = getRect(options.positionInLandscapeMode);
            int[] rect2 = getRect(options.positionInPortraitMode);
            if (connection == null) {
                return nativeAddVideoWatermark(this.mNativeHandle, watermarkUrl, options.visibleInPreview, rect, rect2);
            }
            return nativeAddVideoWatermarkEx(this.mNativeHandle, watermarkUrl, options.visibleInPreview, rect, rect2, getChannelId(connection), getUserId(connection));
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int adjustAudioMixingPlayoutVolume(int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeAdjustAudioMixingPlayoutVolume(j, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int adjustAudioMixingPublishVolume(int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeAdjustAudioMixingPublishVolume(j, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int adjustAudioMixingVolume(int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeAdjustAudioMixingVolume(j, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int adjustCustomAudioPlayoutVolume(int trackId, int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeAdjustCustomAudioPlayoutVolume(j, trackId, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int adjustCustomAudioPublishVolume(int trackId, int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeAdjustCustomAudioPublishVolume(j, trackId, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int adjustPlaybackSignalVolume(int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeAdjustPlaybackSignalVolume(j, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int adjustRecordingSignalVolume(int volume) {
        return adjustRecordingSignalVolumeEx(volume, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int adjustRecordingSignalVolumeEx(int volume, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeAdjustRecordingSignalVolume(j, volume, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int adjustUserPlaybackSignalVolume(int uid, int volume) {
        return adjustUserPlaybackSignalVolumeEx(uid, volume, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int adjustUserPlaybackSignalVolumeEx(int uid, int volume, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeAdjustUserPlaybackSignalVolume(j, uid, volume, getChannelId(connection), getUserId(connection));
    }

    void allowCaptureCurrentApp(ScreenCaptureParameters parameters) {
        if (Build.VERSION.SDK_INT >= 29 && this.mContext.get() != null) {
            ((AudioManager) getContext().getSystemService("audio")).setAllowedCapturePolicy(parameters.audioCaptureParameters.allowCaptureCurrentApp ? 1 : 3);
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int clearVideoWatermarkEx(RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeClearVideoWatermarkEx(j, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int clearVideoWatermarks() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeClearVideoWatermarks(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int complain(String callId, String description) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeComplain(j, callId, description);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int configRhythmPlayer(AgoraRhythmPlayerConfig config) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (config == null) {
            return -2;
        }
        return nativeConfigRhythmPlayer(j, config);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int createCustomAudioTrack(Constants.AudioTrackType trackType, AudioTrackConfig config) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeCreateCustomAudioTrack(j, Constants.AudioTrackType.getValue(trackType), config.enableLocalPlayback, config.enableAudioProcessing);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int createCustomEncodedVideoTrack(EncodedVideoTrackOptions encodedOpt) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeCreateCustomEncodedVideoTrack(j, encodedOpt);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int createCustomVideoTrack() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeCreateCustomVideoTrack(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int createDataStream(DataStreamConfig config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return createDataStreamEx(config, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int createDataStream(boolean reliable, boolean ordered) {
        return createDataStreamEx(reliable, ordered, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int createDataStreamEx(DataStreamConfig config, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeCreateDataStream2(j, config.ordered, config.syncWithAudio, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int createDataStreamEx(boolean reliable, boolean ordered, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeCreateDataStream(j, reliable, ordered, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized IMediaPlayer createMediaPlayer() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        int iNativeCreateMediaPlayer = nativeCreateMediaPlayer(j);
        if (iNativeCreateMediaPlayer < 0) {
            return null;
        }
        return new MediaPlayerImpl(this, iNativeCreateMediaPlayer);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized AgoraMediaRecorder createMediaRecorder(RecorderStreamInfo info) {
        if (this.mNativeHandle == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        AgoraMediaRecorder agoraMediaRecorder = new AgoraMediaRecorder(this, info);
        mMediaRecorders.put(agoraMediaRecorder, Pair.create(info.channelId, Integer.valueOf(info.uid)));
        return agoraMediaRecorder;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int destroyCustomAudioTrack(int audioTrackId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeDestroyCustomAudioTrack(j, audioTrackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int destroyCustomEncodedVideoTrack(int videoTrackId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeDestroyCustomEncodedVideoTrack(j, videoTrackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int destroyCustomVideoTrack(int videoTrackId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeDestroyCustomVideoTrack(j, videoTrackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized void destroyMediaRecorder(AgoraMediaRecorder mediaRecorder) {
        if (this.mNativeHandle != 0 && mediaRecorder != null) {
            mediaRecorder.release();
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int disableAudio() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableAudio(j, false);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int disableAudioSpectrumMonitor() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeDisableAudioSpectrumMonitor(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int disableVideo() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeDisableVideo(j);
    }

    public synchronized void doDestroy() {
        setExternalAudioSource(false, 0, 0, false, false);
        setExternalVideoSource(false, false, Constants.ExternalVideoSourceType.VIDEO_FRAME);
        Iterator<Map.Entry<AgoraMediaRecorder, Pair<String, Object>>> it = mMediaRecorders.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().release();
        }
        mMediaRecorders.clear();
        MediaPlayerCacheManagerImpl.destroyMediaPlayerCacheManager();
        H265TranscoderImpl.destroyInstance();
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeDestroy(j);
            this.mNativeHandle = 0L;
            sLibLoaded = false;
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableAudio() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableAudio(j, true);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableAudioSpectrumMonitor(int intervalInMS) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableAudioSpectrumMonitor(j, intervalInMS);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableAudioVolumeIndication(int interval, int smooth, boolean reportVad) {
        return enableAudioVolumeIndicationEx(interval, smooth, reportVad, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int enableAudioVolumeIndicationEx(int interval, int smooth, boolean reportVad, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableAudioVolumeIndication(j, interval, smooth, reportVad, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableContentInspect(boolean enabled, ContentInspectConfig config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return enableContentInspectEx(enabled, config, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int enableContentInspectEx(boolean enabled, ContentInspectConfig config, RtcConnection connection) {
        byte[] bArrMarshall;
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (!enabled) {
            bArrMarshall = null;
        } else {
            if (config == null) {
                return -7;
            }
            bArrMarshall = new RtcEngineMessage.PContentInspectConfig().marshall(config);
        }
        return nativeEnableContentInspect(this.mNativeHandle, enabled, bArrMarshall, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableCustomAudioLocalPlayback(int trackId, boolean enabled) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableCustomAudioLocalPlayback(j, trackId, enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableDualStreamMode(boolean enabled) {
        return enableDualStreamMode(enabled, new SimulcastStreamConfig());
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableDualStreamMode(boolean enabled, SimulcastStreamConfig streamConfig) {
        return enableDualStreamModeEx(enabled, streamConfig, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int enableDualStreamModeEx(boolean enabled, SimulcastStreamConfig streamConfig, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (streamConfig == null) {
            streamConfig = new SimulcastStreamConfig();
        }
        return nativeEnableDualStreamModeEx(this.mNativeHandle, enabled, streamConfig, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableEncryption(boolean enabled, EncryptionConfig config) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableEncryption(j, enabled, config.encryptionMode.getValue(), config.encryptionKey, config.encryptionKdfSalt, config.datastreamEncryptionEnabled);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int enableEncryptionEx(boolean enabled, EncryptionConfig config, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableEncryptionEx(j, enabled, config.encryptionMode.getValue(), config.encryptionKey, config.encryptionKdfSalt, config.datastreamEncryptionEnabled, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableExtension(String provider, String extension, ExtensionInfo extensionInfo, boolean enable) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (extensionInfo == null) {
            return -2;
        }
        return nativeEnableExtension2(j, provider, extension, enable, Constants.MediaSourceType.getValue(extensionInfo.mediaSourceType), extensionInfo.remoteUid, extensionInfo.channelId, extensionInfo.localUid);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableExtension(String provider, String extension, boolean enable) {
        return enableExtension(provider, extension, enable, Constants.MediaSourceType.UNKNOWN_MEDIA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableExtension(String provider, String extension, boolean enable, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableExtension(j, provider, extension, enable, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableExternalAudioSourceLocalPlayback(boolean enabled) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableExternalAudioSourceLocalPlayback(j, enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableFaceDetection(boolean enabled) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableFaceDetection(j, enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean enableHighPerfWifiMode(boolean enable) {
        Context context = this.mContext.get();
        if (context == null) {
            return false;
        }
        if (!enable) {
            this.mWifiLock = null;
        } else {
            if (context.checkPermission("android.permission.WAKE_LOCK", Process.myPid(), Process.myUid()) != 0) {
                Logging.w(TAG, "Failed to enableHighPerfWifiMode, permission WAKE_LOCK not granted ");
                this.mWifiLock = null;
                return false;
            }
            if (this.mWifiLock == null) {
                this.mWifiLock = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).createWifiLock(3, "agora.voip.lock");
            }
        }
        return true;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableInEarMonitoring(boolean enabled) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return enableInEarMonitoring(enabled, 1);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableInEarMonitoring(boolean enabled, int includeAudioFilters) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableInEarMonitoring(j, enabled, includeAudioFilters);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableInstantMediaRendering() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableInstantMediaRendering(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableLocalAudio(boolean enabled) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableLocalAudio(j, enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableLocalVideo(boolean enabled) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableLocalVideo(j, enabled);
    }

    public synchronized int enableRemoteVideo(boolean enabled, int uid) {
        return setParameterObject("che.video.peer.receive", formatString("{\"enable\":%b, \"uid\":\"%s\"}", Boolean.valueOf(enabled), toStringUserId(uid)));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableSoundPositionIndication(boolean enabled) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableSoundPositionIndication(j, enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableSpatialAudio(boolean enabled) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableSpatialAudio(j, enabled);
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized int enableTransportQualityIndication(boolean enabled) {
        return setParameter("rtc.transport_quality_indication", enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableVideo() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeEnableVideo(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableVideoImageSource(boolean enabled, ImageTrackOptions options) {
        int i;
        String str;
        int mirrorMode;
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (enabled && (options == null || TextUtils.isEmpty(options.getImageUrl()) || options.getFps() <= 0)) {
            return -2;
        }
        int value = VideoEncoderConfiguration.MIRROR_MODE_TYPE.MIRROR_MODE_DISABLED.getValue();
        if (options != null) {
            String imageUrl = options.getImageUrl();
            int fps = options.getFps();
            mirrorMode = options.getMirrorMode();
            str = imageUrl;
            i = fps;
        } else {
            i = 0;
            str = "";
            mirrorMode = value;
        }
        return nativeEnableVideoImageSource(this.mNativeHandle, enabled, str, i, mirrorMode);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableVirtualBackground(boolean enabled, VirtualBackgroundSource backgroundSource, SegmentationProperty segProperty) {
        return enableVirtualBackground(enabled, backgroundSource, segProperty, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableVirtualBackground(boolean enabled, VirtualBackgroundSource backgroundSource, SegmentationProperty segProperty, Constants.MediaSourceType sourceType) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (backgroundSource == null) {
            if (enabled) {
                return -2;
            }
            backgroundSource = new VirtualBackgroundSource();
        }
        if (segProperty == null) {
            if (enabled) {
                return -2;
            }
            segProperty = new SegmentationProperty();
        }
        return nativeEnableVirtualBackground(this.mNativeHandle, enabled, backgroundSource.backgroundSourceType, backgroundSource.color, backgroundSource.source, backgroundSource.blurDegree, segProperty.modelType, segProperty.greenCapacity, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableVoiceAITuner(boolean enabled, Constants.VOICE_AI_TUNER_TYPE type) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (type == null) {
            return -2;
        }
        return nativeEnableVoiceAITuner(j, enabled, type.getValue());
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableWebSdkInteroperability(boolean enabled) {
        return setParameters(String.format("{\"rtc.video.web_h264_interop_enable\":%b,\"che.video.web_h264_interop_enable\":%b}", Boolean.valueOf(enabled), Boolean.valueOf(enabled)));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int enableWirelessAccelerate(boolean enabled) {
        Object[] objArr;
        objArr = new Object[1];
        objArr[0] = enabled ? "true" : "false";
        return setParameters(formatString("{\"rtc.video.wifi_acc_enable\":%s}", objArr));
    }

    public synchronized void finalize() {
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeDestroy(j);
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized DeviceInfo getAudioDeviceInfo() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return null;
        }
        return nativeGetAudioDeviceInfo(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public IAudioEffectManager getAudioEffectManager() {
        return this;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getAudioMixingCurrentPosition() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetAudioMixingCurrentPosition(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getAudioMixingDuration() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetAudioMixingDuration(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getAudioMixingPlayoutVolume() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetAudioMixingPlayoutVolume(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getAudioMixingPublishVolume() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetAudioMixingPublishVolume(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getAudioTrackCount() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetAudioTrackCount(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized String getCallId() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        return nativeGetCallId(j);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized String getCallIdEx(RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        return nativeGetCallIdEx(j, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized float getCameraMaxZoomFactor() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return 1.0f;
        }
        return nativeGetCameraMaxZoomFactor(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getConnectionState() {
        return getConnectionStateEx(null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int getConnectionStateEx(RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetConnectionState(j, getChannelId(connection), getUserId(connection));
    }

    public Context getContext() {
        return this.mContext.get();
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized long getCurrentMonotonicTimeInMs() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7L;
        }
        return nativeGetCurrentMonotonicTimeInMs(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getEffectCurrentPosition(int soundId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetEffectCurrentPosition(j, soundId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getEffectDuration(String filePath) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetEffectDuration(j, filePath);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized double getEffectsVolume() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return 0.0d;
        }
        return nativeGetEffectsVolume(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized String getExtensionProperty(String provider, String extension, ExtensionInfo extensionInfo, String key) {
        long j = this.mNativeHandle;
        if (j != 0 && extensionInfo != null) {
            return nativeGetExtensionProperty2(j, provider, extension, key, Constants.MediaSourceType.getValue(extensionInfo.mediaSourceType), extensionInfo.remoteUid, extensionInfo.channelId, extensionInfo.localUid);
        }
        return null;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized String getExtensionProperty(String provider, String extension, String key) {
        return getExtensionProperty(provider, extension, key, Constants.MediaSourceType.UNKNOWN_MEDIA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized String getExtensionProperty(String provider, String extension, String key, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return null;
        }
        return nativeGetExtensionProperty(j, provider, extension, key, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized FaceShapeAreaOptions getFaceShapeAreaOptions(int shapeArea) {
        return getFaceShapeAreaOptions(shapeArea, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized FaceShapeAreaOptions getFaceShapeAreaOptions(int shapeArea, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return null;
        }
        return nativeGetFaceShapeAreaOptions(j, shapeArea, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized FaceShapeBeautyOptions getFaceShapeBeautyOptions() {
        return getFaceShapeBeautyOptions(Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized FaceShapeBeautyOptions getFaceShapeBeautyOptions(Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return null;
        }
        return nativeGetFaceShapeBeautyOptions(j, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized IH265Transcoder getH265Transcoder() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return null;
        }
        return nativeCreateH265Transcoder(j) >= 0 ? H265TranscoderImpl.getInstance(this) : null;
    }

    @Override // io.agora.rtc2.RtcEngine
    public IMediaPlayerCacheManager getMediaPlayerCacheManager() {
        if (this.mNativeHandle == 0) {
            Logging.e(TAG, "mNativeHandle is not init");
            return null;
        }
        IMediaPlayerCacheManager mediaPlayerCacheManager = MediaPlayerCacheManagerImpl.getMediaPlayerCacheManager(this);
        if (mediaPlayerCacheManager != null) {
            return mediaPlayerCacheManager;
        }
        Logging.e(TAG, "mediaPlayerCacheManager is not init");
        return mediaPlayerCacheManager;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized long getNativeHandle() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return 0L;
        }
        return nativeGetRtcEngine(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized long getNativeMediaPlayer(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return 0L;
        }
        return nativeGetMediaPlayer(j, sourceId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getNetworkType() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetNetworkType(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized long getNtpWallTimeInMs() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return 0L;
        }
        return nativeGetNtpWallTimeInMs(j);
    }

    int getOSVersion() {
        return Build.VERSION.SDK_INT;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized String getParameter(String parameter, String args) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        return nativeGetParameter(j, parameter, args);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized String getParameters(String parameters) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        return nativeGetParameters(j, parameters);
    }

    public synchronized String getProfile() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        return nativeGetProfile(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getUserInfoByUid(int uid, UserInfo userInfo) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (userInfo == null) {
            Logging.e(TAG, "Failed to getUserInfoByUid, userInfo null");
            return -2;
        }
        return nativeGetUserInfoByUid(j, uid, userInfo);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int getUserInfoByUidEx(int uid, UserInfo userInfo, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (userInfo == null) {
            Logging.e(TAG, "Failed to getUserInfoByUidEx, userInfo null");
            return -2;
        }
        if (connection == null) {
            return -2;
        }
        return nativeGetUserInfoByUidEx(this.mNativeHandle, uid, userInfo, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getUserInfoByUserAccount(String userAccount, UserInfo userInfo) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (userInfo == null) {
            Logging.e(TAG, "Failed to getUserInfoByUserAccount, userInfo null");
            return -2;
        }
        return nativeGetUserInfoByUserAccount(j, userAccount, userInfo);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int getUserInfoByUserAccountEx(String userAccount, UserInfo userInfo, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (userInfo == null) {
            Logging.e(TAG, "Failed to getUserInfoByUserAccountEx, userInfo null");
            return -2;
        }
        if (connection == null) {
            return -2;
        }
        return nativeGetUserInfoByUserAccountEx(this.mNativeHandle, userAccount, userInfo, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int getVolumeOfEffect(int soundId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeGetVolumeOfEffect(j, soundId);
    }

    public synchronized int h265TranscoderEnableTranscode(String token, String channel, int uid) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeH265TranscoderEnableTranscode(j, token, channel, uid);
    }

    public synchronized int h265TranscoderQueryChannel(String token, String originChannal, int uid) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeH265TranscoderQueryChannel(j, token, originChannal, uid);
    }

    public synchronized int h265TranscoderRegisterObserver(IH265TranscoderObserver observer) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeH265TranscoderRegisterObserver(j, observer);
    }

    public synchronized int h265TranscoderTriggerTranscode(String token, String channel, int uid) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeH265TranscoderTriggerTranscode(j, token, channel, uid);
    }

    public synchronized int h265TranscoderUnregisterObserver(IH265TranscoderObserver observer) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeH265TranscoderUnregisterObserver(j, observer);
    }

    synchronized int initMediaPlayerCacheManager() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeInitMediaPlayerCacheManager(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isCameraAutoFocusFaceModeSupported() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return false;
        }
        return nativeGetCameraAutoFocusFaceModeSupported(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isCameraExposurePositionSupported() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return false;
        }
        return nativeGetCameraExposurePositionSupported(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isCameraExposureSupported() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return false;
        }
        return nativeGetCameraExposureSupported(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isCameraFaceDetectSupported() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return false;
        }
        return nativeGetCameraFaceDetectSupported(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isCameraFocusSupported() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return false;
        }
        return nativeGetCameraFocusSupported(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isCameraTorchSupported() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return false;
        }
        return nativeGetCameraTorchSupported(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isCameraZoomSupported() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return false;
        }
        return nativeGetCameraZoomSupported(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isFeatureAvailableOnDevice(int type) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return false;
        }
        return nativeIsFeatureAvailableOnDevice(j, type);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isSpeakerphoneEnabled() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return false;
        }
        return nativeIsSpeakerphoneEnabled(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isTextureEncodeSupported() {
        return true;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int joinChannel(String token, String channelId, int uid, ChannelMediaOptions options) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeJoinChannel2(j, token, channelId, uid, options);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int joinChannel(String key, String channelName, String optionalInfo, int uid) {
        Context context = this.mContext.get();
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (context == null) {
            return -7;
        }
        doMonitorSystemEvent(context);
        return nativeJoinChannel(this.mNativeHandle, key, channelName, optionalInfo, uid);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int joinChannelEx(String token, RtcConnection connection, ChannelMediaOptions options, IRtcEngineEventHandler eventHandler) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        String channelId = getChannelId(connection);
        if (channelId != null && !channelId.isEmpty()) {
            int userId = getUserId(connection);
            int iNativeJoinChannelEx = nativeJoinChannelEx(this.mNativeHandle, token, channelId, userId, options);
            if (iNativeJoinChannelEx == 0 && eventHandler != null) {
                this.mRtcExHandlerMap.remove(Pair.create(channelId, Integer.valueOf(userId)));
                addHandlerEx(eventHandler, connection);
            }
            return iNativeJoinChannelEx;
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int joinChannelWithUserAccount(String token, String channelId, String userAccount) {
        return joinChannelWithUserAccount(token, channelId, userAccount, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int joinChannelWithUserAccount(String token, String channelId, String userAccount, ChannelMediaOptions options) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeJoinChannelWithUserAccount(j, token, channelId, userAccount, options);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int joinChannelWithUserAccountEx(String token, String channelId, String userAccount, ChannelMediaOptions options, IRtcEngineEventHandler eventHandler) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        int iNativeJoinChannelWithUserAccountEx = nativeJoinChannelWithUserAccountEx(j, token, channelId, userAccount, options);
        if (iNativeJoinChannelWithUserAccountEx == 0) {
            this.mRtcExHandlerMap.remove(Pair.create(channelId, userAccount));
            addHandlerExKey(Pair.create(channelId, userAccount), eventHandler);
        }
        return iNativeJoinChannelWithUserAccountEx;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int leaveChannel() {
        return leaveChannel(new LeaveChannelOptions());
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int leaveChannel(LeaveChannelOptions options) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        doStopMonitorSystemEvent();
        return nativeLeaveChannel(this.mNativeHandle, options);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int leaveChannelEx(RtcConnection connection) {
        return leaveChannelEx(connection, new LeaveChannelOptions());
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int leaveChannelEx(RtcConnection connection, LeaveChannelOptions options) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeLeaveChannelEx(j, getChannelId(connection), getUserId(connection), options);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int leaveChannelWithUserAccountEx(String channelId, String userAccount) {
        return leaveChannelWithUserAccountEx(channelId, userAccount, new LeaveChannelOptions());
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int leaveChannelWithUserAccountEx(String channelId, String userAccount, LeaveChannelOptions options) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeLeaveChannelWithUserAccountEx(j, channelId, userAccount, options);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int loadExtensionProvider(String path) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (mLoadedExtensions.get(path) == ExtensionLoadState.LOADED) {
            return 0;
        }
        int iNativeLoadExtensionProvider = nativeLoadExtensionProvider(this.mNativeHandle, path);
        mLoadedExtensions.put(path, iNativeLoadExtensionProvider == 0 ? ExtensionLoadState.LOADED : ExtensionLoadState.LOAD_FAIL);
        return iNativeLoadExtensionProvider;
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized String makeQualityReportUrl(String channelName, String listenerUid, String speakerUid, int format) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        return nativeMakeQualityReportUrl(j, channelName, listenerUid, speakerUid, format);
    }

    synchronized int mediaPlayerAdjustPlayoutVolume(int sourceId, int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerAdjustPlayoutVolume)");
            return -7;
        }
        return nativeMediaPlayerAdjustPlayoutVolume(j, sourceId, volume);
    }

    synchronized int mediaPlayerAdjustPublishSignalVolume(int sourceId, int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerAdjustPublishSignalVolume)");
            return -7;
        }
        return nativeMediaPlayerAdjustPublishSignalVolume(j, sourceId, volume);
    }

    synchronized int mediaPlayerCacheEnableAutoRemoveCache(boolean enable) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerEnableAutoRemoveCache(j, enable);
    }

    synchronized String mediaPlayerCacheGetCacheDir() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return null;
        }
        return nativeMediaPlayerGetCacheDir(j);
    }

    synchronized int mediaPlayerCacheGetCacheFileCount() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerGetCacheFileCount(j);
    }

    synchronized int mediaPlayerCacheGetMaxCacheFileCount() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerGetMaxCacheFileCount(j);
    }

    synchronized long mediaPlayerCacheGetMaxCacheFileSize() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7L;
        }
        return nativeMediaPlayerGetMaxCacheFileSize(j);
    }

    synchronized int mediaPlayerCacheRemoveAllCaches() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerRemoveAllCaches(j);
    }

    synchronized int mediaPlayerCacheRemoveCacheByUri(String uri) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerRemoveCacheByUri(j, uri);
    }

    synchronized int mediaPlayerCacheRemoveOldCache() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerRemoveOldCache(j);
    }

    synchronized int mediaPlayerCacheSetCacheDir(String path) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerSetCacheDir(j, path);
    }

    synchronized int mediaPlayerCacheSetMaxCacheFileCount(int count) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerSetMaxCacheFileCount(j, count);
    }

    synchronized int mediaPlayerCacheSetMaxCacheFileSize(long cacheSize) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerSetMaxCacheFileSize(j, cacheSize);
    }

    synchronized int mediaPlayerChangePlaybackSpeed(int sourceId, int speed) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerChangePlaybackSpeed)");
            return -7;
        }
        return nativeMediaPlayerChangePlaybackSpeed(j, sourceId, speed);
    }

    synchronized int mediaPlayerDestroy(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSourceDestroy)");
            return -7;
        }
        return nativeMediaPlayerDestroy(j, sourceId);
    }

    synchronized int mediaPlayerEnableAutoSwitchAgoraCDN(int sourceId, boolean enable) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerEnableAutoSwitchAgoraCDN(j, sourceId, enable);
    }

    synchronized int mediaPlayerGetAgoraCDNLineCount(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerGetAgoraCDNLineCount(j, sourceId);
    }

    synchronized int mediaPlayerGetCurrentAgoraCDNIndex(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerGetCurrentAgoraCDNIndex(j, sourceId);
    }

    synchronized long mediaPlayerGetDuration(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetDuration)");
            return -7L;
        }
        return nativeMediaPlayerGetDuration(j, sourceId);
    }

    synchronized boolean mediaPlayerGetMute(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerIsMuted)");
            return false;
        }
        return nativeMediaPlayerGetMute(j, sourceId);
    }

    synchronized long mediaPlayerGetPlayPosition(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetPlayPosition)");
            return -7L;
        }
        return nativeMediaPlayerGetPlayPosition(j, sourceId);
    }

    synchronized String mediaPlayerGetPlaySrc(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetPlaySrc)");
            return null;
        }
        return nativeMediaPlayerGetPlaySrc(j, sourceId);
    }

    synchronized int mediaPlayerGetPlayoutVolume(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetPlayoutVolume)");
            return -7;
        }
        return nativeMediaPlayerGetPlayoutVolume(j, sourceId);
    }

    synchronized int mediaPlayerGetPublishSignalVolume(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetPublishSignalVolume)");
            return -7;
        }
        return nativeMediaPlayerGetPublishSignalVolume(j, sourceId);
    }

    synchronized int mediaPlayerGetState(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetState)");
            return -7;
        }
        return nativeMediaPlayerGetState(j, sourceId);
    }

    synchronized int mediaPlayerGetStreamCount(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetStreamCount)");
            return -7;
        }
        return nativeMediaPlayerGetStreamCount(j, sourceId);
    }

    synchronized MediaStreamInfo mediaPlayerGetStreamInfo(int sourceId, int index) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetStreamInfo)");
            return null;
        }
        return nativeMediaPlayerGetStreamInfo(j, sourceId, index);
    }

    synchronized int mediaPlayerMute(int sourceId, boolean muted) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerMute)");
            return -7;
        }
        return nativeMediaPlayerMute(j, sourceId, muted);
    }

    synchronized int mediaPlayerOpen(int sourceId, String url, long startPos) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerOpen)");
            return -7;
        }
        return nativeMediaPlayerOpen(j, sourceId, url, startPos);
    }

    synchronized int mediaPlayerOpenWithAgoraCDNSrc(int sourceId, String src, long startPos) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerOpenWithAgoraCDNSrc(j, sourceId, src, startPos);
    }

    synchronized int mediaPlayerOpenWithMediaSource(int sourceId, MediaPlayerSource source) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerOpenWithSource(j, sourceId, source);
    }

    synchronized int mediaPlayerPause(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerPause)");
            return -7;
        }
        return nativeMediaPlayerPause(j, sourceId);
    }

    synchronized int mediaPlayerPlay(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerPlay)");
            return -7;
        }
        return nativeMediaPlayerPlay(j, sourceId);
    }

    synchronized int mediaPlayerPlayPreloadedSrc(int sourceId, String src) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerPlayPreloadedSrc(j, sourceId, src);
    }

    synchronized int mediaPlayerPreloadSrc(int sourceId, String src, long startPos) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerPreloadSrc(j, sourceId, src, startPos);
    }

    synchronized int mediaPlayerRegisterAudioFrameObserver(int sourceId, IMediaPlayerAudioFrameObserver audioFrameObserver, int mode) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerRegisterAudioFrameObserver)");
            return -7;
        }
        return nativeMediaPlayerRegisterAudioFrameObserver(j, sourceId, audioFrameObserver, mode);
    }

    synchronized int mediaPlayerRegisterPlayerObserver(int sourceId, IMediaPlayerObserver playerObserver) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerRegisterPlayerObserver)");
            return -7;
        }
        return nativeMediaPlayerRegisterPlayerObserver(j, sourceId, playerObserver);
    }

    synchronized int mediaPlayerRegisterVideoFrameObserver(int sourceId, IMediaPlayerVideoFrameObserver observer) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerRegisterVideoFrameObserver)");
            return -7;
        }
        return nativeMediaPlayerRegisterVideoFrameObserver(j, sourceId, observer);
    }

    synchronized int mediaPlayerRenewAgoraCDNSrcToken(int sourceId, String token, long ts) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerRenewAgoraCDNSrcToken(j, sourceId, token, ts);
    }

    synchronized int mediaPlayerResume(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerResume)");
            return -7;
        }
        return nativeMediaPlayerResume(j, sourceId);
    }

    synchronized int mediaPlayerSeek(int sourceId, long newPos) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSeek)");
            return -7;
        }
        return nativeMediaPlayerSeek(j, sourceId, newPos);
    }

    synchronized int mediaPlayerSelectAudioTrack(int sourceId, int index) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSelectAudioTrack)");
            return -7;
        }
        return nativeMediaPlayerSelectAudioTrack(j, sourceId, index);
    }

    synchronized int mediaPlayerSelectInternalSubtitle(int sourceId, int index) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSelectInternalSubtitle)");
            return -7;
        }
        return nativeMediaPlayerSelectInternalSubtitle(j, sourceId, index);
    }

    synchronized int mediaPlayerSelectMultiAudioTrack(int sourceId, int playoutTrackIndex, int publishTrackIndex) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSelectAudioTrack)");
            return -7;
        }
        return nativeMediaPlayerSelectMultiAudioTrack(j, sourceId, playoutTrackIndex, publishTrackIndex);
    }

    synchronized int mediaPlayerSetAudioDualMonoMode(int sourceId, int mode) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetAudioDualMonoMode)");
            return -7;
        }
        return nativeMediaPlayerSetAudioDualMonoMode(j, sourceId, mode);
    }

    synchronized int mediaPlayerSetAudioPitch(int sourceId, int pitch) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetAudioPitch)");
            return -7;
        }
        return nativeMediaPlayerSetAudioPitch(j, sourceId, pitch);
    }

    synchronized int mediaPlayerSetExternalSubtitle(int sourceId, String url) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetExternalSubtitle)");
            return -7;
        }
        return nativeMediaPlayerSetExternalSubtitle(j, sourceId, url);
    }

    synchronized int mediaPlayerSetLoopCount(int sourceId, int loopCount) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetLoopCount)");
            return -7;
        }
        return nativeMediaPlayerSetLoopCount(j, sourceId, loopCount);
    }

    synchronized int mediaPlayerSetPlayerOption(int sourceId, String key, int value) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetPlayerOption)");
            return -7;
        }
        return nativeMediaPlayerSetPlayerOption(j, sourceId, key, value);
    }

    synchronized int mediaPlayerSetPlayerOptionString(int sourceId, String key, String value) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetPlayerOption)");
            return -7;
        }
        return nativeMediaPlayerSetPlayerOptionString(j, sourceId, key, value);
    }

    synchronized int mediaPlayerSetRenderMode(int sourceId, int mode) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetRenderMode)");
            return -7;
        }
        return nativeMediaPlayerSetRenderMode(j, sourceId, mode);
    }

    synchronized int mediaPlayerSetSpatialAudioParams(int sourceId, SpatialAudioParams params) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetSpatialAudioParams)");
            return -7;
        }
        return nativeMediaPlayerSetSpatialAudioParams(j, sourceId, params);
    }

    synchronized int mediaPlayerSetView(int sourceId, View videoView) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetView)");
            return -7;
        }
        return nativeMediaPlayerSetView(j, sourceId, videoView);
    }

    synchronized int mediaPlayerStop(int sourceId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerStop)");
            return -7;
        }
        return nativeMediaPlayerStop(j, sourceId);
    }

    synchronized int mediaPlayerSwitchAgoraCDNLineByIndex(int sourceId, int index) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerSwitchAgoraCDNLineByIndex(j, sourceId, index);
    }

    synchronized int mediaPlayerSwitchAgoraCDNSrc(int sourceId, String src, boolean syncPts) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerSwitchAgoraCDNSrc(j, sourceId, src, syncPts);
    }

    synchronized int mediaPlayerSwitchSrc(int sourceId, String src, boolean syncPts) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerSwitchSrc(j, sourceId, src, syncPts);
    }

    synchronized int mediaPlayerTakeScreenshot(int sourceId, String filename) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerTakeScreenshot)");
            return -7;
        }
        return nativeMediaPlayerTakeScreenshot(j, sourceId, filename);
    }

    synchronized int mediaPlayerUnRegisterPlayerObserver(int sourceId, IMediaPlayerObserver playerObserver) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerUnRegisterPlayerObserver)");
            return -7;
        }
        return nativeMediaPlayerUnRegisterPlayerObserver(j, sourceId, playerObserver);
    }

    synchronized int mediaPlayerUnloadSrc(int sourceId, String src) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMediaPlayerUnloadSrc(j, sourceId, src);
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized int monitorAudioRouteChange(boolean isMonitoring) {
        Logging.i("API call monitorAudioRouteChange:" + isMonitoring);
        return 0;
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized void monitorBluetoothHeadsetEvent(boolean monitor) {
        Logging.i(TAG, "enter monitorBluetoothHeadsetEvent:" + monitor);
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized void monitorHeadsetEvent(boolean monitor) {
        Logging.i(TAG, "enter monitorHeadsetEvent:" + monitor);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int muteAllRemoteAudioStreams(boolean muted) {
        return muteAllRemoteAudioStreamsEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int muteAllRemoteAudioStreamsEx(boolean muted, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMuteAllRemoteAudioStreams(j, muted, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int muteAllRemoteVideoStreams(boolean muted) {
        return muteAllRemoteVideoStreamsEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int muteAllRemoteVideoStreamsEx(boolean muted, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMuteAllRemoteVideoStreams(j, muted, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int muteLocalAudioStream(boolean muted) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return muteLocalAudioStreamEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int muteLocalAudioStreamEx(boolean muted, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMuteLocalAudioStream(j, muted, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int muteLocalVideoStream(boolean muted) {
        return muteLocalVideoStreamEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int muteLocalVideoStreamEx(boolean muted, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMuteLocalVideoStream(j, muted, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int muteRecordingSignal(boolean muted) {
        return muteRecordingSignalEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int muteRecordingSignalEx(boolean muted, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMuteRecordingSignal(j, muted, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int muteRemoteAudioStream(int uid, boolean muted) {
        return muteRemoteAudioStreamEx(uid, muted, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int muteRemoteAudioStreamEx(int uid, boolean muted, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMuteRemoteAudioStream(j, uid, muted, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int muteRemoteVideoStream(int uid, boolean muted) {
        return muteRemoteVideoStreamEx(uid, muted, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int muteRemoteVideoStreamEx(int uid, boolean muted, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeMuteRemoteVideoStream(j, uid, muted, getChannelId(connection), getUserId(connection));
    }

    public native int nativePushExternalVideoFrame(long nativeRtcEngineAndroid, VideoFrame frame, int videoTrackId);

    protected void onEvent(int eventId, byte[] evt) {
        Iterator<Map.Entry<IRtcEngineEventHandler, RtcEngineEventHandlerProxy>> it = this.mRtcHandlers.entrySet().iterator();
        while (it.hasNext()) {
            RtcEngineEventHandlerProxy value = it.next().getValue();
            if (value == null) {
                it.remove();
            } else {
                value.handleEvent(eventId, evt);
            }
        }
    }

    protected void onEventEx(String channelId, int uid, String userId, int eventId, byte[] evt) {
        ArrayList<RtcEngineEventHandlerProxy> arrayList = !TextUtils.isEmpty(userId) ? this.mRtcExHandlerMap.get(Pair.create(channelId, userId)) : null;
        if (arrayList == null) {
            arrayList = this.mRtcExHandlerMap.get(Pair.create(channelId, Integer.valueOf(uid)));
        }
        if (arrayList == null) {
            Log.e(TAG, "onEventEx: can't find exhandler for channelId=" + channelId + " uid=" + uid);
            return;
        }
        Iterator<RtcEngineEventHandlerProxy> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().handleEvent(eventId, evt);
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pauseAllChannelMediaRelay() {
        return pauseAllChannelMediaRelayEx(null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int pauseAllChannelMediaRelayEx(RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePauseAllChannelMediaRelay(j, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int pauseAllEffects() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePauseAllEffects(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pauseAudio() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePauseAudio(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pauseAudioMixing() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePauseAudioMixing(j);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int pauseEffect(int soundId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePauseEffect(j, soundId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int playAllEffects(int loopCount, double pitch, double pan, double gain, boolean publish) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePlayAllEffects(j, loopCount, pitch, pan, gain, publish);
    }

    @Override // io.agora.rtc2.IAudioEffectManager
    @Deprecated
    public synchronized int playEffect(int soundId, String filePath, int loopCount, double pitch, double pan, double gain) {
        return playEffect(soundId, filePath, loopCount, pitch, pan, gain, false);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int playEffect(int soundId, String filePath, int loopCount, double pitch, double pan, double gain, boolean publish) {
        return playEffect(soundId, filePath, loopCount, pitch, pan, gain, publish, 0);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int playEffect(int soundId, String filePath, int loopCount, double pitch, double pan, double gain, boolean publish, int startPos) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePlayEffectWithFilePath(j, soundId, filePath, loopCount, pitch, pan, gain, publish, startPos);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int preloadChannel(String token, String channelName, int optionalUid) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePreloadChannel(j, token, channelName, optionalUid);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int preloadChannelWithUserAccount(String token, String channelName, String userAccount) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativePreloadChannelWithUserAccount(j, token, channelName, userAccount);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int preloadEffect(int soundId, String filePath) {
        return preloadEffect(soundId, filePath, 0);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int preloadEffect(int soundId, String filePath, int startPos) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (TextUtils.isEmpty(filePath)) {
            return -2;
        }
        return nativePreloadEffect(this.mNativeHandle, soundId, filePath, startPos);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pullPlaybackAudioFrame(ByteBuffer data, int lengthInByte) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (data != null && data.capacity() == lengthInByte) {
            if (!data.isDirect()) {
                throw new IllegalArgumentException("data must be direct buffer!");
            }
            return nativePullAudioFrame(this.mNativeHandle, data, lengthInByte, this.mExSinkAudioSampleRate, this.mExSinkAudioChannels);
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pullPlaybackAudioFrame(byte[] data, int lengthInByte) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (data != null && data.length == lengthInByte) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(lengthInByte);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            int iPullPlaybackAudioFrame = pullPlaybackAudioFrame(byteBufferAllocateDirect, lengthInByte);
            if (iPullPlaybackAudioFrame == 0) {
                byteBufferAllocateDirect.get(data, 0, lengthInByte);
            }
            return iPullPlaybackAudioFrame;
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pushExternalAudioFrame(ByteBuffer data, long timestamp, int trackId) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (!data.isDirect()) {
            throw new IllegalArgumentException("data must be direct buffer!");
        }
        return nativePushExternalAudioFrameRawData(this.mNativeHandle, data, timestamp, this.mExSourceAudioSampleRate, 2, this.mExSourceAudioChannels, trackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pushExternalAudioFrame(ByteBuffer data, long timestamp, int sampleRate, int channels, Constants.BytesPerSample bytesPerSample, int trackId) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (!data.isDirect()) {
            throw new IllegalArgumentException("data must be direct buffer!");
        }
        return nativePushExternalAudioFrameRawData(this.mNativeHandle, data, timestamp, sampleRate, Constants.BytesPerSample.getValue(bytesPerSample), channels, trackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pushExternalAudioFrame(byte[] data, long timestamp) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (data == null) {
            return -2;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(data.length);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.put(data, 0, data.length);
        byteBufferAllocateDirect.flip();
        return pushExternalAudioFrame(byteBufferAllocateDirect, timestamp, 0);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pushExternalAudioFrame(byte[] data, long timestamp, int sampleRate, int channels, Constants.BytesPerSample bytesPerSample, int trackId) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (data == null) {
            return -2;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(data.length);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.put(data, 0, data.length);
        byteBufferAllocateDirect.flip();
        return nativePushExternalAudioFrameRawData(this.mNativeHandle, byteBufferAllocateDirect, timestamp, sampleRate, Constants.BytesPerSample.getValue(bytesPerSample), channels, trackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pushExternalEncodedVideoFrame(ByteBuffer data, EncodedVideoFrameInfo frameInfo) {
        return pushExternalEncodedVideoFrameById(data, frameInfo, 0);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pushExternalEncodedVideoFrameById(ByteBuffer data, EncodedVideoFrameInfo frameInfo, int videoTrackId) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (!data.isDirect()) {
            throw new IllegalArgumentException("data must be direct buffer!");
        }
        return nativePushExternalEncodedVideoFrame(this.mNativeHandle, data, frameInfo, videoTrackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean pushExternalVideoFrame(VideoFrame frame) {
        int iPushExternalVideoFrameById = pushExternalVideoFrameById(frame, 0);
        if (iPushExternalVideoFrameById == 0) {
            return true;
        }
        Logging.e(TAG, "Failed to pushExternalVideoFrame, " + iPushExternalVideoFrameById);
        return false;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean pushExternalVideoFrame(AgoraVideoFrame frame) {
        return pushExternalVideoFrameById(frame, 0) == 0;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pushExternalVideoFrameById(VideoFrame frame, int videoTrackId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (frame == null) {
            return -2;
        }
        return nativePushExternalVideoFrame(j, frame, videoTrackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int pushExternalVideoFrameById(AgoraVideoFrame frame, int videoTrackId) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        int iValidatePushExternalVideoFrame = validatePushExternalVideoFrame(frame);
        if (iValidatePushExternalVideoFrame == 0) {
            return nativePushExternalAgoraVideoFrame(this.mNativeHandle, frame.format, frame.buf, frame.stride, frame.height, frame.cropLeft, frame.cropTop, frame.cropRight, frame.cropBottom, frame.rotation, frame.timeStamp, frame.eglContext10, frame.eglContext14, frame.textureID, frame.transform, frame.alphaStitchMode.value(), videoTrackId);
        }
        int i = this.mPushVideoFrameInvalidCnt + 1;
        this.mPushVideoFrameInvalidCnt = i;
        if (i % 150 == 1) {
            Logging.e(TAG, "failed to push video frame: " + frame);
        }
        return iValidatePushExternalVideoFrame;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized AgoraFocalLengthInfo[] queryCameraFocalLengthCapability() {
        return nativeQueryCameraFocalLengthCapability(this.mNativeHandle);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized CodecCapInfo[] queryCodecCapability() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return null;
        }
        return nativeQueryCodecCapability(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int queryDeviceScore() {
        return nativeQueryDeviceScore(this.mNativeHandle);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int queryScreenCaptureCapability() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeQueryScreenCaptureCapability(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int rate(String callId, int rating, String description) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRate(j, callId, rating, description);
    }

    public synchronized void recordCreateEngineTimeStamp(long startTs, long endTs) {
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeRecordCreateEngineTimeStamp(j, startTs, endTs);
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerAudioEncodedFrameObserver(AudioEncodedFrameObserverConfig config, IAudioEncodedFrameObserver observer) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (config == null) {
            config = new AudioEncodedFrameObserverConfig();
        }
        return nativeregisterAudioEncodedFrameObserver(this.mNativeHandle, observer, config.postionType, config.encodingType);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerAudioFrameObserver(IAudioFrameObserver observer) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRegisterAudioFrameObserver(j, observer);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerAudioSpectrumObserver(IAudioSpectrumObserver observer) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRegisterAudioSpectrumObserver(j, observer);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerExtension(String provider, String extension, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRegisterExtension(j, provider, extension, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerFaceInfoObserver(IFaceInfoObserver receiver) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRegisterFaceInfoObserver(j, receiver);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerLocalUserAccount(String appId, String userAccount) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRegisterLocalUserAccount(j, appId, userAccount);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerMediaMetadataObserver(IMetadataObserver observer, int type) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (observer == null) {
            Logging.e(TAG, "Failed to registerMediaMetadataObserver, observer is null");
            return -2;
        }
        return nativeRegisterMediaMetadataObserver(j, observer, type);
    }

    public synchronized int registerMediaPlayerAudioSpectrumObserver(int sourceId, IAudioSpectrumObserver observer, int intervalInMS) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRegisterMediaPlayerAudioSpectrumObserver(j, sourceId, observer, intervalInMS);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerVideoEncodedFrameObserver(IVideoEncodedFrameObserver receiver) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRegisterVideoEncodedFrameObserver(j, receiver);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int registerVideoFrameObserver(IVideoFrameObserver observer) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeRegisterVideoFrameObserver(j, observer);
    }

    public synchronized void reinitialize(RtcEngineConfig config) {
        this.mRtcHandlers.clear();
        addHandler(config.mEventHandler);
    }

    public int releaseRecorder(String channelId, int uid, boolean isLocal) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeReleaseRecorder(j, uid, channelId, isLocal);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized void removeHandler(IRtcEngineEventHandler handler) {
        if (handler != null) {
            this.mRtcHandlers.remove(handler);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        r5.remove(r1);
     */
    @Override // io.agora.rtc2.RtcEngineEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void removeHandlerEx(IRtcEngineEventHandler handler, RtcConnection connection) {
        if (handler == null || connection == null) {
            return;
        }
        ArrayList<RtcEngineEventHandlerProxy> arrayList = this.mRtcExHandlerMap.get(Pair.create(getChannelId(connection), Integer.valueOf(getUserId(connection))));
        if (arrayList != null) {
            Iterator<RtcEngineEventHandlerProxy> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RtcEngineEventHandlerProxy next = it.next();
                if (next.getHandler() == handler) {
                    break;
                }
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int renewToken(String token) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (token == null) {
            return -2;
        }
        return nativeRenewToken(j, token);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int resumeAllChannelMediaRelay() {
        return resumeAllChannelMediaRelayEx(null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int resumeAllChannelMediaRelayEx(RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeResumeAllChannelMediaRelay(j, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int resumeAllEffects() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeResumeAllEffects(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int resumeAudio() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeResumeAudio(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int resumeAudioMixing() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeResumeAudioMixing(j);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int resumeEffect(int soundId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeResumeEffect(j, soundId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int selectAudioTrack(int audioIndex) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSelectAudioTrack(j, audioIndex);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int sendAudioMetadata(byte[] metadata) {
        return sendAudioMetadataEx(metadata, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int sendAudioMetadataEx(byte[] metadata, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSendAudioMetadata(j, metadata, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int sendCustomReportMessage(String id, String category, String event, String label, int value) {
        return sendCustomReportMessageEx(id, category, event, label, value, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int sendCustomReportMessageEx(String id, String category, String event, String label, int value, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSendCustomReportMessage(j, id, category, event, label, value, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int sendStreamMessage(int streamId, byte[] message) {
        return sendStreamMessageEx(streamId, message, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int sendStreamMessageEx(int streamId, byte[] message, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSendStreamMessage(j, streamId, message, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAINSMode(boolean enabled, int mode) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativesetAINSMode(j, enabled, mode);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAVSyncSource(String channelId, int uid) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAVSyncSource(j, channelId, uid);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAdvancedAudioOptions(AdvancedAudioOptions options) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAdvancedAudioOptions(j, options.audioProcessingChannels.getValue());
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized int setApiCallMode(int syncCallTimeout) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetApiCallMode(j, syncCallTimeout);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioEffectParameters(int preset, int param1, int param2) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioEffectParameters(j, preset, param1, param2);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioEffectPreset(int preset) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioEffectPreset(j, preset);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioMixingDualMonoMode(Constants.AudioMixingDualMonoMode mode) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioMixingDualMonoMode(j, Constants.AudioMixingDualMonoMode.getValue(mode));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioMixingPitch(int pitch) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioMixingPitch(j, pitch);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioMixingPlaybackSpeed(int speed) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioMixingPlaybackSpeed(j, speed);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioMixingPosition(int pos) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioMixingPosition(j, pos);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioProfile(int profile) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioProfile(j, profile);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioProfile(int profile, int scenario) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioProfileScenario(j, profile, scenario);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setAudioScenario(int scenario) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetAudioScenario(j, scenario);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setBeautyEffectOptions(boolean enabled, BeautyOptions options) {
        return setBeautyEffectOptions(enabled, options, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setBeautyEffectOptions(boolean enabled, BeautyOptions options, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetBeautyEffectOptions(j, enabled, options.lighteningContrastLevel, options.lighteningLevel, options.smoothnessLevel, options.rednessLevel, options.sharpnessLevel, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCameraAutoFocusFaceModeEnabled(boolean enabled) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetCameraAutoFocusFaceModeEnabled(j, enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCameraCapturerConfiguration(CameraCapturerConfiguration config) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (config == null) {
            Logging.e(TAG, "CameraCapturerConfiguration is null");
            return -2;
        }
        return nativeSetCameraCapturerConfiguration(j, config);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCameraExposureFactor(int factor) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetCameraExposureFactor(j, factor);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCameraExposurePosition(float positionXinView, float positionYinView) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetCameraExposurePosition(j, positionXinView, positionYinView);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCameraFocusPositionInPreview(float positionX, float positionY) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetCameraFocusPositionInPreview(j, positionX, positionY);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCameraTorchOn(boolean isOn) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetCameraTorchOn(j, isOn);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCameraZoomFactor(float factor) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetCameraZoomFactor(j, factor);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setChannelProfile(int profile) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetChannelProfile(j, profile);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setClientRole(int role) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetClientRole(j, role, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setClientRole(int role, ClientRoleOptions options) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetClientRole(j, role, options);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCloudProxy(int proxyType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetCloudProxy(j, proxyType);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setColorEnhanceOptions(boolean enabled, ColorEnhanceOptions options) {
        if (0 == this.mNativeHandle) {
            return -7;
        }
        return setColorEnhanceOptions(enabled, options, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setColorEnhanceOptions(boolean enabled, ColorEnhanceOptions options, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetColorEnhanceOptions(j, enabled, options.strengthLevel, options.skinProtectLevel, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setDefaultAudioRoutetoSpeakerphone(boolean defaultToSpeaker) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetDefaultAudioRoutetoSpeakerphone(j, defaultToSpeaker);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setDirectCdnStreamingAudioConfiguration(int profile) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetDirectCdnStreamingAudioConfiguration(j, profile);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setDirectCdnStreamingVideoConfiguration(VideoEncoderConfiguration config) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetDirectCdnStreamingVideoConfiguration(j, config.dimensions.width, config.dimensions.height, config.frameRate, config.bitrate, config.minBitrate, config.orientationMode.getValue(), config.mirrorMode.getValue(), config.degradationPrefer.getValue());
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setDualStreamMode(Constants.SimulcastStreamMode mode) {
        return setDualStreamMode(mode, new SimulcastStreamConfig());
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setDualStreamMode(Constants.SimulcastStreamMode mode, SimulcastStreamConfig streamConfig) {
        return setDualStreamModeEx(mode, streamConfig, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setDualStreamModeEx(Constants.SimulcastStreamMode mode, SimulcastStreamConfig streamConfig, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (streamConfig == null) {
            streamConfig = new SimulcastStreamConfig();
        }
        return nativeSetDualStreamModeEx(this.mNativeHandle, Constants.SimulcastStreamMode.getValue(mode), streamConfig, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setEarMonitoringAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetEarMonitoringAudioFrameParameters(j, sampleRate, channel, mode, samplesPerCall);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setEffectPosition(int soundId, int pos) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetEffectPosition(j, soundId, pos);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int setEffectsVolume(double volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetEffectsVolume(j, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setEnableSpeakerphone(boolean speakerOn) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetEnableSpeakerphone(j, speakerOn);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExtensionProperty(String provider, String extension, ExtensionInfo extensionInfo, String key, String value) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (extensionInfo == null) {
            return -2;
        }
        return nativeSetExtensionProperty2(j, provider, extension, key, value, Constants.MediaSourceType.getValue(extensionInfo.mediaSourceType), extensionInfo.remoteUid, extensionInfo.channelId, extensionInfo.localUid);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExtensionProperty(String provider, String extension, String key, String value) {
        return setExtensionProperty(provider, extension, key, value, Constants.MediaSourceType.UNKNOWN_MEDIA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExtensionProperty(String provider, String extension, String key, String value, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetExtensionProperty(j, provider, extension, key, value, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExtensionProviderProperty(String provider, String key, String value) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetExtensionProviderProperty(j, provider, key, value);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExternalAudioSink(boolean enabled, int sampleRate, int channels) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        this.mExSinkAudioSampleRate = sampleRate;
        this.mExSinkAudioChannels = channels;
        return nativeSetExternalAudioSink(j, enabled, sampleRate, channels);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExternalAudioSource(boolean enabled, int sampleRate, int channels) {
        return setExternalAudioSource(enabled, sampleRate, channels, false, true);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExternalAudioSource(boolean enabled, int sampleRate, int channels, boolean localPlayback, boolean publish) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        this.mExSourceAudioSampleRate = sampleRate;
        this.mExSourceAudioChannels = channels;
        return nativeSetExternalAudioSource(j, enabled, sampleRate, channels, localPlayback, publish);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExternalMediaProjection(MediaProjection mediaProjection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (mediaProjection == null) {
            Logging.w(TAG, "setExternalMediaProjection null");
        }
        return nativeSetExternalMediaProjection(this.mNativeHandle, mediaProjection);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    @Override // io.agora.rtc2.RtcEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int setExternalRemoteEglContext(Object eglContext) {
        boolean z;
        android.opengl.EGLContext eglContext2;
        EGLContext eglContext3;
        boolean zEquals;
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (eglContext != null) {
            if (eglContext instanceof EglBase10.Context) {
                eglContext3 = ((EglBase10.Context) eglContext).getEglContext();
            } else {
                if (eglContext instanceof EglBase14.Context) {
                    eglContext2 = ((EglBase14.Context) eglContext).getEglContext();
                } else if (eglContext instanceof EGLContext) {
                    eglContext3 = (EGLContext) eglContext;
                } else if (eglContext instanceof android.opengl.EGLContext) {
                    eglContext2 = (android.opengl.EGLContext) eglContext;
                } else {
                    z = false;
                    if (!z) {
                        Logging.e(TAG, "setExternalRemoteEglContext failure, eglContext Invalid.");
                        return -1;
                    }
                }
                zEquals = eglContext2.equals(EGL14.EGL_NO_CONTEXT);
                z = !zEquals;
                if (!z) {
                }
            }
            zEquals = eglContext3.equals(EGL10.EGL_NO_CONTEXT);
            z = !zEquals;
            if (!z) {
            }
        }
        synchronized (this) {
            long j = this.mNativeHandle;
            if (j == 0) {
                return -7;
            }
            return nativeSetExternalRemoteEglContext(j, eglContext);
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExternalVideoSource(boolean enable, boolean useTexture, Constants.ExternalVideoSourceType sourceType) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return setExternalVideoSource(enable, useTexture, sourceType, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setExternalVideoSource(boolean enable, boolean useTexture, Constants.ExternalVideoSourceType sourceType, EncodedVideoTrackOptions encoded_opt) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetExternalVideoSource(j, enable, useTexture, Constants.ExternalVideoSourceType.getValue(sourceType), encoded_opt);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setFaceShapeAreaOptions(FaceShapeAreaOptions options) {
        return setFaceShapeAreaOptions(options, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setFaceShapeAreaOptions(FaceShapeAreaOptions options, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetFaceShapeAreaOptions(j, options.shapeArea, options.shapeIntensity, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setFaceShapeBeautyOptions(boolean enabled, FaceShapeBeautyOptions options) {
        return setFaceShapeBeautyOptions(enabled, options, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setFaceShapeBeautyOptions(boolean enabled, FaceShapeBeautyOptions options, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetFaceShapeBeautyOptions(j, enabled, options.shapeStyle, options.styleIntensity, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setFilterEffectOptions(boolean enabled, FilterEffectOptions options) {
        return setFilterEffectOptions(enabled, options, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setFilterEffectOptions(boolean enabled, FilterEffectOptions options, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetFilterEffectOptions(j, enabled, options.path, options.strength, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setHeadphoneEQParameters(int lowGain, int highGain) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetHeadphoneEQParameters(j, lowGain, highGain);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setHeadphoneEQPreset(int preset) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetHeadphoneEQPreset(j, preset);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setHighPriorityUserList(int[] uidList, int option) {
        return setHighPriorityUserListEx(uidList, option, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setHighPriorityUserListEx(int[] uidList, int option, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetHighPriorityUserList(j, uidList, option, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setHighQualityAudioParameters(boolean fullband, boolean stereo, boolean fullBitrate) {
        return setParameterObject("che.audio.codec.hq", formatString("{\"fullband\":%b,\"stereo\":%b,\"fullBitrate\":%b}", Boolean.valueOf(fullband), Boolean.valueOf(stereo), Boolean.valueOf(fullBitrate)));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setInEarMonitoringVolume(int volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetInEarMonitoringVolume(j, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLocalAccessPoint(LocalAccessPointConfiguration config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (config.ipList == null) {
            config.ipList = new ArrayList<>();
        }
        if (config.domainList == null) {
            config.domainList = new ArrayList<>();
        }
        if (config.verifyDomainName == null) {
            config.verifyDomainName = "";
        }
        if (config.advancedConfig == null) {
            config.advancedConfig = new LocalAccessPointConfiguration.AdvancedConfigInfo();
        }
        return nativeSetLocalAccessPoint(this.mNativeHandle, config.ipList, config.domainList, config.verifyDomainName, config.mode, config.advancedConfig, config.disableAut);
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized int setLocalPublishFallbackOption(int option) {
        Constants.StreamFallbackOptions streamFallbackOptions;
        Constants.StreamFallbackOptions[] streamFallbackOptionsArrValues = Constants.StreamFallbackOptions.values();
        int length = streamFallbackOptionsArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                streamFallbackOptions = null;
                break;
            }
            streamFallbackOptions = streamFallbackOptionsArrValues[i];
            if (streamFallbackOptions.getValue() == option) {
                break;
            }
            i++;
        }
        if (streamFallbackOptions == null) {
            return -2;
        }
        return setLocalPublishFallbackOption(streamFallbackOptions);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLocalPublishFallbackOption(Constants.StreamFallbackOptions option) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return setParameter("rtc.local_publish_fallback_option", option.getValue());
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized int setLocalRenderMode(int renderMode) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLocalRenderMode(j, renderMode, 0);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLocalRenderMode(int renderMode, int mirrorMode) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLocalRenderMode(j, renderMode, mirrorMode);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLocalRenderTargetFps(Constants.VideoSourceType sourceType, int targetFps) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativesetLocalRenderTargetFps(j, Constants.VideoSourceType.getValue(sourceType), targetFps);
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized int setLocalVideoMirrorMode(int mode) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (mode != 0 && mode != 1 && mode != 2) {
            return -2;
        }
        return nativeSetLocalVideoMirrorMode(j, mode);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLocalVoiceEqualization(Constants.AUDIO_EQUALIZATION_BAND_FREQUENCY bandFrequency, int bandGain) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (bandFrequency == null) {
            return -2;
        }
        return nativeSetLocalVoiceEqualization(j, bandFrequency.getValue(), bandGain);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLocalVoiceFormant(double formantRatio) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLocalVoiceFormant(j, formantRatio);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLocalVoicePitch(double pitch) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLocalVoicePitch(j, pitch);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLocalVoiceReverb(Constants.AUDIO_REVERB_TYPE reverbKey, int value) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (reverbKey == null) {
            return -2;
        }
        return nativeSetLocalVoiceReverb(j, reverbKey.getValue(), value);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLogFile(String filePath) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLogFile(j, filePath);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLogFileSize(long fileSizeInKBytes) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLogFileSize(j, fileSizeInKBytes);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLogFilter(int filter) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLogFilter(j, filter & Constants.LOG_FILTER_DEBUG);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLogLevel(int level) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLogLevel(j, level);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLowlightEnhanceOptions(boolean enabled, LowLightEnhanceOptions options) {
        return setLowlightEnhanceOptions(enabled, options, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setLowlightEnhanceOptions(boolean enabled, LowLightEnhanceOptions options, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetLowlightEnhanceOptions(j, enabled, options.lowlightEnhanceMode, options.lowlightEnhanceLevel, Constants.MediaSourceType.getValue(sourceType));
    }

    public int setMediaRecorderObserver(IMediaRecorderCallback callback, int uid, String channelId, boolean isLocal, int streamtype) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        Logging.e("setMediaRecorderObserver streamtype is " + streamtype + " channelId" + channelId);
        return nativeSetMediaRecorderObserver(this.mNativeHandle, callback, uid, channelId, isLocal, streamtype);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setMixedAudioFrameParameters(int sampleRate, int channel, int samplesPerCall) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetMixedAudioFrameParameters(j, sampleRate, channel, samplesPerCall);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setParameters(String parameters) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetParameters(j, parameters);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setParametersEx(String parameters, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetParametersEx(j, parameters, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setPlaybackAudioFrameBeforeMixingParameters(int sampleRate, int channel) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetPlaybackAudioFrameBeforeMixingParameters(j, sampleRate, channel);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setPlaybackAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetPlaybackAudioFrameParameters(j, sampleRate, channel, mode, samplesPerCall);
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized void setPreferHeadset(boolean enabled) {
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized int setProfile(String profile, boolean merge) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetProfile(j, profile, merge);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRecordingAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetRecordingAudioFrameParameters(j, sampleRate, channel, mode, samplesPerCall);
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized int setRemoteDefaultVideoStreamType(int streamType) {
        return setRemoteDefaultVideoStreamType(streamType == 0 ? Constants.VideoStreamType.VIDEO_STREAM_HIGH : Constants.VideoStreamType.VIDEO_STREAM_LOW);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteDefaultVideoStreamType(Constants.VideoStreamType streamType) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        setParameter("rtc.video.set_remote_default_video_stream_type", streamType.getValue());
        return nativeSetRemoteDefaultVideoStreamType(this.mNativeHandle, streamType.getValue());
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized int setRemoteRenderMode(int uid, int renderMode) {
        return setRemoteRenderModeEx(uid, renderMode, 2, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteRenderMode(int uid, int renderMode, int mirrorMode) {
        return setRemoteRenderModeEx(uid, renderMode, mirrorMode, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setRemoteRenderModeEx(int uid, int renderMode, int mirrorMode, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetRemoteRenderMode(j, uid, renderMode, mirrorMode, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteRenderTargetFps(int targetFps) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativesetRemoteRenderTargetFps(j, targetFps);
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized int setRemoteSubscribeFallbackOption(int option) {
        Constants.StreamFallbackOptions streamFallbackOptions;
        Constants.StreamFallbackOptions[] streamFallbackOptionsArrValues = Constants.StreamFallbackOptions.values();
        int length = streamFallbackOptionsArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                streamFallbackOptions = null;
                break;
            }
            streamFallbackOptions = streamFallbackOptionsArrValues[i];
            if (streamFallbackOptions.getValue() == option) {
                break;
            }
            i++;
        }
        if (streamFallbackOptions == null) {
            return -2;
        }
        return setRemoteSubscribeFallbackOption(streamFallbackOptions);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteSubscribeFallbackOption(Constants.StreamFallbackOptions option) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (option.getValue() >= Constants.StreamFallbackOptions.STREAM_FALLBACK_OPTION_DISABLED.getValue() && option.getValue() <= Constants.StreamFallbackOptions.STREAM_FALLBACK_OPTION_VIDEO_STREAM_LAYER_6.getValue()) {
            setParameter("rtc.remote_subscribe_fallback_option", option.getValue());
            return nativeSetRemoteSubscribeFallbackOption(this.mNativeHandle, option.getValue());
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteUserPriority(int uid, int userPriority) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetRemoteUserPriority(j, uid, userPriority);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteUserSpatialAudioParams(int uid, SpatialAudioParams params) {
        return setRemoteUserSpatialAudioParamsEx(uid, params, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setRemoteUserSpatialAudioParamsEx(int uid, SpatialAudioParams params, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (params == null) {
            return -2;
        }
        return nativeSetRemoteUserSpatialAudioParams(j, uid, params, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public synchronized int setRemoteVideoStreamType(int uid, int streamType) {
        return setRemoteVideoStreamTypeEx(uid, streamType, (RtcConnection) null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteVideoStreamType(int uid, Constants.VideoStreamType streamType) {
        return setRemoteVideoStreamTypeEx(uid, streamType, (RtcConnection) null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    @Deprecated
    public synchronized int setRemoteVideoStreamTypeEx(int uid, int streamType, RtcConnection connection) {
        return setRemoteVideoStreamTypeEx(uid, streamType == 0 ? Constants.VideoStreamType.VIDEO_STREAM_HIGH : Constants.VideoStreamType.VIDEO_STREAM_LOW, connection);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setRemoteVideoStreamTypeEx(int uid, Constants.VideoStreamType streamType, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetRemoteVideoStreamType(j, uid, streamType.getValue(), getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteVideoSubscriptionOptions(int uid, VideoSubscriptionOptions options) {
        return setRemoteVideoSubscriptionOptionsEx(uid, options, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setRemoteVideoSubscriptionOptionsEx(int uid, VideoSubscriptionOptions options, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (options == null) {
            return -2;
        }
        return nativeSetRemoteVideoSubscriptionOptions(j, uid, options, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRemoteVoicePosition(int uid, double pan, double gain) {
        return setRemoteVoicePositionEx(uid, pan, gain, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setRemoteVoicePositionEx(int uid, double pan, double gain, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetRemoteVoicePosition(j, uid, pan, gain, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setRouteInCommunicationMode(int route) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetRouteInCommunicationMode(j, route);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setScreenCaptureScenario(Constants.ScreenScenarioType screenScenario) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetScreenCaptureScenario(j, Constants.ScreenScenarioType.getValue(screenScenario));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setSimulcastConfig(SimulcastConfig simulcastConfig) {
        return setSimulcastConfigEx(simulcastConfig, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setSimulcastConfigEx(SimulcastConfig simulcastConfig, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (simulcastConfig == null) {
            return -2;
        }
        return nativeSetSimulcastConfigEx(j, simulcastConfig.configs, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setSubscribeAudioAllowlist(int[] uidList) {
        return setSubscribeAudioAllowlistEx(uidList, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setSubscribeAudioAllowlistEx(int[] uidList, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetSubscribeAudioWhitelist(j, uidList, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setSubscribeAudioBlocklist(int[] uidList) {
        return setSubscribeAudioBlocklistEx(uidList, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setSubscribeAudioBlocklistEx(int[] uidList, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetSubscribeAudioBlacklist(j, uidList, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setSubscribeVideoAllowlist(int[] uidList) {
        return setSubscribeVideoAllowlistEx(uidList, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setSubscribeVideoAllowlistEx(int[] uidList, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetSubscribeVideoWhitelist(j, uidList, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setSubscribeVideoBlocklist(int[] uidList) {
        return setSubscribeVideoBlocklistEx(uidList, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setSubscribeVideoBlocklistEx(int[] uidList, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetSubscribeVideoBlacklist(j, uidList, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized int setTextureId(int id, android.opengl.EGLContext sharedContext, int width, int height, long ts) {
        return -4;
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized int setTextureId(int id, EGLContext sharedContext, int width, int height, long ts) {
        return -4;
    }

    public synchronized int setTextureIdWithMatrix(int id, android.opengl.EGLContext sharedContext, int format, int width, int height, long ts, float[] matrix) {
        return -4;
    }

    public synchronized int setTextureIdWithMatrix(int id, EGLContext sharedContext, int format, int width, int height, long ts, float[] matrix) {
        return -4;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVideoDenoiserOptions(boolean enabled, VideoDenoiserOptions options) {
        return setVideoDenoiserOptions(enabled, options, Constants.MediaSourceType.PRIMARY_CAMERA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVideoDenoiserOptions(boolean enabled, VideoDenoiserOptions options, Constants.MediaSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetVideoDenoiserOptions(j, enabled, options.denoiserMode, options.denoiserLevel, Constants.MediaSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVideoEncoderConfiguration(VideoEncoderConfiguration config) {
        return setVideoEncoderConfigurationEx(config, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setVideoEncoderConfigurationEx(VideoEncoderConfiguration config, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetVideoEncoderConfiguration(j, config.dimensions.width, config.dimensions.height, config.frameRate, config.bitrate, config.minBitrate, config.orientationMode.getValue(), config.mirrorMode.getValue(), config.degradationPrefer.getValue(), config.advanceOptions.compressionPreference.getValue(), config.advanceOptions.encodingPreference.getValue(), config.advanceOptions.encodeAlpha, config.codecType.getValue(), getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVideoQoEPreference(Constants.QoEPreference preferenceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativesetVideoQoEPreference(j, Constants.QoEPreference.getValue(preferenceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVideoQualityParameters(boolean preferFrameRateOverImageQuality) {
        return setParameters(String.format("{\"rtc.video.prefer_frame_rate\":%b,\"che.video.prefer_frame_rate\":%b}", Boolean.valueOf(preferFrameRateOverImageQuality), Boolean.valueOf(preferFrameRateOverImageQuality)));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVideoScenario(Constants.VideoScenario scenarioType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativesetVideoScenario(j, Constants.VideoScenario.getValue(scenarioType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVoiceBeautifierParameters(int preset, int param1, int param2) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetVoiceBeautifierParameters(j, preset, param1, param2);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVoiceBeautifierPreset(int preset) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetVoiceBeautifierPreset(j, preset);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVoiceConversionParameters(int preset, int param1, int param2) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetVoiceConversionParameters(j, preset, param1, param2);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setVoiceConversionPreset(int preset) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetVoiceConversionPreset(j, preset);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int setVolumeOfEffect(int soundId, double volume) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetVolumeOfEffect(j, soundId, volume);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setupAudioAttributes(AudioAttributes attr) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSetupAudioAttributeContext(j, attr);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setupLocalVideo(VideoCanvas local) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (local == null) {
            return nativeSetupLocalVideo(j, null, null, 1, 0, 0, 0, null, 1, false, Constants.VideoModulePosition.getValue(Constants.VideoModulePosition.VIDEO_MODULE_POSITION_POST_CAPTURER), 0);
        }
        if (validateVideoRendererView(local)) {
            return nativeSetupLocalVideo(this.mNativeHandle, local.view, local.surfaceTexture, local.renderMode, local.mirrorMode, local.sourceType, local.mediaPlayerId, local.rect != null ? new int[]{local.rect.left, local.rect.top, local.rect.right - local.rect.left, local.rect.bottom - local.rect.top} : null, local.setupMode, local.enableAlphaMask, Constants.VideoModulePosition.getValue(local.position), local.backgroundColor);
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setupRemoteVideo(VideoCanvas remote) {
        return setupRemoteVideoEx(remote, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int setupRemoteVideoEx(VideoCanvas remote, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (remote == null) {
            return -2;
        }
        if (!validateVideoRendererView(remote)) {
            return -2;
        }
        if (remote.uid == 0) {
            return -1;
        }
        return nativeSetupRemoteVideo(this.mNativeHandle, remote.view, remote.surfaceTexture, remote.renderMode, remote.mirrorMode, remote.uid, remote.subviewUid, getRect(remote.rect), remote.setupMode, remote.enableAlphaMask, getChannelId(connection), getUserId(connection), remote.backgroundColor);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startAudioMixing(String filePath, boolean loopback, int cycle) {
        return startAudioMixing(filePath, loopback, cycle, 0);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startAudioMixing(String filePath, boolean loopback, int cycle, int startPos) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartAudioMixing(j, filePath, loopback, cycle, startPos);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startAudioRecording(AudioRecordingConfiguration config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (TextUtils.isEmpty(config.filePath)) {
            return -2;
        }
        return nativeStartAudioRecording2(this.mNativeHandle, config.filePath, config.codec, config.sampleRate, config.fileRecordOption, config.quality, config.recordingChannel);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startAudioRecording(String filePath, int quality) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (TextUtils.isEmpty(filePath)) {
            return -2;
        }
        return nativeStartAudioRecording(this.mNativeHandle, filePath, quality);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startCameraCapture(Constants.VideoSourceType sourceType, CameraCapturerConfiguration config) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (config == null) {
            return -2;
        }
        return nativeStartCameraCapture(j, Constants.VideoSourceType.getValue(sourceType), config);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startDirectCdnStreaming(IDirectCdnStreamingEventHandler eventHandler, String publishUrl, DirectCdnStreamingMediaOptions options) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartDirectCdnStreaming(j, eventHandler, publishUrl, options);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startEchoTest(EchoTestConfiguration config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        Context context = this.mContext.get();
        if (context == null) {
            return -7;
        }
        doMonitorSystemEvent(context);
        return nativeStartEchoTestWithConfig(this.mNativeHandle, config.view, config.enableAudio, config.enableVideo, config.token, config.channelId, config.intervalInSeconds);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startLastmileProbeTest(LastmileProbeConfig config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        Context context = this.mContext.get();
        if (context == null) {
            return -7;
        }
        doMonitorSystemEvent(context);
        return nativeStartLastmileProbeTest(this.mNativeHandle, config.probeUplink, config.probeDownlink, config.expectedUplinkBitrate, config.expectedDownlinkBitrate);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startLocalAudioMixer(LocalAudioMixerConfiguration config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return nativeStartLocalAudioMixer(this.mNativeHandle, new RtcEngineMessage.PLocalAudioMixedTrackConfiguration().marshall(config));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startLocalVideoTranscoder(LocalTranscoderConfiguration config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return nativeStartLocalVideoTranscoder(this.mNativeHandle, new RtcEngineMessage.PLocalLiveTranscoderConfiguration().marshall(config));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startMediaRenderingTracing() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartMediaRenderingTracing(j);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int startMediaRenderingTracingEx(RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartMediaRenderingTracingEx(j, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startOrUpdateChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration) {
        return startOrUpdateChannelMediaRelayEx(channelMediaRelayConfiguration, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int startOrUpdateChannelMediaRelayEx(ChannelMediaRelayConfiguration channelMediaRelayConfiguration, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (!checkRelayConfiguration(channelMediaRelayConfiguration)) {
            return -2;
        }
        Map<String, ChannelMediaInfo> destChannelMediaInfos = channelMediaRelayConfiguration.getDestChannelMediaInfos();
        ChannelMediaInfo[] channelMediaInfoArr = new ChannelMediaInfo[destChannelMediaInfos.size()];
        destChannelMediaInfos.values().toArray(channelMediaInfoArr);
        return nativeStartOrUpdateChannelMediaRelay(this.mNativeHandle, channelMediaRelayConfiguration.getSrcChannelMediaInfo(), channelMediaInfoArr, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startPlaybackDeviceTest(String audioFileName) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartPlaybackDeviceTest(j, audioFileName);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startPreview() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartPreview(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startPreview(Constants.VideoSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartPreviewForSourceType(j, Constants.VideoSourceType.getValue(sourceType));
    }

    public int startRecording(String path, int containerFormat, int streamType, int maxDuration, int interval, int uid, String channelId, boolean isLocal, int stream_type, int width, int height, int fps, int sample_rate, int channel_num, int videoSourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartRecording(j, path, containerFormat, streamType, maxDuration, interval, uid, channelId, isLocal, stream_type, width, height, fps, sample_rate, channel_num, videoSourceType);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startRecordingDeviceTest(int indicationInterval) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartRecordingDeviceTest(j, indicationInterval);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startRhythmPlayer(String sound1, String sound2, AgoraRhythmPlayerConfig config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (!TextUtils.isEmpty(sound1) && !TextUtils.isEmpty(sound2) && config != null) {
            return nativeStartRhythmPlayer(this.mNativeHandle, sound1, sound2, config);
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startRtmpStreamWithTranscoding(String url, LiveTranscoding transcoding) {
        return startRtmpStreamWithTranscodingEx(url, transcoding, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int startRtmpStreamWithTranscodingEx(String url, LiveTranscoding transcoding, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (transcoding == null) {
            return -2;
        }
        return nativeStartRtmpStreamWithTranscoding(this.mNativeHandle, url, new RtcEngineMessage.PLiveTranscoding().marshall(transcoding), getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startRtmpStreamWithoutTranscoding(String url) {
        return startRtmpStreamWithoutTranscodingEx(url, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int startRtmpStreamWithoutTranscodingEx(String url, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStartRtmpStreamWithoutTranscoding(j, url, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int startScreenCapture(ScreenCaptureParameters parameters) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (parameters == null) {
            Logging.e(TAG, "Failed to startScreenCapture, parameters null");
            return -2;
        }
        if (getOSVersion() < 21) {
            Logging.e("current android version not support for screen capture!");
            return -2;
        }
        int i = 0;
        if (getOSVersion() < 29 && parameters.captureAudio) {
            Logging.e("current android version not support for capture audio!");
            parameters.captureAudio = false;
            i = -3;
        }
        if (parameters.captureAudio) {
            allowCaptureCurrentApp(parameters);
        }
        int iNativeStartScreenCapture = nativeStartScreenCapture(this.mNativeHandle, parameters);
        return iNativeStartScreenCapture != 0 ? iNativeStartScreenCapture : i;
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int stopAllEffects() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopAllEffects(j);
    }

    public synchronized int stopAllRemoteVideo() {
        return setParameter("che.video.peer.stop_all_renders", true);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopAudioMixing() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopAudioMixing(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopAudioRecording() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopAudioRecording(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopCameraCapture(Constants.VideoSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopCameraCapture(j, Constants.VideoSourceType.getValue(sourceType));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopChannelMediaRelay() {
        return stopChannelMediaRelayEx(null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int stopChannelMediaRelayEx(RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopChannelMediaRelay(j, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopDirectCdnStreaming() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopDirectCdnStreaming(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopEchoTest() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopEchoTest(j);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int stopEffect(int soundId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopEffect(j, soundId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopLastmileProbeTest() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopLastmileProbeTest(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopLocalAudioMixer() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopLocalAudioMixer(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopLocalVideoTranscoder() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopLocalVideoTranscoder(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopPlaybackDeviceTest() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopPlaybackDeviceTest(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopPreview() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopPreview(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopPreview(Constants.VideoSourceType sourceType) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopPreviewForSourceType(j, Constants.VideoSourceType.getValue(sourceType));
    }

    public int stopRecording(String channelId, int uid, boolean isLocal, int stream_type) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopRecording(j, uid, channelId, isLocal, stream_type);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopRecordingDeviceTest() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopRecordingDeviceTest(j);
    }

    public synchronized int stopRemoteVideo(int uid) {
        return setParameter("che.video.peer.stop_video", toStringUserId(uid));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopRhythmPlayer() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopRhythmPlayer(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopRtmpStream(String url) {
        return stopRtmpStreamEx(url, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int stopRtmpStreamEx(String url, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopRtmpStream(j, url, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int stopScreenCapture() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeStopScreenCapture(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int switchCamera() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSwitchCamera(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int switchCamera(String cameraId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeSwitchCameraId(j, cameraId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int takeSnapshot(int uid, SnapshotConfig config) {
        return takeSnapshotEx((RtcConnection) null, uid, config);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int takeSnapshot(int uid, String filePath) {
        return takeSnapshotEx((RtcConnection) null, uid, filePath);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int takeSnapshotEx(RtcConnection connection, int uid, SnapshotConfig config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (config.filePath == null) {
            config.filePath = "";
        }
        return nativeTakeSnapshot2(this.mNativeHandle, uid, config.filePath, Constants.VideoModulePosition.getValue(config.position), getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int takeSnapshotEx(RtcConnection connection, int uid, String filePath) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeTakeSnapshot(j, uid, filePath, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int unRegisterAudioSpectrumObserver(IAudioSpectrumObserver observer) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeUnRegisterAudioSpectrumObserver(j, observer);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int unloadAllEffects() {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeUnloadAllEffects(j);
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public synchronized int unloadEffect(int soundId) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeUnloadEffect(j, soundId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int unregisterMediaMetadataObserver(IMetadataObserver observer, int type) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        if (observer == null) {
            Logging.e(TAG, "Failed to unRegisterMediaMetadataObserver, observer null");
            return -2;
        }
        return nativeUnregisterMediaMetadataObserver(j, observer, type);
    }

    public synchronized int unregisterMediaPlayerAudioSpectrumObserver(int sourceId, IAudioSpectrumObserver observer) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerUnRegisterPlayerObserver)");
            return -7;
        }
        return nativeUnRegisterMediaPlayerAudioSpectrumObserver(j, sourceId, observer);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int updateChannelMediaOptions(ChannelMediaOptions options) {
        return updateChannelMediaOptionsEx(options, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int updateChannelMediaOptionsEx(ChannelMediaOptions options, RtcConnection connection) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeUpdateChannelMediaOptions(j, options, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int updateDirectCdnStreamingMediaOptions(DirectCdnStreamingMediaOptions options) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeUpdateDirectCdnStreamingMediaOptions(j, options);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int updateLocalAudioMixerConfiguration(LocalAudioMixerConfiguration config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return nativeUpdateLocalAudioMixerConfiguration(this.mNativeHandle, new RtcEngineMessage.PLocalAudioMixedTrackConfiguration().marshall(config));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int updateLocalTranscoderConfiguration(LocalTranscoderConfiguration config) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return nativeUpdateLocalTranscoderConfiguration(this.mNativeHandle, new RtcEngineMessage.PLocalLiveTranscoderConfiguration().marshall(config));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int updatePreloadChannelToken(String token) {
        long j = this.mNativeHandle;
        if (j == 0) {
            return -7;
        }
        return nativeUpdatePreloadChannelToken(j, token);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int updateRtmpTranscoding(LiveTranscoding transcoding) {
        return updateRtmpTranscodingEx(transcoding, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int updateRtmpTranscodingEx(LiveTranscoding transcoding, RtcConnection connection) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (transcoding == null) {
            return -2;
        }
        return nativeUpdateRtmpTranscoding(this.mNativeHandle, new RtcEngineMessage.PLiveTranscoding().marshall(transcoding), getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int updateScreenCaptureParameters(ScreenCaptureParameters parameters) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (parameters == null) {
            Logging.e(TAG, "Failed to updateScreenCaptureParameters, parameters null");
            return -2;
        }
        if (getOSVersion() < 21) {
            Logging.e("current android version not support for screen capture!");
            return -2;
        }
        int i = 0;
        if (getOSVersion() < 29 && parameters.captureAudio) {
            Logging.e("current android version not support for capture audio!");
            parameters.captureAudio = false;
            i = -3;
        }
        if (parameters.captureAudio) {
            allowCaptureCurrentApp(parameters);
        }
        int iNativeUpdateScreenCaptureParameters = nativeUpdateScreenCaptureParameters(this.mNativeHandle, parameters);
        return iNativeUpdateScreenCaptureParameters != 0 ? iNativeUpdateScreenCaptureParameters : i;
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized int updateSharedContext(android.opengl.EGLContext sharedContext) {
        return -4;
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public synchronized int updateSharedContext(EGLContext sharedContext) {
        return -4;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized String uploadLogFile() {
        long j = this.mNativeHandle;
        if (j == 0) {
            Logging.e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return null;
        }
        return nativeUploadLogFile(j);
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int writeLog(int level, String format, Object... args) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return nativeWriteLog(this.mNativeHandle, level, String.format(format, args));
    }
}
