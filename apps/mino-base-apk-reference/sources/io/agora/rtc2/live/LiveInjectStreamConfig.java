package io.agora.rtc2.live;

import com.alipay.blueshield.TrustedErrorCode;
import com.dtf.voice.constant.SDKConstants;

/* loaded from: classes2.dex */
public class LiveInjectStreamConfig {
    public int width = 0;
    public int height = 0;
    public int videoGop = 30;
    public int videoFramerate = 15;
    public int videoBitrate = TrustedErrorCode.SIGN_ERROR_CODE_BASE;
    public AudioSampleRateType audioSampleRate = AudioSampleRateType.TYPE_44100;
    public int audioBitrate = 48;
    public int audioChannels = 1;

    public enum AudioSampleRateType {
        TYPE_32000(SDKConstants.RECORD_SAMPLE_RATE_32000),
        TYPE_44100(44100),
        TYPE_48000(48000);

        private int value;

        AudioSampleRateType(int v) {
            this.value = v;
        }

        public static int getValue(AudioSampleRateType type) {
            return type.value;
        }
    }
}
