package com.dtf.face.photinus;

import androidx.media3.common.PlaybackException;

/* loaded from: classes.dex */
public enum VideoFormatConfig {
    S(50, PlaybackException.CUSTOM_ERROR_CODE_BASE),
    M(40, PlaybackException.CUSTOM_ERROR_CODE_BASE),
    L(30, PlaybackException.CUSTOM_ERROR_CODE_BASE);

    private int bitRate;
    private int frameRate;

    VideoFormatConfig(int i, int i2) {
        this.frameRate = i;
        this.bitRate = i2;
    }

    public int getBitRate() {
        return this.bitRate;
    }

    public int getFrameRate() {
        return this.frameRate;
    }
}
