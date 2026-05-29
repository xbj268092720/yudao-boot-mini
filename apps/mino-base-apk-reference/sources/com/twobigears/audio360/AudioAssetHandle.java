package com.twobigears.audio360;

/* loaded from: classes2.dex */
public class AudioAssetHandle {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected AudioAssetHandle(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(AudioAssetHandle audioAssetHandle) {
        if (audioAssetHandle == null) {
            return 0L;
        }
        return audioAssetHandle.swigCPtr;
    }

    protected void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                Audio360JNI.delete_AudioAssetHandle(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void setIndex(long j) {
        Audio360JNI.AudioAssetHandle_index_set(this.swigCPtr, this, j);
    }

    public long getIndex() {
        return Audio360JNI.AudioAssetHandle_index_get(this.swigCPtr, this);
    }

    public void setId(long j) {
        Audio360JNI.AudioAssetHandle_id_set(this.swigCPtr, this, j);
    }

    public long getId() {
        return Audio360JNI.AudioAssetHandle_id_get(this.swigCPtr, this);
    }

    public AudioAssetHandle() {
        this(Audio360JNI.new_AudioAssetHandle(), true);
    }
}
