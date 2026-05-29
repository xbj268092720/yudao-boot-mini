package io.agora.base.internal.video;

import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class SoftwareVideoEncoderFactory implements VideoEncoderFactory {
    @Override // io.agora.base.internal.video.VideoEncoderFactory
    public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo, boolean z, boolean z2) {
        return createEncoder(videoCodecInfo, z);
    }

    @Override // io.agora.base.internal.video.VideoEncoderFactory
    public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo, boolean z) {
        if (videoCodecInfo.name.equalsIgnoreCase(RtpPayloadFormat.RTP_MEDIA_VP8)) {
            return new VP8Encoder();
        }
        if (videoCodecInfo.name.equalsIgnoreCase(RtpPayloadFormat.RTP_MEDIA_VP9) && VP9Encoder.nativeIsSupported()) {
            return new VP9Encoder();
        }
        if (videoCodecInfo.name.equalsIgnoreCase(RtpPayloadFormat.RTP_MEDIA_H264) && H264Encoder.nativeIsSupported()) {
            return new H264Encoder();
        }
        return null;
    }

    @Override // io.agora.base.internal.video.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs(boolean z) {
        return supportedCodecs();
    }

    static VideoCodecInfo[] supportedCodecs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VideoCodecInfo(RtpPayloadFormat.RTP_MEDIA_VP8, new HashMap()));
        if (VP9Encoder.nativeIsSupported()) {
            arrayList.add(new VideoCodecInfo(RtpPayloadFormat.RTP_MEDIA_VP9, new HashMap()));
        }
        if (H264Encoder.nativeIsSupported()) {
            arrayList.add(new VideoCodecInfo(RtpPayloadFormat.RTP_MEDIA_H264, new HashMap()));
        }
        return (VideoCodecInfo[]) arrayList.toArray(new VideoCodecInfo[arrayList.size()]);
    }
}
