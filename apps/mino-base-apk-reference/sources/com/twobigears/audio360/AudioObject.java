package com.twobigears.audio360;

/* loaded from: classes2.dex */
public class AudioObject extends SpatDecoderInterface {
    private EventListener eventListener_;
    private transient long swigCPtr;

    protected AudioObject(long j, boolean z) {
        super(Audio360JNI.AudioObject_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    protected static long getCPtr(AudioObject audioObject) {
        if (audioObject == null) {
            return 0L;
        }
        return audioObject.swigCPtr;
    }

    @Override // com.twobigears.audio360.SpatDecoderInterface, com.twobigears.audio360.Object3D, com.twobigears.audio360.TransportControl
    public synchronized void delete() {
        if (this.swigCPtr != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                throw new UnsupportedOperationException("C++ destructor does not have public access");
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public void setEventListener(EventListener eventListener) {
        EventListener eventListener2 = this.eventListener_;
        if (eventListener2 != null) {
            eventListener2.delete();
            this.eventListener_ = null;
        }
        this.eventListener_ = eventListener;
        setEventListenerInternal(eventListener);
    }

    public EngineError open(String str) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_open__SWIG_0(this.swigCPtr, this, str));
    }

    public EngineError open(String str, AssetDescriptor assetDescriptor) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_open__SWIG_1(this.swigCPtr, this, str, AssetDescriptor.getCPtr(assetDescriptor), assetDescriptor));
    }

