package io.rong.common.videoslimmer;

import android.content.ContentResolver;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.net.Uri;
import android.view.Surface;
import io.rong.common.FileUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.videoslimmer.listner.SlimProgressListener;
import io.rong.common.videoslimmer.muxer.CodecInputSurface;
import io.rong.imlib.NativeClient;
import io.rong.imlib.RongRuntimeException;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class VideoSlimEncoder {
    private static final int FRAME_RATE = 25;
    private static final int IFRAME_INTERVAL = 10;
    private static final int MEDIATYPE_NOT_AUDIO_VIDEO = -233;
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = "VideoSlimEncoder";
    private static final int TIMEOUT_USEC = 2500;
    private static final boolean VERBOSE = true;
    private MediaCodec.BufferInfo mBufferInfo;
    private MediaCodec mDecoder;
    private MediaCodec mEncoder;
    private CodecInputSurface mInputSurface;
    private MediaMuxer mMuxer;
    private int mTrackIndex;
    private String outputPath;
    private String path;
    private int mWidth = -1;
    private int mHeight = -1;
    private int mBitRate = -1;

    private boolean checkParmsError(int nwidth, int nheight, int nbitrate) {
        return nwidth <= 0 || nheight <= 0 || nbitrate <= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01cc, code lost:
    
        r19 = r4;
        r14 = r21;
        r13 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ee A[Catch: all -> 0x03d5, Exception -> 0x03d7, TryCatch #14 {Exception -> 0x03d7, blocks: (B:73:0x01a1, B:75:0x01a7, B:86:0x01d6, B:139:0x02ee, B:147:0x030d, B:150:0x031c, B:154:0x0325, B:161:0x033e, B:163:0x0356, B:165:0x0366, B:167:0x0373, B:169:0x037b, B:159:0x0334, B:170:0x0384, B:171:0x039c, B:94:0x01fb, B:96:0x0205, B:98:0x0215, B:100:0x021d, B:102:0x0224, B:104:0x022c, B:107:0x0239, B:121:0x027a, B:126:0x02ab, B:129:0x02b5, B:130:0x02bf, B:132:0x02cd, B:136:0x02d8, B:122:0x029a, B:172:0x039d, B:173:0x03bb, B:174:0x03bc, B:175:0x03d4), top: B:274:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0474 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x02e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019b A[Catch: Exception -> 0x01bb, all -> 0x03dd, TRY_ENTER, TRY_LEAVE, TryCatch #20 {Exception -> 0x01bb, blocks: (B:55:0x014e, B:71:0x019b), top: B:277:0x014e }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9 A[ADDED_TO_REGION, EDGE_INSN: B:83:0x01c9->B:288:0x01cc BREAK  A[LOOP:1: B:82:0x01c7->B:138:0x02e6]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f1  */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v18, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v5, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v3, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r34v0, types: [io.rong.common.videoslimmer.VideoSlimEncoder] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean convertVideo(String str, String str2, int i, int i2, int i3, SlimProgressListener slimProgressListener) {
        MediaExtractor mediaExtractor;
        byte b;
        ?? mediaExtractor2;
        byte b2;
        boolean z;
        byte b3;
        MediaExtractor mediaExtractor3;
        byte b4;
        int iAddTrack;
        int iSelectTrack;
        MediaExtractor mediaExtractor4;
        byte b5;
        ?? r4;
        int iAddTrack2;
        boolean z2;
        boolean z3;
        int iDequeueOutputBuffer;
        boolean z4;
        int i4;
        int i5;
        ByteBuffer byteBufferAllocate;
        ByteBuffer byteBufferAllocate2;
        boolean z5;
        this.path = str;
        this.outputPath = str2;
        MediaExtractor mediaExtractor5 = null;
        int i6 = 0;
        MediaExtractor mediaExtractor6 = null;
        if (checkParmsError(i, i2, i3)) {
            return false;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (FileUtils.uriStartWithFile(Uri.parse(str))) {
                mediaMetadataRetriever.setDataSource(str.substring(7));
            } else if (FileUtils.uriStartWithContent(Uri.parse(str))) {
                mediaMetadataRetriever.setDataSource(NativeClient.getApplicationContext().getContentResolver().openFileDescriptor(Uri.parse(str), "r").getFileDescriptor());
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            long j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9)) * 1000;
            this.mBitRate = i3;
            this.mWidth = i;
            this.mHeight = i2;
            File file = new File(str2);
            try {
                MediaExtractor mediaExtractor7 = new MediaExtractor();
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        mediaExtractor3 = mediaExtractor7;
                        mediaExtractor = mediaExtractor3;
                        mediaExtractor2 = 0;
                        if (mediaExtractor != null) {
                        }
                        if (mediaExtractor2 != 0) {
                        }
                        throw th;
                    }
                    try {
                        if (FileUtils.uriStartWithFile(Uri.parse(this.path))) {
                            String strSubstring = str.substring(7);
                            mediaExtractor7.setDataSource(strSubstring);
                            mediaExtractor2 = strSubstring;
                        } else {
                            boolean zUriStartWithContent = FileUtils.uriStartWithContent(Uri.parse(this.path));
                            if (zUriStartWithContent) {
                                ContentResolver contentResolver = NativeClient.getApplicationContext().getContentResolver();
                                mediaExtractor7.setDataSource(contentResolver.openFileDescriptor(Uri.parse(str), "r").getFileDescriptor());
                                mediaExtractor2 = contentResolver;
                            } else {
                                mediaExtractor7.setDataSource(str);
                                mediaExtractor2 = zUriStartWithContent;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mediaExtractor = mediaExtractor7;
                        mediaExtractor2 = 0;
                        if (mediaExtractor != null) {
                        }
                        if (mediaExtractor2 != 0) {
                        }
                        throw th;
                    }
                    try {
                        try {
                            try {
                                mediaExtractor2 = new MediaExtractor();
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                try {
                                    if (FileUtils.uriStartWithFile(Uri.parse(this.path))) {
                                        mediaExtractor2.setDataSource(str.substring(7));
                                    } else if (FileUtils.uriStartWithContent(Uri.parse(this.path))) {
                                        mediaExtractor2.setDataSource(NativeClient.getApplicationContext().getContentResolver().openFileDescriptor(Uri.parse(str), "r").getFileDescriptor());
                                    } else {
                                        mediaExtractor2.setDataSource(str);
                                    }
                                    try {
                                        try {
                                            this.mMuxer = new MediaMuxer(this.outputPath, 0);
                                            int iSelectTrack2 = selectTrack(mediaExtractor2, true);
                                            if (iSelectTrack2 >= 0) {
                                                try {
                                                    mediaExtractor2.selectTrack(iSelectTrack2);
                                                    mediaExtractor2.seekTo(0L, 0);
                                                    iAddTrack = this.mMuxer.addTrack(mediaExtractor2.getTrackFormat(iSelectTrack2));
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    mediaExtractor = mediaExtractor7;
                                                    b2 = 1;
                                                    mediaExtractor2 = mediaExtractor2;
                                                    try {
                                                        RLog.e(TAG, "convertVideo", e);
                                                        if (mediaExtractor != null) {
                                                            mediaExtractor.release();
                                                        }
                                                        if (mediaExtractor2 != 0) {
                                                            mediaExtractor2.release();
                                                        }
                                                        z = b2 == true ? 1 : 0;
                                                        b3 = b2;
                                                        boolean zReleaseCoder = releaseCoder();
                                                        if (z) {
                                                        }
                                                        return b3;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        if (mediaExtractor != null) {
                                                            mediaExtractor.release();
                                                        }
                                                        if (mediaExtractor2 != 0) {
                                                            mediaExtractor2.release();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                iAddTrack = 0;
                                            }
                                            iSelectTrack = selectTrack(mediaExtractor7, false);
                                            if (iSelectTrack >= 0) {
                                                try {
                                                    try {
                                                        mediaExtractor7.selectTrack(iSelectTrack);
                                                        mediaExtractor7.seekTo(0L, 0);
                                                        prepareEncoder(mediaExtractor7.getTrackFormat(iSelectTrack));
                                                        this.mDecoder.getInputBuffers();
                                                        this.mEncoder.getOutputBuffers();
                                                        boolean z6 = false;
                                                        boolean z7 = false;
                                                        int i7 = MEDIATYPE_NOT_AUDIO_VIDEO;
                                                        mediaExtractor7 = mediaExtractor7;
                                                        while (!z6) {
                                                            if (!z7) {
                                                                try {
                                                                    int sampleTrackIndex = mediaExtractor7.getSampleTrackIndex();
                                                                    if (sampleTrackIndex == iSelectTrack) {
                                                                        try {
                                                                            int iDequeueInputBuffer = this.mDecoder.dequeueInputBuffer(2500L);
                                                                            if (iDequeueInputBuffer >= 0) {
                                                                                int sampleData = mediaExtractor7.readSampleData(this.mDecoder.getInputBuffer(iDequeueInputBuffer), i6);
                                                                                if (sampleData < 0) {
                                                                                    this.mDecoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                                                                    z7 = true;
                                                                                } else {
                                                                                    this.mDecoder.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor7.getSampleTime(), 0);
                                                                                    mediaExtractor7.advance();
                                                                                }
                                                                            }
                                                                        } catch (Exception e3) {
                                                                            e = e3;
                                                                            mediaExtractor = mediaExtractor7;
                                                                            b2 = 1;
                                                                            mediaExtractor2 = mediaExtractor2;
                                                                            RLog.e(TAG, "convertVideo", e);
                                                                            if (mediaExtractor != null) {
                                                                            }
                                                                            if (mediaExtractor2 != 0) {
                                                                            }
                                                                            z = b2 == true ? 1 : 0;
                                                                            b3 = b2;
                                                                            boolean zReleaseCoder2 = releaseCoder();
                                                                            if (z) {
                                                                            }
                                                                            return b3;
                                                                        }
                                                                    } else {
                                                                        if (sampleTrackIndex == -1) {
                                                                            r4 = true;
                                                                        }
                                                                        if (r4 == false) {
                                                                            mediaExtractor4 = mediaExtractor7;
                                                                            try {
                                                                                try {
                                                                                    int iDequeueInputBuffer2 = this.mDecoder.dequeueInputBuffer(2500L);
                                                                                    if (iDequeueInputBuffer2 >= 0) {
                                                                                        this.mDecoder.queueInputBuffer(iDequeueInputBuffer2, 0, 0, 0L, 4);
                                                                                        z7 = true;
                                                                                    }
                                                                                } catch (Exception e4) {
                                                                                    e = e4;
                                                                                    mediaExtractor = mediaExtractor4;
                                                                                    b2 = 1;
                                                                                    mediaExtractor2 = mediaExtractor2;
                                                                                    RLog.e(TAG, "convertVideo", e);
                                                                                    if (mediaExtractor != null) {
                                                                                    }
                                                                                    if (mediaExtractor2 != 0) {
                                                                                    }
                                                                                    z = b2 == true ? 1 : 0;
                                                                                    b3 = b2;
                                                                                    boolean zReleaseCoder22 = releaseCoder();
                                                                                    if (z) {
                                                                                    }
                                                                                    return b3;
                                                                                }
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                mediaExtractor = mediaExtractor4;
                                                                                if (mediaExtractor != null) {
                                                                                }
                                                                                if (mediaExtractor2 != 0) {
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        iAddTrack2 = i7;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                        while (true) {
                                                                            if (!z2 && !z3) {
                                                                                break;
                                                                            }
                                                                            boolean z8 = z3;
                                                                            boolean z9 = z7;
                                                                            iDequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, 2500L);
                                                                            if (iDequeueOutputBuffer == -1) {
                                                                                z4 = z2;
                                                                                i5 = -1;
                                                                                z3 = false;
                                                                            } else {
                                                                                if (iDequeueOutputBuffer != -3) {
                                                                                    if (iDequeueOutputBuffer == -2) {
                                                                                        MediaFormat outputFormat = this.mEncoder.getOutputFormat();
                                                                                        if (iAddTrack2 == MEDIATYPE_NOT_AUDIO_VIDEO) {
                                                                                            iAddTrack2 = this.mMuxer.addTrack(outputFormat);
                                                                                            this.mTrackIndex = iAddTrack2;
                                                                                            this.mMuxer.start();
                                                                                        }
                                                                                    } else {
                                                                                        if (iDequeueOutputBuffer < 0) {
                                                                                            throw new RongRuntimeException("unexpected result from mEncoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                                                                                        }
                                                                                        ByteBuffer outputBuffer = this.mEncoder.getOutputBuffer(iDequeueOutputBuffer);
                                                                                        if (outputBuffer == null) {
                                                                                            throw new RongRuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                                                                                        }
                                                                                        if (this.mBufferInfo.size <= 1) {
                                                                                            z4 = z2;
                                                                                            z6 = (this.mBufferInfo.flags & 4) != 0;
                                                                                            this.mEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                                                            i4 = iAddTrack2;
                                                                                            z3 = z8;
                                                                                            i5 = -1;
                                                                                        } else {
                                                                                            if ((this.mBufferInfo.flags & 2) == 0) {
                                                                                                this.mMuxer.writeSampleData(iAddTrack2, outputBuffer, this.mBufferInfo);
                                                                                            } else {
                                                                                                if (iAddTrack2 == MEDIATYPE_NOT_AUDIO_VIDEO) {
                                                                                                    byte[] bArr = new byte[this.mBufferInfo.size];
                                                                                                    outputBuffer.limit(this.mBufferInfo.offset + this.mBufferInfo.size);
                                                                                                    outputBuffer.position(this.mBufferInfo.offset);
                                                                                                    outputBuffer.get(bArr);
                                                                                                    byte b6 = 1;
                                                                                                    int i8 = this.mBufferInfo.size - 1;
                                                                                                    while (i8 >= 0 && i8 > 3) {
                                                                                                        try {
                                                                                                            if (bArr[i8] == b6 && bArr[i8 - 1] == 0 && bArr[i8 - 2] == 0) {
                                                                                                                int i9 = i8 - 3;
                                                                                                                if (bArr[i9] == 0) {
                                                                                                                    byteBufferAllocate = ByteBuffer.allocate(i9);
                                                                                                                    byteBufferAllocate2 = ByteBuffer.allocate(this.mBufferInfo.size - i9);
                                                                                                                    z4 = z2;
                                                                                                                    byteBufferAllocate.put(bArr, 0, i9).position(0);
                                                                                                                    byteBufferAllocate2.put(bArr, i9, this.mBufferInfo.size - i9).position(0);
                                                                                                                    break;
                                                                                                                }
                                                                                                            }
                                                                                                            i8--;
                                                                                                            z2 = z2;
                                                                                                            b6 = 1;
                                                                                                        } catch (Exception e5) {
                                                                                                            e = e5;
                                                                                                            b5 = b6;
                                                                                                            mediaExtractor = mediaExtractor4;
                                                                                                            b2 = b5;
                                                                                                            mediaExtractor2 = mediaExtractor2;
                                                                                                            RLog.e(TAG, "convertVideo", e);
                                                                                                            if (mediaExtractor != null) {
                                                                                                            }
                                                                                                            if (mediaExtractor2 != 0) {
                                                                                                            }
                                                                                                            z = b2 == true ? 1 : 0;
                                                                                                            b3 = b2;
                                                                                                            boolean zReleaseCoder222 = releaseCoder();
                                                                                                            if (z) {
                                                                                                            }
                                                                                                            return b3;
                                                                                                        }
                                                                                                    }
                                                                                                    z4 = z2;
                                                                                                    byteBufferAllocate = null;
                                                                                                    byteBufferAllocate2 = null;
                                                                                                    MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
                                                                                                    if (byteBufferAllocate != null && byteBufferAllocate2 != null) {
                                                                                                        mediaFormatCreateVideoFormat.setByteBuffer("csd-0", byteBufferAllocate);
                                                                                                        mediaFormatCreateVideoFormat.setByteBuffer("csd-1", byteBufferAllocate2);
                                                                                                    }
                                                                                                    iAddTrack2 = this.mMuxer.addTrack(mediaFormatCreateVideoFormat);
                                                                                                    this.mMuxer.start();
                                                                                                }
                                                                                                if ((this.mBufferInfo.flags & 4) != 0) {
                                                                                                }
                                                                                                this.mEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                                                                i4 = iAddTrack2;
                                                                                                z3 = z8;
                                                                                                i5 = -1;
                                                                                            }
                                                                                            z4 = z2;
                                                                                            if ((this.mBufferInfo.flags & 4) != 0) {
                                                                                            }
                                                                                            this.mEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                                                            i4 = iAddTrack2;
                                                                                            z3 = z8;
                                                                                            i5 = -1;
                                                                                        }
                                                                                        boolean z10 = z6;
                                                                                        if (iDequeueOutputBuffer != i5) {
                                                                                            File file2 = file;
                                                                                            int iDequeueOutputBuffer2 = this.mDecoder.dequeueOutputBuffer(this.mBufferInfo, 2500L);
                                                                                            if (iDequeueOutputBuffer2 == -1) {
                                                                                                file = file2;
                                                                                                z4 = false;
                                                                                            } else {
                                                                                                if (iDequeueOutputBuffer2 != -3) {
                                                                                                    if (iDequeueOutputBuffer2 == -2) {
                                                                                                        this.mDecoder.getOutputFormat();
                                                                                                    } else {
                                                                                                        if (iDequeueOutputBuffer2 < 0) {
                                                                                                            throw new RongRuntimeException("unexpected result from mDecoder.dequeueOutputBuffer: " + iDequeueOutputBuffer2);
                                                                                                        }
                                                                                                        boolean z11 = this.mBufferInfo.size != 0;
                                                                                                        this.mDecoder.releaseOutputBuffer(iDequeueOutputBuffer2, z11);
                                                                                                        if (z11) {
                                                                                                            try {
                                                                                                                this.mInputSurface.awaitNewImage();
                                                                                                                z5 = false;
                                                                                                            } catch (Exception e6) {
                                                                                                                RLog.e(TAG, e6.getMessage());
                                                                                                                z5 = true;
                                                                                                            }
                                                                                                            if (z5) {
                                                                                                                file = file2;
                                                                                                            } else {
                                                                                                                this.mInputSurface.drawImage();
                                                                                                                this.mInputSurface.setPresentationTime(this.mBufferInfo.presentationTimeUs * 1000);
                                                                                                                if (slimProgressListener != null) {
                                                                                                                    file = file2;
                                                                                                                    slimProgressListener.onProgress((this.mBufferInfo.presentationTimeUs / j) * 100.0f);
                                                                                                                } else {
                                                                                                                    file = file2;
                                                                                                                }
                                                                                                                this.mInputSurface.swapBuffers();
                                                                                                            }
                                                                                                            if ((this.mBufferInfo.flags & 4) != 0) {
                                                                                                                this.mEncoder.signalEndOfInputStream();
                                                                                                                z4 = false;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                file = file2;
                                                                                            }
                                                                                        }
                                                                                        z6 = z10;
                                                                                        iAddTrack2 = i4;
                                                                                        z7 = z9;
                                                                                        z2 = z4;
                                                                                    }
                                                                                }
                                                                                z4 = z2;
                                                                                z3 = z8;
                                                                                i5 = -1;
                                                                            }
                                                                            i4 = iAddTrack2;
                                                                            boolean z102 = z6;
                                                                            if (iDequeueOutputBuffer != i5) {
                                                                            }
                                                                            z6 = z102;
                                                                            iAddTrack2 = i4;
                                                                            z7 = z9;
                                                                            z2 = z4;
                                                                        }
                                                                    }
                                                                    r4 = i6;
                                                                    if (r4 == false) {
                                                                    }
                                                                    iAddTrack2 = i7;
                                                                    z2 = true;
                                                                    z3 = true;
                                                                    while (true) {
                                                                        if (!z2) {
                                                                        }
                                                                        boolean z82 = z3;
                                                                        boolean z92 = z7;
                                                                        iDequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, 2500L);
                                                                        if (iDequeueOutputBuffer == -1) {
                                                                        }
                                                                        i4 = iAddTrack2;
                                                                        boolean z1022 = z6;
                                                                        if (iDequeueOutputBuffer != i5) {
                                                                        }
                                                                        z6 = z1022;
                                                                        iAddTrack2 = i4;
                                                                        z7 = z92;
                                                                        z2 = z4;
                                                                    }
                                                                } catch (Exception e7) {
                                                                    e = e7;
                                                                    mediaExtractor4 = mediaExtractor7;
                                                                }
                                                            }
                                                            mediaExtractor4 = mediaExtractor7;
                                                            iAddTrack2 = i7;
                                                            z2 = true;
                                                            z3 = true;
                                                            while (true) {
                                                                if (!z2) {
                                                                }
                                                                boolean z822 = z3;
                                                                boolean z922 = z7;
                                                                iDequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, 2500L);
                                                                if (iDequeueOutputBuffer == -1) {
                                                                }
                                                                i4 = iAddTrack2;
                                                                boolean z10222 = z6;
                                                                if (iDequeueOutputBuffer != i5) {
                                                                }
                                                                z6 = z10222;
                                                                iAddTrack2 = i4;
                                                                z7 = z922;
                                                                z2 = z4;
                                                            }
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        mediaExtractor4 = mediaExtractor7;
                                                        b5 = 1;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    mediaExtractor4 = mediaExtractor7;
                                                }
                                            }
                                            mediaExtractor6 = mediaExtractor7;
                                        } catch (Exception e9) {
                                            e = e9;
                                            mediaExtractor6 = mediaExtractor7;
                                            mediaExtractor7 = 1;
                                        }
                                        try {
                                            mediaExtractor6.unselectTrack(iSelectTrack);
                                            b3 = 1;
                                            writeAudioTrack(mediaExtractor2, this.mMuxer, this.mBufferInfo, -1L, -1L, file, iAddTrack);
                                            mediaExtractor6.release();
                                            mediaExtractor2.release();
                                            z = false;
                                        } catch (Exception e10) {
                                            e = e10;
                                            mediaExtractor7 = 1;
                                            mediaExtractor = mediaExtractor6;
                                            b2 = mediaExtractor7;
                                            mediaExtractor2 = mediaExtractor2;
                                            RLog.e(TAG, "convertVideo", e);
                                            if (mediaExtractor != null) {
                                            }
                                            if (mediaExtractor2 != 0) {
                                            }
                                            z = b2 == true ? 1 : 0;
                                            b3 = b2;
                                            boolean zReleaseCoder2222 = releaseCoder();
                                            if (z) {
                                            }
                                            return b3;
                                        }
                                    } catch (IOException e11) {
                                        throw new RongRuntimeException("MediaMuxer creation failed", e11);
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    mediaExtractor = mediaExtractor7;
                                }
                            } catch (Exception e12) {
                                RLog.e(TAG, e12.toString());
                                mediaExtractor7.release();
                                mediaExtractor2.release();
                                return false;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            mediaExtractor5 = mediaExtractor7;
                            mediaExtractor = mediaExtractor5;
                            if (mediaExtractor != null) {
                            }
                            if (mediaExtractor2 != 0) {
                            }
                            throw th;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        mediaExtractor3 = mediaExtractor7;
                        b4 = 1;
                        mediaExtractor = mediaExtractor3;
                        b = b4;
                        mediaExtractor2 = 0;
                        b2 = b;
                        RLog.e(TAG, "convertVideo", e);
                        if (mediaExtractor != null) {
                        }
                        if (mediaExtractor2 != 0) {
                        }
                        z = b2 == true ? 1 : 0;
                        b3 = b2;
                        boolean zReleaseCoder22222 = releaseCoder();
                        if (z) {
                        }
                        return b3;
                    }
                } catch (Exception e14) {
                    mediaExtractor3 = mediaExtractor7;
                    b4 = 1;
                    try {
                        RLog.e(TAG, e14.toString());
                        mediaExtractor3.release();
                        return false;
                    } catch (Exception e15) {
                        e = e15;
                        mediaExtractor = mediaExtractor3;
                        b = b4;
                        mediaExtractor2 = 0;
                        b2 = b;
                        RLog.e(TAG, "convertVideo", e);
                        if (mediaExtractor != null) {
                        }
                        if (mediaExtractor2 != 0) {
                        }
                        z = b2 == true ? 1 : 0;
                        b3 = b2;
                        boolean zReleaseCoder222222 = releaseCoder();
                        if (z) {
                        }
                        return b3;
                    } catch (Throwable th9) {
                        th = th9;
                        mediaExtractor = mediaExtractor3;
                        mediaExtractor2 = 0;
                        if (mediaExtractor != null) {
                        }
                        if (mediaExtractor2 != 0) {
                        }
                        throw th;
                    }
                }
            } catch (Exception e16) {
                e = e16;
                b = 1;
                mediaExtractor = null;
            } catch (Throwable th10) {
                th = th10;
                mediaExtractor = null;
            }
            boolean zReleaseCoder2222222 = releaseCoder();
            if (z || zReleaseCoder2222222) {
                return b3;
            }
            return false;
        } catch (Exception e17) {
            RLog.e(TAG, e17.toString());
            return false;
        }
    }

    private long simpleReadAndWriteTrack(MediaExtractor extractor, MediaMuxer mediaMuxer, MediaCodec.BufferInfo info, long start, long end, boolean isAudio) throws Exception {
        boolean z;
        int iSelectTrack = selectTrack(extractor, isAudio);
        if (iSelectTrack < 0) {
            return -1L;
        }
        extractor.selectTrack(iSelectTrack);
        MediaFormat trackFormat = extractor.getTrackFormat(iSelectTrack);
        int iAddTrack = mediaMuxer.addTrack(trackFormat);
        if (!isAudio) {
            mediaMuxer.start();
        }
        int integer = trackFormat.getInteger("max-input-size");
        if (start > 0) {
            extractor.seekTo(start, 0);
        } else {
            extractor.seekTo(0L, 0);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(integer);
        long j = -1;
        boolean z2 = false;
        while (!z2) {
            int sampleTrackIndex = extractor.getSampleTrackIndex();
            if (sampleTrackIndex == iSelectTrack) {
                info.size = extractor.readSampleData(byteBufferAllocateDirect, 0);
                if (info.size < 0) {
                    info.size = 0;
                } else {
                    info.presentationTimeUs = extractor.getSampleTime();
                    if (start > 0 && j == -1) {
                        j = info.presentationTimeUs;
                    }
                    if (end < 0 || info.presentationTimeUs < end) {
                        info.offset = 0;
                        info.flags = extractor.getSampleFlags();
                        mediaMuxer.writeSampleData(iAddTrack, byteBufferAllocateDirect, info);
                        extractor.advance();
                    }
                }
            } else {
                z = sampleTrackIndex == -1;
            }
            if (z) {
                z2 = true;
            }
        }
        extractor.unselectTrack(iSelectTrack);
        return j;
    }

    private long writeAudioTrack(MediaExtractor extractor, MediaMuxer mediaMuxer, MediaCodec.BufferInfo info, long start, long end, File file, int muxerTrackIndex) throws Exception {
        boolean z;
        boolean z2 = true;
        int iSelectTrack = selectTrack(extractor, true);
        if (iSelectTrack < 0) {
            return -1L;
        }
        extractor.selectTrack(iSelectTrack);
        int integer = extractor.getTrackFormat(iSelectTrack).getInteger("max-input-size");
        long j = 0;
        if (start > 0) {
            extractor.seekTo(start, 0);
        } else {
            extractor.seekTo(0L, 0);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(integer);
        long j2 = -1;
        boolean z3 = false;
        while (!z3) {
            int sampleTrackIndex = extractor.getSampleTrackIndex();
            if (sampleTrackIndex == iSelectTrack) {
                info.size = extractor.readSampleData(byteBufferAllocateDirect, 0);
                if (info.size < 0) {
                    info.size = 0;
                    z = z2;
                } else {
                    info.presentationTimeUs = extractor.getSampleTime();
                    if (start > 0 && j2 == -1) {
                        j2 = info.presentationTimeUs;
                    }
                    if (end < j || info.presentationTimeUs < end) {
                        info.offset = 0;
                        info.flags = extractor.getSampleFlags();
                        mediaMuxer.writeSampleData(muxerTrackIndex, byteBufferAllocateDirect, info);
                        extractor.advance();
                    }
                }
            } else {
                z = sampleTrackIndex == -1;
            }
            if (z) {
                z3 = true;
            }
            z2 = true;
            j = 0;
        }
        extractor.unselectTrack(iSelectTrack);
        return j2;
    }

    private int selectTrack(MediaExtractor extractor, boolean audio) {
        int trackCount = extractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = extractor.getTrackFormat(i).getString("mime");
            if (audio) {
                if (string.startsWith("audio/")) {
                    return i;
                }
            } else if (string.startsWith("video/")) {
                return i;
            }
        }
        return MEDIATYPE_NOT_AUDIO_VIDEO;
    }

    private void prepareEncoder(MediaFormat inputFormat) {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.mWidth, this.mHeight);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.mBitRate);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 25);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 10);
        RLog.d(TAG, "format: " + mediaFormatCreateVideoFormat);
        try {
            this.mEncoder = MediaCodec.createEncoderByType("video/avc");
        } catch (IOException e) {
            RLog.d(TAG, "prepareEncoder:" + e);
        }
        this.mEncoder.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        CodecInputSurface codecInputSurface = new CodecInputSurface(this.mEncoder.createInputSurface());
        this.mInputSurface = codecInputSurface;
        codecInputSurface.makeCurrent();
        this.mEncoder.start();
        try {
            this.mDecoder = MediaCodec.createDecoderByType(inputFormat.getString("mime"));
        } catch (IOException e2) {
            RLog.d(TAG, "prepareEncoder:" + e2);
        }
        this.mInputSurface.createRender();
        this.mDecoder.configure(inputFormat, this.mInputSurface.getSurface(), (MediaCrypto) null, 0);
        this.mDecoder.start();
        this.mTrackIndex = -1;
    }

    private boolean releaseCoder() {
        RLog.d(TAG, "releasing encoder objects");
        MediaCodec mediaCodec = this.mEncoder;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.mEncoder.release();
            this.mEncoder = null;
        }
        MediaCodec mediaCodec2 = this.mDecoder;
        if (mediaCodec2 != null) {
            mediaCodec2.stop();
            this.mDecoder.release();
            this.mDecoder = null;
        }
        CodecInputSurface codecInputSurface = this.mInputSurface;
        if (codecInputSurface != null) {
            codecInputSurface.release();
            this.mInputSurface = null;
        }
        MediaMuxer mediaMuxer = this.mMuxer;
        if (mediaMuxer == null) {
            return true;
        }
        try {
            try {
                mediaMuxer.stop();
                this.mMuxer.release();
                return true;
            } catch (Exception unused) {
                RLog.e(TAG, "mMuxer fail");
                this.mMuxer = null;
                return false;
            }
        } finally {
            this.mMuxer = null;
        }
    }
}
