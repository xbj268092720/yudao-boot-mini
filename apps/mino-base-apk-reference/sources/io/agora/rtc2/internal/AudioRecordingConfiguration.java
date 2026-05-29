package io.agora.rtc2.internal;

import com.dtf.voice.constant.SDKConstants;

/* loaded from: classes2.dex */
public class AudioRecordingConfiguration {
    public String filePath;
    public int sampleRate = SDKConstants.RECORD_SAMPLE_RATE_32000;
    public boolean codec = true;
    public int fileRecordOption = 3;
    public int quality = 1;
    public int recordingChannel = 1;
}
