package io.rong.common.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import io.rong.common.mp4compose.SampleType;
import io.rong.common.mp4compose.logger.Logger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
class MuxRender {
    private static final int BUFFER_SIZE = 65536;
    private static final String TAG = "MuxRender";
    private MediaFormat audioFormat;
    private int audioTrackIndex;
    private ByteBuffer byteBuffer;
    private final Logger logger;
    private final MediaMuxer muxer;
    private final List<SampleInfo> sampleInfoList = new ArrayList();
    private boolean started;
    private MediaFormat videoFormat;
    private int videoTrackIndex;

    MuxRender(MediaMuxer muxer, Logger logger) {
        this.muxer = muxer;
        this.logger = logger;
    }

    /* renamed from: io.rong.common.mp4compose.composer.MuxRender$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$common$mp4compose$SampleType;

        static {
            int[] iArr = new int[SampleType.values().length];
            $SwitchMap$io$rong$common$mp4compose$SampleType = iArr;
            try {
                iArr[SampleType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$common$mp4compose$SampleType[SampleType.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    void setOutputFormat(SampleType sampleType, MediaFormat format) {
        int i = AnonymousClass1.$SwitchMap$io$rong$common$mp4compose$SampleType[sampleType.ordinal()];
        if (i == 1) {
            this.videoFormat = format;
        } else {
            if (i == 2) {
                this.audioFormat = format;
                return;
            }
            throw new AssertionError();
        }
    }

    void onSetOutputFormat() {
        MediaFormat mediaFormat = this.videoFormat;
        if (mediaFormat != null && this.audioFormat != null) {
            this.videoTrackIndex = this.muxer.addTrack(mediaFormat);
            this.logger.debug(TAG, "Added track #" + this.videoTrackIndex + " with " + this.videoFormat.getString("mime") + " to muxer");
            this.audioTrackIndex = this.muxer.addTrack(this.audioFormat);
            this.logger.debug(TAG, "Added track #" + this.audioTrackIndex + " with " + this.audioFormat.getString("mime") + " to muxer");
        } else if (mediaFormat != null) {
            this.videoTrackIndex = this.muxer.addTrack(mediaFormat);
            this.logger.debug(TAG, "Added track #" + this.videoTrackIndex + " with " + this.videoFormat.getString("mime") + " to muxer");
        }
        this.muxer.start();
        this.started = true;
        int i = 0;
        if (this.byteBuffer == null) {
            this.byteBuffer = ByteBuffer.allocate(0);
        }
        this.byteBuffer.flip();
        this.logger.debug(TAG, "Output format determined, writing " + this.sampleInfoList.size() + " samples / " + this.byteBuffer.limit() + " bytes to muxer.");
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        for (SampleInfo sampleInfo : this.sampleInfoList) {
            sampleInfo.writeToBufferInfo(bufferInfo, i);
            this.muxer.writeSampleData(getTrackIndexForSampleType(sampleInfo.sampleType), this.byteBuffer, bufferInfo);
            i += sampleInfo.size;
        }
        this.sampleInfoList.clear();
        this.byteBuffer = null;
    }

    void writeSampleData(SampleType sampleType, ByteBuffer byteBuf, MediaCodec.BufferInfo bufferInfo) {
        if (this.started) {
            this.muxer.writeSampleData(getTrackIndexForSampleType(sampleType), byteBuf, bufferInfo);
            return;
        }
        byteBuf.limit(bufferInfo.offset + bufferInfo.size);
        byteBuf.position(bufferInfo.offset);
        if (this.byteBuffer == null) {
            this.byteBuffer = ByteBuffer.allocateDirect(65536).order(ByteOrder.nativeOrder());
        }
        this.byteBuffer.put(byteBuf);
        this.sampleInfoList.add(new SampleInfo(sampleType, bufferInfo.size, bufferInfo, null));
    }

    private int getTrackIndexForSampleType(SampleType sampleType) {
        int i = AnonymousClass1.$SwitchMap$io$rong$common$mp4compose$SampleType[sampleType.ordinal()];
        if (i == 1) {
            return this.videoTrackIndex;
        }
        if (i == 2) {
            return this.audioTrackIndex;
        }
        throw new AssertionError();
    }

    private static class SampleInfo {
        private final int flags;
        private final long presentationTimeUs;
        private final SampleType sampleType;
        private final int size;

        /* synthetic */ SampleInfo(SampleType sampleType, int i, MediaCodec.BufferInfo bufferInfo, AnonymousClass1 anonymousClass1) {
            this(sampleType, i, bufferInfo);
        }

        private SampleInfo(SampleType sampleType, int size, MediaCodec.BufferInfo bufferInfo) {
            this.sampleType = sampleType;
            this.size = size;
            this.presentationTimeUs = bufferInfo.presentationTimeUs;
            this.flags = bufferInfo.flags;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void writeToBufferInfo(MediaCodec.BufferInfo bufferInfo, int offset) {
            bufferInfo.set(offset, this.size, this.presentationTimeUs, this.flags);
        }
    }
}
