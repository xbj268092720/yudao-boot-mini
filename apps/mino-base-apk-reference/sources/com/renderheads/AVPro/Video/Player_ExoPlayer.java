package com.renderheads.AVPro.Video;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import androidx.media3.common.C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.StreamKey;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.database.StandaloneDatabaseProvider;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSourceFactory;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.cache.NoOpCacheEvictor;
import androidx.media3.datasource.cache.SimpleCache;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.dash.offline.DashDownloader$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.drm.MediaDrmCallback;
import androidx.media3.exoplayer.hls.DefaultHlsExtractorFactory;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.offline.Download;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.offline.DownloadIndex;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.exoplayer.util.EventLogger;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.GeobFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.metadata.id3.UrlLinkFrame;
import com.alipay.sdk.app.OpenAuthTask;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import com.renderheads.AVPro.Video.LimitedAdaptiveTrackSelection;
import com.renderheads.AVPro.Video.Player_Base;
import com.twobigears.audio360.AudioEngine;
import com.twobigears.audio360.ChannelMap;
import com.twobigears.audio360.EngineInitSettings;
import com.twobigears.audio360.SpatDecoderQueue;
import com.twobigears.audio360.TBQuat;
import com.twobigears.audio360.TBVector;
import com.twobigears.audio360exo2.Audio360Sink;
import io.rong.common.LibStorageUtils;
import io.rong.imlib.navigation.NavigationConstant;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class Player_ExoPlayer extends Player_Base implements Player.Listener, MediaSourceEventListener, MediaDrmCallback, VideoFrameMetadataListener, AudioInfoListener, DownloadManager.Listener, VideoRendererEventListener, AnalyticsListener {
    private static ChannelMap[] m_ChannelMap;
    private static StandaloneDatabaseProvider s_DatabaseProvider;
    private static DownloadManager s_DownloadManager;
    private static DefaultHttpDataSource.Factory s_HttpDataSourceFactory_ForDownload;
    private static SimpleCache s_SimpleCache;
    private static int s_iCacheReferenceCount;
    private final int Caching_Cached;
    private final int Caching_Caching;
    private final int Caching_Failed;
    private final int Caching_NotCached;
    private final int Caching_Paused;
    private final int Caching_StoppedState_NotStopped;
    private final int Caching_StoppedState_Paused;
    private final int Caching_StoppedState_Stopped;
    private final int TIMELINE_CHANGE_REASON_PLAYLIST_CHANGED;
    private final int TIMELINE_CHANGE_REASON_SOURCE_UPDATE;
    private AudioEngine m_AudioEngine;
    private int m_AudioSubsystem;
    private DefaultBandwidthMeter m_BandwidthMeter;
    private AVProDrmSessionManagerProvider m_DrmSessionManagerProvider;
    private EventLogger m_EventLogger;
    private ExoPlayer m_ExoPlayer;
    private int m_ForcedFileFormat;
    private long m_LastAbsoluteTime;
    private long m_LastPresentationTimeNS;
    private LimitedAdaptiveTrackSelection.Factory m_LimitedAdaptiveTrackSelectionFactory;
    private LoadControl m_LoadControl;
    private Handler m_MainHandler;
    private MediaSource m_MediaSource;
    RenderersFactory_CustomDefault m_RenderersFactory;
    private AudioSink m_Sink;
    private SpatDecoderQueue m_Spat;
    private List<Cue> m_TextCues;
    private final Object m_TextCues_LOCK;
    private TrackSelectionOverride m_TrackSelectionOverride;
    private DefaultTrackSelector m_TrackSelector;
    private String m_UserAgent;
    private LimitedAdaptiveTrackSelection.VideoStreamLimiter m_VideoStreamLimiter;
    private Format m_Video_Format;
    private AtomicBoolean m_bCreatedExoPlayer;
    private AtomicBoolean m_bCreatingExoPlayer;
    private boolean m_bDebugLogStateChange;
    private boolean m_bFocusEnabled;
    private boolean m_bIsPlaying;
    private boolean m_bPositionTrackingEnabled;
    private boolean m_bPreferSoftwareDecoder;
    private int m_iAudio360ChannelIndex;
    private int m_iBufferForPlaybackAfterRebufferMs;
    private int m_iBufferForPlaybackMs;
    private int m_iMaxBufferMs;
    private int m_iMaxCacheFileSize;
    private int m_iMaxCacheSize;
    private int m_iMaxHeight;
    private int m_iMaxWidth;
    private int m_iMinBufferMs;
    private int m_iPeakBitrateBps;
    private int m_iUnityAudioSampleRate;

    public Player_ExoPlayer(int i, Random random, boolean z) {
        super(i, random, z);
        this.m_VideoStreamLimiter = new LimitedAdaptiveTrackSelection.VideoStreamLimiter();
        this.m_bCreatingExoPlayer = new AtomicBoolean(false);
        this.m_bCreatedExoPlayer = new AtomicBoolean(false);
        this.m_DrmSessionManagerProvider = new AVProDrmSessionManagerProvider();
        this.m_AudioSubsystem = 0;
        this.m_bFocusEnabled = false;
        this.m_bPositionTrackingEnabled = false;
        this.m_bDebugLogStateChange = true;
        this.m_TextCues_LOCK = new Object();
        this.m_TextCues = null;
        this.m_LastPresentationTimeNS = 0L;
        this.m_iMinBufferMs = 50000;
        this.m_iMaxBufferMs = 50000;
        this.m_iBufferForPlaybackMs = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
        this.m_iBufferForPlaybackAfterRebufferMs = 5000;
        this.Caching_NotCached = 0;
        this.Caching_Caching = 1;
        this.Caching_Cached = 2;
        this.Caching_Failed = 3;
        this.Caching_Paused = 4;
        this.Caching_StoppedState_NotStopped = 0;
        this.Caching_StoppedState_Stopped = 1;
        this.Caching_StoppedState_Paused = 2;
        this.TIMELINE_CHANGE_REASON_PLAYLIST_CHANGED = 0;
        this.TIMELINE_CHANGE_REASON_SOURCE_UPDATE = 1;
        this.m_Video_Format = null;
        if (m_ChannelMap == null) {
            initChannelMap();
        }
    }

    private DataSource.Factory BuildDataSourceFactory(boolean z, boolean z2, boolean z3, Map<String, String> map) {
        AVPLog.Debug("BuildDataSourceFactory called | bIsHttp = " + z + " | useCache = " + z2 + " | httpHeaderMap = " + map, new Object[0]);
        DataSource.Factory factoryBuildHttpDataSourceFactory = z ? BuildHttpDataSourceFactory(z3, map) : new DefaultDataSourceFactory(this.m_Context, this.m_UserAgent);
        DefaultBandwidthMeter defaultBandwidthMeter = null;
        if (z2 && z) {
            DownloadManager downloadManager = s_DownloadManager;
            if (downloadManager != null) {
                downloadManager.addListener(this);
            }
            return new CacheDataSourceFactory(this.m_Context, s_SimpleCache, this.m_iMaxCacheFileSize, (z3 && z) ? this.m_BandwidthMeter : null, factoryBuildHttpDataSourceFactory);
        }
        Context context = this.m_Context;
        if (z3 && z) {
            defaultBandwidthMeter = this.m_BandwidthMeter;
        }
        return new DefaultDataSourceFactory(context, defaultBandwidthMeter, factoryBuildHttpDataSourceFactory);
    }

    private DataSource.Factory BuildHttpDataSourceFactory(boolean z, Map<String, String> map) {
        DefaultHttpDataSource.Factory transferListener = new DefaultHttpDataSource.Factory().setUserAgent(this.m_UserAgent).setAllowCrossProtocolRedirects(true).setTransferListener(z ? this.m_BandwidthMeter : null);
        if (this.m_bUltraBuild && map != null && !map.isEmpty()) {
            AVPLog.Debug("BuildHttpDataSourceFactory : httpHeaderMap = " + map.toString(), new Object[0]);
            transferListener.setDefaultRequestProperties(map);
            String str = map.get("User-Agent");
            if (str != null && !str.isEmpty()) {
                transferListener.setUserAgent(str);
            }
        }
        return transferListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0252 A[PHI: r1 r3 r12
  0x0252: PHI (r1v35 com.renderheads.AVPro.Video.AVProDrmSessionManagerProvider) = 
  (r1v33 com.renderheads.AVPro.Video.AVProDrmSessionManagerProvider)
  (r1v39 com.renderheads.AVPro.Video.AVProDrmSessionManagerProvider)
 binds: [B:77:0x0250, B:71:0x020f] A[DONT_GENERATE, DONT_INLINE]
  0x0252: PHI (r3v22 androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory) = 
  (r3v21 androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory)
  (r3v26 androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory)
 binds: [B:77:0x0250, B:71:0x020f] A[DONT_GENERATE, DONT_INLINE]
  0x0252: PHI (r12v4 android.net.Uri) = (r12v2 android.net.Uri), (r12v6 android.net.Uri) binds: [B:77:0x0250, B:71:0x020f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private MediaSource BuildMediaSource(String str, long j, String str2, boolean z, List<StreamKey> list, boolean z2) throws IOException {
        MediaSource mediaSourceCreateMediaSource;
        String str3;
        ProgressiveMediaSource.Factory factory;
        AVProDrmSessionManagerProvider aVProDrmSessionManagerProvider;
        MediaSource mediaSourceCreateMediaSource2;
        int iLastIndexOf;
        AVPLog.Debug("filePath: {0}", str);
        Uri uri = Uri.parse(str);
        int iInferContentType = Util.inferContentType(uri);
        int i = this.m_ForcedFileFormat;
        if (i == 1) {
            iInferContentType = 2;
        } else if (i == 2) {
            iInferContentType = 0;
        } else if (i == 3) {
            iInferContentType = 1;
        }
        String lowerCase = str.toLowerCase();
        AVPLog.Debug("BuildMediaSource: type = " + iInferContentType, new Object[0]);
        if (iInferContentType != 4) {
            mediaSourceCreateMediaSource = null;
        } else if (lowerCase.startsWith("rtmp://") || lowerCase.startsWith("rtsp://")) {
            AVPLog.Info("Video Loading: RTSP/RTMP", new Object[0]);
            if (z2) {
                mediaSourceCreateMediaSource2 = new RtspMediaSource.Factory().setForceUseRtpTcp(z2).createMediaSource(MediaItem.fromUri(uri));
            } else {
                ProgressiveMediaSource.Factory factory2 = new ProgressiveMediaSource.Factory(BuildDataSourceFactory(true, false, false, GetStringAsMap(str2, this.m_KeyServerAuthToken)), new DefaultExtractorsFactory());
                AVProDrmSessionManagerProvider aVProDrmSessionManagerProvider2 = this.m_DrmSessionManagerProvider;
                if (aVProDrmSessionManagerProvider2 != null) {
                    factory2.setDrmSessionManagerProvider((DrmSessionManagerProvider) aVProDrmSessionManagerProvider2);
                }
                mediaSourceCreateMediaSource2 = factory2.createMediaSource(MediaItem.fromUri(uri));
            }
            mediaSourceCreateMediaSource = mediaSourceCreateMediaSource2;
            this.m_bIsStream = true;
        } else if (lowerCase.startsWith("jar:") || lowerCase.contains(".zip!") || lowerCase.contains(".obb!")) {
            try {
                iLastIndexOf = str.lastIndexOf("/assets/");
            } catch (Exception unused) {
            }
            if (iLastIndexOf != -1) {
                String strSubstring = str.substring(iLastIndexOf + 8);
                AVPLog.Debug("strippedLowerFilepath = " + strSubstring, new Object[0]);
                AssetFileDescriptor assetFileDescriptorOpenFd = this.m_Context.getAssets().openFd(strSubstring);
                if (assetFileDescriptorOpenFd != null) {
                    assetFileDescriptorOpenFd.close();
                    Uri uri2 = Uri.parse("assets:///" + strSubstring);
                    AVPLog.Debug("uri = " + uri2 + " | fileOffset = " + j, new Object[0]);
                    DefaultExtractorsFactory defaultExtractorsFactory = new DefaultExtractorsFactory();
                    defaultExtractorsFactory.setMp4ExtractorFlags(16);
                    AVPLog.Info("Video Loading: jar|zip|obb", new Object[0]);
                    mediaSourceCreateMediaSource = new ProgressiveMediaSource.Factory(new DataSourceFactory_Asset(j, this.m_Context), defaultExtractorsFactory).setDrmSessionManagerProvider((DrmSessionManagerProvider) this.m_DrmSessionManagerProvider).createMediaSource(MediaItem.fromUri(uri2));
                } else {
                    mediaSourceCreateMediaSource = null;
                }
                if (mediaSourceCreateMediaSource == null) {
                    DefaultExtractorsFactory defaultExtractorsFactory2 = new DefaultExtractorsFactory();
                    defaultExtractorsFactory2.setMp4ExtractorFlags(16);
                    AVPLog.Info("Video Loading: jar|zip|obb from failed asset section", new Object[0]);
                    mediaSourceCreateMediaSource = new ProgressiveMediaSource.Factory(new DataSourceFactory_Jar(str, j), defaultExtractorsFactory2).setDrmSessionManagerProvider((DrmSessionManagerProvider) this.m_DrmSessionManagerProvider).createMediaSource(MediaItem.fromUri(uri));
                }
            }
        }
        if (mediaSourceCreateMediaSource != null) {
            return mediaSourceCreateMediaSource;
        }
        boolean z3 = lowerCase.startsWith("http://") || lowerCase.startsWith("https://");
        this.m_bIsStream = z3;
        if (iInferContentType == 0) {
            AVPLog.Debug("BuildMediaSource: CONTENT_TYPE_DASH path ", new Object[0]);
            MediaItem.Builder streamKeys = new MediaItem.Builder().setUri(uri).setMimeType(MimeTypes.APPLICATION_MPD).setStreamKeys(list);
            streamKeys.setSubtitleConfigurations(Arrays.asList(new MediaItem.SubtitleConfiguration.Builder(uri).build()));
            return new DashMediaSource.Factory(BuildDataSourceFactory(this.m_bIsStream, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken))).setDrmSessionManagerProvider((DrmSessionManagerProvider) this.m_DrmSessionManagerProvider).createMediaSource(streamKeys.build());
        }
        if (iInferContentType == 1) {
            AVPLog.Debug("BuildMediaSource: CONTENT_TYPE_SS path ", new Object[0]);
            MediaItem.Builder streamKeys2 = new MediaItem.Builder().setUri(uri).setMimeType(MimeTypes.APPLICATION_SS).setStreamKeys(list);
            streamKeys2.setSubtitleConfigurations(Arrays.asList(new MediaItem.SubtitleConfiguration.Builder(uri).build()));
            return new SsMediaSource.Factory(BuildDataSourceFactory(this.m_bIsStream, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken))).setDrmSessionManagerProvider((DrmSessionManagerProvider) this.m_DrmSessionManagerProvider).createMediaSource(streamKeys2.build());
        }
        if (iInferContentType == 2) {
            AVPLog.Debug("BuildMediaSource: CONTENT_TYPE_HLS path ", new Object[0]);
            MediaItem.Builder streamKeys3 = new MediaItem.Builder().setUri(uri).setMimeType(MimeTypes.APPLICATION_M3U8).setStreamKeys(list);
            streamKeys3.setSubtitleConfigurations(Arrays.asList(new MediaItem.SubtitleConfiguration.Builder(uri).build()));
            MediaItem mediaItemBuild = streamKeys3.build();
            HlsMediaSource.Factory drmSessionManagerProvider = new HlsMediaSource.Factory(BuildDataSourceFactory(this.m_bIsStream, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken))).setExtractorFactory(new DefaultHlsExtractorFactory(0, false)).setDrmSessionManagerProvider((DrmSessionManagerProvider) this.m_DrmSessionManagerProvider);
            if (this.m_bUltraBuild && (str3 = this.m_OverrideDecryptionKey) != null && !str3.isEmpty()) {
                drmSessionManagerProvider.setPlaylistParserFactory(new AESHlsPlaylistParserFactory(this.m_OverrideDecryptionKey));
            }
            return drmSessionManagerProvider.createMediaSource(mediaItemBuild);
        }
        if (iInferContentType == 3) {
            if (z2) {
                return new RtspMediaSource.Factory().setForceUseRtpTcp(z2).createMediaSource(MediaItem.fromUri(uri));
            }
            DefaultMediaSourceFactory defaultMediaSourceFactory = new DefaultMediaSourceFactory(BuildDataSourceFactory(z3, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken)));
            AVProDrmSessionManagerProvider aVProDrmSessionManagerProvider3 = this.m_DrmSessionManagerProvider;
            if (aVProDrmSessionManagerProvider3 != null) {
                defaultMediaSourceFactory.setDrmSessionManagerProvider((DrmSessionManagerProvider) aVProDrmSessionManagerProvider3);
            }
            return defaultMediaSourceFactory.createMediaSource(MediaItem.fromUri(uri));
        }
        if (iInferContentType != 4) {
            throw new IllegalStateException("Unsupported type: " + iInferContentType);
        }
        AVPLog.Debug("BuildMediaSource: CONTENT_TYPE_OTHER path ", new Object[0]);
        String scheme = uri.getScheme();
        AVPLog.Debug("scheme = " + scheme, new Object[0]);
        if (j <= 0 || !(TextUtils.isEmpty(scheme) || LibStorageUtils.FILE.equals(scheme))) {
            if (str.startsWith("file:/")) {
                uri = Uri.parse(uri.getPath());
            }
            DataSource.Factory factoryBuildDataSourceFactory = BuildDataSourceFactory(this.m_bIsStream, z, true, GetStringAsMap(str2, this.m_KeyServerAuthToken));
            DefaultExtractorsFactory defaultExtractorsFactory3 = new DefaultExtractorsFactory();
            defaultExtractorsFactory3.setMp4ExtractorFlags(16);
            Log.i("AVProVideo", "Video Loading: TYPE_OTHER : No file offset | uri = " + uri);
            factory = new ProgressiveMediaSource.Factory(factoryBuildDataSourceFactory, defaultExtractorsFactory3);
            aVProDrmSessionManagerProvider = this.m_DrmSessionManagerProvider;
            if (aVProDrmSessionManagerProvider != null) {
                factory.setDrmSessionManagerProvider((DrmSessionManagerProvider) aVProDrmSessionManagerProvider);
            }
        } else {
            AVPLog.Debug("Local file with offset", new Object[0]);
            if (str.startsWith("file:/")) {
                uri = Uri.parse(uri.getPath());
            }
            DataSourceFactory_File dataSourceFactory_File = new DataSourceFactory_File(j);
            DefaultExtractorsFactory defaultExtractorsFactory4 = new DefaultExtractorsFactory();
            defaultExtractorsFactory4.setMp4ExtractorFlags(16);
            Log.i("AVProVideo", "Video Loading: TYPE_OTHER : File offset : local file");
            factory = new ProgressiveMediaSource.Factory(dataSourceFactory_File, defaultExtractorsFactory4);
            aVProDrmSessionManagerProvider = this.m_DrmSessionManagerProvider;
            if (aVProDrmSessionManagerProvider != null) {
            }
        }
        return factory.createMediaSource(MediaItem.fromUri(uri));
    }

    private double[] CalculateBufferedTimeRangeForPeriod() {
        Timeline.Period period;
        double[] dArr = this.m_aGetBufferedTimeRangesResult;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            return dArr;
        }
        Timeline currentTimeline = exoPlayer.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return this.m_aGetBufferedTimeRangesResult;
        }
        int currentPeriodIndex = this.m_ExoPlayer.getCurrentPeriodIndex();
        long positionInWindowMs = (currentPeriodIndex <= -1 || currentPeriodIndex >= currentTimeline.getPeriodCount() || (period = currentTimeline.getPeriod(currentPeriodIndex, new Timeline.Period())) == null) ? 0L : period.getPositionInWindowMs();
        long contentPosition = this.m_bIsStream ? this.m_ExoPlayer.getContentPosition() : 0L;
        double[] dArr2 = this.m_aGetBufferedTimeRangesResult;
        dArr2[0] = (contentPosition - positionInWindowMs) * 0.001d;
        dArr2[1] = (this.m_ExoPlayer.getContentBufferedPosition() - contentPosition) * 0.001d;
        return this.m_aGetBufferedTimeRangesResult;
    }

    private double[] CalculateSeekableTimeRangeForPeriod() {
        Timeline.Period period;
        double[] dArr = this.m_aGetSeekableTimeRangesResult;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            return dArr;
        }
        Timeline currentTimeline = exoPlayer.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return this.m_aGetSeekableTimeRangesResult;
        }
        if (!currentTimeline.getWindow(this.m_ExoPlayer.getCurrentMediaItemIndex(), new Timeline.Window()).isSeekable) {
            return this.m_aGetSeekableTimeRangesResult;
        }
        int currentPeriodIndex = this.m_ExoPlayer.getCurrentPeriodIndex();
        long j = 0;
        if (currentPeriodIndex > -1 && currentPeriodIndex < currentTimeline.getPeriodCount() && (period = currentTimeline.getPeriod(currentPeriodIndex, new Timeline.Period())) != null) {
            j = -period.getPositionInWindowUs();
        }
        double[] dArr2 = this.m_aGetSeekableTimeRangesResult;
        dArr2[0] = j * 1.0E-6d;
        dArr2[1] = r2.durationUs * 1.0E-6d;
        return dArr2;
    }

    private void CancelAndRemoveDownload(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String path = Uri.parse(str).getPath();
        DownloadManager downloadManager = s_DownloadManager;
        if (downloadManager != null) {
            downloadManager.setStopReason(path, 1);
            s_DownloadManager.removeDownload(path);
        }
        SimpleCache simpleCache = s_SimpleCache;
        if (simpleCache != null) {
            simpleCache.removeResource(path);
        }
    }

    private boolean ClearTrackSelectionForRenderType(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int i, int i2) {
        if (mappedTrackInfo != null && i2 != -1) {
            for (int i3 = 0; i3 < mappedTrackInfo.getRendererCount(); i3++) {
                if (this.m_ExoPlayer.getRendererType(i3) == i) {
                    TrackGroupArray trackGroups = mappedTrackInfo.getTrackGroups(i3);
                    if (i2 < trackGroups.length) {
                        TrackGroup trackGroup = trackGroups.get(i2);
                        if (trackGroup == null) {
                            return true;
                        }
                        this.m_TrackSelectionOverride = null;
                        ExoPlayer exoPlayer = this.m_ExoPlayer;
                        exoPlayer.setTrackSelectionParameters(exoPlayer.getTrackSelectionParameters().buildUpon().clearOverride(trackGroup).build());
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0227  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CreateExoPlayer(int i, int i2, int i3, boolean z, boolean z2) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        AudioEngine audioEngine;
        if (this.m_bCreatedExoPlayer.get()) {
            return;
        }
        boolean z3 = this.m_ExoPlayer == null;
        int i9 = i;
        if (z3) {
            i4 = i9;
        } else {
            if (i9 == 3 && !this.m_bUltraBuild) {
                i9 = 0;
            }
            AVPLog.Debug("CreateExoPlayer: Previous audio subsystem = " + this.m_iAudioSubsystem + " | new audio subsystem = " + i9 + " | current 360 channels = " + this.m_iAudio360ChannelIndex + " | new 360 channels = " + i2, new Object[0]);
            if (this.m_iAudioSubsystem != i9 || this.m_iAudio360ChannelIndex != i2) {
                AVPLog.Debug("CreateExoPlayer: Forcing a re-create", new Object[0]);
                this.m_ExoPlayer.clearVideoSurface();
                this.m_ExoPlayer.removeAnalyticsListener(this.m_EventLogger);
                this.m_ExoPlayer.removeListener(this);
                this.m_ExoPlayer.setVideoFrameMetadataListener(null);
                this.m_ExoPlayer.stop();
                this.m_ExoPlayer.release();
                this.m_ExoPlayer = null;
                if (this.m_Sink != null) {
                    this.m_Sink = null;
                }
                if (i9 != 3 && (audioEngine = this.m_AudioEngine) != null) {
                    audioEngine.destroySpatDecoderQueue(this.m_Spat);
                    this.m_AudioEngine.delete();
                    this.m_Spat = null;
                    this.m_AudioEngine = null;
                    this.m_bPositionTrackingEnabled = false;
                    this.m_bFocusEnabled = false;
                }
                z3 = true;
            }
            i4 = i9;
            if (this.m_bPreferSoftwareDecoder != z) {
                z3 = true;
            }
        }
        if (!z3) {
            this.m_iAudioSubsystem = i4;
            this.m_iAudio360ChannelIndex = i2;
            this.m_bPreferSoftwareDecoder = z;
            return;
        }
        if (this.m_RenderersFactory == null || this.m_iAudioSubsystem != i4) {
            AVPLog.Debug("CreateExoPlayer: Making renderers factory : audioSubsystem = " + i4 + " | m_iUnityAudioSampleRate = " + this.m_iUnityAudioSampleRate + " | preferSoftwareDecoder = " + z, new Object[0]);
            i5 = i4;
            this.m_RenderersFactory = new RenderersFactory_CustomDefault(this.m_Context, 1, z, i4 == 1, this.m_iUnityAudioSampleRate, this.m_iPlayerIndex, this, this, z2);
        } else {
            i5 = i4;
        }
        RenderersFactory renderersFactory_Opus = this.m_RenderersFactory;
        if (this.m_bUltraBuild) {
            i6 = i5;
            if (i6 == 3) {
                if (this.m_AudioEngine == null) {
                    EngineInitSettings engineInitSettings = new EngineInitSettings();
                    engineInitSettings.getAudioSettings().setBufferSize(1024);
                    engineInitSettings.getAudioSettings().setSampleRate(48000.0f);
                    engineInitSettings.getMemorySettings().setSpatQueueSizePerChannel(8192);
                    AudioEngine audioEngineCreate = AudioEngine.create(engineInitSettings, this.m_Context);
                    this.m_AudioEngine = audioEngineCreate;
                    this.m_Spat = audioEngineCreate.createSpatDecoderQueue();
                    i8 = 0;
                    this.m_bPositionTrackingEnabled = false;
                    this.m_bFocusEnabled = false;
                } else {
                    i8 = 0;
                }
                try {
                    double outputLatencyMs = this.m_AudioEngine.getOutputLatencyMs();
                    double d = outputLatencyMs - i3;
                    this.m_Sink = new Audio360Sink(this.m_Spat, getChannelMap(i2), d);
                    Log.i("AVProVideo", "Facebook360 audio: Engine latency = " + (-outputLatencyMs) + " | Passed in latency = " + i3 + " | Final latency set = " + (-d));
                } catch (Exception unused) {
                    AVPLog.Debug("Failed to initialise Facebook360 audio sink", new Object[i8]);
                } catch (NoClassDefFoundError unused2) {
                    AVPLog.Error("Failed to initialise Facebook360 audio sink", new Object[i8]);
                }
                renderersFactory_Opus = new RenderersFactory_Opus(this.m_Sink, this.m_RenderersFactory);
                i7 = i8;
            }
            ExoPlayer.Builder bandwidthMeter = new ExoPlayer.Builder(this.m_Context, renderersFactory_Opus).setTrackSelector(this.m_TrackSelector).setLoadControl(this.m_LoadControl).setBandwidthMeter(this.m_BandwidthMeter);
            Clock clock = Clock.DEFAULT;
            this.m_ExoPlayer = bandwidthMeter.setAnalyticsCollector(new DefaultAnalyticsCollector(clock)).setClock(clock).build();
            AVPLog.Debug("CreateExoPlayer: Post make ExoPlayer object", new Object[i7]);
            if (this.m_ExoPlayer != null) {
                AVPLog.Info("CREATED new ExoPlayer object", new Object[i7]);
                this.m_DrmSessionManagerProvider.m_DrmSessionManager = buildDrmSessionManager(UUID.randomUUID(), Boolean.TRUE, "", "");
                this.m_ExoPlayer.addListener(this);
                this.m_ExoPlayer.addListener(this);
                this.m_ExoPlayer.setVideoFrameMetadataListener(this);
            }
            this.m_iAudioSubsystem = i6;
            this.m_iAudio360ChannelIndex = i2;
            this.m_bPreferSoftwareDecoder = z;
            if (this.m_ExoPlayer != null) {
                this.m_bCreatedExoPlayer.set(true);
            }
            this.m_bCreatingExoPlayer.set(i7);
        }
        i6 = i5;
        i7 = 0;
        ExoPlayer.Builder bandwidthMeter2 = new ExoPlayer.Builder(this.m_Context, renderersFactory_Opus).setTrackSelector(this.m_TrackSelector).setLoadControl(this.m_LoadControl).setBandwidthMeter(this.m_BandwidthMeter);
        Clock clock2 = Clock.DEFAULT;
        this.m_ExoPlayer = bandwidthMeter2.setAnalyticsCollector(new DefaultAnalyticsCollector(clock2)).setClock(clock2).build();
        AVPLog.Debug("CreateExoPlayer: Post make ExoPlayer object", new Object[i7]);
        if (this.m_ExoPlayer != null) {
        }
        this.m_iAudioSubsystem = i6;
        this.m_iAudio360ChannelIndex = i2;
        this.m_bPreferSoftwareDecoder = z;
        if (this.m_ExoPlayer != null) {
        }
        this.m_bCreatingExoPlayer.set(i7);
    }

    private void DoReadyStateSetup() {
        AtomicBoolean atomicBoolean;
        Format videoFormat = this.m_ExoPlayer.getVideoFormat();
        if (videoFormat == null) {
            videoFormat = this.m_Video_Format;
        }
        Format audioFormat = this.m_ExoPlayer.getAudioFormat();
        if (videoFormat != null) {
            this.m_bSourceHasVideo = true;
            float f = videoFormat.frameRate;
            this.m_fSourceVideoFrameRate = f;
            this.m_iSourceVideoBitrate = videoFormat.bitrate;
            this.m_SourceVideoId = videoFormat.id;
            if (f > 0.0f) {
                this.m_DisplayRate_FrameRate = f;
            }
            if (audioFormat != null) {
                this.m_bSourceHasAudio = true;
                this.m_iSourceAudioBitrate = audioFormat.bitrate;
                this.m_SourceAudioId = audioFormat.id;
            }
            this.m_DurationMs = this.m_ExoPlayer.getDuration();
            AVPLog.Debug("videoFormat.rotationDegrees = " + videoFormat.rotationDegrees, new Object[0]);
            int i = videoFormat.rotationDegrees;
            boolean z = i == 90 || i == 270;
            SignalResolutionChange(!z ? videoFormat.width : videoFormat.height, !z ? videoFormat.height : videoFormat.width);
            this.m_VideoState = this.m_ExoPlayer.getPlayWhenReady() ? 5 : 6;
            this.m_bVideo_AcceptCommands.set(true);
            atomicBoolean = this.m_bVideoTracksDirty_Internal;
        } else {
            if (audioFormat == null) {
                return;
            }
            float f2 = audioFormat.frameRate;
            this.m_fSourceVideoFrameRate = f2;
            this.m_DisplayRate_FrameRate = f2;
            this.m_iSourceAudioBitrate = audioFormat.bitrate;
            this.m_SourceAudioId = audioFormat.id;
            this.m_bSourceHasVideo = false;
            this.m_bSourceHasAudio = true;
            this.m_Width = 0;
            this.m_Height = 0;
            this.m_DurationMs = this.m_ExoPlayer.getDuration();
            this.m_VideoState = this.m_ExoPlayer.getPlayWhenReady() ? 5 : 6;
            atomicBoolean = this.m_bVideo_AcceptCommands;
        }
        atomicBoolean.set(true);
    }

    private Download GetDownloadForId(String str) {
        if (str != null) {
            try {
                DownloadManager downloadManager = s_DownloadManager;
                DownloadIndex downloadIndex = downloadManager != null ? downloadManager.getDownloadIndex() : null;
                if (downloadIndex != null) {
                    Download download = downloadIndex.getDownload(str);
                    if (download != null) {
                        return download;
                    }
                }
            } catch (IOException e) {
                Log.e("AVProVideo", "Failed to get download status for id: " + str + " with exception: " + e.getMessage());
            }
        }
        return null;
    }

    private static Map<String, String> GetJsonAsMap(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (Exception e) {
            throw new RuntimeException("Couldn't parse json:" + str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LogDownloadHelper(DownloadHelper downloadHelper, String str) {
        AVPLog.Debug("AddMediaToCache() : onPrepared called : starting download with id = " + str, new Object[0]);
        for (int i = 0; i < downloadHelper.getPeriodCount(); i++) {
            MappingTrackSelector.MappedTrackInfo mappedTrackInfo = downloadHelper.getMappedTrackInfo(i);
            for (int i2 = 0; i2 < mappedTrackInfo.getRendererCount(); i2++) {
                AVPLog.Debug("  Renderer:" + i2 + " [", new Object[0]);
                TrackGroupArray trackGroups = mappedTrackInfo.getTrackGroups(i2);
                for (int i3 = 0; i3 < trackGroups.length; i3++) {
                    TrackGroup trackGroup = trackGroups.get(i3);
                    AVPLog.Debug("    Group:" + i3 + ", adaptive_supported=" + PlayerEventListener.getAdaptiveSupportString(trackGroup.length, mappedTrackInfo.getAdaptiveSupport(i2, i3, false)) + " [", new Object[0]);
                    for (int i4 = 0; i4 < trackGroup.length; i4++) {
                        String formatSupportString = Util.getFormatSupportString(mappedTrackInfo.getTrackSupport(i2, i3, i4));
                        Format format = trackGroup.getFormat(i4);
                        StringBuilder sbAppend = new StringBuilder("      [] Track:").append(i4).append(", ").append(Format.toLogString(format)).append(", supported=").append(formatSupportString).append(", stereo_mode = ").append(format.stereoMode).append(", colorInfo = ");
                        ColorInfo colorInfo = format.colorInfo;
                        String string = "NOT AVAILABLE";
                        StringBuilder sbAppend2 = sbAppend.append(colorInfo != null ? colorInfo.toString() : "NOT AVAILABLE").append(", codecs = ");
                        String str2 = format.codecs;
                        if (str2 != null) {
                            string = str2.toString();
                        }
                        AVPLog.Debug(sbAppend2.append(string).toString(), new Object[0]);
                    }
                    AVPLog.Debug("    ]", new Object[0]);
                }
                AVPLog.Debug("  ]", new Object[0]);
            }
        }
    }

    private boolean SetTrackSelectionForRenderType(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int i, int i2) {
        boolean z;
        boolean z2;
        if (mappedTrackInfo != null && i2 != -1) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (int i4 = 0; i4 < mappedTrackInfo.getRendererCount(); i4++) {
                if (this.m_ExoPlayer.getRendererType(i4) == i) {
                    TrackGroupArray trackGroups = mappedTrackInfo.getTrackGroups(i4);
                    AVPLog.Debug("SetTrackSelectionForRenderType: iRenderType = " + i + " |  trackGroups.length = " + trackGroups.length, new Object[0]);
                    for (int i5 = 0; i5 < trackGroups.length; i5++) {
                        TrackGroup trackGroup = trackGroups.get(i5);
                        arrayList.clear();
                        if (i == 2 && trackGroup.length == 1) {
                            arrayList.add(0);
                            z2 = false;
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                        }
                        if (z2) {
                            for (int i6 = 0; i6 < trackGroup.length; i6++) {
                                trackGroup.getFormat(i6);
                                if (mappedTrackInfo.getTrackSupport(i4, i5, i6) == 4) {
                                    arrayList.add(Integer.valueOf(i6));
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            if (i3 == i2) {
                                this.m_TrackSelectionOverride = new TrackSelectionOverride(trackGroup, arrayList);
                                AVPLog.Debug("SetTrackSelectionForRenderType: iRenderType = " + i + " | Setting track to index = " + i2 + " | m_TrackSelectionOverride.getType() = " + this.m_TrackSelectionOverride.getType() + " | aTracks = " + arrayList.toString(), new Object[0]);
                                return true;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return false;
    }

    private void UpdateLiveFlagForTimeline(Timeline timeline) {
        Timeline.Window window;
        if (timeline == null || (window = timeline.getWindow(this.m_ExoPlayer.getCurrentMediaItemIndex(), new Timeline.Window())) == null) {
            return;
        }
        this.m_bIsLive = window.isLive();
        AVPLog.Debug("onPlayerStateChanged : m_bIsLive = " + this.m_bIsLive, new Object[0]);
    }

    private boolean UpdatePreferredVideoResolutionAndBitrate() {
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo;
        int i;
        int i2;
        int i3;
        if (this.m_ExoPlayer == null || (currentMappedTrackInfo = this.m_TrackSelector.getCurrentMappedTrackInfo()) == null) {
            return false;
        }
        boolean z = this.m_iMaxWidth > 0 && this.m_iMaxHeight > 0;
        for (int i4 = 0; i4 < currentMappedTrackInfo.getRendererCount(); i4++) {
            if (this.m_ExoPlayer.getRendererType(i4) == 2) {
                TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i4);
                ArrayList arrayList = new ArrayList();
                TrackGroup trackGroup = trackGroups.get(this.m_iCurrentVideoTrackIndex);
                int i5 = Integer.MAX_VALUE;
                int i6 = -1;
                for (int i7 = 0; i7 < trackGroup.length; i7++) {
                    Format format = trackGroup.getFormat(i7);
                    int i8 = format.width;
                    if (i8 > 0 && (i = format.height) > 0) {
                        if ((z || this.m_iPeakBitrateBps <= 0) && (i2 = i8 * i) < i5) {
                            i6 = i7;
                            i5 = i2;
                        }
                        if (currentMappedTrackInfo.getTrackSupport(i4, this.m_iCurrentVideoTrackIndex, i7) == 4 && ((!z || (format.width <= this.m_iMaxWidth && format.height <= this.m_iMaxHeight)) && ((i3 = this.m_iPeakBitrateBps) <= 0 || format.bitrate <= i3))) {
                            arrayList.add(Integer.valueOf(i7));
                        }
                    }
                }
                if (i6 > -1 && arrayList.size() == 0) {
                    arrayList.add(Integer.valueOf(i6));
                }
                this.m_TrackSelectionOverride = new TrackSelectionOverride(trackGroup, arrayList);
                ExoPlayer exoPlayer = this.m_ExoPlayer;
                exoPlayer.setTrackSelectionParameters(exoPlayer.getTrackSelectionParameters().buildUpon().setOverrideForType(this.m_TrackSelectionOverride).build());
            }
        }
        return true;
    }

    private boolean _IsPlaying() {
        return this.m_ExoPlayer != null && (this.m_VideoState == 5 || ((IsSeeking() && this.m_ExoPlayer.getPlayWhenReady()) || (this.m_VideoState == 4 && this.m_ExoPlayer.getPlayWhenReady())));
    }

    private DefaultDrmSessionManager buildDrmSessionManager(UUID uuid, Boolean bool, String str, String str2) {
        return new DefaultDrmSessionManager.Builder().setMultiSession(bool.booleanValue()).setKeyRequestParameters(null).build(this);
    }

    private ChannelMap getChannelMap(int i) {
        if (m_ChannelMap == null) {
            initChannelMap();
        }
        if (i >= 0) {
            ChannelMap[] channelMapArr = m_ChannelMap;
            if (i < channelMapArr.length) {
                return channelMapArr[i];
            }
        }
        return ChannelMap.TBE_8_2;
    }

    private void initChannelMap() {
        try {
            ChannelMap[] channelMapArr = new ChannelMap[29];
            m_ChannelMap = channelMapArr;
            channelMapArr[0] = ChannelMap.TBE_8_2;
            m_ChannelMap[1] = ChannelMap.TBE_8;
            m_ChannelMap[2] = ChannelMap.TBE_6_2;
            m_ChannelMap[3] = ChannelMap.TBE_6;
            m_ChannelMap[4] = ChannelMap.TBE_4_2;
            m_ChannelMap[5] = ChannelMap.TBE_4;
            m_ChannelMap[6] = ChannelMap.TBE_8_PAIR0;
            m_ChannelMap[7] = ChannelMap.TBE_8_PAIR1;
            m_ChannelMap[8] = ChannelMap.TBE_8_PAIR2;
            m_ChannelMap[9] = ChannelMap.TBE_8_PAIR3;
            m_ChannelMap[10] = ChannelMap.TBE_CHANNEL0;
            m_ChannelMap[11] = ChannelMap.TBE_CHANNEL1;
            m_ChannelMap[12] = ChannelMap.TBE_CHANNEL2;
            m_ChannelMap[13] = ChannelMap.TBE_CHANNEL3;
            m_ChannelMap[14] = ChannelMap.TBE_CHANNEL4;
            m_ChannelMap[15] = ChannelMap.TBE_CHANNEL5;
            m_ChannelMap[16] = ChannelMap.TBE_CHANNEL6;
            m_ChannelMap[17] = ChannelMap.TBE_CHANNEL7;
            m_ChannelMap[18] = ChannelMap.HEADLOCKED_STEREO;
            m_ChannelMap[19] = ChannelMap.HEADLOCKED_CHANNEL0;
            m_ChannelMap[20] = ChannelMap.HEADLOCKED_CHANNEL1;
            m_ChannelMap[21] = ChannelMap.AMBIX_4;
            m_ChannelMap[22] = ChannelMap.AMBIX_4_2;
            m_ChannelMap[23] = ChannelMap.AMBIX_9;
            m_ChannelMap[24] = ChannelMap.AMBIX_9_2;
            m_ChannelMap[25] = ChannelMap.AMBIX_16;
            m_ChannelMap[26] = ChannelMap.AMBIX_16_2;
            m_ChannelMap[27] = ChannelMap.MONO;
            m_ChannelMap[28] = ChannelMap.STEREO;
        } catch (NoClassDefFoundError unused) {
            AVPLog.Error("Failed to initialise channel map", new Object[0]);
        }
    }

    public static void largeLog(String str, String str2) {
        if (str2.length() > 4000) {
            str2.substring(0, OpenAuthTask.SYS_ERR);
            largeLog(str, str2.substring(OpenAuthTask.SYS_ERR));
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void AddMediaToCache(String str, String str2, double d, int i, int i2) {
        AddMediaToCache(str, str2, d, i, i2, -1.0d, -1, -1);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean CanPlay() {
        int i = this.m_VideoState;
        return i == 0 || i == 6 || i == 7 || i == 5 || i == 8;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void CancelDownloadOfMediaToCache(String str) {
        if (this.m_bUltraBuild) {
            AVPLog.Debug("CancelDownloadOfMediaToCache() called: url = " + str, new Object[0]);
            CancelAndRemoveDownload(str);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void CloseVideoOnPlayer() {
        AVPLog.Debug("CloseVideo: CloseVideoOnPlayer() called | m_VideoState = " + this.m_VideoState, new Object[0]);
        if (this.m_VideoState != -1) {
            this.m_LastAbsoluteTime = 0L;
            _stop();
            DownloadManager downloadManager = s_DownloadManager;
            if (downloadManager != null) {
                downloadManager.removeListener(this);
            }
            ExoPlayer exoPlayer = this.m_ExoPlayer;
            if (exoPlayer != null) {
                exoPlayer.clearVideoSurface();
            }
            this.m_bCreatingExoPlayer.set(false);
            this.m_bCreatedExoPlayer.set(false);
            this.m_MediaSource = null;
            this.m_TrackSelectionOverride = null;
            this.m_VideoState = -1;
            this.m_bIsPlaying = false;
            this.m_LastPresentationTimeNS = 0L;
        }
        this.m_iCurrentOpenCloseCommand.set(-1);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void DeinitializeVideoPlayer() {
        int i;
        SimpleCache simpleCache;
        if (this.m_bUltraBuild && (i = s_iCacheReferenceCount) > 0 && (simpleCache = s_SimpleCache) != null) {
            int i2 = i - 1;
            s_iCacheReferenceCount = i2;
            if (i2 == 0) {
                simpleCache.release();
                s_SimpleCache = null;
                DownloadManager downloadManager = s_DownloadManager;
                if (downloadManager != null) {
                    downloadManager.release();
                    s_DownloadManager = null;
                }
                if (s_HttpDataSourceFactory_ForDownload != null) {
                    s_HttpDataSourceFactory_ForDownload = null;
                }
            }
        }
        this.m_TrackSelector = null;
        this.m_MediaSource = null;
        this.m_TrackSelectionOverride = null;
        if (this.m_ExoPlayer != null) {
            AVPLog.Debug("Player_ExoPlayer.DeinitializeVideoPlayer - Releasing surface", new Object[0]);
            this.m_ExoPlayer.setVideoSurface(null);
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
            this.m_ExoPlayer.release();
            this.m_ExoPlayer = null;
        }
        this.m_bCreatingExoPlayer.set(false);
        this.m_bCreatedExoPlayer.set(false);
        AudioEngine audioEngine = this.m_AudioEngine;
        if (audioEngine != null) {
            if (this.m_Sink != null) {
                this.m_Sink = null;
            }
            audioEngine.destroySpatDecoderQueue(this.m_Spat);
            this.m_AudioEngine.delete();
            this.m_Spat = null;
            this.m_AudioEngine = null;
            this.m_bPositionTrackingEnabled = false;
            this.m_bFocusEnabled = false;
        }
        System.gc();
        AVPLog.Debug("Player_ExoPlayer.DeinitializeVideoPlayer - END", new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public int GetAudioBufferedSampleCount() {
        RenderersFactory_CustomDefault renderersFactory_CustomDefault = this.m_RenderersFactory;
        if (renderersFactory_CustomDefault != null) {
            return renderersFactory_CustomDefault.GetAudioBufferedSampleCount();
        }
        return 0;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public float GetBufferingProgressPercent() {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            return 0.0f;
        }
        float bufferedPercentage = exoPlayer.getBufferedPercentage();
        this.m_fBufferingProgressPercent = bufferedPercentage;
        return bufferedPercentage;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    @Override // com.renderheads.AVPro.Video.Player_Base
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double[] GetCachedMediaStatus(String str) {
        Download downloadGetDownloadForId;
        double[] dArr = this.m_aCachedStatusReturn;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        if (!this.m_bUltraBuild) {
            return dArr;
        }
        if ((str.startsWith("http://") || str.startsWith("https://")) && (downloadGetDownloadForId = GetDownloadForId(Uri.parse(str).getPath())) != null) {
            int i = downloadGetDownloadForId.state;
            if (i == 0) {
                this.m_aCachedStatusReturn[0] = 1.0d;
                this.m_aCachedStatusReturn[1] = downloadGetDownloadForId.getPercentDownloaded();
            } else {
                if (i == 1) {
                    int i2 = downloadGetDownloadForId.stopReason;
                    if (i2 == 0) {
                        this.m_aCachedStatusReturn[0] = 1.0d;
                    } else if (i2 != 2) {
                        this.m_aCachedStatusReturn[0] = 0.0d;
                    } else {
                        this.m_aCachedStatusReturn[0] = 4.0d;
                    }
                } else if (i != 2) {
                    if (i == 3) {
                        this.m_aCachedStatusReturn[0] = 2.0d;
                    } else if (i == 4) {
                        this.m_aCachedStatusReturn[0] = 3.0d;
                    } else if (i == 5) {
                        this.m_aCachedStatusReturn[0] = 0.0d;
                    } else if (i == 7) {
                    }
                }
                this.m_aCachedStatusReturn[1] = downloadGetDownloadForId.getPercentDownloaded();
            }
        }
        return this.m_aCachedStatusReturn;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double GetCurrentAbsoluteTimestamp() {
        long currentPosition;
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null || exoPlayer.getPlaybackState() == 1) {
            return 0.0d;
        }
        if (this.m_ExoPlayer.getPlaybackState() == 2) {
            currentPosition = this.m_LastAbsoluteTime;
        } else {
            Timeline currentTimeline = this.m_ExoPlayer.getCurrentTimeline();
            if (currentTimeline == null) {
                System.out.println("[AVProVideoTimestampTest] timeline is null");
                return 0.0d;
            }
            int currentMediaItemIndex = this.m_ExoPlayer.getCurrentMediaItemIndex();
            if (currentTimeline.getWindowCount() <= currentMediaItemIndex) {
                return 0.0d;
            }
            Timeline.Window window = new Timeline.Window();
            currentPosition = window.windowStartTimeMs == C.TIME_UNSET ? 0L : currentTimeline.getWindow(currentMediaItemIndex, window).windowStartTimeMs + this.m_ExoPlayer.getCurrentPosition();
            this.m_LastAbsoluteTime = currentPosition;
        }
        return currentPosition * 0.001d;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double GetCurrentTimeS() {
        Timeline.Period period;
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            return 0.0d;
        }
        Timeline currentTimeline = exoPlayer.getCurrentTimeline();
        int currentPeriodIndex = currentTimeline != null ? this.m_ExoPlayer.getCurrentPeriodIndex() : -1;
        long positionInWindowMs = 0;
        if (currentPeriodIndex > -1 && currentPeriodIndex < currentTimeline.getPeriodCount() && (period = currentTimeline.getPeriod(currentPeriodIndex, new Timeline.Period())) != null) {
            positionInWindowMs = period.getPositionInWindowMs();
        }
        return (this.m_ExoPlayer.getCurrentPosition() - positionInWindowMs) * 0.001d;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public long GetEstimatedBandwidthUsed() {
        DefaultBandwidthMeter defaultBandwidthMeter = this.m_BandwidthMeter;
        if (defaultBandwidthMeter == null) {
            return 0L;
        }
        return defaultBandwidthMeter.getBitrateEstimate();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public float[] GrabAudio(int i, int i2) {
        RenderersFactory_CustomDefault renderersFactory_CustomDefault = this.m_RenderersFactory;
        if (renderersFactory_CustomDefault != null) {
            return renderersFactory_CustomDefault.GrabAudio(i, i2);
        }
        return null;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean InitialisePlayer(final boolean z, final int i, final int i2, final int i3, int i4, boolean z2, int i5, int i6, int i7, int i8, double d, float f, float f2, final boolean z3) {
        String str;
        Context context = this.m_Context;
        if (context == null) {
            return false;
        }
        try {
            str = this.m_Context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = NavigationConstant.NAVI_QUERY_SYMBOL;
        }
        String str2 = "AVProMobileVideo/" + str + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/1.1.0";
        this.m_UserAgent = str2;
        AVPLog.Debug(str2, new Object[0]);
        this.m_iMaxCacheSize = DiskCache.Factory.DEFAULT_DISK_CACHE_SIZE;
        this.m_iMaxCacheFileSize = 104857600;
        if (this.m_bUltraBuild) {
            if (s_SimpleCache == null) {
                s_DatabaseProvider = new StandaloneDatabaseProvider(this.m_Context);
                s_SimpleCache = new SimpleCache(new File(this.m_Context.getExternalCacheDir(), "AVProMediaCache"), new NoOpCacheEvictor(), s_DatabaseProvider);
                s_HttpDataSourceFactory_ForDownload = new DefaultHttpDataSource.Factory().setUserAgent(this.m_UserAgent);
                DownloadManager downloadManager = new DownloadManager(this.m_Context, s_DatabaseProvider, s_SimpleCache, s_HttpDataSourceFactory_ForDownload, new DashDownloader$$ExternalSyntheticLambda0());
                s_DownloadManager = downloadManager;
                downloadManager.resumeDownloads();
            }
            s_iCacheReferenceCount++;
        }
        this.m_BandwidthMeter = z2 ? new DefaultBandwidthMeter.Builder(this.m_Context).setInitialBitrateEstimate(2147483647L).build() : DefaultBandwidthMeter.getSingletonInstance(this.m_Context);
        this.m_DrmSessionManagerProvider.m_DrmSessionManager = buildDrmSessionManager(UUID.randomUUID(), Boolean.TRUE, "", "");
        this.m_MainHandler = new Handler(this.m_Context.getMainLooper());
        LimitedAdaptiveTrackSelection.Factory factory = new LimitedAdaptiveTrackSelection.Factory(Clock.DEFAULT);
        this.m_LimitedAdaptiveTrackSelectionFactory = factory;
        factory.m_VideoStreamLimiter = this.m_VideoStreamLimiter;
        this.m_TrackSelector = new DefaultTrackSelector(this.m_Context, this.m_LimitedAdaptiveTrackSelectionFactory);
        this.m_TrackSelectionOverride = null;
        AVPLog.Debug("iMinBufferMs = " + i5 + " | iMaxBufferMs = " + i6 + " | iBufferForPlaybackMs = " + i7 + " | iBufferForPlaybackAfterRebufferMs = " + i8, new Object[0]);
        DefaultLoadControl.Builder builder = new DefaultLoadControl.Builder();
        builder.setPrioritizeTimeOverSizeThresholds(false);
        builder.setBufferDurationsMs(i5, i6, i7, i8);
        this.m_LoadControl = builder.build();
        this.m_EventLogger = new PlayerEventLogger("AVPEventLogger", this);
        this.m_bPreferSoftwareDecoder = z;
        this.m_iUnityAudioSampleRate = i4;
        this.m_AudioSubsystem = i;
        this.m_iPeakBitrateBps = (int) d;
        this.m_iMaxWidth = (int) f;
        this.m_iMaxHeight = (int) f2;
        SetSetting_AudioSubsystem(i);
        SetSetting_Audio360ChannelIndex(i2);
        SetSetting_Audio360LatencyMS(i3);
        SetSetting_ForceEnableMediaCodecAsynchronousQueueing(z3);
        if (this.m_ExoPlayer == null && !this.m_bCreatingExoPlayer.get()) {
            this.m_bCreatingExoPlayer.set(true);
            ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_ExoPlayer.1
                @Override // java.lang.Runnable
                public final void run() {
                    Player_ExoPlayer.this.CreateExoPlayer(i, i2, i3, z, z3);
                }
            });
        }
        return true;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateAudioTrackInfoNew(int i) {
        Format format;
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aAudioTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            if (this.m_ExoPlayer == null || i >= this.m_iNumberAudioTracks) {
                AVPLog.Debug("GetAudioTrackInfoNew: m_iNumberAudioTracks = " + this.m_iNumberAudioTracks, new Object[0]);
                return;
            }
            MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.m_TrackSelector.getCurrentMappedTrackInfo();
            if (currentMappedTrackInfo == null) {
                AVPLog.Debug("GetAudioTrackInfoNew: mappedTrackInfo = NULL", new Object[0]);
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < currentMappedTrackInfo.getRendererCount(); i3++) {
                if (this.m_ExoPlayer.getRendererType(i3) == 1) {
                    TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i3);
                    for (int i4 = 0; i4 < trackGroups.length; i4++) {
                        TrackGroup trackGroup = trackGroups.get(i4);
                        for (int i5 = 0; i5 < trackGroup.length; i5++) {
                            if (currentMappedTrackInfo.getTrackSupport(i3, i4, i5) == 4) {
                                if (i2 == i && (format = trackGroup.getFormat(i5)) != null) {
                                    try {
                                        byte[][] bArr = this.m_aAudioTrackInfo[i].m_aPart1;
                                        String str = format.label;
                                        bArr[0] = str != null ? str.getBytes("UTF-16LE") : null;
                                        byte[][] bArr2 = this.m_aAudioTrackInfo[i].m_aPart1;
                                        String str2 = format.language;
                                        bArr2[1] = str2 != null ? str2.getBytes("UTF-16LE") : null;
                                    } catch (UnsupportedEncodingException e) {
                                        AVPLog.Debug("[AVProVideo] : GetAudioTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                                    }
                                    double[] dArr2 = this.m_aAudioTrackInfo[i].m_aPart2;
                                    dArr2[0] = 1.0d;
                                    int i6 = format.bitrate;
                                    dArr2[1] = i6 > -1 ? i6 : 0.0d;
                                    dArr2[2] = format.sampleRate;
                                    dArr2[3] = format.channelCount;
                                    AVPLog.Verbose("GetAudioTrackInfoNew: format = " + format.toString(), new Object[0]);
                                    AVPLog.Verbose("GetAudioTrackInfoNew: uid = " + i + " | format.label = " + format.label + " | format.language = " + format.language + " | estimatedDataRate = " + this.m_aAudioTrackInfo[i].m_aPart2[1] + " | sampleRate = " + this.m_aAudioTrackInfo[i].m_aPart2[2] + " | channelCount = " + this.m_aAudioTrackInfo[i].m_aPart2[3], new Object[0]);
                                    return;
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateTextTrackInfoNew(int i) {
        Format format;
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aTextTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            if (this.m_ExoPlayer == null || i >= this.m_iNumberTextTracks) {
                AVPLog.Debug("GetTextTrackInfoNew: m_iNumberTextTracks = " + this.m_iNumberTextTracks, new Object[0]);
                return;
            }
            MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.m_TrackSelector.getCurrentMappedTrackInfo();
            if (currentMappedTrackInfo == null) {
                AVPLog.Debug("GetTextTrackInfoNew: mappedTrackInfo = NULL", new Object[0]);
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < currentMappedTrackInfo.getRendererCount(); i3++) {
                if (this.m_ExoPlayer.getRendererType(i3) == 3) {
                    TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i3);
                    for (int i4 = 0; i4 < trackGroups.length; i4++) {
                        TrackGroup trackGroup = trackGroups.get(i4);
                        for (int i5 = 0; i5 < trackGroup.length; i5++) {
                            if (currentMappedTrackInfo.getTrackSupport(i3, i4, i5) == 4) {
                                if (i2 == i && (format = trackGroup.getFormat(i5)) != null) {
                                    try {
                                        byte[][] bArr = this.m_aTextTrackInfo[i].m_aPart1;
                                        String str = format.label;
                                        bArr[0] = str != null ? str.getBytes("UTF-16LE") : null;
                                        byte[][] bArr2 = this.m_aTextTrackInfo[i].m_aPart1;
                                        String str2 = format.language;
                                        bArr2[1] = str2 != null ? str2.getBytes("UTF-16LE") : null;
                                    } catch (UnsupportedEncodingException e) {
                                        AVPLog.Debug("[AVProVideo] : GetTextTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                                    }
                                    double[] dArr2 = this.m_aTextTrackInfo[i].m_aPart2;
                                    dArr2[0] = 1.0d;
                                    int i6 = format.bitrate;
                                    dArr2[1] = i6 > -1 ? i6 : 0.0d;
                                    AVPLog.Verbose("GetTextTrackInfoNew: format = " + format.toString(), new Object[0]);
                                    AVPLog.Verbose("GetTextTrackInfoNew: uid = " + i + " | format.label = " + format.label + " | format.language = " + format.language + " | estimatedDataRate = " + this.m_aTextTrackInfo[i].m_aPart2[1], new Object[0]);
                                    return;
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    @Override // com.renderheads.AVPro.Video.Player_Base
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void InternalUpdateVideoTrackInfoNew(int i) {
        int i2;
        boolean z;
        Format format;
        Format format2;
        if (i < 0 || i >= this.m_aVideoTrackInfo.length) {
            return;
        }
        StringBuilder sbAppend = new StringBuilder("GetVideoTrackInfoNew CALLED | m_iCurrentVideoTrackIndex = ").append(this.m_iCurrentVideoTrackIndex).append(" | m_ExoPlayer.getVideoFormat() = ");
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        AVPLog.Verbose(sbAppend.append(exoPlayer != null ? exoPlayer.getVideoFormat() : "null").append(" | m_Video_Format = ").append(this.m_Video_Format).toString(), new Object[0]);
        Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
        trackInfoForReturnArr[i].m_aPart1[0] = null;
        trackInfoForReturnArr[i].m_aPart1[1] = null;
        double[] dArr = trackInfoForReturnArr[i].m_aPart2;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        dArr[2] = 0.0d;
        dArr[3] = 0.0d;
        dArr[4] = 0.0d;
        dArr[5] = 0.0d;
        DefaultTrackSelector defaultTrackSelector = this.m_TrackSelector;
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = defaultTrackSelector != null ? defaultTrackSelector.getCurrentMappedTrackInfo() : null;
        if (currentMappedTrackInfo == null || this.m_ExoPlayer == null) {
            return;
        }
        for (int i3 = 0; i3 < currentMappedTrackInfo.getRendererCount(); i3++) {
            if (this.m_ExoPlayer.getRendererType(i3) == 2) {
                TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i3);
                int i4 = 0;
                for (int i5 = 0; i5 < trackGroups.length; i5++) {
                    TrackGroup trackGroup = trackGroups.get(i5);
                    if (trackGroups.length == 1) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        while (i2 < trackGroup.length) {
                            if (currentMappedTrackInfo.getTrackSupport(i3, i5, i2) != 4) {
                                i2++;
                            }
                        }
                        z = false;
                        i2 = -1;
                        if (z) {
                            if (i4 == i) {
                                this.m_aVideoTrackInfo[i].m_aPart2[0] = 1.0d;
                                if (i != this.m_iCurrentVideoTrackIndex || (format2 = this.m_Video_Format) == null) {
                                    format = null;
                                } else {
                                    AVPLog.Verbose("GetVideoTrackInfoNew: videoFormat = " + format2.toString(), new Object[0]);
                                    for (int i6 = 0; i6 < trackGroup.length; i6++) {
                                        if (trackGroup.getFormat(i6).id == format2.id) {
                                            format = format2;
                                            break;
                                        }
                                    }
                                    format = null;
                                }
                                if (format != null) {
                                    try {
                                        byte[][] bArr = this.m_aVideoTrackInfo[i].m_aPart1;
                                        String str = format.label;
                                        bArr[0] = str == null ? null : str.getBytes("UTF-16LE");
                                        byte[][] bArr2 = this.m_aVideoTrackInfo[i].m_aPart1;
                                        String str2 = format.language;
                                        bArr2[1] = str2 == null ? null : str2.getBytes("UTF-16LE");
                                    } catch (UnsupportedEncodingException e) {
                                        AVPLog.Debug("[AVProVideo] : GetVideoTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                                    }
                                    double[] dArr2 = this.m_aVideoTrackInfo[i].m_aPart2;
                                    dArr2[1] = format.bitrate;
                                    dArr2[2] = format.width;
                                    dArr2[3] = format.height;
                                    dArr2[4] = format.frameRate;
                                    dArr2[5] = format.rotationDegrees;
                                } else {
                                    Format format3 = i2 > -1 ? trackGroup.getFormat(i2) : null;
                                    if (format3 != null) {
                                        try {
                                            byte[][] bArr3 = this.m_aVideoTrackInfo[i].m_aPart1;
                                            String str3 = format3.label;
                                            bArr3[0] = str3 == null ? null : str3.getBytes("UTF-16LE");
                                            byte[][] bArr4 = this.m_aVideoTrackInfo[i].m_aPart1;
                                            String str4 = format3.language;
                                            bArr4[1] = str4 == null ? null : str4.getBytes("UTF-16LE");
                                        } catch (UnsupportedEncodingException e2) {
                                            AVPLog.Debug("[AVProVideo] : GetVideoTrackInfoNew : getBytes has thrown an exception : {0}", e2.toString());
                                        }
                                        double[] dArr3 = this.m_aVideoTrackInfo[i].m_aPart2;
                                        dArr3[1] = format3.bitrate;
                                        dArr3[2] = format3.width;
                                        dArr3[3] = format3.height;
                                        dArr3[4] = format3.frameRate;
                                        dArr3[5] = format3.rotationDegrees;
                                    }
                                }
                                if (format != null) {
                                    AVPLog.Verbose("GetVideoTrackInfoNew: uid = " + i + " | format.label = " + format.label + " | format.language = " + format.language + " | bitrate = " + this.m_aVideoTrackInfo[i].m_aPart2[1] + " | width = " + this.m_aVideoTrackInfo[i].m_aPart2[2] + " | height = " + this.m_aVideoTrackInfo[i].m_aPart2[3] + " | frameRate = " + this.m_aVideoTrackInfo[i].m_aPart2[4], new Object[0]);
                                    return;
                                } else {
                                    AVPLog.Verbose("GetVideoTrackInfoNew: uid = " + i + " | bitrate = " + this.m_aVideoTrackInfo[i].m_aPart2[1] + " | width = " + this.m_aVideoTrackInfo[i].m_aPart2[2] + " | height = " + this.m_aVideoTrackInfo[i].m_aPart2[3] + " | frameRate = " + this.m_aVideoTrackInfo[i].m_aPart2[4], new Object[0]);
                                    return;
                                }
                            }
                            i4++;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                }
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsFinished() {
        return this.m_VideoState == 8;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsMediaCachingSupported() {
        return this.m_bUltraBuild;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsPaused() {
        return this.m_VideoState == 7;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsPlaying() {
        return this.m_bIsPlaying;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsSeeking() {
        return this.m_bIsSeeking;
    }

    @Override // com.renderheads.AVPro.Video.AudioInfoListener
    public void NumberOfChannelsChanged(int i) {
        AVPLog.Debug("NumberOfChannelsChanged: channels = " + i, new Object[0]);
        this.m_iCurrentAudioTrack_NumChannels = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x018f  */
    @Override // com.renderheads.AVPro.Video.Player_Base
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean OpenVideoFromFileInternal(String str, long j, String str2, int i, final int i2, final int i3, final int i4, final boolean z, boolean z2, final boolean z3) throws IOException {
        boolean z4;
        List<StreamKey> list;
        boolean z5;
        boolean z6 = false;
        if (this.m_bDebugLogStateChange) {
            StringBuilder sb = new StringBuilder("OpenVideoFromFileInternal | m_ExoPlayer.getPlaybackState() = ");
            ExoPlayer exoPlayer = this.m_ExoPlayer;
            AVPLog.Info(sb.append(exoPlayer != null ? Integer.valueOf(exoPlayer.getPlaybackState()) : null).append(" | m_VideoState = ").append(this.m_VideoState).toString(), new Object[0]);
        }
        if (this.m_ExoPlayer == null) {
            if (!this.m_bCreatingExoPlayer.get()) {
                this.m_bCreatingExoPlayer.set(true);
                ((Activity) this.m_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_ExoPlayer.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Player_ExoPlayer.this.CreateExoPlayer(i2, i3, i4, z, z3);
                    }
                });
            }
            return false;
        }
        this.m_ForcedFileFormat = i;
        this.m_bIsPlaying = false;
        this.m_LastPresentationTimeNS = 0L;
        boolean z7 = str.startsWith("http://") || str.startsWith("https://");
        boolean z8 = this.m_bUltraBuild;
        boolean z9 = z8 && z7;
        String str3 = z8 ? str2 : null;
        ExoPlayer exoPlayer2 = this.m_ExoPlayer;
        if (exoPlayer2 == null || this.m_VideoState == 2 || !(exoPlayer2.getPlaybackState() == 1 || this.m_ExoPlayer.getPlaybackState() == 3)) {
            StringBuilder sbAppend = new StringBuilder("OpenVideoFromFileInternal WILL RETURN FALSE: m_ExoPlayer = ").append(this.m_ExoPlayer).append(" | m_VideoState = ").append(this.m_VideoState).append(" | m_ExoPlayer.getPlaybackState() = ");
            ExoPlayer exoPlayer3 = this.m_ExoPlayer;
            AVPLog.Debug(sbAppend.append(exoPlayer3 != null ? Integer.valueOf(exoPlayer3.getPlaybackState()) : "NULL").toString(), new Object[0]);
        } else if (z9) {
            AVPLog.Debug("OpenVideoFromFileInternal: looking to playback from cache", new Object[0]);
            Download downloadGetDownloadForId = GetDownloadForId(Uri.parse(str).getPath());
            if (downloadGetDownloadForId != null) {
                AVPLog.Debug("OpenVideoFromFileInternal: have a download : state = " + downloadGetDownloadForId.state, new Object[0]);
                int i5 = downloadGetDownloadForId.state;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2 && i5 != 3) {
                            if (i5 != 4 && i5 != 5) {
                                if (i5 != 7) {
                                    Log.i("AVProVideo", "OpenVideoFromFileInternal: Unknown download state : " + downloadGetDownloadForId.state);
                                    z4 = z9;
                                    list = null;
                                    z5 = true;
                                    if (z5) {
                                        AVPLog.Debug("OpenVideoFromFileInternal: building media source and calling prepare", new Object[0]);
                                        this.m_ExoPlayer.setPlayWhenReady(false);
                                        MediaSource mediaSourceBuildMediaSource = BuildMediaSource(str, j, str3, z4, list, z2);
                                        this.m_MediaSource = mediaSourceBuildMediaSource;
                                        if (mediaSourceBuildMediaSource != null) {
                                            this.m_LastAbsoluteTime = 0L;
                                            this.m_Video_Format = null;
                                            this.m_VideoState = 2;
                                            this.m_ExoPlayer.setMediaSource(mediaSourceBuildMediaSource, true);
                                            this.m_ExoPlayer.prepare();
                                            z6 = true;
                                        } else {
                                            System.out.println("[AVProVideo] error failed to prepare");
                                        }
                                    }
                                } else {
                                    AVPLog.Debug("OpenVideoFromFileInternal: Gonna have to wait to open/play from cache due to state = " + downloadGetDownloadForId.state, new Object[0]);
                                    this.m_iCurrentOpenCloseCommand.set(-1);
                                    z4 = z9;
                                    list = null;
                                    z5 = false;
                                    if (z5) {
                                    }
                                }
                            }
                        }
                    }
                    AVPLog.Debug("OpenVideoFromFileInternal: NOT going to be opening/playing from cache - state not good : " + downloadGetDownloadForId.state, new Object[0]);
                }
                DownloadRequest downloadRequest = downloadGetDownloadForId.request;
                List<StreamKey> list2 = downloadRequest != null ? downloadRequest.streamKeys : null;
                AVPLog.Debug("OpenVideoFromFileInternal: already " + (downloadGetDownloadForId.state == 3 ? "cached" : "caching") + " | request = " + downloadGetDownloadForId.request.toString() + " | streamKeys = " + list2.toString(), new Object[0]);
                z4 = z9;
                list = list2;
                z5 = true;
                if (z5) {
                }
            } else {
                AVPLog.Debug("OpenVideoFromFileInternal: NO cached/downloaded data", new Object[0]);
            }
            list = null;
            z4 = false;
            z5 = true;
            if (z5) {
            }
        } else {
            z4 = z9;
            list = null;
            z5 = true;
            if (z5) {
            }
        }
        this.m_iCurrentOpenCloseCommand.set(-1);
        return z6;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PauseDownloadOfMediaToCache(String str) {
        if (!this.m_bUltraBuild || str == null || str.isEmpty()) {
            return;
        }
        String path = Uri.parse(str).getPath();
        DownloadManager downloadManager = s_DownloadManager;
        if (downloadManager != null) {
            downloadManager.setStopReason(path, 2);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PlayerRenderUpdate() {
        UpdateVideoMetadata();
        super.PlayerRenderUpdate();
        this.m_bIsPlaying = _IsPlaying();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PlayerRendererSetup() {
        super.PlayerRendererSetup();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void RemoveMediaFromCache(String str) {
        if (this.m_bUltraBuild) {
            AVPLog.Debug("RemoveMediaFromCache() called: url = " + str, new Object[0]);
            CancelAndRemoveDownload(str);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void ResumeDownloadOfMediaToCache(String str) {
        if (!this.m_bUltraBuild || str == null || str.isEmpty()) {
            return;
        }
        String path = Uri.parse(str).getPath();
        DownloadManager downloadManager = s_DownloadManager;
        if (downloadManager != null) {
            downloadManager.setStopReason(path, 0);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusEnabled(boolean z) {
        if (this.m_bFocusEnabled != z) {
            SpatDecoderQueue spatDecoderQueue = this.m_Spat;
            if (spatDecoderQueue != null) {
                spatDecoderQueue.enableFocus(z, true);
            }
            this.m_bFocusEnabled = z;
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusProps(float f, float f2) {
        SpatDecoderQueue spatDecoderQueue = this.m_Spat;
        if (spatDecoderQueue != null) {
            spatDecoderQueue.setFocusProperties(f, f2);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusRotation(float f, float f2, float f3, float f4) {
        SpatDecoderQueue spatDecoderQueue = this.m_Spat;
        if (spatDecoderQueue != null) {
            spatDecoderQueue.setFocusOrientationQuat(new TBQuat(f, f2, f3, f4));
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetHeadRotation(float f, float f2, float f3, float f4) {
        SetPositionTrackingEnabled(true);
        AudioEngine audioEngine = this.m_AudioEngine;
        if (audioEngine != null) {
            audioEngine.setListenerRotation(new TBQuat(f, f2, f3, f4));
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetLooping(boolean z) {
        AVPLog.Debug("Player_ExoPlayer.SetLooping - bLooping: {0}", Boolean.valueOf(z));
        this.m_bLooping = z;
        RemoveDuplicateCommand(Player_Base.VideoCommand_SetLooping);
        AddVideoCommandInt(Player_Base.VideoCommand_SetLooping, 0);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetPlayerSurface(Surface surface) {
        AVPLog.Debug("SetPlayerSurface - surface: " + surface, new Object[0]);
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            AVPLog.Debug("Failed to set the player's surface, no exoplayer instance", new Object[0]);
        } else {
            exoPlayer.setVideoSurface(surface);
            this.m_bVideo_RenderSurfaceCreated.set(true);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetPositionTrackingEnabled(boolean z) {
        if (this.m_bPositionTrackingEnabled != z) {
            AudioEngine audioEngine = this.m_AudioEngine;
            if (audioEngine != null) {
                audioEngine.enablePositionalTracking(z, new TBVector(0.0f, 0.0f, 0.0f));
            }
            this.m_bPositionTrackingEnabled = z;
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean SetPreferredVideoResolutionAndBitrate(int i, int i2, int i3) {
        if (i != this.m_iMaxWidth || i2 != this.m_iMaxHeight || i3 != this.m_iPeakBitrateBps) {
            this.m_iMaxWidth = i;
            this.m_iMaxHeight = i2;
            this.m_iPeakBitrateBps = i3;
            LimitedAdaptiveTrackSelection.VideoStreamLimiter videoStreamLimiter = this.m_VideoStreamLimiter;
            videoStreamLimiter.m_bDirty = (videoStreamLimiter.m_iMaxWidth == i && videoStreamLimiter.m_iMaxHeight == i2 && videoStreamLimiter.m_iMaxBitrate == i3) ? false : true;
            videoStreamLimiter.m_iMaxWidth = i;
            videoStreamLimiter.m_iMaxHeight = i2;
            videoStreamLimiter.m_iMaxBitrate = i3;
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetSurface(Surface surface) {
        AVPLog.Debug("surface: " + surface, new Object[0]);
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null) {
            AVPLog.Debug("No exoplayer instance?", new Object[0]);
        } else {
            exoPlayer.setVideoSurface(surface);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public long UpdateAPITextureTimestampNS() {
        return this.m_LastPresentationTimeNS;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateAudioVolumes() {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setVolume(!this.m_AudioMuted ? this.m_AudioVolume : 0.0f);
        }
        RenderersFactory_CustomDefault renderersFactory_CustomDefault = this.m_RenderersFactory;
        if (renderersFactory_CustomDefault != null) {
            renderersFactory_CustomDefault.setAudioPan(this.m_AudioPan);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateLooping() {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setRepeatMode(this.m_bLooping ? 2 : 0);
            AVPLog.Debug("Player_ExoPlayer.UpdateLooping - Looping set to: {0}", Boolean.valueOf(this.m_bLooping));
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateVideoMetadata() {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            Format format = this.m_Video_Format;
            if (format != null) {
                this.m_fSourceVideoFrameRate = format.frameRate;
                this.m_iSourceVideoBitrate = format.bitrate;
                this.m_SourceVideoId = format.id;
                this.m_iSourceVideoStereoMode = format.stereoMode;
            }
            Format audioFormat = exoPlayer.getAudioFormat();
            if (audioFormat != null) {
                this.m_iSourceAudioBitrate = audioFormat.bitrate;
                this.m_SourceAudioId = audioFormat.id;
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] _GetBufferedTimeRanges() {
        return CalculateBufferedTimeRangeForPeriod();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public String _GetCurrentTextCue() {
        String str = "";
        synchronized (this.m_TextCues_LOCK) {
            if (this.m_TextCues != null) {
                for (int i = 0; i < this.m_TextCues.size(); i++) {
                    str = str + ((Object) this.m_TextCues.get(i).text);
                }
            }
        }
        return str;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] _GetSeekableTimeRanges() {
        return CalculateSeekableTimeRangeForPeriod();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetAudioTrack(int i) {
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo;
        AVPLog.Debug("SetAudioTrack called: iTrackIndex = " + i + " | m_iCurrentAudioTrackIndex = " + this.m_iCurrentAudioTrackIndex, new Object[0]);
        if (this.m_ExoPlayer == null || i == this.m_iCurrentAudioTrackIndex || (currentMappedTrackInfo = this.m_TrackSelector.getCurrentMappedTrackInfo()) == null) {
            return false;
        }
        boolean zClearTrackSelectionForRenderType = ClearTrackSelectionForRenderType(currentMappedTrackInfo, 1, this.m_iCurrentAudioTrackIndex);
        this.m_TrackSelectionOverride = null;
        this.m_iCurrentAudioTrackIndex = -1;
        if (i >= 0 && i < this.m_iNumberAudioTracks) {
            boolean zSetTrackSelectionForRenderType = SetTrackSelectionForRenderType(currentMappedTrackInfo, 1, i);
            if (!zClearTrackSelectionForRenderType && !zSetTrackSelectionForRenderType) {
                return false;
            }
            ExoPlayer exoPlayer = this.m_ExoPlayer;
            exoPlayer.setTrackSelectionParameters(exoPlayer.getTrackSelectionParameters().buildUpon().setOverrideForType(this.m_TrackSelectionOverride).build());
            this.m_iCurrentAudioTrackIndex = i;
            return true;
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetTextTrack(int i) {
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo;
        AVPLog.Debug("SetTextTrack called: iTrackIndex = " + i + " | m_iCurrentTextTrackIndex = " + this.m_iCurrentTextTrackIndex, new Object[0]);
        if (this.m_ExoPlayer == null || i == this.m_iCurrentTextTrackIndex || (currentMappedTrackInfo = this.m_TrackSelector.getCurrentMappedTrackInfo()) == null) {
            return false;
        }
        this.m_TrackSelectionOverride = null;
        boolean zClearTrackSelectionForRenderType = ClearTrackSelectionForRenderType(currentMappedTrackInfo, 3, this.m_iCurrentTextTrackIndex);
        this.m_iCurrentTextTrackIndex = -1;
        synchronized (this.m_TextCues_LOCK) {
            this.m_TextCues = null;
            this.m_bTextCuesDirty_Internal.set(true);
        }
        if (i < 0 || i >= this.m_iNumberTextTracks) {
            return false;
        }
        boolean zSetTrackSelectionForRenderType = SetTrackSelectionForRenderType(currentMappedTrackInfo, 3, i);
        if (!zClearTrackSelectionForRenderType && !zSetTrackSelectionForRenderType) {
            return false;
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        exoPlayer.setTrackSelectionParameters(exoPlayer.getTrackSelectionParameters().buildUpon().setOverrideForType(this.m_TrackSelectionOverride).build());
        this.m_iCurrentTextTrackIndex = i;
        return true;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetVideoTrack(int i) {
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo;
        int i2;
        int i3;
        int i4;
        if (this.m_ExoPlayer == null || i == this.m_iCurrentVideoTrackIndex || i < 0 || i >= this.m_iNumberVideoTracks || (currentMappedTrackInfo = this.m_TrackSelector.getCurrentMappedTrackInfo()) == null) {
            return false;
        }
        boolean z = this.m_iMaxWidth > 0 && this.m_iMaxHeight > 0;
        for (int i5 = 0; i5 < currentMappedTrackInfo.getRendererCount(); i5++) {
            if (this.m_ExoPlayer.getRendererType(i5) == 2) {
                TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i5);
                if (i < trackGroups.length) {
                    ArrayList arrayList = new ArrayList();
                    TrackGroup trackGroup = trackGroups.get(i);
                    int i6 = Integer.MAX_VALUE;
                    int i7 = -1;
                    for (int i8 = 0; i8 < trackGroup.length; i8++) {
                        Format format = trackGroup.getFormat(i8);
                        int i9 = format.width;
                        if (i9 > 0 && (i2 = format.height) > 0) {
                            if ((z || this.m_iPeakBitrateBps <= 0 || trackGroup.length == 1) && (i3 = i9 * i2) < i6) {
                                i7 = i8;
                                i6 = i3;
                            }
                            if (currentMappedTrackInfo.getTrackSupport(i5, i, i8) == 4 && ((!z || (format.width <= this.m_iMaxWidth && format.height <= this.m_iMaxHeight)) && ((i4 = this.m_iPeakBitrateBps) <= 0 || format.bitrate <= i4))) {
                                arrayList.add(Integer.valueOf(i8));
                            }
                        }
                    }
                    if (i7 > -1 && arrayList.size() == 0) {
                        arrayList.add(Integer.valueOf(i7));
                    }
                    this.m_TrackSelectionOverride = new TrackSelectionOverride(trackGroup, arrayList);
                    ExoPlayer exoPlayer = this.m_ExoPlayer;
                    exoPlayer.setTrackSelectionParameters(exoPlayer.getTrackSelectionParameters().buildUpon().setOverrideForType(this.m_TrackSelectionOverride).build());
                    this.m_iCurrentVideoTrackIndex = i;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _pause() {
        int i;
        if (this.m_bDebugLogStateChange) {
            Log.e("AVProVideo", "_pause called : m_VideoState = " + this.m_VideoState);
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer == null || (i = this.m_VideoState) == 6 || i == 8) {
            return;
        }
        exoPlayer.setPlayWhenReady(false);
        this.m_VideoState = 7;
        AudioEngine audioEngine = this.m_AudioEngine;
        if (audioEngine != null) {
            audioEngine.suspend();
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _play() {
        if (this.m_bDebugLogStateChange) {
            AVPLog.Debug("_play called", new Object[0]);
        }
        if (this.m_ExoPlayer != null) {
            AVPLog.Debug("_play: m_VideoState = " + this.m_VideoState, new Object[0]);
            if (this.m_VideoState == 0) {
                this.m_VideoState = 2;
                this.m_ExoPlayer.setMediaSource(this.m_MediaSource, false);
                this.m_ExoPlayer.prepare();
            } else {
                this.m_VideoState = 5;
            }
            this.m_ExoPlayer.setPlayWhenReady(true);
            AudioEngine audioEngine = this.m_AudioEngine;
            if (audioEngine != null) {
                audioEngine.start();
            }
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seek(long j) {
        Timeline.Period period;
        AudioSink audioSink = this.m_Sink;
        if (audioSink != null) {
            audioSink.reset();
            this.m_Spat.flushQueue();
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            Timeline currentTimeline = exoPlayer.getCurrentTimeline();
            int currentPeriodIndex = currentTimeline != null ? this.m_ExoPlayer.getCurrentPeriodIndex() : -1;
            long positionInWindowMs = 0;
            if (currentPeriodIndex > -1 && currentPeriodIndex < currentTimeline.getPeriodCount() && (period = currentTimeline.getPeriod(currentPeriodIndex, new Timeline.Period())) != null) {
                positionInWindowMs = period.getPositionInWindowMs();
            }
            this.m_ExoPlayer.setSeekParameters(SeekParameters.EXACT);
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            AVPLog.Debug("Seeking to " + j + "ms", new Object[0]);
            this.m_ExoPlayer.seekTo(j + positionInWindowMs);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seekFast(long j) {
        Timeline.Period period;
        AudioSink audioSink = this.m_Sink;
        if (audioSink != null) {
            audioSink.reset();
            this.m_Spat.flushQueue();
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            Timeline currentTimeline = exoPlayer.getCurrentTimeline();
            int currentPeriodIndex = currentTimeline != null ? this.m_ExoPlayer.getCurrentPeriodIndex() : -1;
            long positionInWindowMs = 0;
            if (currentPeriodIndex > -1 && currentPeriodIndex < currentTimeline.getPeriodCount() && (period = currentTimeline.getPeriod(currentPeriodIndex, new Timeline.Period())) != null) {
                positionInWindowMs = period.getPositionInWindowMs();
            }
            this.m_ExoPlayer.setSeekParameters(SeekParameters.CLOSEST_SYNC);
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            AVPLog.Debug("Seeking (fast) to " + j + "ms", new Object[0]);
            this.m_ExoPlayer.seekTo(j + positionInWindowMs);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seekWithTolerances(long j, long j2, long j3) {
        Timeline.Period period;
        AudioSink audioSink = this.m_Sink;
        if (audioSink != null) {
            audioSink.reset();
            this.m_Spat.flushQueue();
        }
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            Timeline currentTimeline = exoPlayer.getCurrentTimeline();
            int currentPeriodIndex = currentTimeline != null ? this.m_ExoPlayer.getCurrentPeriodIndex() : -1;
            long positionInWindowMs = 0;
            if (currentPeriodIndex > -1 && currentPeriodIndex < currentTimeline.getPeriodCount() && (period = currentTimeline.getPeriod(currentPeriodIndex, new Timeline.Period())) != null) {
                positionInWindowMs = period.getPositionInWindowMs();
            }
            AVPLog.Debug("Seeking to " + j + "ms | toleranceBeforeUs = " + j2 + "us | toleranceAfterUs = " + j3 + "us", new Object[0]);
            this.m_ExoPlayer.setSeekParameters(new SeekParameters(j2, j3));
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            this.m_ExoPlayer.seekTo(j + positionInWindowMs);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _setPlaybackRate(float f) {
        ExoPlayer exoPlayer = this.m_ExoPlayer;
        if (exoPlayer != null) {
            if (f <= 0.0f) {
                boolean zIsPaused = IsPaused();
                this.m_bPlaybackRateSetPaused = zIsPaused;
                if (!zIsPaused) {
                    _pause();
                }
                this.m_fPlaybackRate = 0.0f;
            } else {
                try {
                    PlaybackParameters playbackParameters = exoPlayer.getPlaybackParameters();
                    if (playbackParameters != null) {
                        AVPLog.Debug("IsPlaying() = " + IsPlaying() + " | currParams.pitch = " + playbackParameters.pitch + " | m_fPlaybackRate = " + this.m_fPlaybackRate, new Object[0]);
                        if (this.m_bPlaybackRateSetPaused || (!IsPlaying() && (playbackParameters.pitch <= 0.0f || this.m_fPlaybackRate <= 0.0f))) {
                            _play();
                            this.m_bPlaybackRateSetPaused = false;
                        }
                        this.m_ExoPlayer.setPlaybackParameters(new PlaybackParameters(f, playbackParameters.pitch));
                    }
                    this.m_fPlaybackRate = f;
                } catch (Exception e) {
                    AVPLog.Debug("_setPlaybackRate: exception = " + e.toString(), new Object[0]);
                }
            }
            AVPLog.Debug("_setPlaybackRate: m_fPlaybackRate = " + this.m_fPlaybackRate, new Object[0]);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _stop() {
        if (this.m_ExoPlayer != null) {
            SpatDecoderQueue spatDecoderQueue = this.m_Spat;
            if (spatDecoderQueue != null) {
                spatDecoderQueue.flushQueue();
                this.m_Spat.setEndOfStream(true);
            }
            if (this.m_AudioEngine != null) {
                AudioSink audioSink = this.m_Sink;
                if (audioSink != null) {
                    audioSink.reset();
                }
                this.m_AudioEngine.suspend();
            }
            if (this.m_VideoState != 6) {
                this.m_ExoPlayer.stop();
            }
            this.m_VideoState = 6;
        }
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public byte[] executeKeyRequest(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) {
        AVPLog.Debug("executeKeyRequest: uuid = " + uuid.toString() + " | keyRequest = " + keyRequest.toString(), new Object[0]);
        return new byte[0];
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public byte[] executeProvisionRequest(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) {
        AVPLog.Debug("executeProvisionRequest: uuid = " + uuid.toString() + " | provisionRequest = " + provisionRequest.toString(), new Object[0]);
        return new byte[0];
    }

    @Override // androidx.media3.common.Player.Listener
    public void onCues(CueGroup cueGroup) {
        synchronized (this.m_TextCues_LOCK) {
            this.m_TextCues = cueGroup.cues;
            this.m_bTextCuesDirty_Internal.set(true);
        }
    }

    @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
    public void onDownloadChanged(DownloadManager downloadManager, Download download, Exception exc) {
        AVPLog.Debug("DownloadManager: onDownloadChanged | download.state = " + download.state + " | download.getBytesDownloaded = " + download.getBytesDownloaded(), new Object[0]);
    }

    @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
    public void onDownloadRemoved(DownloadManager downloadManager, Download download) {
        AVPLog.Debug("DownloadManager: onDownloadRemoved | download.stopReason = " + download.stopReason, new Object[0]);
    }

    @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
    public void onDownloadsPausedChanged(DownloadManager downloadManager, boolean z) {
        AVPLog.Debug("DownloadManager: onDownloadsPausedChanged | downloadsPaused = " + z, new Object[0]);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public void onDownstreamFormatChanged(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        AVPLog.Debug("onDownstreamFormatChanged called", new Object[0]);
    }

    @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
    public void onDroppedFrames(int i, long j) {
        AVPLog.Debug("onDroppedFrames | count, long count = " + i + " | elapsedMs = " + j, new Object[0]);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int i, long j) {
        AVPLog.Debug("onDroppedVideoFrames | count, long droppedFrames = " + i + " | elapsedMs = " + j, new Object[0]);
    }

    @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
    public void onIdle(DownloadManager downloadManager) {
        AVPLog.Debug("DownloadManager: onIdle", new Object[0]);
    }

    @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
    public void onInitialized(DownloadManager downloadManager) {
        AVPLog.Debug("DownloadManager: onInitialized", new Object[0]);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public void onLoadCanceled(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        Log.i("AVProVideo", "onLoadCanceled called");
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public void onLoadCompleted(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AVPLog.Debug("onLoadCompleted called", new Object[0]);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public void onLoadError(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        Log.i("AVProVideo", "onLoadError (param version) : error = " + iOException);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public void onLoadStarted(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AVPLog.Debug("onLoadStarted called", new Object[0]);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMetadata(Metadata metadata) {
        for (int i = 0; i < metadata.length(); i++) {
            Metadata.Entry entry = metadata.get(i);
            if (entry instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entry;
                AVPLog.Verbose("AVProVideo", "onMetadata TextInformationFrame: " + String.format("%s: value=%s", textInformationFrame.id, textInformationFrame.value));
            } else if (entry instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) entry;
                AVPLog.Verbose("AVProVideo", "onMetadata UrlLinkFrame: " + String.format("%s: url=%s", urlLinkFrame.id, urlLinkFrame.url));
            } else if (entry instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entry;
                AVPLog.Verbose("AVProVideo", "onMetadata PrivFrame: " + String.format("%s: owner=%s | dataLength=%d", privFrame.id, privFrame.owner, Integer.valueOf(privFrame.privateData.length)));
            } else if (entry instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) entry;
                AVPLog.Verbose("AVProVideo", "onMetadata GeobFrame: " + String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.id, geobFrame.mimeType, geobFrame.filename, geobFrame.description));
            } else if (entry instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) entry;
                AVPLog.Verbose("AVProVideo", "onMetadata ApicFrame: " + String.format("%s: mimeType=%s, description=%s", apicFrame.id, apicFrame.mimeType, apicFrame.description));
            } else if (entry instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entry;
                AVPLog.Verbose("AVProVideo", "onMetadata CommentFrame: " + String.format("%s: language=%s, description=%s", commentFrame.id, commentFrame.language, commentFrame.description));
            } else if (entry instanceof Id3Frame) {
                AVPLog.Verbose("AVProVideo", "onMetadata Id3Frame: " + String.format("%s", ((Id3Frame) entry).id));
            } else if (entry instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) entry;
                AVPLog.Verbose("AVProVideo", "onMetadata EventMessage: " + String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.schemeIdUri, Long.valueOf(eventMessage.id), eventMessage.value));
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        AVPLog.Debug("onPlaybackParametersChanged called", new Object[0]);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackStateChanged(int i) {
        int size;
        AVPLog.Debug("onPlaybackStateChanged: state = " + i + " | m_VideoState = " + this.m_VideoState, new Object[0]);
        if (i == 1) {
            if (this.m_bDebugLogStateChange) {
                System.out.println("AVProVideo video state: idle");
            }
            this.m_bIsBuffering = false;
            this.m_VideoState = 0;
            return;
        }
        if (i == 2) {
            if (this.m_bDebugLogStateChange) {
                System.out.println("AVProVideo video state: buffering");
            }
            if (this.m_VideoState != 2) {
                this.m_VideoState = 4;
            }
            this.m_bIsBuffering = true;
            return;
        }
        if (i != 3) {
            if (i != 4) {
                if (this.m_bDebugLogStateChange) {
                    System.out.println("AVProVideo video state: " + i);
                }
                this.m_bIsBuffering = false;
                return;
            }
            if (this.m_bDebugLogStateChange) {
                System.out.println("AVProVideo video state: ended");
            }
            this.m_ExoPlayer.setPlayWhenReady(false);
            this.m_VideoState = 8;
            this.m_bIsBuffering = false;
            this.m_bFinishedSeeking = this.m_bIsSeeking;
            this.m_bIsSeeking = false;
            return;
        }
        if (this.m_bDebugLogStateChange) {
            System.out.println("AVProVideo video state: ready | m_VideoState: " + this.m_VideoState + " | m_bIsBuffering: " + this.m_bIsBuffering);
        }
        this.m_bIsBuffering = false;
        this.m_bFinishedSeeking = this.m_bIsSeeking;
        this.m_bIsSeeking = false;
        UpdateLooping();
        UpdateAudioVolumes();
        synchronized (this.m_OpenCloseCommandQueue) {
            size = this.m_OpenCloseCommandQueue.size();
        }
        if (size > 0) {
            AVPLog.Debug("onPlaybackStateChanged: STATE_READY : m_OpenCloseCommandQueue has commands queued: " + size, new Object[0]);
            if (this.m_bDebugLogStateChange) {
                System.out.println("AVProVideo video state: has pending file path");
                return;
            }
            return;
        }
        int i2 = this.m_VideoState;
        if (i2 >= 2) {
            this.m_VideoState = i2 != 2 ? i2 : 3;
            UpdateLiveFlagForTimeline(this.m_ExoPlayer.getCurrentTimeline());
            Format videoFormat = this.m_ExoPlayer.getVideoFormat();
            if (videoFormat == null) {
                videoFormat = this.m_Video_Format;
            }
            boolean z = videoFormat == null && this.m_ExoPlayer.getAudioFormat() != null && !this.m_bSourceHasVideo && this.m_bSourceHasAudio;
            AVPLog.Debug("onPlaybackStateChanged: STATE_READY : bIsAudioOnlyFile has = " + z, new Object[0]);
            this.m_bVideo_ReadyStateSet.set(true);
            if (this.m_bVideo_FormatSet.get() || z) {
                DoReadyStateSetup();
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerError(PlaybackException playbackException) {
        AVPLog.Error("onPlayerError - error: {0}", playbackException.getMessage());
        int i = this.m_VideoState;
        if (i <= 0 || i >= 5) {
            return;
        }
        this.m_iLastError = 100;
    }

    @Override // androidx.media3.common.Player.Listener
    public void onRepeatModeChanged(int i) {
        AVPLog.Debug("onRepeatModeChanged called", new Object[0]);
    }

    @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
    public void onRequirementsStateChanged(DownloadManager downloadManager, Requirements requirements, int i) {
        AVPLog.Debug("DownloadManager: onRequirementsStateChanged | notMetRequirements = " + i, new Object[0]);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onShuffleModeEnabledChanged(boolean z) {
        AVPLog.Debug("onShuffleModeEnabledChanged called", new Object[0]);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTimelineChanged(Timeline timeline, int i) {
        if (i == 1) {
            AVPLog.Debug("onTimelineChanged called : reason = " + i, new Object[0]);
            UpdateLiveFlagForTimeline(timeline);
            ExoPlayer exoPlayer = this.m_ExoPlayer;
            if (exoPlayer != null) {
                long duration = exoPlayer.getDuration();
                if (duration != C.TIME_UNSET) {
                    this.m_DurationMs = duration;
                    AVPLog.Debug("onTimelineChanged called : m_DurationMs = " + this.m_DurationMs, new Object[0]);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.media3.common.TrackGroup] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.media3.common.Tracks$Group] */
    @Override // androidx.media3.common.Player.Listener
    public void onTracksChanged(Tracks tracks) {
        int i;
        int i2;
        this.m_TextureTimeStamp = 0L;
        this.m_LastPresentationTimeNS = 0L;
        DefaultTrackSelector defaultTrackSelector = this.m_TrackSelector;
        Object obj = null;
        boolean z = false;
        boolean z2 = true;
        if ((defaultTrackSelector != null ? defaultTrackSelector.getCurrentMappedTrackInfo() : null) == null) {
            this.m_iNumberVideoTracks = 0;
            this.m_aVideoTrackInfo = null;
            this.m_bVideoTracksDirty_Internal.set(true);
            this.m_iNumberAudioTracks = 0;
            this.m_aAudioTrackInfo = null;
            this.m_bAudioTracksDirty_Internal.set(true);
            this.m_iNumberTextTracks = 0;
            this.m_aTextTrackInfo = null;
            this.m_bTextTracksDirty_Internal.set(true);
            return;
        }
        ImmutableList<Tracks.Group> groups = tracks.getGroups();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 < groups.size()) {
            Tracks.Group group = groups.get(i3);
            ?? mediaTrackGroup = group != 0 ? groups.get(i3).getMediaTrackGroup() : obj;
            if (mediaTrackGroup != 0) {
                int type = group.getType();
                int i7 = -1;
                if (type == z2) {
                    boolean zIsSelected = group.isSelected();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= mediaTrackGroup.length) {
                            break;
                        }
                        if (group.isTrackSupported(i8)) {
                            if (this.m_iCurrentAudioTrackIndex == -1 && zIsSelected) {
                                this.m_iCurrentAudioTrackIndex = i5;
                                this.m_iDefaultAudioTrackIndex = i5;
                            }
                            this.m_bSourceHasAudio = true;
                            i5++;
                        } else {
                            i8++;
                        }
                    }
                } else if (type == 2) {
                    boolean zIsSelected2 = group.isSelected();
                    ?? r12 = z;
                    while (true) {
                        int i9 = mediaTrackGroup.length;
                        if (r12 >= i9) {
                            break;
                        }
                        if (i9 == z2 || group.isTrackSupported(r12)) {
                            break;
                        } else {
                            r12++;
                        }
                    }
                    if (this.m_iCurrentVideoTrackIndex == -1 && zIsSelected2) {
                        this.m_iCurrentVideoTrackIndex = i4;
                        this.m_iDefaultVideoTrackIndex = i4;
                    }
                    this.m_bSourceHasVideo = z2;
                    i4++;
                    if (zIsSelected2) {
                        boolean z3 = (this.m_iMaxWidth <= 0 || this.m_iMaxHeight <= 0) ? z : z2;
                        if ((z3 || this.m_iPeakBitrateBps > 0) && this.m_iDefaultVideoTrackIndex > -1) {
                            ArrayList arrayList = new ArrayList();
                            int i10 = Integer.MAX_VALUE;
                            int i11 = -1;
                            for (?? r15 = z; r15 < mediaTrackGroup.length; r15++) {
                                Format format = mediaTrackGroup.getFormat(r15);
                                int i12 = format.width;
                                if (i12 > 0 && (i = format.height) > 0) {
                                    int i13 = i12 * i;
                                    if (i13 < i10) {
                                        i10 = i13;
                                        i11 = r15;
                                    }
                                    if (group.isTrackSupported(r15) && ((!z3 || (format.width <= this.m_iMaxWidth && format.height <= this.m_iMaxHeight)) && ((i2 = this.m_iPeakBitrateBps) <= 0 || format.bitrate <= i2))) {
                                        arrayList.add(Integer.valueOf((int) r15));
                                    }
                                }
                                i7 = -1;
                            }
                            if (i11 > i7 && arrayList.size() == 0) {
                                arrayList.add(Integer.valueOf(i11));
                            }
                            this.m_TrackSelectionOverride = new TrackSelectionOverride((TrackGroup) mediaTrackGroup, arrayList);
                            ExoPlayer exoPlayer = this.m_ExoPlayer;
                            exoPlayer.setTrackSelectionParameters(exoPlayer.getTrackSelectionParameters().buildUpon().setOverrideForType(this.m_TrackSelectionOverride).build());
                        }
                    }
                } else if (type == 3) {
                    boolean zIsSelected3 = group.isSelected();
                    ?? r122 = z;
                    while (true) {
                        if (r122 >= mediaTrackGroup.length) {
                            break;
                        }
                        if (group.isTrackSupported(r122)) {
                            if (this.m_iCurrentTextTrackIndex == -1 && zIsSelected3) {
                                this.m_iCurrentTextTrackIndex = i6;
                                this.m_iDefaultTextTrackIndex = i6;
                            }
                            this.m_bSourceHasTimedText = z2;
                            i6++;
                        } else {
                            r122++;
                        }
                    }
                }
            }
            i3++;
            obj = null;
            z = false;
            z2 = true;
        }
        Format audioFormat = this.m_ExoPlayer.getAudioFormat();
        if (audioFormat != null) {
            this.m_iSourceAudioBitrate = audioFormat.bitrate;
            this.m_SourceAudioId = audioFormat.id;
            this.m_iCurrentAudioTrack_NumChannels = audioFormat.channelCount;
        }
        AVPLog.Verbose("m_iNumberVideoTracks = " + this.m_iNumberVideoTracks + " | iNumberVideoTracks = " + i4, new Object[0]);
        this.m_bVideoTracksDirty_Internal.set(this.m_iNumberVideoTracks != i4);
        AVPLog.Verbose("m_iNumberAudioTracks = " + this.m_iNumberAudioTracks + " | iNumberAudioTracks = " + i5, new Object[0]);
        this.m_bAudioTracksDirty_Internal.set(this.m_iNumberAudioTracks != i5);
        AVPLog.Verbose("m_iNumberTextTracks = " + this.m_iNumberTextTracks + " | iNumberTextTracks = " + i6, new Object[0]);
        this.m_bTextTracksDirty_Internal.set(this.m_iNumberTextTracks != i6);
        if (this.m_iNumberVideoTracks != i4) {
            this.m_iNumberVideoTracks = i4;
            this.m_aVideoTrackInfo = null;
            if (i4 > 0) {
                this.m_aVideoTrackInfo = new Player_Base.TrackInfoForReturn[i4];
                int i14 = 0;
                while (true) {
                    Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
                    if (i14 >= trackInfoForReturnArr.length) {
                        break;
                    }
                    trackInfoForReturnArr[i14] = new Player_Base.TrackInfoForReturn(6);
                    i14++;
                }
            }
            this.m_bVideoTracksDirty_Internal.set(true);
        }
        if (this.m_iNumberAudioTracks != i5) {
            this.m_iNumberAudioTracks = i5;
            this.m_aAudioTrackInfo = null;
            if (i5 > 0) {
                this.m_aAudioTrackInfo = new Player_Base.TrackInfoForReturn[i5];
                int i15 = 0;
                while (true) {
                    Player_Base.TrackInfoForReturn[] trackInfoForReturnArr2 = this.m_aAudioTrackInfo;
                    if (i15 >= trackInfoForReturnArr2.length) {
                        break;
                    }
                    trackInfoForReturnArr2[i15] = new Player_Base.TrackInfoForReturn(4);
                    i15++;
                }
            }
            this.m_bAudioTracksDirty_Internal.set(true);
        }
        if (this.m_iNumberTextTracks != i6) {
            this.m_iNumberTextTracks = i6;
            this.m_aTextTrackInfo = null;
            if (i6 > 0) {
                this.m_aTextTrackInfo = new Player_Base.TrackInfoForReturn[i6];
                int i16 = 0;
                while (true) {
                    Player_Base.TrackInfoForReturn[] trackInfoForReturnArr3 = this.m_aTextTrackInfo;
                    if (i16 >= trackInfoForReturnArr3.length) {
                        break;
                    }
                    trackInfoForReturnArr3[i16] = new Player_Base.TrackInfoForReturn(2);
                    i16++;
                }
            }
            this.m_bTextTracksDirty_Internal.set(true);
        }
        AVPLog.Debug("Total number of audio tracks in source: " + this.m_iNumberAudioTracks + " | current index = " + this.m_iCurrentAudioTrackIndex + " | num channels = " + this.m_iCurrentAudioTrack_NumChannels, new Object[0]);
        AVPLog.Debug("Total number of video tracks in source: " + this.m_iNumberVideoTracks + " | current index = " + this.m_iCurrentVideoTrackIndex, new Object[0]);
        AVPLog.Debug("Total number of text tracks in source: " + this.m_iNumberTextTracks + " | current index = " + this.m_iCurrentTextTrackIndex, new Object[0]);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public void onUpstreamDiscarded(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        AVPLog.Debug("onUpstreamDiscarded called", new Object[0]);
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameMetadataListener
    public void onVideoFrameAboutToBeRendered(long j, long j2, Format format, MediaFormat mediaFormat) {
        this.m_LastPresentationTimeNS = (long) (j * 1000.0f);
    }

    @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
    public void onVideoInputFormatChanged(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AVPLog.Debug("onVideoInputFormatChanged : format: {0}", format);
        this.m_bVideoTracksDirty_Internal.set(true);
        this.m_Video_Format = format;
        this.m_bVideo_FormatSet.set(true);
        if (this.m_bVideo_ReadyStateSet.get()) {
            DoReadyStateSetup();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onVideoSizeChanged(VideoSize videoSize) {
        AVPLog.Debug("videoSize: [{0}, {1}]", Integer.valueOf(videoSize.width), Integer.valueOf(videoSize.height));
        if (this.m_Width == videoSize.width && this.m_Height == videoSize.height) {
            return;
        }
        AVPLog.Info("Changing video size " + this.m_Width + "x" + this.m_Height + " to " + videoSize.width + "x" + videoSize.height, new Object[0]);
        synchronized (this) {
            this.m_Width = videoSize.width;
            this.m_Height = videoSize.height;
            this.m_bSourceHasVideo = true;
        }
    }

    @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
    public void onWaitingForRequirementsChanged(DownloadManager downloadManager, boolean z) {
        AVPLog.Debug("DownloadManager: onWaitingForRequirementsChanged | waitingForRequirements = " + z, new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void AddMediaToCache(String str, String str2, final double d, final int i, final int i2, final double d2, final int i3, final int i4) {
        if (this.m_bUltraBuild) {
            if (!str.startsWith("http://") && !str.startsWith("https://")) {
                Log.i("AVProVideo", "Not caching media - trying to cache from a local location");
                return;
            }
            AVPLog.Debug("AddMediaToCache() called: url = " + str + " | minimumRequiredBitRate = " + d + " | minimumRequiredResolutionWidth = " + i + " | minimumRequiredResolutionHeight = " + i2 + " | headers = " + str2, new Object[0]);
            if (s_DownloadManager != null) {
                final Uri uri = Uri.parse(str);
                String path = uri.getPath();
                DownloadIndex downloadIndex = s_DownloadManager.getDownloadIndex();
                if (downloadIndex != null) {
                    try {
                        if (downloadIndex.getDownload(uri.getPath()) != null) {
                            return;
                        }
                    } catch (IOException e) {
                        Log.e("AVProVideo", "Failed whilst preparing to cache video getting  current cache status for url: " + str + " : " + e.getMessage());
                    }
                }
                int iInferContentType = Util.inferContentType(uri);
                int i5 = this.m_ForcedFileFormat;
                if (i5 == 1) {
                    iInferContentType = 2;
                } else if (i5 == 2) {
                    iInferContentType = 0;
                } else if (i5 == 3) {
                    iInferContentType = 1;
                }
                if (s_HttpDataSourceFactory_ForDownload != null && str2 != null && !str2.isEmpty()) {
                    Map<String, String> mapGetStringAsMap = GetStringAsMap(str2, this.m_KeyServerAuthToken);
                    s_HttpDataSourceFactory_ForDownload.setDefaultRequestProperties(mapGetStringAsMap);
                    String str3 = mapGetStringAsMap.get("User-Agent");
                    if (str3 != null && !str3.isEmpty()) {
                        s_HttpDataSourceFactory_ForDownload.setUserAgent(str3);
                    }
                }
                if (iInferContentType == 4 || iInferContentType == 3 || (d <= 0.0d && i <= 0 && i2 <= 0 && d2 <= 0.0d && i3 <= 0 && i4 <= 0)) {
                    AVPLog.Debug("AddMediaToCache() : Download not limited", new Object[0]);
                    s_DownloadManager.addDownload(new DownloadRequest.Builder(path, uri).build());
                    return;
                }
                AVPLog.Debug("AddMediaToCache() : Using prepare/download method due to limiting", new Object[0]);
                DownloadHelper downloadHelperForMediaItem = DownloadHelper.forMediaItem(MediaItem.fromUri(uri), DefaultTrackSelector.Parameters.getDefaults(this.m_Context), this.m_RenderersFactory, BuildDataSourceFactory(true, false, true, GetStringAsMap(str2, this.m_KeyServerAuthToken)));
                final DefaultTrackSelector.Parameters defaultTrackSelectorParameters = DownloadHelper.getDefaultTrackSelectorParameters(this.m_Context);
                downloadHelperForMediaItem.prepare(new DownloadHelper.Callback() { // from class: com.renderheads.AVPro.Video.Player_ExoPlayer.3
                    @Override // androidx.media3.exoplayer.offline.DownloadHelper.Callback
                    public final void onPrepareError(DownloadHelper downloadHelper, IOException iOException) {
                        Log.e("AVProVideo", "Error whilst preparing to cache video : " + iOException.getMessage());
                        downloadHelper.release();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
                    @Override // androidx.media3.exoplayer.offline.DownloadHelper.Callback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void onPrepared(DownloadHelper downloadHelper) {
                        MappingTrackSelector.MappedTrackInfo mappedTrackInfo;
                        ArrayList arrayList;
                        int i6;
                        TrackGroup trackGroup;
                        int i7;
                        MappingTrackSelector.MappedTrackInfo mappedTrackInfo2;
                        ArrayList arrayList2;
                        int i8;
                        boolean z;
                        Player_ExoPlayer.this.LogDownloadHelper(downloadHelper, uri.getPath());
                        int i9 = 0;
                        while (i9 < downloadHelper.getPeriodCount()) {
                            downloadHelper.clearTrackSelections(i9);
                            MappingTrackSelector.MappedTrackInfo mappedTrackInfo3 = downloadHelper.getMappedTrackInfo(i9);
                            int i10 = 0;
                            while (i10 < mappedTrackInfo3.getRendererCount()) {
                                TrackGroupArray trackGroups = mappedTrackInfo3.getTrackGroups(i10);
                                int rendererType = mappedTrackInfo3.getRendererType(i10);
                                ArrayList arrayList3 = new ArrayList();
                                if (rendererType == 2) {
                                    int i11 = 0;
                                    while (i11 < trackGroups.length) {
                                        ArrayList arrayList4 = new ArrayList();
                                        TrackGroup trackGroup2 = trackGroups.get(i11);
                                        int i12 = 0;
                                        int i13 = -1;
                                        while (true) {
                                            int i14 = trackGroup2.length;
                                            if (i12 >= i14) {
                                                break;
                                            }
                                            if (i14 == 1 || mappedTrackInfo3.getTrackSupport(i10, i11, i12) == 4) {
                                                Format format = trackGroup2.getFormat(i12);
                                                trackGroup = trackGroup2;
                                                double d3 = format.bitrate;
                                                i7 = i9;
                                                mappedTrackInfo2 = mappedTrackInfo3;
                                                if (d3 < d || format.height < i2 || format.width < i) {
                                                    arrayList2 = arrayList3;
                                                    i8 = i11;
                                                    z = false;
                                                } else {
                                                    arrayList2 = arrayList3;
                                                    i8 = i11;
                                                    z = true;
                                                }
                                                double d4 = d2;
                                                if (d3 <= d4 || d4 <= 0.0d) {
                                                    int i15 = format.width;
                                                    int i16 = i3;
                                                    if (i15 <= i16 || i16 <= 0) {
                                                        int i17 = format.height;
                                                        int i18 = i4;
                                                        boolean z2 = i17 <= i18 || i18 <= 0;
                                                        if ((z && z2) || (format.width < 0 && format.height < 0)) {
                                                            AVPLog.Debug("Adding video track (rendererType = " + rendererType + " | rendererIndex = " + i10 + "): bitrate = " + format.bitrate + " | resolution = " + format.width + "x" + format.height, new Object[0]);
                                                            arrayList4.add(Integer.valueOf(i12));
                                                        }
                                                        i13 = i12;
                                                    }
                                                }
                                            } else {
                                                i7 = i9;
                                                mappedTrackInfo2 = mappedTrackInfo3;
                                                arrayList2 = arrayList3;
                                                i8 = i11;
                                                trackGroup = trackGroup2;
                                            }
                                            i12++;
                                            arrayList3 = arrayList2;
                                            trackGroup2 = trackGroup;
                                            i9 = i7;
                                            mappedTrackInfo3 = mappedTrackInfo2;
                                            i11 = i8;
                                        }
                                        int i19 = i9;
                                        MappingTrackSelector.MappedTrackInfo mappedTrackInfo4 = mappedTrackInfo3;
                                        ArrayList arrayList5 = arrayList3;
                                        int i20 = i11;
                                        if (arrayList4.size() == 0 && i13 > -1) {
                                            arrayList4.add(Integer.valueOf(i13));
                                        }
                                        if (arrayList4.size() > 0) {
                                            i6 = i20;
                                            arrayList5.add(new DefaultTrackSelector.SelectionOverride(i6, Ints.toArray(arrayList4)));
                                        } else {
                                            i6 = i20;
                                        }
                                        i11 = i6 + 1;
                                        arrayList3 = arrayList5;
                                        i9 = i19;
                                        mappedTrackInfo3 = mappedTrackInfo4;
                                    }
                                    int i21 = i9;
                                    mappedTrackInfo = mappedTrackInfo3;
                                    arrayList = arrayList3;
                                    if (arrayList.size() > 0) {
                                        i9 = i21;
                                        downloadHelper.addTrackSelectionForSingleRenderer(i9, i10, defaultTrackSelectorParameters, arrayList);
                                    } else {
                                        i9 = i21;
                                    }
                                } else {
                                    mappedTrackInfo = mappedTrackInfo3;
                                    arrayList = arrayList3;
                                    for (int i22 = 0; i22 < trackGroups.length; i22++) {
                                        ArrayList arrayList6 = new ArrayList();
                                        TrackGroup trackGroup3 = trackGroups.get(i22);
                                        for (int i23 = 0; i23 < trackGroup3.length; i23++) {
                                            AVPLog.Debug("Adding (rendererType = " + rendererType + " | rendererIndex = " + i10 + ") periodIndex = " + i9 + " | groupIndex = " + i22 + " | trackIndex = " + i23 + " | format = " + trackGroup3.getFormat(i23).toString(), new Object[0]);
                                            arrayList6.add(Integer.valueOf(i23));
                                        }
                                        if (arrayList6.size() > 0) {
                                            arrayList.add(new DefaultTrackSelector.SelectionOverride(i22, Ints.toArray(arrayList6)));
                                        }
                                    }
                                }
                                if (arrayList.size() > 0) {
                                    downloadHelper.addTrackSelectionForSingleRenderer(i9, i10, defaultTrackSelectorParameters, arrayList);
                                }
                                i10++;
                                mappedTrackInfo3 = mappedTrackInfo;
                            }
                            i9++;
                        }
                        DownloadRequest downloadRequest = downloadHelper.getDownloadRequest(uri.getPath(), null);
                        AVPLog.Debug("downloadRequest streamKeys = " + downloadRequest.streamKeys, new Object[0]);
                        Player_ExoPlayer.s_DownloadManager.addDownload(downloadRequest);
                        downloadHelper.release();
                    }
                });
            }
        }
    }
}
