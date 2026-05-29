package io.agora.musiccontentcenter.internal;

import android.net.Uri;
import android.view.View;
import io.agora.mediaplayer.Constants;
import io.agora.mediaplayer.IMediaPlayerAudioFrameObserver;
import io.agora.mediaplayer.IMediaPlayerObserver;
import io.agora.mediaplayer.IMediaPlayerVideoFrameObserver;
import io.agora.mediaplayer.data.MediaPlayerSource;
import io.agora.mediaplayer.data.MediaStreamInfo;
import io.agora.musiccontentcenter.IAgoraMusicPlayer;
import io.agora.rtc2.SpatialAudioParams;
import io.agora.rtc2.audio.IAudioSpectrumObserver;
import io.agora.rtc2.internal.RtcEngineImpl;
import io.agora.utils2.internal.CommonUtility;
import io.agora.utils2.internal.Logging;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class AgoraMusicPlayerImpl implements IAgoraMusicPlayer {
    private static final String TAG = "AgoraMusicPlayerImpl";
    private final AtomicBoolean mIsDestroying = new AtomicBoolean(false);
    private long mNativeHandle;
    private final int mNativeMediaPlayerSourceId;
    private final RtcEngineImpl mRtcEngineImpl;

    AgoraMusicPlayerImpl(RtcEngineImpl rtcEngineImpl, long playerHandle, int sourceId) {
        this.mNativeHandle = 0L;
        this.mNativeHandle = playerHandle;
        this.mNativeMediaPlayerSourceId = sourceId;
        this.mRtcEngineImpl = rtcEngineImpl;
    }

    private native int nativeAdjustPlayoutVolume(long nativeAgoraMusicPlayerImplAndroid, int volume);

    private native int nativeAdjustPublishSignalVolume(long nativeAgoraMusicPlayerImplAndroid, int volume);

    private native int nativeChangePlaybackSpeed(long nativeAgoraMusicPlayerImplAndroid, int speed);

    private static native int nativeDestroy(long handle);

    private native int nativeEnableAutoSwitchAgoraCDN(long nativeAgoraMusicPlayerImplAndroid, boolean enable);

    private native int nativeGetAgoraCDNLineCount(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativeGetCurrentAgoraCDNIndex(long nativeAgoraMusicPlayerImplAndroid);

    private native long nativeGetDuration(long nativeAgoraMusicPlayerImplAndroid);

    private native boolean nativeGetMute(long nativeAgoraMusicPlayerImplAndroid);

    private native long nativeGetPlayPosition(long nativeAgoraMusicPlayerImplAndroid);

    private native String nativeGetPlaySrc(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativeGetPlayoutVolume(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativeGetPublishSignalVolume(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativeGetState(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativeGetStreamCount(long nativeAgoraMusicPlayerImplAndroid);

    private native MediaStreamInfo nativeGetStreamInfo(long nativeAgoraMusicPlayerImplAndroid, int index);

    private native int nativeMute(long nativeAgoraMusicPlayerImplAndroid, boolean muted);

    private native int nativeOpen(long nativeAgoraMusicPlayerImplAndroid, long songCode, long startPos);

    private native int nativeOpenWithAgoraCDNSrc(long nativeAgoraMusicPlayerImplAndroid, String src, long startPos);

    private native int nativeOpenWithSource(long nativeAgoraMusicPlayerImplAndroid, MediaPlayerSource source);

    private native int nativeOpenWithUrl(long nativeAgoraMusicPlayerImplAndroid, String url, long startPos);

    private native int nativePause(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativePlay(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativePlayPreloadedSrc(long nativeAgoraMusicPlayerImplAndroid, String src);

    private native int nativePreloadSrc(long nativeAgoraMusicPlayerImplAndroid, String src, long startPos);

    private native int nativeRegisterAudioFrameObserver(long nativeAgoraMusicPlayerImplAndroid, IMediaPlayerAudioFrameObserver receiver, int mode);

    private native int nativeRegisterAudioSpectrumObserver(long nativeAgoraMusicPlayerImplAndroid, IAudioSpectrumObserver observer, int intervalInMS);

    private native int nativeRegisterPlayerObserver(long nativeAgoraMusicPlayerImplAndroid, IMediaPlayerObserver playerObserver);

    private native int nativeRegisterVideoFrameObserver(long nativeAgoraMusicPlayerImplAndroid, IMediaPlayerVideoFrameObserver observer);

    private native int nativeRenewAgoraCDNSrcToken(long nativeAgoraMusicPlayerImplAndroid, String token, long ts);

    private native int nativeResume(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativeSeek(long nativeAgoraMusicPlayerImplAndroid, long newPos);

    private native int nativeSelectAudioTrack(long nativeAgoraMusicPlayerImplAndroid, int index);

    private native int nativeSelectInternalSubtitle(long nativeAgoraMusicPlayerImplAndroid, int index);

    private native int nativeSelectMultiAudioTrack(long nativeAgoraMusicPlayerImplAndroid, int playoutTrackIndex, int publishTrackIndex);

    private native int nativeSetAudioDualMonoMode(long nativeAgoraMusicPlayerImplAndroid, int mode);

    private native int nativeSetAudioPitch(long nativeAgoraMusicPlayerImplAndroid, int pitch);

    private native int nativeSetExternalSubtitle(long nativeAgoraMusicPlayerImplAndroid, String url);

    private native int nativeSetLoopCount(long nativeAgoraMusicPlayerImplAndroid, int loopCount);

    private static native int nativeSetPlayMode(long nativeAgoraMusicPlayerImplAndroid, int mode);

    private native int nativeSetPlayerOption(long nativeAgoraMusicPlayerImplAndroid, String key, int value);

    private native int nativeSetPlayerOptionString(long nativeAgoraMusicPlayerImplAndroid, String key, String value);

    private native int nativeSetRenderMode(long nativeAgoraMusicPlayerImplAndroid, int mode);

    private native int nativeSetSpatialAudioParams(long nativeAgoraMusicPlayerImplAndroid, SpatialAudioParams params);

    private native int nativeSetView(long nativeAgoraMusicPlayerImplAndroid, View videoView);

    private native int nativeStop(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativeSwitchAgoraCDNLineByIndex(long nativeAgoraMusicPlayerImplAndroid, int index);

    private native int nativeSwitchAgoraCDNSrc(long nativeAgoraMusicPlayerImplAndroid, String src, boolean syncPts);

    private native int nativeSwitchSrc(long nativeAgoraMusicPlayerImplAndroid, String src, boolean syncPts);

    private native int nativeTakeScreenshot(long nativeAgoraMusicPlayerImplAndroid, String filename);

    private native int nativeUnRegisterAudioSpectrumObserver(long nativeAgoraMusicPlayerImplAndroid, IAudioSpectrumObserver observer);

    private native int nativeUnRegisterPlayerObserver(long nativeAgoraMusicPlayerImplAndroid, IMediaPlayerObserver playerObserver);

    private native int nativeUnloadSrc(long nativeAgoraMusicPlayerImplAndroid, String src);

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int adjustPlayoutVolume(int volume) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeAdjustPlayoutVolume(j, volume);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (adjustPlayoutVolume)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int adjustPublishSignalVolume(int volume) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeAdjustPublishSignalVolume(j, volume);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (adjustPublishSignalVolume)");
            return -7;
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicPlayer, io.agora.mediaplayer.IMediaPlayer
    public int destroy() {
        RtcEngineImpl rtcEngineImpl = this.mRtcEngineImpl;
        if (rtcEngineImpl == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            if (this.mNativeHandle == 0) {
                Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (destroy)");
                return -7;
            }
            this.mIsDestroying.set(true);
            int iNativeDestroy = nativeDestroy(this.mNativeHandle);
            this.mNativeHandle = 0L;
            this.mIsDestroying.set(false);
            return iNativeDestroy;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int enableAutoSwitchAgoraCDN(boolean enable) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeEnableAutoSwitchAgoraCDN(j, enable);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (enableAutoSwitchAgoraCDN)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getAgoraCDNLineCount() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetAgoraCDNLineCount(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getAgoraCDNLineCount)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getCurrentAgoraCDNIndex() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetCurrentAgoraCDNIndex(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getCurrentAgoraCDNIndex)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public long getDuration() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8L;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetDuration(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getDuration)");
            return -7L;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getMediaPlayerId() {
        return this.mNativeMediaPlayerSourceId;
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public boolean getMute() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return false;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetMute(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getMute)");
            return false;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public long getPlayPosition() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8L;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetPlayPosition(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getPlayPosition)");
            return -7L;
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicPlayer, io.agora.mediaplayer.IMediaPlayer
    public String getPlaySrc() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetPlaySrc(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getPlaySrc)");
            return null;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getPlayoutVolume() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetPlayoutVolume(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getPlayoutVolume)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getPublishSignalVolume() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetPublishSignalVolume(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getPublishSignalVolume)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public Constants.MediaPlayerState getState() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return Constants.MediaPlayerState.PLAYER_STATE_UNKNOWN;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return Constants.MediaPlayerState.getStateByValue(nativeGetState(j));
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getState)");
            return Constants.MediaPlayerState.PLAYER_STATE_UNKNOWN;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getStreamCount() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetStreamCount(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getStreamCount)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public MediaStreamInfo getStreamInfo(int index) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeGetStreamInfo(j, index);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (getStreamInfo)");
            return null;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int mute(boolean muted) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeMute(j, muted);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (mute)");
            return -7;
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicPlayer
    public int open(long songCode, long startPos) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeOpen(j, songCode, startPos);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (open with songCode)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int open(Uri uri, long startPos) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            if (this.mNativeHandle == 0) {
                Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (open with uri)");
                return -7;
            }
            String contentFilePath = CommonUtility.getContentFilePath(this.mRtcEngineImpl.getContext(), uri);
            if (contentFilePath != null && !contentFilePath.equals("")) {
                return nativeOpenWithUrl(this.mNativeHandle, contentFilePath, startPos);
            }
            Logging.e(TAG, "AgoraMusicPlayer Can not open incorrect Uri Param");
            return -2;
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicPlayer, io.agora.mediaplayer.IMediaPlayer
    public int open(String url, long startPos) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeOpenWithUrl(j, url, startPos);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (open with url)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int openWithAgoraCDNSrc(String src, long startPos) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeOpenWithAgoraCDNSrc(j, src, startPos);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (openWithAgoraCDNSrc)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int openWithMediaSource(MediaPlayerSource source) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeOpenWithSource(j, source);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (openWithMediaSource)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int pause() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativePause(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (pause)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int play() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativePlay(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (play)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int playPreloadedSrc(String src) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativePlayPreloadedSrc(j, src);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (playPreloadedSrc)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int preloadSrc(String src, long startPos) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativePreloadSrc(j, src, startPos);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (preloadSrc)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int registerAudioFrameObserver(IMediaPlayerAudioFrameObserver audioFrameObserver, int mode) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeRegisterAudioFrameObserver(j, audioFrameObserver, mode);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (registerAudioFrameObserver)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int registerMediaPlayerAudioSpectrumObserver(IAudioSpectrumObserver observer, int intervalInMS) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeRegisterAudioSpectrumObserver(j, observer, intervalInMS);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (registerMediaPlayerAudioSpectrumObserver)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int registerPlayerObserver(IMediaPlayerObserver playerObserver) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeRegisterPlayerObserver(j, playerObserver);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (registerPlayerObserver)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int registerVideoFrameObserver(IMediaPlayerVideoFrameObserver videoFrameObserver) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeRegisterVideoFrameObserver(j, videoFrameObserver);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (registerVideoFrameObserver)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int renewAgoraCDNSrcToken(String token, long ts) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeRenewAgoraCDNSrcToken(j, token, ts);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (renewAgoraCDNSrcToken)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int resume() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeResume(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (resume)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int seek(long newPos) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSeek(j, newPos);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (seek)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int selectAudioTrack(int index) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSelectAudioTrack(j, index);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (selectAudioTrack)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int selectInternalSubtitle(int index) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSelectInternalSubtitle(j, index);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (selectInternalSubtitle)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int selectMultiAudioTrack(int playoutTrackIndex, int publishTrackIndex) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSelectMultiAudioTrack(j, playoutTrackIndex, publishTrackIndex);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (selectMultiAudioTrack)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setAudioDualMonoMode(int mode) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetAudioDualMonoMode(j, mode);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setAudioDualMonoMode)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setAudioPitch(int pitch) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetAudioPitch(j, pitch);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setAudioPitch)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setExternalSubtitle(String url) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetExternalSubtitle(j, url);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setExternalSubtitle)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setLoopCount(int loopCount) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetLoopCount(j, loopCount);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setLoopCount)");
            return -7;
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicPlayer
    public int setPlayMode(IAgoraMusicPlayer.MusicPlayMode mode) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null || mode == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetPlayMode(j, mode.getValue());
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setPlayMode)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setPlaybackSpeed(int speed) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeChangePlaybackSpeed(j, speed);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setPlaybackSpeed)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setPlayerOption(String key, int value) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetPlayerOption(j, key, value);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setPlayerOption)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setPlayerOptionString(String key, String value) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetPlayerOptionString(j, key, value);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setPlayerOptionString)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setRenderMode(int mode) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetRenderMode(j, mode);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setRenderMode)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setSpatialAudioParams(SpatialAudioParams params) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetSpatialAudioParams(j, params);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setSpatialAudioParams)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setView(View videoView) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSetView(j, videoView);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (setView)");
            return -7;
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicPlayer, io.agora.mediaplayer.IMediaPlayer
    public int stop() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeStop(j);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (stop)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int switchAgoraCDNLineByIndex(int index) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSwitchAgoraCDNLineByIndex(j, index);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (switchAgoraCDNLineByIndex)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int switchAgoraCDNSrc(String src, boolean syncPts) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSwitchAgoraCDNSrc(j, src, syncPts);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (switchAgoraCDNSrc)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int switchSrc(String src, boolean syncPts) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeSwitchSrc(j, src, syncPts);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (switchSrc)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int takeScreenshot(String filename) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeTakeScreenshot(j, filename);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (takeScreenshot)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int unRegisterPlayerObserver(IMediaPlayerObserver playerObserver) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeUnRegisterPlayerObserver(j, playerObserver);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (unRegisterPlayerObserver)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int unloadSrc(String src) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeUnloadSrc(j, src);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (unloadSrc)");
            return -7;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int unregisterMediaPlayerAudioSpectrumObserver(IAudioSpectrumObserver observer) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return nativeUnRegisterAudioSpectrumObserver(j, observer);
            }
            Logging.e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (unregisterMediaPlayerAudioSpectrumObserver)");
            return -7;
        }
    }
}
