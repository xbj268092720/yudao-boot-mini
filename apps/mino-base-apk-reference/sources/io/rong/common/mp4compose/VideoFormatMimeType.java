package io.rong.common.mp4compose;

import androidx.media3.common.MimeTypes;

/* loaded from: classes2.dex */
public enum VideoFormatMimeType {
    HEVC(MimeTypes.VIDEO_H265),
    AVC(MimeTypes.VIDEO_H264),
    MPEG4(MimeTypes.VIDEO_MP4V),
    H263(MimeTypes.VIDEO_H263),
    AUTO("");

    private final String videoFormatMimeType;

    VideoFormatMimeType(String videoFormatMimeType) {
        this.videoFormatMimeType = videoFormatMimeType;
    }

    public String getFormat() {
        return this.videoFormatMimeType;
    }
}
