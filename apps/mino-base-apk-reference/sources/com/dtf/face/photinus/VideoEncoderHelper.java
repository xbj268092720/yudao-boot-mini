package com.dtf.face.photinus;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.ClientConfigUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class VideoEncoderHelper {
    private static final int IFRAME_INTERVAL = 10;
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = "VideoEncoderHelper";
    private static final boolean VERBOSE = false;
    private static boolean needRecord = true;

    public static class MediaWrapper {
        public MediaCodec _encoder;
        public MediaMuxer _muxer;
        public boolean _muxerStarted;
        public File _outputFile;
        public int _trackIndex;

        public boolean isValid() {
            return (this._encoder == null || this._muxer == null || this._outputFile == null) ? false : true;
        }
    }

    public static long computePresentationTime(int i) {
        return ((i * PlaybackException.CUSTOM_ERROR_CODE_BASE) / 30) + 132;
    }

    private static void drainEncoder(boolean z, MediaCodec.BufferInfo bufferInfo, MediaWrapper mediaWrapper) throws Exception {
        if (z) {
            try {
                mediaWrapper._encoder.signalEndOfInputStream();
            } catch (Exception unused) {
            }
        }
        ByteBuffer[] outputBuffers = mediaWrapper._encoder.getOutputBuffers();
        while (true) {
            int iDequeueOutputBuffer = mediaWrapper._encoder.dequeueOutputBuffer(bufferInfo, 10000L);
            if (iDequeueOutputBuffer == -1) {
                if (!z) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -3) {
                outputBuffers = mediaWrapper._encoder.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                if (mediaWrapper._muxerStarted) {
                    throw new Exception("format changed twice");
                }
                mediaWrapper._trackIndex = mediaWrapper._muxer.addTrack(mediaWrapper._encoder.getOutputFormat());
                mediaWrapper._muxer.start();
                mediaWrapper._muxerStarted = true;
            } else if (iDequeueOutputBuffer >= 0) {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                if (byteBuffer == null) {
                    throw new Exception("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                }
                if ((bufferInfo.flags & 2) != 0) {
                    bufferInfo.size = 0;
                }
                if (bufferInfo.size != 0) {
                    if (!mediaWrapper._muxerStarted) {
                        throw new Exception("muxer hasn't started");
                    }
                    byteBuffer.position(bufferInfo.offset);
                    byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    try {
                        mediaWrapper._muxer.writeSampleData(mediaWrapper._trackIndex, byteBuffer, bufferInfo);
                    } catch (Exception unused2) {
                    }
                }
                mediaWrapper._encoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((bufferInfo.flags & 4) != 0) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    public static void encode(Context context, List<ByteBuffer> list, int i, int i2, int i3, String str, VideoFormatConfig videoFormatConfig, OnVideoWriteListener onVideoWriteListener) {
        MediaWrapper mediaWrapperPrepareEncoder;
        needRecord = true;
        try {
            mediaWrapperPrepareEncoder = prepareEncoder(context, i2, i3, str, videoFormatConfig, i);
        } catch (Exception e) {
            onVideoWriteListener.onVideoWriteError(RecordService.getStackTraceString(e));
            mediaWrapperPrepareEncoder = null;
        }
        if (mediaWrapperPrepareEncoder == null || !mediaWrapperPrepareEncoder.isValid()) {
            return;
        }
        try {
            Iterator<ByteBuffer> it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                encodeNextFrame(i4, VideoWriter.rotateYUV420Degree(it.next().array(), i2, i3, i), mediaWrapperPrepareEncoder);
                i4++;
            }
            encodeNextFrame(i4, null, mediaWrapperPrepareEncoder);
            MediaCodec mediaCodec = mediaWrapperPrepareEncoder._encoder;
            if (mediaCodec != null) {
                mediaCodec.stop();
                mediaWrapperPrepareEncoder._encoder.release();
                mediaWrapperPrepareEncoder._encoder = null;
            }
            MediaMuxer mediaMuxer = mediaWrapperPrepareEncoder._muxer;
            if (mediaMuxer != null) {
                mediaMuxer.stop();
                mediaWrapperPrepareEncoder._muxer.release();
                mediaWrapperPrepareEncoder._muxer = null;
                mediaWrapperPrepareEncoder._muxerStarted = false;
            }
            onVideoWriteListener.onVideoWriteSuccess(Uri.fromFile(mediaWrapperPrepareEncoder._outputFile));
        } catch (Exception e2) {
            onVideoWriteListener.onVideoWriteError(RecordService.getStackTraceString(e2));
        }
    }

    private static void encodeNextFrame(int i, byte[] bArr, MediaWrapper mediaWrapper) throws Exception {
        ByteBuffer[] inputBuffers = mediaWrapper._encoder.getInputBuffers();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueInputBuffer = mediaWrapper._encoder.dequeueInputBuffer(10000L);
        if (iDequeueInputBuffer >= 0) {
            long jComputePresentationTime = computePresentationTime(i);
            if (bArr == null) {
                mediaWrapper._encoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, jComputePresentationTime, 4);
                drainEncoder(true, bufferInfo, mediaWrapper);
                return;
            }
            ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
            byteBuffer.clear();
            byteBuffer.put(bArr);
            if (byteBuffer.position() != byteBuffer.capacity()) {
                String str = "position=" + byteBuffer.position() + "   capacity=" + byteBuffer.capacity() + "limit=" + byteBuffer.limit();
                if (ClientConfigUtil.needVideoExDegrade()) {
                    throw new Exception(str);
                }
                if (needRecord) {
                    needRecord = false;
                    RecordService.getInstance().recordEvent(2, "videoException", "msg", str);
                }
            }
            mediaWrapper._encoder.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, jComputePresentationTime, 0);
            drainEncoder(false, bufferInfo, mediaWrapper);
        }
    }

    public static String getVideoStorePath(Context context) {
        return context == null ? "" : Uri.withAppendedPath(Uri.fromFile(context.getCacheDir()), "Phontinus").getPath();
    }

    public static Uri getVideoStorePathUri(Context context) {
        return context == null ? Uri.EMPTY : Uri.withAppendedPath(Uri.fromFile(context.getCacheDir()), "Phontinus");
    }

    private static MediaWrapper prepareEncoder(Context context, int i, int i2, String str, VideoFormatConfig videoFormatConfig, int i3) throws Exception {
        MediaCodecInfo mediaCodecInfoSelectCodec = selectCodec("video/avc");
        MediaWrapper mediaWrapper = new MediaWrapper();
        Uri videoStorePathUri = getVideoStorePathUri(context);
        File file = new File(videoStorePathUri.getPath());
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(Uri.withAppendedPath(videoStorePathUri, str + ".mp4").getPath());
        mediaWrapper._outputFile = file2;
        if (file2.exists()) {
            mediaWrapper._outputFile.delete();
        }
        MediaFormat mediaFormatCreateVideoFormat = (i3 == 90 || i3 == 270) ? MediaFormat.createVideoFormat("video/avc", i2, i) : MediaFormat.createVideoFormat("video/avc", i, i2);
        mediaFormatCreateVideoFormat.setInteger("color-format", 21);
        mediaFormatCreateVideoFormat.setInteger("bitrate", videoFormatConfig.getBitRate());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", videoFormatConfig.getFrameRate());
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 10);
        try {
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(mediaCodecInfoSelectCodec.getName());
            mediaWrapper._encoder = mediaCodecCreateByCodecName;
            mediaCodecCreateByCodecName.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            mediaWrapper._encoder.start();
            try {
                mediaWrapper._muxer = new MediaMuxer(mediaWrapper._outputFile.getAbsolutePath(), 0);
                return mediaWrapper;
            } catch (IOException e) {
                throw new Exception("create muxer error, msg = " + e.getMessage());
            }
        } catch (IOException e2) {
            throw new Exception("create codec by name error, msg = " + e2.getMessage());
        }
    }

    private static MediaCodecInfo selectCodec(String str) throws Exception {
        MediaCodecInfo mediaCodecInfoSelectGoogleCodec = selectGoogleCodec(str);
        if (mediaCodecInfoSelectGoogleCodec != null) {
            return mediaCodecInfoSelectGoogleCodec;
        }
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        return codecInfoAt;
                    }
                }
            }
        }
        throw new Exception("not support mimeType");
    }

    private static MediaCodecInfo selectGoogleCodec(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                String name = codecInfoAt.getName();
                if (name == null) {
                    name = "";
                }
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str) && name.contains("google")) {
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }
}
