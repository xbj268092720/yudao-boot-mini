package com.renderheads.AVPro.Video;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import com.google.common.base.Ascii;
import com.google.common.base.Stopwatch;
import com.renderheads.AVPro.Video.Player_Base;
import java.time.Instant;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public abstract class Player_Base implements SurfaceTexture.OnFrameAvailableListener {
    protected static int Command_Close = 1;
    protected static int Command_Open = 0;
    protected static final int ErrorCode_DecodeFailed = 200;
    protected static final int ErrorCode_LoadFailed = 100;
    protected static final int ErrorCode_None = 0;
    protected static final int Format_Dash = 2;
    protected static final int Format_HLS = 1;
    protected static final int Format_SS = 3;
    protected static final int Format_Unknown = 0;
    protected static final int Status_Buffering = 32;
    protected static final int Status_Cached = 256;
    protected static final int Status_ExternalPlaybackActive = 128;
    protected static final int Status_Failed = Integer.MIN_VALUE;
    protected static final int Status_Finished = 8;
    protected static final int Status_FinishedSeeking = 512;
    protected static final int Status_HasAudio = 33554432;
    protected static final int Status_HasMetadata = 134217728;
    protected static final int Status_HasText = 67108864;
    protected static final int Status_HasVideo = 16777216;
    protected static final int Status_Paused = 4;
    protected static final int Status_Playing = 2;
    protected static final int Status_ReadyToPlay = 1;
    protected static final int Status_Seeking = 16;
    protected static final int Status_Stalled = 64;
    protected static final int Status_Unknown = 0;
    protected static final int Status_UpdatedAssetInfo = 65536;
    protected static final int Status_UpdatedBufferedTimeRanges = 262144;
    protected static final int Status_UpdatedSeekableTimeRanges = 524288;
    protected static final int Status_UpdatedText = 1048576;
    protected static final int Status_UpdatedTexture = 131072;
    protected static int VideoCommand_AudioVolumes = 4;
    protected static int VideoCommand_Pause = 1;
    protected static int VideoCommand_Play = 0;
    protected static int VideoCommand_PlaybackRate = 7;
    protected static int VideoCommand_Seek = 3;
    protected static int VideoCommand_SeekFast = 6;
    protected static int VideoCommand_SeekWithTolerances = 8;
    protected static int VideoCommand_SetAudioTrack = 10;
    protected static int VideoCommand_SetLooping = 5;
    protected static int VideoCommand_SetTextTrack = 11;
    protected static int VideoCommand_SetVideoTrack = 9;
    protected static int VideoCommand_Stop = 2;
    protected static final int VideoState_Buffering = 4;
    protected static final int VideoState_Finished = 8;
    protected static final int VideoState_Idle = 0;
    protected static final int VideoState_Opening = 1;
    protected static final int VideoState_Paused = 7;
    protected static final int VideoState_Playing = 5;
    protected static final int VideoState_Prepared = 3;
    protected static final int VideoState_Preparing = 2;
    protected static final int VideoState_Stopped = 6;
    protected static final int VideoState_Unknown = -1;
    protected Queue<VideoCommand> m_CommandQueue;
    protected Context m_Context;
    protected float m_DisplayRate_FrameRate;
    protected long m_DisplayRate_LastSystemTimeMS;
    protected long m_DisplayRate_NumberFrames;
    protected int m_ExtractWaitTimeout;
    protected AtomicBoolean m_Extracting;
    protected long m_FrameArrivalThreadID;
    protected Random m_Random;
    protected String m_SourceAudioId;
    protected String m_SourceVideoId;
    protected long m_TextureTimeStamp;
    protected int m_VideoState;
    protected TrackInfoForReturn[] m_aAudioTrackInfo;
    protected TrackInfoForReturn[] m_aTextTrackInfo;
    protected TrackInfoForReturn[] m_aVideoTrackInfo;
    private DownloadedVideoInfo[] m_acDownloadedVideosInfo;
    protected boolean m_bAudioTracksDirty;
    protected boolean m_bPlaybackRateSetPaused;
    protected boolean m_bSourceHasAudio;
    protected boolean m_bSourceHasSubtitles;
    protected boolean m_bSourceHasTimedText;
    protected boolean m_bSourceHasVideo;
    private boolean m_bTextCuesDirty;
    protected boolean m_bTextTracksDirty;
    protected boolean m_bUltraBuild;
    protected boolean m_bVideoTracksDirty;
    protected AtomicBoolean m_bVideo_AcceptCommands;
    protected AtomicBoolean m_bVideo_FormatSet;
    protected AtomicBoolean m_bVideo_ReadyStateSet;
    protected AtomicBoolean m_bVideo_RenderSurfaceCreated;
    protected float m_fSourceVideoFrameRate;
    protected int m_iAudioSubsystem;
    protected int m_iCurrentAudioTrackIndex;
    protected int m_iCurrentAudioTrack_NumChannels;
    protected int m_iCurrentTextTrackIndex;
    protected int m_iCurrentVideoTrackIndex;
    protected int m_iDefaultAudioTrackIndex;
    protected int m_iDefaultTextTrackIndex;
    protected int m_iDefaultVideoTrackIndex;
    protected int m_iLastError;
    protected int m_iNumberAudioTracks;
    protected AtomicInteger m_iNumberFramesAvailable;
    protected int m_iNumberTextTracks;
    protected int m_iNumberVideoTracks;
    protected int m_iPlayerIndex;
    protected int m_iSourceAudioBitrate;
    protected int m_iSourceVideoBitrate;
    protected int m_iSourceVideoStereoMode;
    protected double[] m_aCurrentStateValues = new double[9];
    protected final int Audio_System = 0;
    protected final int Audio_Unity = 1;
    protected final int Audio_SystemWithCapture = 2;
    protected final int Audio_FacebookAudio360 = 3;
    protected int m_iSetting_AudioSubsystem = 0;
    protected int m_iSetting_Audio360ChannelIndex = 0;
    protected int m_iSetting_Audio360LatencyMS = 0;
    protected int m_iSetting_ForcedFileFormat = 0;
    protected boolean m_bSetting_PreferSoftwareDecoder = false;
    protected boolean m_bSetting_ForceRtpTCP = false;
    protected boolean m_bSetting_ForceEnableMediaCodecAsynchronousQueueing = false;
    protected int m_iFileOffset = 0;
    private int m_iStallDetectionFrame = 0;
    private Stopwatch m_StallDetectionTimer = null;
    protected LinkedList<OpenCloseCommand> m_OpenCloseCommandQueue = new LinkedList<>();
    protected AtomicInteger m_iCurrentOpenCloseCommand = new AtomicInteger(-1);
    private AtomicBoolean m_resolutionChanged = new AtomicBoolean(false);
    private AtomicInteger m_newResolution = new AtomicInteger(0);
    protected AtomicBoolean m_bVideoTracksDirty_Internal = new AtomicBoolean(false);
    protected AtomicBoolean m_bAudioTracksDirty_Internal = new AtomicBoolean(false);
    protected AtomicBoolean m_bTextTracksDirty_Internal = new AtomicBoolean(false);
    protected AtomicBoolean m_bTextCuesDirty_Internal = new AtomicBoolean(false);
    protected String m_KeyServerAuthToken = null;
    protected String m_OverrideDecryptionKey = null;
    protected final ReentrantLock _mutex = new ReentrantLock();
    protected double[] m_aCachedStatusReturn = new double[2];
    protected double[] m_aCachedSeekableTimeRangesResult = new double[2];
    protected double[] m_aGetSeekableTimeRangesResult = new double[2];
    protected double[] m_aCachedBufferedTimeRangesResult = new double[2];
    protected double[] m_aGetBufferedTimeRangesResult = new double[2];
    private String m_CachedTextCue = "";
    private double[] m_aAssetInfo = new double[8];
    protected boolean m_bShowPosterFrame = false;
    protected int m_Width = 0;
    protected int m_Height = 0;
    protected long m_DurationMs = 0;
    protected boolean m_bLooping = false;
    protected float m_fPlaybackRate = 1.0f;
    protected int m_FrameCount = 0;
    protected boolean m_bIsStream = false;
    protected boolean m_bIsLive = false;
    protected boolean m_bIsBuffering = false;
    protected boolean m_bIsSeeking = false;
    protected boolean m_bFinishedSeeking = false;
    protected float m_AudioVolume = 1.0f;
    protected float m_AudioPan = 0.0f;
    protected boolean m_AudioMuted = false;
    protected float m_fBufferingProgressPercent = 0.0f;

    public abstract class DownloadedVideoInfo {
    }

    public final class OpenCloseCommand {
        public final int _command;
        public String _FilePath = null;
        public long _FileOffset = 0;
        public String _Header = null;
        public int _ForcedFileFormat = 0;
        public int _AudioSubsystem = 0;
        public int _Audio360Channels = 0;
        public int _Audio360LatencyMS = 0;
        public boolean _PreferSoftwareDecoder = false;
        public boolean _ForceRtpTCP = false;
        public boolean _ForceEnableMediaCodecAsynchronousQueueing = false;

        public OpenCloseCommand(int i) {
            this._command = i;
        }
    }

    public final class TrackInfoForReturn {
        public final Object[] m_aObjects;
        public final byte[][] m_aPart1;
        public final double[] m_aPart2;

        public TrackInfoForReturn(int i) {
            this.m_aPart2 = null;
            this.m_aObjects = new Object[]{bArr, dArr};
            byte[][] bArr = new byte[2][];
            this.m_aPart1 = bArr;
            double[] dArr = new double[i];
            this.m_aPart2 = dArr;
        }
    }

    public final class VideoCommand {
        public int _command = -1;
        public int _intValue = 0;
        public long _longValue1 = 0;
        public long _longValue2 = 0;
        public long _longValue3 = 0;
        public float _floatValue = 0.0f;
    }

    public Player_Base(int i, Random random, boolean z) {
        this.m_iAudioSubsystem = 0;
        this.m_bUltraBuild = z;
        this.m_iPlayerIndex = i;
        this.m_iAudioSubsystem = 0;
        AtomicInteger atomicInteger = new AtomicInteger();
        this.m_iNumberFramesAvailable = atomicInteger;
        atomicInteger.set(0);
        this.m_TextureTimeStamp = 0L;
        this.m_CommandQueue = new LinkedList();
        this.m_VideoState = -1;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.m_bVideo_RenderSurfaceCreated = atomicBoolean;
        atomicBoolean.set(false);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        this.m_bVideo_AcceptCommands = atomicBoolean2;
        atomicBoolean2.set(false);
        AtomicBoolean atomicBoolean3 = new AtomicBoolean();
        this.m_bVideo_FormatSet = atomicBoolean3;
        atomicBoolean3.set(false);
        AtomicBoolean atomicBoolean4 = new AtomicBoolean();
        this.m_bVideo_ReadyStateSet = atomicBoolean4;
        atomicBoolean4.set(false);
        this.m_iCurrentAudioTrackIndex = -1;
        this.m_iCurrentVideoTrackIndex = -1;
        this.m_iCurrentTextTrackIndex = -1;
        this.m_iCurrentAudioTrack_NumChannels = 0;
        this.m_iDefaultAudioTrackIndex = -1;
        this.m_iDefaultVideoTrackIndex = -1;
        this.m_iDefaultTextTrackIndex = -1;
        this.m_bSourceHasVideo = false;
        this.m_iNumberVideoTracks = 0;
        this.m_fSourceVideoFrameRate = 0.0f;
        this.m_iSourceVideoBitrate = 0;
        this.m_iSourceVideoStereoMode = -1;
        this.m_SourceVideoId = "";
        this.m_bVideoTracksDirty = false;
        this.m_bVideoTracksDirty_Internal.set(false);
        this.m_bSourceHasAudio = false;
        this.m_iNumberAudioTracks = 0;
        this.m_iSourceAudioBitrate = 0;
        this.m_SourceAudioId = "";
        this.m_bAudioTracksDirty = false;
        this.m_bAudioTracksDirty_Internal.set(false);
        this.m_iNumberTextTracks = 0;
        this.m_bTextCuesDirty = false;
        this.m_bTextCuesDirty_Internal.set(false);
        this.m_bTextTracksDirty = false;
        this.m_bTextTracksDirty_Internal.set(false);
        this.m_bSourceHasTimedText = false;
        this.m_bSourceHasSubtitles = false;
        this.m_DisplayRate_FrameRate = 0.0f;
        this.m_DisplayRate_NumberFrames = 0L;
        this.m_DisplayRate_LastSystemTimeMS = System.nanoTime();
        this.m_iLastError = 0;
        this.m_Extracting = new AtomicBoolean(false);
        this.m_ExtractWaitTimeout = 50;
        this.m_FrameArrivalThreadID = -1L;
        this.m_Random = random != null ? new Random() : random;
    }

    private boolean UpdateAndGetIsStalled() {
        if (this.m_StallDetectionTimer == null) {
            return false;
        }
        Log.e("AVProVideo", "IsExpectingNewVideoFrame() = " + IsExpectingNewVideoFrame());
        if (!IsExpectingNewVideoFrame()) {
            this.m_StallDetectionTimer.reset();
            this.m_StallDetectionTimer.start();
            return false;
        }
        int iGetTextureFrameCount = Manager.GetTextureFrameCount(this.m_iPlayerIndex);
        if (iGetTextureFrameCount != this.m_iStallDetectionFrame) {
            this.m_StallDetectionTimer.reset();
            this.m_StallDetectionTimer.start();
            this.m_iStallDetectionFrame = iGetTextureFrameCount;
        }
        Log.e("AVProVideo", "frameCount() = " + iGetTextureFrameCount + " | m_iStallDetectionFrame = " + this.m_iStallDetectionFrame);
        float fMax = Math.max(0.5f / Math.abs(GetPlaybackRate()), 0.5f);
        float fGetSourceVideoFrameRate = GetSourceVideoFrameRate();
        if (!Float.isNaN(fGetSourceVideoFrameRate) && fGetSourceVideoFrameRate > 0.0f) {
            fMax = Math.max(fMax, 2.0f / fGetSourceVideoFrameRate);
        }
        StringBuilder sb = new StringBuilder("m_StallDetectionTimer.elapsed(TimeUnit.SECONDS) = ");
        Stopwatch stopwatch = this.m_StallDetectionTimer;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Log.e("AVProVideo", sb.append(stopwatch.elapsed(timeUnit)).append(" | thresholdDuration = ").append(fMax).append(" | fps = ").append(fGetSourceVideoFrameRate).toString());
        return ((float) this.m_StallDetectionTimer.elapsed(timeUnit)) > fMax;
    }

    private void UpdateCommandQueue() {
        if (this.m_bVideo_AcceptCommands.get()) {
            this._mutex.lock();
            if (this.m_CommandQueue != null) {
                while (!this.m_CommandQueue.isEmpty()) {
                    VideoCommand videoCommandPoll = this.m_CommandQueue.poll();
                    int i = videoCommandPoll._command;
                    if (i == VideoCommand_Play) {
                        _play();
                    } else if (i == VideoCommand_Pause) {
                        _pause();
                    } else if (i == VideoCommand_Stop) {
                        _stop();
                    } else if (i == VideoCommand_Seek) {
                        _seek(videoCommandPoll._longValue1);
                    } else if (i == VideoCommand_SeekFast) {
                        _seekFast(videoCommandPoll._longValue1);
                    } else if (i == VideoCommand_SeekWithTolerances) {
                        _seekWithTolerances(videoCommandPoll._longValue1, videoCommandPoll._longValue2, videoCommandPoll._longValue3);
                    } else if (i == VideoCommand_AudioVolumes) {
                        UpdateAudioVolumes();
                    } else if (i == VideoCommand_SetLooping) {
                        UpdateLooping();
                    } else if (i == VideoCommand_PlaybackRate) {
                        _setPlaybackRate(videoCommandPoll._floatValue);
                    } else if (i == VideoCommand_SetVideoTrack) {
                        _SetVideoTrack(videoCommandPoll._intValue);
                    } else if (i == VideoCommand_SetAudioTrack) {
                        _SetAudioTrack(videoCommandPoll._intValue);
                    } else if (i == VideoCommand_SetTextTrack) {
                        _SetTextTrack(videoCommandPoll._intValue);
                    }
                }
            }
            this._mutex.unlock();
        }
    }

    private void UpdateDisplayFrameRate(int i) {
        long jNanoTime = System.nanoTime();
        long j = (jNanoTime - this.m_DisplayRate_LastSystemTimeMS) / 1000000;
        long j2 = this.m_DisplayRate_NumberFrames + i;
        this.m_DisplayRate_NumberFrames = j2;
        if (j >= 500) {
            this.m_DisplayRate_FrameRate = j2 / (j * 0.001f);
            this.m_DisplayRate_NumberFrames = 0L;
            this.m_DisplayRate_LastSystemTimeMS = jNanoTime;
        }
    }

    private void UpdateOpenCloseCommandQueue() {
        if (this.m_iCurrentOpenCloseCommand.get() < 0) {
            synchronized (this.m_OpenCloseCommandQueue) {
                OpenCloseCommand openCloseCommandPollFirst = this.m_OpenCloseCommandQueue.pollFirst();
                if (openCloseCommandPollFirst != null) {
                    this.m_iCurrentOpenCloseCommand.set(openCloseCommandPollFirst._command);
                    int i = openCloseCommandPollFirst._command;
                    if (i == Command_Close) {
                        AVPLog.Debug("OPEN CLOSE COMMAND: _CloseVideo", new Object[0]);
                        _CloseVideo();
                    } else if (i == Command_Open) {
                        AVPLog.Debug("OPEN CLOSE COMMAND: _OpenVideoFromFile", new Object[0]);
                        boolean z_OpenVideoFromFile = _OpenVideoFromFile(openCloseCommandPollFirst._FilePath, openCloseCommandPollFirst._FileOffset, openCloseCommandPollFirst._Header, openCloseCommandPollFirst._ForcedFileFormat, openCloseCommandPollFirst._AudioSubsystem, openCloseCommandPollFirst._Audio360Channels, openCloseCommandPollFirst._Audio360LatencyMS, openCloseCommandPollFirst._PreferSoftwareDecoder, openCloseCommandPollFirst._ForceRtpTCP, openCloseCommandPollFirst._ForceEnableMediaCodecAsynchronousQueueing);
                        AVPLog.Debug("OPEN CLOSE COMMAND: _OpenVideoFromFile returned " + z_OpenVideoFromFile, new Object[0]);
                        if (!z_OpenVideoFromFile) {
                            this.m_OpenCloseCommandQueue.addFirst(openCloseCommandPollFirst);
                            this.m_iCurrentOpenCloseCommand.set(-1);
                        }
                    }
                }
            }
        }
    }

    private void UpdateTextureTransform() {
    }

    private void _CloseVideo() {
        AVPLog.Debug("CloseVideo: Closing video in state = " + this.m_VideoState, new Object[0]);
        if (this.m_VideoState == -1) {
            if (this.m_iCurrentOpenCloseCommand.get() == Command_Close) {
                this.m_iCurrentOpenCloseCommand.set(-1);
                return;
            }
            return;
        }
        this.m_CommandQueue = new LinkedList();
        this.m_bVideo_AcceptCommands.set(false);
        this.m_Width = 0;
        this.m_Height = 0;
        this.m_DurationMs = 0L;
        this.m_fPlaybackRate = 1.0f;
        this.m_iCurrentAudioTrackIndex = -1;
        this.m_iCurrentVideoTrackIndex = -1;
        this.m_iCurrentTextTrackIndex = -1;
        this.m_iCurrentAudioTrack_NumChannels = 0;
        this.m_iDefaultAudioTrackIndex = -1;
        this.m_iDefaultVideoTrackIndex = -1;
        this.m_iDefaultTextTrackIndex = -1;
        this.m_bSourceHasVideo = false;
        this.m_iNumberVideoTracks = 0;
        this.m_fSourceVideoFrameRate = 0.0f;
        this.m_iSourceVideoBitrate = 0;
        this.m_iSourceVideoStereoMode = -1;
        this.m_SourceVideoId = "";
        this.m_bVideoTracksDirty = false;
        this.m_bVideoTracksDirty_Internal.set(false);
        this.m_bSourceHasAudio = false;
        this.m_iNumberAudioTracks = 0;
        this.m_iSourceAudioBitrate = 0;
        this.m_SourceAudioId = "";
        this.m_bAudioTracksDirty = false;
        this.m_bAudioTracksDirty_Internal.set(false);
        this.m_iNumberTextTracks = 0;
        this.m_bTextCuesDirty = false;
        this.m_bTextCuesDirty_Internal.set(false);
        this.m_bTextTracksDirty = false;
        this.m_bTextTracksDirty_Internal.set(false);
        this.m_bSourceHasTimedText = false;
        this.m_bSourceHasSubtitles = false;
        this.m_TextureTimeStamp = 0L;
        this.m_FrameCount = 0;
        this.m_fBufferingProgressPercent = 0.0f;
        this.m_bVideo_FormatSet.set(false);
        this.m_bVideo_ReadyStateSet.set(false);
        this.m_iStallDetectionFrame = 0;
        this.m_StallDetectionTimer = null;
        this.m_iLastError = 0;
        CloseVideoOnPlayer();
        this.m_VideoState = -1;
        if (this.m_iCurrentOpenCloseCommand.get() == Command_Close) {
            this.m_iCurrentOpenCloseCommand.set(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _Deinitialise() {
        AVPLog.Debug("_Deinitialise() CALLED", new Object[0]);
        _CloseVideo();
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            queue.clear();
            this.m_CommandQueue = null;
        }
        this._mutex.unlock();
        DeinitializeVideoPlayer();
        AVPLog.Debug("_Deinitialise() END", new Object[0]);
    }

    static /* synthetic */ boolean lambda$RemoveDuplicateCommand$0(int i, VideoCommand videoCommand) {
        return videoCommand._command == i;
    }

    public abstract void AddMediaToCache(String str, String str2, double d, int i, int i2);

    public abstract void AddMediaToCache(String str, String str2, double d, int i, int i2, double d2, int i3, int i4);

    public void AddVideoCommandFloat(int i, float f) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            VideoCommand videoCommand = new VideoCommand();
            videoCommand._command = i;
            videoCommand._floatValue = f;
            queue.add(videoCommand);
        }
        this._mutex.unlock();
    }

    public void AddVideoCommandInt(int i, int i2) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            VideoCommand videoCommand = new VideoCommand();
            videoCommand._command = i;
            videoCommand._intValue = i2;
            queue.add(videoCommand);
        }
        this._mutex.unlock();
    }

    public void AddVideoCommandLong(int i, long j) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            VideoCommand videoCommand = new VideoCommand();
            videoCommand._command = i;
            videoCommand._longValue1 = j;
            queue.add(videoCommand);
        }
        this._mutex.unlock();
    }

    public void AddVideoCommandLongLongLong(int i, long j, long j2, long j3) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            VideoCommand videoCommand = new VideoCommand();
            videoCommand._command = i;
            videoCommand._longValue1 = j;
            videoCommand._longValue2 = j2;
            videoCommand._longValue3 = j3;
            queue.add(videoCommand);
        }
        this._mutex.unlock();
    }

    public abstract boolean CanPlay();

    public abstract void CancelDownloadOfMediaToCache(String str);

    public void CloseVideo() {
        AVPLog.Debug("CloseVideo CALLED", new Object[0]);
        synchronized (this.m_OpenCloseCommandQueue) {
            for (int i = 0; i < this.m_OpenCloseCommandQueue.size(); i++) {
                AVPLog.Debug("CloseVideo: command (" + i + ") : command = " + this.m_OpenCloseCommandQueue.get(i)._command, new Object[0]);
            }
            if (this.m_OpenCloseCommandQueue.size() > 0) {
                if (this.m_OpenCloseCommandQueue.getLast()._command == Command_Close) {
                    AVPLog.Debug("CloseVideo: Early out : Last command is already a close", new Object[0]);
                    return;
                } else if (this.m_iCurrentOpenCloseCommand.get() == Command_Close && this.m_OpenCloseCommandQueue.getFirst()._command == Command_Open) {
                    AVPLog.Debug("CloseVideo: Early out : Currently closing and the next is an open, just remove the open", new Object[0]);
                    this.m_OpenCloseCommandQueue.clear();
                    return;
                }
            }
            if (this.m_OpenCloseCommandQueue.size() > 1 && this.m_OpenCloseCommandQueue.getFirst()._command == Command_Close && this.m_OpenCloseCommandQueue.get(1)._command == Command_Open) {
                AVPLog.Debug("CloseVideo: Early out : Currently closing and the next is an open, just remove everything except the close", new Object[0]);
                this.m_OpenCloseCommandQueue.clear();
                this.m_OpenCloseCommandQueue.add(new OpenCloseCommand(Command_Close));
            } else {
                AVPLog.Debug("CloseVideo: Something already being processed currently, add the close to the list", new Object[0]);
                this.m_OpenCloseCommandQueue.add(new OpenCloseCommand(Command_Close));
            }
        }
    }

    public abstract void CloseVideoOnPlayer();

    public void Deinitialise() {
        synchronized (this.m_OpenCloseCommandQueue) {
            this.m_OpenCloseCommandQueue.clear();
        }
        ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_Base.1
            @Override // java.lang.Runnable
            public final void run() {
                Player_Base.this._Deinitialise();
            }
        });
    }

    public abstract void DeinitializeVideoPlayer();

    public double[] GetAssetInfo() {
        double[] dArr = this.m_aAssetInfo;
        dArr[0] = 1.0d;
        dArr[1] = GetDurationS();
        this.m_aAssetInfo[2] = GetWidth();
        this.m_aAssetInfo[3] = GetHeight();
        this.m_aAssetInfo[4] = GetSourceVideoFrameRate();
        this.m_aAssetInfo[5] = GetNumberVideoTracks();
        this.m_aAssetInfo[6] = GetNumberAudioTracks();
        this.m_aAssetInfo[7] = GetNumberTextTracks();
        AVPLog.Debug("GetAssetInfo: duration = " + this.m_aAssetInfo[1] + " | width = " + this.m_aAssetInfo[2] + " | height = " + this.m_aAssetInfo[3] + " | frameRate = " + this.m_aAssetInfo[4] + " | videoTrackCount = " + this.m_aAssetInfo[5] + " | audioTrackCount = " + this.m_aAssetInfo[6] + " | textTrackCount = " + this.m_aAssetInfo[7], new Object[0]);
        return this.m_aAssetInfo;
    }

    public abstract int GetAudioBufferedSampleCount();

    public float GetAudioPan() {
        return this.m_AudioPan;
    }

    public Object[] GetAudioTrackInfoNew(int i) {
        if (i > -1) {
            TrackInfoForReturn[] trackInfoForReturnArr = this.m_aAudioTrackInfo;
            if (i < trackInfoForReturnArr.length) {
                return trackInfoForReturnArr[i].m_aObjects;
            }
        }
        return null;
    }

    public boolean GetAudioTracksDirty() {
        return this.m_bAudioTracksDirty;
    }

    public double[] GetBufferedTimeRanges() {
        return this.m_aCachedBufferedTimeRangesResult;
    }

    public abstract float GetBufferingProgressPercent();

    public abstract double[] GetCachedMediaStatus(String str);

    public abstract double GetCurrentAbsoluteTimestamp();

    public int GetCurrentAudioTrackBitrate() {
        return this.m_iSourceAudioBitrate;
    }

    public String GetCurrentAudioTrackId() {
        return this.m_SourceAudioId;
    }

    public int GetCurrentAudioTrackIndex() {
        return this.m_iCurrentAudioTrackIndex;
    }

    public int GetCurrentAudioTrackNumChannels() {
        return this.m_iCurrentAudioTrack_NumChannels;
    }

    public double[] GetCurrentStateValues() {
        return this.m_aCurrentStateValues;
    }

    public String GetCurrentTextCue() {
        return this.m_CachedTextCue;
    }

    public int GetCurrentTextTrackIndex() {
        return this.m_iCurrentTextTrackIndex;
    }

    public abstract double GetCurrentTimeS();

    public int GetCurrentVideoTrackBitrate() {
        return this.m_iSourceVideoBitrate;
    }

    public String GetCurrentVideoTrackId() {
        return this.m_SourceVideoId;
    }

    public int GetCurrentVideoTrackIndex() {
        return this.m_iCurrentVideoTrackIndex;
    }

    public int GetCurrentVideoTrackStereoMode() {
        return this.m_iSourceVideoStereoMode;
    }

    public float GetDisplayRate() {
        return this.m_DisplayRate_FrameRate;
    }

    public double GetDurationS() {
        if (this.m_bIsLive) {
            return Double.POSITIVE_INFINITY;
        }
        return this.m_DurationMs * 0.001d;
    }

    public long GetEstimatedBandwidthUsed() {
        return 0L;
    }

    public int GetFrameCount() {
        return this.m_FrameCount;
    }

    public int GetHeight() {
        return this.m_Height;
    }

    public int GetLastErrorCode() {
        int i = this.m_iLastError;
        this.m_iLastError = 0;
        return i;
    }

    public int GetNumberAudioTracks() {
        return this.m_iNumberAudioTracks;
    }

    public int GetNumberTextTracks() {
        return this.m_iNumberTextTracks;
    }

    public int GetNumberVideoTracks() {
        return this.m_iNumberVideoTracks;
    }

    public float GetPlaybackRate() {
        return this.m_fPlaybackRate;
    }

    public int GetPlayerIndex() {
        return this.m_iPlayerIndex;
    }

    public double[] GetSeekableTimeRanges() {
        return this.m_aCachedSeekableTimeRangesResult;
    }

    public float GetSourceVideoFrameRate() {
        return this.m_fSourceVideoFrameRate;
    }

    public Map<String, String> GetStringAsMap(String str, String str2) {
        AVPLog.Debug("GetStringAsMap CALLED", new Object[0]);
        HashMap map = null;
        if (this.m_bUltraBuild) {
            if (str != null && !str.isEmpty()) {
                map = new HashMap();
                for (String str3 : str.split("[\\r\\n]+")) {
                    String[] strArrSplit = str3.split(":", 2);
                    map.put(strArrSplit[0], strArrSplit.length == 1 ? "" : strArrSplit[1]);
                }
            }
            if (str2 != null && !str2.isEmpty()) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put("Authorization", str2);
            }
            if (map != null) {
                AVPLog.Debug("GetStringAsMap : pairsMap = " + map.toString(), new Object[0]);
            }
        }
        return map;
    }

    public boolean GetTextCueDirty() {
        return this.m_bTextCuesDirty;
    }

    public Object[] GetTextTrackInfoNew(int i) {
        if (i > -1) {
            TrackInfoForReturn[] trackInfoForReturnArr = this.m_aTextTrackInfo;
            if (i < trackInfoForReturnArr.length) {
                return trackInfoForReturnArr[i].m_aObjects;
            }
        }
        return null;
    }

    public boolean GetTextTracksDirty() {
        return this.m_bTextTracksDirty;
    }

    public long GetTextureTimeStamp() {
        return this.m_TextureTimeStamp / 100;
    }

    public int GetVideoDimensions() {
        return this.m_newResolution.get();
    }

    public Object[] GetVideoTrackInfoNew(int i) {
        if (i > -1) {
            TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
            if (i < trackInfoForReturnArr.length) {
                return trackInfoForReturnArr[i].m_aObjects;
            }
        }
        return null;
    }

    public boolean GetVideoTracksDirty() {
        return this.m_bVideoTracksDirty;
    }

    public float GetVolume() {
        return this.m_AudioVolume;
    }

    public int GetWidth() {
        return this.m_Width;
    }

    public abstract float[] GrabAudio(int i, int i2);

    public boolean HasAudio() {
        return this.m_bSourceHasAudio;
    }

    public boolean HasMetaData() {
        return GetDurationS() > 0.0d && ((this.m_bSourceHasVideo && GetWidth() > 0 && GetHeight() > 0) || this.m_bSourceHasAudio);
    }

    public boolean HasSubtitles() {
        return this.m_bSourceHasSubtitles;
    }

    public boolean HasTimedText() {
        return this.m_bSourceHasTimedText;
    }

    public boolean HasVideo() {
        return this.m_bSourceHasVideo;
    }

    public boolean Initialise(Context context, boolean z, int i, int i2, int i3, int i4, boolean z2, int i5, int i6, int i7, int i8, double d, float f, float f2, boolean z3) {
        AVPLog.Debug("iMinBufferMs = " + i5 + " | iMaxBufferMs = " + i6 + " | iBufferForPlaybackMs = " + i7 + " | iBufferForPlaybackAfterRebufferMs = " + i8, new Object[0]);
        this.m_Context = context;
        SetPlayerOptions(this.m_bShowPosterFrame);
        return InitialisePlayer(z, i, i2, i3, i4, z2, i5, i6, i7, i8, d, f, f2, z3);
    }

    public abstract boolean InitialisePlayer(boolean z, int i, int i2, int i3, int i4, boolean z2, int i5, int i6, int i7, int i8, double d, float f, float f2, boolean z3);

    public abstract void InternalUpdateAudioTrackInfoNew(int i);

    public abstract void InternalUpdateTextTrackInfoNew(int i);

    public abstract void InternalUpdateVideoTrackInfoNew(int i);

    public boolean IsBuffering() {
        return this.m_bIsBuffering;
    }

    public boolean IsExpectingNewVideoFrame() {
        int iFloor;
        if (HasVideo() && !IsFinished() && !IsPaused() && IsPlaying() && GetPlaybackRate() != 0.0f) {
            float fGetSourceVideoFrameRate = GetSourceVideoFrameRate();
            if (fGetSourceVideoFrameRate > 0.0f) {
                double dGetDurationS = GetDurationS();
                Math.max(0.0d, dGetDurationS);
                iFloor = (int) Math.floor(Math.max(0.0d, fGetSourceVideoFrameRate) * dGetDurationS);
            } else {
                iFloor = 0;
            }
            if (Manager.GetTextureFrameCount(this.m_iPlayerIndex) <= 0 || iFloor != 1) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean IsFinished();

    public boolean IsLooping() {
        return this.m_bLooping;
    }

    public abstract boolean IsMediaCachingSupported();

    public boolean IsMuted() {
        return this.m_AudioMuted;
    }

    public abstract boolean IsPaused();

    public abstract boolean IsPlaying();

    public abstract boolean IsSeeking();

    public void MuteAudio(boolean z) {
        this.m_AudioMuted = z;
        RemoveDuplicateCommand(VideoCommand_AudioVolumes);
        AddVideoCommandInt(VideoCommand_AudioVolumes, 0);
    }

    public boolean OpenVideoFromFile(String str, String str2) {
        synchronized (this.m_OpenCloseCommandQueue) {
            AVPLog.Debug("OpenVideoFromFile: filePath = " + str + " | forcedFileFormat = " + this.m_iSetting_ForcedFileFormat + " | audioSubsystem = " + this.m_iSetting_AudioSubsystem + " | audio360Channels = " + this.m_iSetting_Audio360ChannelIndex + " | audio360LatencyMS = " + this.m_iSetting_Audio360LatencyMS + " | preferSoftwareDecoder = " + this.m_bSetting_PreferSoftwareDecoder + " | forceRtpTCP = " + this.m_bSetting_ForceRtpTCP + " | forceEnableMediaCodecAsynchronousQueueing = " + this.m_bSetting_ForceEnableMediaCodecAsynchronousQueueing, new Object[0]);
            OpenCloseCommand openCloseCommand = new OpenCloseCommand(Command_Open);
            openCloseCommand._FilePath = str;
            openCloseCommand._FileOffset = this.m_iFileOffset;
            openCloseCommand._Header = str2;
            openCloseCommand._ForcedFileFormat = this.m_iSetting_ForcedFileFormat;
            openCloseCommand._AudioSubsystem = this.m_iSetting_AudioSubsystem;
            openCloseCommand._Audio360Channels = this.m_iSetting_Audio360ChannelIndex;
            openCloseCommand._Audio360LatencyMS = this.m_iSetting_Audio360LatencyMS;
            openCloseCommand._PreferSoftwareDecoder = this.m_bSetting_PreferSoftwareDecoder;
            openCloseCommand._ForceRtpTCP = this.m_bSetting_ForceRtpTCP;
            openCloseCommand._ForceEnableMediaCodecAsynchronousQueueing = this.m_bSetting_ForceEnableMediaCodecAsynchronousQueueing;
            this.m_OpenCloseCommandQueue.add(openCloseCommand);
        }
        return true;
    }

    public abstract boolean OpenVideoFromFileInternal(String str, long j, String str2, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3);

    public void Pause() {
        RemoveDuplicateCommand(VideoCommand_Stop);
        RemoveDuplicateCommand(VideoCommand_Play);
        RemoveDuplicateCommand(VideoCommand_Pause);
        AddVideoCommandInt(VideoCommand_Pause, 0);
    }

    public abstract void PauseDownloadOfMediaToCache(String str);

    public void Play() {
        RemoveDuplicateCommand(VideoCommand_Stop);
        RemoveDuplicateCommand(VideoCommand_Play);
        RemoveDuplicateCommand(VideoCommand_Pause);
        AddVideoCommandInt(VideoCommand_Play, 0);
        AVPLog.Debug("Adding VideoCommand_Play to the command queue", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void PlayerRenderUpdate() {
        ?? r0;
        UpdateOpenCloseCommandQueue();
        boolean zCanPlay = CanPlay();
        boolean z = zCanPlay;
        if (IsPlaying()) {
            z = (zCanPlay ? 1 : 0) | 2;
        }
        boolean z2 = z;
        if (IsPaused()) {
            z2 = (z ? 1 : 0) | 4;
        }
        boolean z3 = z2;
        if (IsFinished()) {
            z3 = (z2 ? 1 : 0) | '\b';
        }
        boolean z4 = z3;
        if (IsSeeking()) {
            z4 = (z3 ? 1 : 0) | 16;
        }
        boolean z5 = z4;
        if (IsBuffering()) {
            z5 = (z4 ? 1 : 0) | ' ';
        }
        boolean z6 = z5;
        if (this.m_bFinishedSeeking) {
            ?? r02 = (z5 ? 1 : 0) | 512;
            this.m_bFinishedSeeking = false;
            z6 = r02;
        }
        boolean z7 = z6;
        if (this.m_iLastError != 0) {
            z7 = (z6 ? 1 : 0) | Ascii.MIN;
        }
        if (GetVideoTracksDirty() || GetAudioTracksDirty()) {
            int i = (z7 ? 1 : 0) | 65536;
            this.m_bVideoTracksDirty = false;
            this.m_bAudioTracksDirty = false;
            this.m_bTextTracksDirty = false;
            r0 = i;
        } else {
            r0 = z7;
            if (GetTextTracksDirty()) {
            }
        }
        _GetSeekableTimeRanges();
        int i2 = 0;
        boolean z8 = false;
        while (true) {
            double[] dArr = this.m_aGetSeekableTimeRangesResult;
            if (i2 >= dArr.length) {
                break;
            }
            double d = dArr[i2];
            double[] dArr2 = this.m_aCachedSeekableTimeRangesResult;
            if (d != dArr2[i2]) {
                z8 = true;
            }
            dArr2[i2] = d;
            i2++;
            z8 = z8;
        }
        if (z8) {
            r0 = (r0 == true ? 1 : 0) | Ascii.MIN;
        }
        _GetBufferedTimeRanges();
        int i3 = 0;
        boolean z9 = false;
        while (true) {
            double[] dArr3 = this.m_aGetBufferedTimeRangesResult;
            if (i3 >= dArr3.length) {
                break;
            }
            double d2 = dArr3[i3];
            double[] dArr4 = this.m_aCachedBufferedTimeRangesResult;
            if (d2 != dArr4[i3]) {
                z9 = true;
            }
            dArr4[i3] = d2;
            i3++;
            z9 = z9;
        }
        if (z9) {
            r0 = (r0 == true ? 1 : 0) | Ascii.MIN;
        }
        String str_GetCurrentTextCue = _GetCurrentTextCue();
        int i4 = r0;
        if (str_GetCurrentTextCue.compareTo(this.m_CachedTextCue) != 0) {
            this.m_CachedTextCue = str_GetCurrentTextCue;
            i4 = (r0 == true ? 1 : 0) | 1048576;
        }
        int i5 = i4;
        if (HasVideo()) {
            i5 = (i4 == true ? 1 : 0) | 16777216;
        }
        int i6 = i5;
        if (HasAudio()) {
            i6 = (i5 == true ? 1 : 0) | Status_HasAudio;
        }
        int i7 = i6;
        if (HasTimedText()) {
            i7 = (i6 == true ? 1 : 0) | 67108864;
        }
        int i8 = i7;
        if (HasMetaData()) {
            i8 = (i7 == true ? 1 : 0) | 134217728;
        }
        double dGetCurrentAbsoluteTimestamp = GetCurrentAbsoluteTimestamp();
        if (dGetCurrentAbsoluteTimestamp != 0.0d) {
            dGetCurrentAbsoluteTimestamp -= Instant.parse("2001-01-01T00:00:00Z").toEpochMilli() * 0.001d;
        }
        double[] dArr5 = this.m_aCurrentStateValues;
        dArr5[0] = i8;
        dArr5[1] = GetCurrentTimeS();
        double[] dArr6 = this.m_aCurrentStateValues;
        dArr6[2] = dGetCurrentAbsoluteTimestamp;
        dArr6[3] = this.m_iCurrentVideoTrackIndex;
        dArr6[4] = this.m_iCurrentAudioTrackIndex;
        dArr6[5] = this.m_iCurrentTextTrackIndex;
        dArr6[6] = 2.0d;
        dArr6[7] = 2.0d;
        dArr6[8] = GetAudioBufferedSampleCount();
    }

    public void PlayerRendererSetup() {
    }

    public void RemoveDuplicateCommand(final int i) {
        this._mutex.lock();
        Queue<VideoCommand> queue = this.m_CommandQueue;
        if (queue != null) {
            queue.removeIf(new Predicate() { // from class: com.renderheads.AVPro.Video.Player_Base$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Player_Base.lambda$RemoveDuplicateCommand$0(i, (Player_Base.VideoCommand) obj);
                }
            });
        }
        this._mutex.unlock();
    }

    public abstract void RemoveMediaFromCache(String str);

    public boolean Render() {
        return true;
    }

    public boolean ResolutionHasChanged(int[] iArr) {
        int i = this.m_newResolution.get();
        boolean zCompareAndSet = this.m_resolutionChanged.compareAndSet(true, false);
        if (zCompareAndSet) {
            iArr[0] = 65535 & i;
            iArr[1] = i >>> 16;
        }
        return zCompareAndSet;
    }

    public abstract void ResumeDownloadOfMediaToCache(String str);

    public void Seek(double d) {
        RemoveDuplicateCommand(VideoCommand_Seek);
        RemoveDuplicateCommand(VideoCommand_SeekFast);
        RemoveDuplicateCommand(VideoCommand_SeekWithTolerances);
        AddVideoCommandLong(VideoCommand_Seek, (long) Math.floor(d * 1000.0d));
    }

    public void SeekFast(double d) {
        RemoveDuplicateCommand(VideoCommand_Seek);
        RemoveDuplicateCommand(VideoCommand_SeekFast);
        RemoveDuplicateCommand(VideoCommand_SeekWithTolerances);
        AddVideoCommandLong(VideoCommand_SeekFast, (long) Math.floor(d * 1000.0d));
    }

    public void SeekWithTolerances(double d, long j, long j2) {
        RemoveDuplicateCommand(VideoCommand_Seek);
        RemoveDuplicateCommand(VideoCommand_SeekFast);
        RemoveDuplicateCommand(VideoCommand_SeekWithTolerances);
        AddVideoCommandLongLongLong(VideoCommand_SeekWithTolerances, (long) Math.floor(d * 1000.0d), j, j2);
    }

    public void SetAudioPan(float f) {
        this.m_AudioPan = Math.max(Math.min(f, 1.0f), -1.0f);
        RemoveDuplicateCommand(VideoCommand_AudioVolumes);
        AddVideoCommandInt(VideoCommand_AudioVolumes, 0);
    }

    public void SetAudioTrack(int i) {
        RemoveDuplicateCommand(VideoCommand_SetAudioTrack);
        AddVideoCommandInt(VideoCommand_SetAudioTrack, i);
    }

    public abstract void SetFocusEnabled(boolean z);

    public abstract void SetFocusProps(float f, float f2);

    public abstract void SetFocusRotation(float f, float f2, float f3, float f4);

    public abstract void SetHeadRotation(float f, float f2, float f3, float f4);

    public void SetKeyServerAuthToken(String str) {
        this.m_KeyServerAuthToken = str;
    }

    public abstract void SetLooping(boolean z);

    public void SetOverrideDecryptionKey(byte[] bArr) {
        this.m_OverrideDecryptionKey = bArr != null ? Base64.encodeToString(bArr, 0) : null;
    }

    public void SetPlaybackRate(float f) {
        RemoveDuplicateCommand(VideoCommand_PlaybackRate);
        AddVideoCommandFloat(VideoCommand_PlaybackRate, f);
    }

    public void SetPlayerOptions(boolean z) {
        this.m_bShowPosterFrame = z;
    }

    public abstract void SetPlayerSurface(Surface surface);

    public abstract void SetPositionTrackingEnabled(boolean z);

    public abstract boolean SetPreferredVideoResolutionAndBitrate(int i, int i2, int i3);

    public void SetSetting_Audio360ChannelIndex(int i) {
        this.m_iSetting_Audio360ChannelIndex = i;
    }

    public void SetSetting_Audio360LatencyMS(int i) {
        this.m_iSetting_Audio360LatencyMS = i;
    }

    public void SetSetting_AudioSubsystem(int i) {
        this.m_iSetting_AudioSubsystem = i;
    }

    public void SetSetting_FileOffset(int i) {
        this.m_iFileOffset = i;
    }

    public void SetSetting_ForceEnableMediaCodecAsynchronousQueueing(boolean z) {
        this.m_bSetting_ForceEnableMediaCodecAsynchronousQueueing = z;
    }

    public void SetSetting_ForceRtpTCP(boolean z) {
        this.m_bSetting_ForceRtpTCP = z;
    }

    public void SetSetting_ForcedFileFormat(int i) {
        this.m_iSetting_ForcedFileFormat = i;
    }

    public void SetSetting_PreferSoftwareDecoder(boolean z) {
        this.m_bSetting_PreferSoftwareDecoder = z;
    }

    public void SetShowPosterFrame(boolean z) {
        this.m_bShowPosterFrame = z;
    }

    public void SetSurface(Surface surface) {
    }

    public void SetTextTrack(int i) {
        RemoveDuplicateCommand(VideoCommand_SetTextTrack);
        AddVideoCommandInt(VideoCommand_SetTextTrack, i);
    }

    public void SetVideoTrack(int i) {
        RemoveDuplicateCommand(VideoCommand_SetVideoTrack);
        AddVideoCommandInt(VideoCommand_SetVideoTrack, i);
    }

    public void SetVolume(float f) {
        this.m_AudioVolume = Math.max(Math.min(f, 1.0f), 0.0f);
        RemoveDuplicateCommand(VideoCommand_AudioVolumes);
        AddVideoCommandInt(VideoCommand_AudioVolumes, 0);
    }

    public boolean SignalResolutionChange(int i, int i2) {
        AVPLog.Debug("width: {0}, height: {1}", Integer.toString(i), Integer.toString(i2));
        int i3 = ((65535 & i2) << 16) | (i & 65535);
        boolean z = ((this.m_Width & 65535) | ((this.m_Height & 65535) << 16)) != i3;
        if (z) {
            AVPLog.Debug("Resolution has changed to: [{0}, {1}]", Integer.toString(i), Integer.toString(i2));
            SetPlayerSurface(Manager.CreateSurface(this.m_iPlayerIndex, i, i2));
            this.m_newResolution.set(i3);
            this.m_resolutionChanged.set(true);
            this.m_Width = i;
            this.m_Height = i2;
        }
        return z;
    }

    public boolean StartExtractFrame() {
        if (this.m_FrameArrivalThreadID == Thread.currentThread().getId()) {
            return false;
        }
        if (this.m_Extracting.get()) {
            return true;
        }
        this.m_Extracting.set(true);
        return true;
    }

    public void Stop() {
        RemoveDuplicateCommand(VideoCommand_Stop);
        RemoveDuplicateCommand(VideoCommand_Play);
        RemoveDuplicateCommand(VideoCommand_Pause);
        AddVideoCommandInt(VideoCommand_Stop, 0);
    }

    public void Update() {
        TrackInfoForReturn[] trackInfoForReturnArr;
        this.m_bTextCuesDirty = this.m_bTextCuesDirty_Internal.getAndSet(false);
        if (this.m_bVideoTracksDirty_Internal.getAndSet(false) && (trackInfoForReturnArr = this.m_aVideoTrackInfo) != null && trackInfoForReturnArr.length > 0) {
            ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_Base.2
                @Override // java.lang.Runnable
                public final void run() {
                    int i = 0;
                    while (true) {
                        Player_Base player_Base = Player_Base.this;
                        if (i >= player_Base.m_aVideoTrackInfo.length) {
                            player_Base.m_bVideoTracksDirty = true;
                            return;
                        } else {
                            player_Base.InternalUpdateVideoTrackInfoNew(i);
                            i++;
                        }
                    }
                }
            });
        }
        if (this.m_bAudioTracksDirty_Internal.getAndSet(false)) {
            TrackInfoForReturn[] trackInfoForReturnArr2 = this.m_aAudioTrackInfo;
            if (trackInfoForReturnArr2 == null || trackInfoForReturnArr2.length <= 0) {
                this.m_bAudioTracksDirty = true;
            } else {
                ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_Base.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = 0;
                        while (true) {
                            Player_Base player_Base = Player_Base.this;
                            if (i >= player_Base.m_aAudioTrackInfo.length) {
                                player_Base.m_bAudioTracksDirty = true;
                                return;
                            } else {
                                player_Base.InternalUpdateAudioTrackInfoNew(i);
                                i++;
                            }
                        }
                    }
                });
            }
        }
        if (this.m_bTextTracksDirty_Internal.getAndSet(false)) {
            TrackInfoForReturn[] trackInfoForReturnArr3 = this.m_aTextTrackInfo;
            if (trackInfoForReturnArr3 == null || trackInfoForReturnArr3.length <= 0) {
                this.m_bTextTracksDirty = true;
            } else {
                ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_Base.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = 0;
                        while (true) {
                            Player_Base player_Base = Player_Base.this;
                            if (i >= player_Base.m_aTextTrackInfo.length) {
                                player_Base.m_bTextTracksDirty = true;
                                return;
                            } else {
                                player_Base.InternalUpdateTextTrackInfoNew(i);
                                i++;
                            }
                        }
                    }
                });
            }
        }
        PlayerRenderUpdate();
        UpdateCommandQueue();
    }

    public abstract long UpdateAPITextureTimestampNS();

    public abstract void UpdateAudioVolumes();

    public abstract void UpdateLooping();

    public abstract void UpdateVideoMetadata();

    public void WaitForExtract() throws InterruptedException {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= this.m_ExtractWaitTimeout || !this.m_Extracting.get()) {
                break;
            }
            try {
                Thread.sleep(10L);
                i = i2;
            } catch (InterruptedException unused) {
            }
        }
        this.m_Extracting.set(false);
    }

    public void WaitForNewFrame() {
        int i = this.m_FrameCount;
        int i2 = this.m_iNumberFramesAvailable.get();
        int i3 = 0;
        while (i + i2 >= this.m_FrameCount) {
            int i4 = i3 + 1;
            if (i3 >= this.m_ExtractWaitTimeout) {
                break;
            }
            Manager.RenderPlayer(this.m_iPlayerIndex);
            try {
                Thread.sleep(10L);
                i3 = i4;
            } catch (InterruptedException unused) {
            }
        }
        this.m_Extracting.set(false);
    }

    public abstract double[] _GetBufferedTimeRanges();

    public abstract String _GetCurrentTextCue();

    public abstract double[] _GetSeekableTimeRanges();

    public boolean _OpenVideoFromFile(String str, long j, String str2, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        AVPLog.Debug("_OpenVideoFromFile: " + str, new Object[0]);
        _CloseVideo();
        this.m_VideoState = 1;
        this.m_iCurrentVideoTrackIndex = -1;
        this.m_iCurrentAudioTrackIndex = -1;
        this.m_iCurrentTextTrackIndex = -1;
        this.m_iCurrentAudioTrack_NumChannels = 0;
        this.m_iDefaultAudioTrackIndex = -1;
        this.m_iDefaultVideoTrackIndex = -1;
        this.m_iDefaultTextTrackIndex = -1;
        this.m_bSourceHasVideo = false;
        this.m_bSourceHasAudio = false;
        this.m_iNumberAudioTracks = 0;
        this.m_iNumberVideoTracks = 0;
        this.m_bVideoTracksDirty = false;
        this.m_bVideoTracksDirty_Internal.set(false);
        this.m_bAudioTracksDirty = false;
        this.m_bAudioTracksDirty_Internal.set(false);
        this.m_iNumberTextTracks = 0;
        this.m_bTextCuesDirty = false;
        this.m_bTextCuesDirty_Internal.set(false);
        this.m_bTextTracksDirty = false;
        this.m_bTextTracksDirty_Internal.set(false);
        this.m_bSourceHasTimedText = false;
        this.m_bSourceHasSubtitles = false;
        this.m_fSourceVideoFrameRate = 0.0f;
        this.m_DurationMs = 0L;
        this.m_FrameCount = 0;
        this.m_bIsStream = false;
        this.m_bIsLive = false;
        this.m_bIsBuffering = false;
        this.m_bIsSeeking = false;
        this.m_bFinishedSeeking = false;
        this.m_fBufferingProgressPercent = 0.0f;
        this.m_iStallDetectionFrame = 0;
        this.m_StallDetectionTimer = Stopwatch.createUnstarted();
        boolean zOpenVideoFromFileInternal = OpenVideoFromFileInternal(str, j, str2, i, i2, i3, i4, z, z2, z3);
        if (!zOpenVideoFromFileInternal) {
            this.m_VideoState = -1;
        }
        AVPLog.Debug("_OpenVideoFromFile : OpenVideoFromFileInternal returned " + zOpenVideoFromFileInternal, new Object[0]);
        return zOpenVideoFromFileInternal;
    }

    public abstract boolean _SetAudioTrack(int i);

    public abstract boolean _SetTextTrack(int i);

    public abstract boolean _SetVideoTrack(int i);

    public abstract void _pause();

    public abstract void _play();

    public abstract void _seek(long j);

    public abstract void _seekFast(long j);

    public abstract void _seekWithTolerances(long j, long j2, long j3);

    public abstract void _setPlaybackRate(float f);

    public abstract void _stop();

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            this.m_FrameArrivalThreadID = Thread.currentThread().getId();
            this.m_iNumberFramesAvailable.incrementAndGet();
        }
    }
}
