package com.dtf.face.config;

import com.alibaba.fastjson.annotation.JSONField;
import com.dtf.voice.constant.SDKConstants;
import io.rong.common.AudioInfoUtils;

/* loaded from: classes.dex */
public class VoiceColl {

    @JSONField(name = "compression")
    public int compression;

    @JSONField(name = "maxKb")
    public int maxKB;

    @JSONField(name = "maxTime")
    public int maxTime;

    @JSONField(name = "minDb")
    public int minDb;

    @JSONField(name = "minTime")
    public int minTime;

    @JSONField(name = "sampleFreq")
    public int sampleFreq = 16000;

    @JSONField(name = "sampleBit")
    public int sampleBit = 16;

    @JSONField(name = "channelNum")
    public int channelNum = 1;

    @JSONField(name = AudioInfoUtils.KEY_FORMAT)
    public String format = SDKConstants.FORMAT_WAV;
}
