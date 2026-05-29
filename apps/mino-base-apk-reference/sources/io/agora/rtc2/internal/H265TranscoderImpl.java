package io.agora.rtc2.internal;

import io.agora.rtc2.IH265Transcoder;
import io.agora.rtc2.IH265TranscoderObserver;

/* loaded from: classes2.dex */
public class H265TranscoderImpl implements IH265Transcoder {
    protected static H265TranscoderImpl mInstance;
    private final RtcEngineImpl mRtcEngineImpl;

    private H265TranscoderImpl(RtcEngineImpl rtcEngineImpl) {
        this.mRtcEngineImpl = rtcEngineImpl;
    }

    public static synchronized void destroyInstance() {
        mInstance = null;
    }

    public static synchronized H265TranscoderImpl getInstance(RtcEngineImpl rtcEngineImpl) {
        if (mInstance == null) {
            mInstance = new H265TranscoderImpl(rtcEngineImpl);
        }
        return mInstance;
    }

    @Override // io.agora.rtc2.IH265Transcoder
    public int enableTranscode(String token, String channel, int uid) {
        return this.mRtcEngineImpl.h265TranscoderEnableTranscode(token, channel, uid);
    }

    @Override // io.agora.rtc2.IH265Transcoder
    public int queryChannel(String token, String channel, int uid) {
        return this.mRtcEngineImpl.h265TranscoderQueryChannel(token, channel, uid);
    }

    @Override // io.agora.rtc2.IH265Transcoder
    public int registerTranscoderObserver(IH265TranscoderObserver observer) {
        return this.mRtcEngineImpl.h265TranscoderRegisterObserver(observer);
    }

    @Override // io.agora.rtc2.IH265Transcoder
    public int triggerTranscode(String token, String channel, int uid) {
        return this.mRtcEngineImpl.h265TranscoderTriggerTranscode(token, channel, uid);
    }

    @Override // io.agora.rtc2.IH265Transcoder
    public int unregisterTranscoderObserver(IH265TranscoderObserver observer) {
        return this.mRtcEngineImpl.h265TranscoderUnregisterObserver(observer);
    }
}
