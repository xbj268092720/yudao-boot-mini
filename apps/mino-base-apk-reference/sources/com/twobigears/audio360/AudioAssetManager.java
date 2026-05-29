package com.twobigears.audio360;

/* loaded from: classes2.dex */
public class AudioAssetManager {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected AudioAssetManager(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(AudioAssetManager audioAssetManager) {
        if (audioAssetManager == null) {
            return 0L;
        }
        return audioAssetManager.swigCPtr;
    }

    protected void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                Audio360JNI.delete_AudioAssetManager(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public EngineError loadAudio(AudioAssetHandle audioAssetHandle, String str, AssetDescriptor assetDescriptor, AssetAccessMode assetAccessMode) {
        return EngineError.swigToEnum(Audio360JNI.AudioAssetManager_loadAudio(this.swigCPtr, this, AudioAssetHandle.getCPtr(audioAssetHandle), audioAssetHandle, str, AssetDescriptor.getCPtr(assetDescriptor), assetDescriptor, assetAccessMode.swigValue()));
    }

    public IOStream getNewStream(AudioAssetHandle audioAssetHandle) {
        long jAudioAssetManager_getNewStream = Audio360JNI.AudioAssetManager_getNewStream(this.swigCPtr, this, AudioAssetHandle.getCPtr(audioAssetHandle), audioAssetHandle);
        if (jAudioAssetManager_getNewStream == 0) {
            return null;
        }
        return new IOStream(jAudioAssetManager_getNewStream, false);
    }

    public AudioFormatDecoder getNewDecoder(AudioAssetHandle audioAssetHandle, int i, float f) {
        long jAudioAssetManager_getNewDecoder = Audio360JNI.AudioAssetManager_getNewDecoder(this.swigCPtr, this, AudioAssetHandle.getCPtr(audioAssetHandle), audioAssetHandle, i, f);
        if (jAudioAssetManager_getNewDecoder == 0) {
            return null;
        }
        return new AudioFormatDecoder(jAudioAssetManager_getNewDecoder, false);
    }

    public boolean unloadAudio(AudioAssetHandle audioAssetHandle) {
        return Audio360JNI.AudioAssetManager_unloadAudio(this.swigCPtr, this, AudioAssetHandle.getCPtr(audioAssetHandle), audioAssetHandle);
    }

    public AssetAccessMode getMode(AudioAssetHandle audioAssetHandle) {
        return AssetAccessMode.swigToEnum(Audio360JNI.AudioAssetManager_getMode(this.swigCPtr, this, AudioAssetHandle.getCPtr(audioAssetHandle), audioAssetHandle));
    }

    public String getFormat(AudioAssetHandle audioAssetHandle) {
        return Audio360JNI.AudioAssetManager_getFormat(this.swigCPtr, this, AudioAssetHandle.getCPtr(audioAssetHandle), audioAssetHandle);
    }

    public long getBytesInMemory() {
        return Audio360JNI.AudioAssetManager_getBytesInMemory(this.swigCPtr, this);
    }
}
