package com.renderheads.AVPro.Video;

import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes2.dex */
public class LimitedAdaptiveTrackSelection extends AdaptiveTrackSelection {
    private VideoStreamLimiter m_VideoStreamLimiter;

    public final class Factory extends AdaptiveTrackSelection.Factory {
        public final float bandwidthFraction;
        public final float bufferedFractionToLiveEdgeForQualityIncrease;
        public final Clock clock;
        public VideoStreamLimiter m_VideoStreamLimiter;
        public final int maxDurationForQualityDecreaseMs;
        public final int minDurationForQualityIncreaseMs;
        public final int minDurationToRetainAfterDiscardMs;

        public Factory(Clock clock) {
            AVPLog.Debug("LimitedAdaptiveTrackSelection Factory constructor", new Object[0]);
            this.minDurationForQualityIncreaseMs = 10000;
            this.maxDurationForQualityDecreaseMs = 25000;
            this.minDurationToRetainAfterDiscardMs = 25000;
            this.bandwidthFraction = 0.7f;
            this.bufferedFractionToLiveEdgeForQualityIncrease = 0.75f;
            this.clock = clock;
        }

        @Override // androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection.Factory
        public final AdaptiveTrackSelection createAdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i, BandwidthMeter bandwidthMeter, ImmutableList immutableList) {
            AVPLog.Debug("LimitedAdaptiveTrackSelection Factory createAdaptiveTrackSelection", new Object[0]);
            LimitedAdaptiveTrackSelection limitedAdaptiveTrackSelection = new LimitedAdaptiveTrackSelection(trackGroup, iArr, i, bandwidthMeter, this.minDurationForQualityIncreaseMs, this.maxDurationForQualityDecreaseMs, this.minDurationToRetainAfterDiscardMs, PlaybackException.CUSTOM_ERROR_CODE_BASE, PlaybackException.CUSTOM_ERROR_CODE_BASE, this.bandwidthFraction, this.bufferedFractionToLiveEdgeForQualityIncrease, immutableList, this.clock);
            limitedAdaptiveTrackSelection.m_VideoStreamLimiter = this.m_VideoStreamLimiter;
            return limitedAdaptiveTrackSelection;
        }
    }

    public final class VideoStreamLimiter {
        public boolean m_bDirty;
        public int m_iMaxBitrate = 0;
        public int m_iMaxWidth = 0;
        public int m_iMaxHeight = 0;
    }

    public LimitedAdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i, BandwidthMeter bandwidthMeter, long j, long j2, long j3, int i2, int i3, float f, float f2, List<AdaptiveTrackSelection.AdaptationCheckpoint> list, Clock clock) {
        super(trackGroup, iArr, i, bandwidthMeter, j, j2, j3, i2, i3, f, f2, list, clock);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    @Override // androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean canSelectFormat(Format format, int i, long j) {
        boolean z;
        int i2;
        int i3;
        boolean zCanSelectFormat = super.canSelectFormat(format, i, j);
        VideoStreamLimiter videoStreamLimiter = this.m_VideoStreamLimiter;
        if (videoStreamLimiter != null) {
            int i4 = format.width;
            int i5 = format.height;
            int i6 = videoStreamLimiter.m_iMaxWidth;
            z = (i6 <= 0 || i4 <= i6) && ((i2 = videoStreamLimiter.m_iMaxHeight) <= 0 || i5 <= i2) && ((i3 = videoStreamLimiter.m_iMaxBitrate) <= 0 || i <= i3);
        }
        return zCanSelectFormat && z;
    }

    @Override // androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection, androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int evaluateQueueSize(long j, List<? extends MediaChunk> list) {
        float f;
        int iEvaluateQueueSize = super.evaluateQueueSize(j, list);
        VideoStreamLimiter videoStreamLimiter = this.m_VideoStreamLimiter;
        if (!videoStreamLimiter.m_bDirty) {
            return super.evaluateQueueSize(j, list);
        }
        videoStreamLimiter.m_bDirty = false;
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                i = iEvaluateQueueSize;
                break;
            }
            MediaChunk mediaChunk = list.get(i);
            if (j <= mediaChunk.startTimeUs) {
                AVPLog.Debug("LimitedAdaptiveTrackSelection evaluateQueueSize: mediaDurationBeforeThisChunkS = " + ((mediaChunk.startTimeUs - j) * 1.0E-6f), new Object[0]);
                long j2 = mediaChunk.startTimeUs - j;
                this.m_VideoStreamLimiter.getClass();
                if (j2 > 4000000) {
                    break;
                }
            }
            i++;
        }
        if (list.size() > 0) {
            MediaChunk mediaChunk2 = list.get(0);
            f = (mediaChunk2.endTimeUs - mediaChunk2.startTimeUs) * 1.0E-6f;
        } else {
            f = 0.0f;
        }
        AVPLog.Debug("LimitedAdaptiveTrackSelection evaluateQueueSize: Limiter is DIRTY, parent wants to keep = " + iEvaluateQueueSize + " chunks, but we are actually going to keep " + i + " | fChunkTime = " + f, new Object[0]);
        return i;
    }

    public LimitedAdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter bandwidthMeter) {
        super(trackGroup, iArr, bandwidthMeter);
    }
}