    public EngineError open(IOStream iOStream, boolean z) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_open__SWIG_2(this.swigCPtr, this, IOStream.getCPtr(iOStream), iOStream, z));
    }

    public EngineError open(AudioFormatDecoder audioFormatDecoder) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_open__SWIG_3(this.swigCPtr, this, AudioFormatDecoder.getCPtr(audioFormatDecoder), audioFormatDecoder));
    }

    public void close() {
        Audio360JNI.AudioObject_close(this.swigCPtr, this);
    }

    public boolean isOpen() {
        return Audio360JNI.AudioObject_isOpen(this.swigCPtr, this);
    }

    public EngineError seekToSample(long j) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_seekToSample(this.swigCPtr, this, j));
    }

    public EngineError seekToMs(float f) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_seekToMs(this.swigCPtr, this, f));
    }

    public long getElapsedTimeInSamples() {
        return Audio360JNI.AudioObject_getElapsedTimeInSamples(this.swigCPtr, this);
    }

    public double getElapsedTimeInMs() {
        return Audio360JNI.AudioObject_getElapsedTimeInMs(this.swigCPtr, this);
    }

    public long getAssetDurationInSamples() {
        return Audio360JNI.AudioObject_getAssetDurationInSamples(this.swigCPtr, this);
    }

    public float getAssetDurationInMs() {
        return Audio360JNI.AudioObject_getAssetDurationInMs(this.swigCPtr, this);
    }

    public void shouldSpatialise(boolean z) {
        Audio360JNI.AudioObject_shouldSpatialise(this.swigCPtr, this, z);
    }

    public boolean isSpatialised() {
        return Audio360JNI.AudioObject_isSpatialised(this.swigCPtr, this);
    }

    public void overrideRanking(boolean z) {
        Audio360JNI.AudioObject_overrideRanking(this.swigCPtr, this, z);
    }

    public EngineError setSpatialisationType(SpatialisationType spatialisationType) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_setSpatialisationType(this.swigCPtr, this, spatialisationType.swigValue()));
    }

    public SpatialisationType getSpatialisationType() {
        return SpatialisationType.swigToEnum(Audio360JNI.AudioObject_getSpatialisationType(this.swigCPtr, this));
    }

    public boolean enableLooping(boolean z) {
        return Audio360JNI.AudioObject_enableLooping(this.swigCPtr, this, z);
    }

    public boolean loopingEnabled() {
        return Audio360JNI.AudioObject_loopingEnabled(this.swigCPtr, this);
    }

    public void setAttenuationMode(AttenuationMode attenuationMode) {
        Audio360JNI.AudioObject_setAttenuationMode(this.swigCPtr, this, attenuationMode.swigValue());
    }

    public AttenuationMode getAttenuationMode() {
        return AttenuationMode.swigToEnum(Audio360JNI.AudioObject_getAttenuationMode(this.swigCPtr, this));
    }

    public void setAttenuationProperties(AttenuationProps attenuationProps) {
        Audio360JNI.AudioObject_setAttenuationProperties(this.swigCPtr, this, AttenuationProps.getCPtr(attenuationProps), attenuationProps);
    }

    public AttenuationProps getAttenuationProperties() {
        return new AttenuationProps(Audio360JNI.AudioObject_getAttenuationProperties(this.swigCPtr, this), true);
    }

    public void setDirectionalityEnabled(boolean z) {
        Audio360JNI.AudioObject_setDirectionalityEnabled(this.swigCPtr, this, z);
    }

    public boolean isDirectionalityEnabled() {
        return Audio360JNI.AudioObject_isDirectionalityEnabled(this.swigCPtr, this);
    }

    public void setDirectionalProperties(DirectionalProps directionalProps) {
        Audio360JNI.AudioObject_setDirectionalProperties(this.swigCPtr, this, DirectionalProps.getCPtr(directionalProps), directionalProps);
    }

    public DirectionalProps getDirectionalProperties() {
        return new DirectionalProps(Audio360JNI.AudioObject_getDirectionalProperties(this.swigCPtr, this), true);
    }

    public void setPitch(float f) {
        Audio360JNI.AudioObject_setPitch(this.swigCPtr, this, f);
    }

    public float getPitch() {
        return Audio360JNI.AudioObject_getPitch(this.swigCPtr, this);
    }

    public SWIGTYPE_p_void createEffect(EffectType effectType) {
        long jAudioObject_createEffect = Audio360JNI.AudioObject_createEffect(this.swigCPtr, this, effectType.swigValue());
        if (jAudioObject_createEffect == 0) {
            return null;
        }
        return new SWIGTYPE_p_void(jAudioObject_createEffect, false);
    }

    public void destroyEffect(SWIGTYPE_p_void sWIGTYPE_p_void) {
        Audio360JNI.AudioObject_destroyEffect(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public EffectType getEffectTypeForHandle(SWIGTYPE_p_void sWIGTYPE_p_void) {
        return EffectType.swigToEnum(Audio360JNI.AudioObject_getEffectTypeForHandle(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void)));
    }

    public EngineError setEffectType(SWIGTYPE_p_void sWIGTYPE_p_void, EffectType effectType) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_setEffectType(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), effectType.swigValue()));
    }

    public EngineError bypassEffect(SWIGTYPE_p_void sWIGTYPE_p_void, boolean z) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_bypassEffect(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), z));
    }

    public boolean isEffectBypassed(SWIGTYPE_p_void sWIGTYPE_p_void) {
        return Audio360JNI.AudioObject_isEffectBypassed(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public EngineError setEffectParam(SWIGTYPE_p_void sWIGTYPE_p_void, EffectParam effectParam, float f) {
        return EngineError.swigToEnum(Audio360JNI.AudioObject_setEffectParam(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), effectParam.swigValue(), f));
    }

    public float getEffectParam(SWIGTYPE_p_void sWIGTYPE_p_void, EffectParam effectParam) {
        return Audio360JNI.AudioObject_getEffectParam(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), effectParam.swigValue());
    }

    public long getNumberOfEffects() {
        return Audio360JNI.AudioObject_getNumberOfEffects(this.swigCPtr, this);
    }

    public SWIGTYPE_p_void getEffect(long j) {
        long jAudioObject_getEffect = Audio360JNI.AudioObject_getEffect(this.swigCPtr, this, j);
        if (jAudioObject_getEffect == 0) {
            return null;
        }
        return new SWIGTYPE_p_void(jAudioObject_getEffect, false);
    }

    public SWIGTYPE_p_void getOutputBus() {
        long jAudioObject_getOutputBus = Audio360JNI.AudioObject_getOutputBus(this.swigCPtr, this);
        if (jAudioObject_getOutputBus == 0) {
            return null;
        }
        return new SWIGTYPE_p_void(jAudioObject_getOutputBus, false);
    }

    private void setEventListenerInternal(EventListener eventListener) {
        Audio360JNI.AudioObject_setEventListenerInternal(this.swigCPtr, this, EventListener.getCPtr(eventListener), eventListener);
    }
}
