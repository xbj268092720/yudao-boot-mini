package com.dtf.face.photinus;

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
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class VideoWriter {
    private static final int BIT_RATE = 3000000;
    private static final float BPP = 0.25f;
    private static final int FRAME_RATE = 30;
    private static final int IFRAME_INTERVAL = 10;
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = "DTF";
    private static final boolean VERBOSE = true;
    private static boolean needRecord = true;
    private MediaCodec _Encoder;
    private MediaMuxer _Muxer;
    private boolean _MuxerStarted;
    private int _TrackIndex;
    private int _angle;
    private int _frameIndex;
    private OnVideoListener _listener;
    private int _previewHeight;
    private int _previewWidth;
    private long _tsStart;
    private File _outputFile = null;
    private boolean _running = false;
    private boolean _acceptsNewRequests = false;
    private final ArrayList<Request> _globalRequestQueue = new ArrayList<>();
    private Thread _runLoopThread = new Thread(new Runnable() { // from class: com.dtf.face.photinus.VideoWriter.1
        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            while (VideoWriter.this._running) {
                Request requestPopRequest = VideoWriter.this.popRequest();
                if (requestPopRequest == null) {
                    try {
                        Thread.sleep(10L);
                    } catch (Exception unused) {
                    }
                } else {
                    int iOrdinal = requestPopRequest.type.ordinal();
                    if (iOrdinal == 0) {
                        VideoWriter.this._tsStart = System.currentTimeMillis();
                        VideoWriter.this._outputFile = new File(requestPopRequest.fileUri.getPath());
                        VideoWriter.this.createEncoder();
                        VideoWriter.this._frameIndex = 0;
                    } else if (iOrdinal == 1) {
                        try {
                            Frame frame = requestPopRequest.frame;
                            frame.data = VideoWriter.rotateYUV420Degree(frame.data, VideoWriter.this._previewWidth, VideoWriter.this._previewHeight, VideoWriter.this._angle);
                            VideoWriter videoWriter = VideoWriter.this;
                            videoWriter.encodeNextFrame(videoWriter._frameIndex, requestPopRequest.frame);
                            VideoWriter.access$508(VideoWriter.this);
                        } catch (Exception e) {
                            if (VideoWriter.this._listener != null) {
                                VideoWriter.this._listener.onException(e);
                            }
                        }
                    } else if (iOrdinal != 2) {
                        continue;
                    } else {
                        try {
                            VideoWriter videoWriter2 = VideoWriter.this;
                            videoWriter2.encodeNextFrame(videoWriter2._frameIndex, null);
                            if (VideoWriter.this._Encoder != null) {
                                VideoWriter.this._Encoder.stop();
                                VideoWriter.this._Encoder.release();
                                VideoWriter.this._Encoder = null;
                            }
                            if (VideoWriter.this._Muxer != null) {
                                VideoWriter.this._Muxer.stop();
                                VideoWriter.this._Muxer.release();
                                VideoWriter.this._Muxer = null;
                                VideoWriter.this._MuxerStarted = false;
                            }
                            if (VideoWriter.this._listener != null) {
                                VideoWriter.this._listener.onWriteComplete(this);
                            }
                        } catch (Throwable th) {
                            try {
                                if (VideoWriter.this._listener != null) {
                                    VideoWriter.this._listener.onVideoException(th);
                                }
                            } finally {
                                VideoWriter.this._running = false;
                            }
                        }
                    }
                }
            }
        }
    });

    /* renamed from: com.dtf.face.photinus.VideoWriter$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$dtf$face$photinus$VideoWriter$RequestType;

        static {
            RequestType.values();
            int[] iArr = new int[3];
            $SwitchMap$com$dtf$face$photinus$VideoWriter$RequestType = iArr;
            try {
                iArr[RequestType.rStartNewMovie.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dtf$face$photinus$VideoWriter$RequestType[RequestType.rAddMovieFrame.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dtf$face$photinus$VideoWriter$RequestType[RequestType.rCloseMoveFile.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface OnVideoListener {
        void onException(Throwable th);

        void onVideoException(Throwable th);

        void onWriteComplete(VideoWriter videoWriter);
    }

    public enum RequestType {
        rStartNewMovie,
        rAddMovieFrame,
        rCloseMoveFile
    }

    public VideoWriter(OnVideoListener onVideoListener) {
        this._listener = onVideoListener;
    }

    public static /* synthetic */ int access$508(VideoWriter videoWriter) {
        int i = videoWriter._frameIndex;
        videoWriter._frameIndex = i + 1;
        return i;
    }

    private int calcBitRate(int i) {
        return (int) (i * BPP * this._previewHeight * this._previewWidth);
    }

    public static long computePresentationTime(int i) {
        return ((i * PlaybackException.CUSTOM_ERROR_CODE_BASE) / 30) + 132;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createEncoder() {
        try {
            needRecord = true;
            MediaCodecInfo mediaCodecInfoSelectCodec = selectCodec("video/avc");
            if (mediaCodecInfoSelectCodec == null) {
                return;
            }
            int i = this._angle;
            MediaFormat mediaFormatCreateVideoFormat = (i == 90 || i == 270) ? MediaFormat.createVideoFormat("video/avc", this._previewHeight, this._previewWidth) : MediaFormat.createVideoFormat("video/avc", this._previewWidth, this._previewHeight);
            mediaFormatCreateVideoFormat.setInteger("color-format", 21);
            mediaFormatCreateVideoFormat.setInteger("bitrate", BIT_RATE);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 10);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(mediaCodecInfoSelectCodec.getName());
            this._Encoder = mediaCodecCreateByCodecName;
            mediaCodecCreateByCodecName.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this._Encoder.start();
            this._Muxer = new MediaMuxer(this._outputFile.getAbsolutePath(), 0);
        } catch (Throwable th) {
            OnVideoListener onVideoListener = this._listener;
            if (onVideoListener != null) {
                onVideoListener.onException(th);
            }
            this._running = false;
            this._acceptsNewRequests = false;
            this._globalRequestQueue.clear();
        }
    }

    private void drainEncoder(boolean z, MediaCodec.BufferInfo bufferInfo) {
        if (z) {
            try {
                this._Encoder.signalEndOfInputStream();
            } catch (Exception unused) {
            }
        }
        ByteBuffer[] outputBuffers = this._Encoder.getOutputBuffers();
        while (true) {
            int iDequeueOutputBuffer = this._Encoder.dequeueOutputBuffer(bufferInfo, 10000L);
            if (iDequeueOutputBuffer == -1) {
                if (!z) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -3) {
                outputBuffers = this._Encoder.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                if (this._MuxerStarted) {
                    throw new RuntimeException("format changed twice");
                }
                this._TrackIndex = this._Muxer.addTrack(this._Encoder.getOutputFormat());
                this._Muxer.start();
                this._MuxerStarted = true;
            } else if (iDequeueOutputBuffer >= 0) {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                if (byteBuffer == null) {
                    throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                }
                if ((bufferInfo.flags & 2) != 0) {
                    bufferInfo.size = 0;
                }
                if (bufferInfo.size != 0) {
                    if (!this._MuxerStarted) {
                        throw new RuntimeException("muxer hasn't started");
                    }
                    byteBuffer.position(bufferInfo.offset);
                    byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    try {
                        this._Muxer.writeSampleData(this._TrackIndex, byteBuffer, bufferInfo);
                    } catch (Exception unused2) {
                    }
                }
                this._Encoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((bufferInfo.flags & 4) != 0) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void encodeNextFrame(int i, Frame frame) throws MediaCodec.CryptoException {
        ByteBuffer[] inputBuffers = this._Encoder.getInputBuffers();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueInputBuffer = this._Encoder.dequeueInputBuffer(10000L);
        if (iDequeueInputBuffer >= 0) {
            long jComputePresentationTime = computePresentationTime(i);
            if (frame == null) {
                this._Encoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, jComputePresentationTime, 4);
                drainEncoder(true, bufferInfo);
                return;
            }
            byte[] bArr = frame.data;
            ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
            byteBuffer.clear();
            byteBuffer.put(bArr);
            if (byteBuffer.position() != byteBuffer.capacity()) {
                String str = "position=" + byteBuffer.position() + "   capacity=" + byteBuffer.capacity() + "limit=" + byteBuffer.limit();
                if (needRecord) {
                    if (ClientConfigUtil.needVideoExDegrade()) {
                        this._listener.onVideoException(new Exception(str));
                    }
                    needRecord = false;
                    RecordService.getInstance().recordEvent(2, "videoException", "msg", str);
                }
            }
            this._Encoder.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, jComputePresentationTime, 0);
            drainEncoder(false, bufferInfo);
        }
    }

    private static boolean isRecognizedFormat(int i) {
        if (i == 39 || i == 2130706688) {
            return true;
        }
        switch (i) {
            case 19:
            case 20:
            case 21:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Request popRequest() {
        synchronized (this._globalRequestQueue) {
            if (this._globalRequestQueue.isEmpty()) {
                return null;
            }
            return this._globalRequestQueue.remove(0);
        }
    }

    private void pushRequest(Request request) {
        synchronized (this._globalRequestQueue) {
            if (this._acceptsNewRequests) {
                if (request.type == RequestType.rCloseMoveFile) {
                    this._acceptsNewRequests = false;
                }
                this._globalRequestQueue.add(request);
            }
        }
    }

    public static void rotate180(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = i * i2;
        int i5 = 0;
        while (true) {
            i3 = i4 / 2;
            if (i5 >= i3) {
                break;
            }
            byte b = bArr[i5];
            int i6 = (i4 - 1) - i5;
            bArr[i5] = bArr[i6];
            bArr[i6] = b;
            i5++;
        }
        for (int i7 = 0; i7 < i3 / 2; i7 += 2) {
            int i8 = i4 + i7;
            int i9 = ((i4 + i3) - 2) - i7;
            byte b2 = bArr[i8];
            int i10 = i9 + 1;
            bArr[i8] = bArr[i10];
            bArr[i10] = b2;
            int i11 = i8 + 1;
            byte b3 = bArr[i11];
            bArr[i11] = bArr[i9];
            bArr[i9] = b3;
        }
    }

    public static byte[] rotateYUV420Degree(byte[] bArr, int i, int i2, int i3) {
        if (i3 == 270) {
            return rotateYUV420Degree270(bArr, i, i2);
        }
        if (i3 == 180) {
            if (!ClientConfigUtil.directlyUseFrameData()) {
                return rotateYUV420Degree180(bArr, i, i2);
            }
            rotate180(bArr, i, i2);
            return bArr;
        }
        if (i3 == 90) {
            return rotateYUV420Degree90(bArr, i, i2);
        }
        if (!ClientConfigUtil.directlyUseFrameData()) {
            return rotateYUV420Degree0(bArr, i, i2);
        }
        int i4 = i * i2;
        for (int i5 = i4; i5 < (i4 * 3) / 2; i5 += 2) {
            byte b = bArr[i5];
            int i6 = i5 + 1;
            bArr[i5] = bArr[i6];
            bArr[i6] = b;
        }
        return bArr;
    }

    private static byte[] rotateYUV420Degree0(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        int i4 = (i3 * 3) / 2;
        byte[] bArr2 = new byte[i4];
        for (int i5 = 0; i5 < i3; i5++) {
            bArr2[i5] = bArr[i5];
        }
        while (i3 < i4) {
            int i6 = i3 + 1;
            bArr2[i3] = bArr[i6];
            bArr2[i6] = bArr[i3];
            i3 += 2;
        }
        return bArr2;
    }

    private static byte[] rotateYUV420Degree180(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        int i4 = (i3 * 3) / 2;
        byte[] bArr2 = new byte[i4];
        int i5 = 0;
        for (int i6 = i3 - 1; i6 >= 0; i6--) {
            bArr2[i5] = bArr[i6];
            i5++;
        }
        for (int i7 = i4 - 1; i7 >= i3; i7 -= 2) {
            int i8 = i5 + 1;
            bArr2[i5] = bArr[i7];
            i5 = i8 + 1;
            bArr2[i8] = bArr[i7 - 1];
        }
        return bArr2;
    }

    public static byte[] rotateYUV420Degree270(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = i * i2;
        int i5 = (i4 * 3) / 2;
        byte[] bArr2 = new byte[i5];
        if (i == 0 && i2 == 0) {
            i4 = 0;
            i3 = 0;
        } else {
            i3 = i2 >> 1;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                bArr2[i6] = bArr[i8 + i7];
                i6++;
                i8 += i;
            }
        }
        for (int i10 = 0; i10 < i; i10 += 2) {
            int i11 = i4;
            for (int i12 = 0; i12 < i3; i12++) {
                int i13 = i11 + i10;
                if (i13 >= i5 - 2) {
                    break;
                }
                bArr2[i6] = bArr[i13];
                bArr2[i6 + 1] = bArr[i13 + 1];
                i6 += 2;
                i11 += i;
            }
        }
        return rotateYUV420Degree180(bArr2, i, i2);
    }

    private static byte[] rotateYUV420Degree90(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        int i4 = (i3 * 3) / 2;
        byte[] bArr2 = new byte[i4];
        int i5 = i2 - 1;
        int i6 = i5 * i;
        int i7 = 0;
        for (int i8 = 0; i8 < i; i8++) {
            int i9 = i6;
            for (int i10 = i5; i10 >= 0; i10--) {
                bArr2[i7] = bArr[i9 + i8];
                i7++;
                i9 -= i;
            }
        }
        int i11 = i4 - 1;
        for (int i12 = i - 1; i12 > 0; i12 -= 2) {
            int i13 = i3;
            for (int i14 = 0; i14 < i2 / 2; i14++) {
                int i15 = i13 + i12;
                bArr2[i11] = bArr[i15 - 1];
                int i16 = i11 - 1;
                bArr2[i16] = bArr[i15];
                i11 = i16 - 1;
                i13 += i;
            }
        }
        return bArr2;
    }

    private static MediaCodecInfo selectCodec(String str) {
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
        return null;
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

    public void addFrame(Frame frame) {
        pushRequest(new Request(frame));
    }

    public void closeFile() {
        pushRequest(new Request());
    }

    public boolean isRunning() {
        return this._running;
    }

    public void openNewFile(Uri uri, int i, int i2, int i3) {
        if (this._running) {
            return;
        }
        this._running = true;
        this._acceptsNewRequests = true;
        this._previewWidth = i;
        this._previewHeight = i2;
        this._angle = i3;
        pushRequest(new Request(uri));
        this._runLoopThread.start();
    }

    public static class Request {
        public Uri fileUri;
        public Frame frame;
        public RequestType type;

        public Request(Uri uri) {
            this.fileUri = uri;
            this.type = RequestType.rStartNewMovie;
        }

        public Request(Frame frame) {
            this.frame = frame;
            this.type = RequestType.rAddMovieFrame;
        }

        public Request() {
            this.type = RequestType.rCloseMoveFile;
        }
    }
}
