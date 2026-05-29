package com.twobigears.audio360;

/* loaded from: classes2.dex */
public class VoiceManagerSettings {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VoiceManagerSettings(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(VoiceManagerSettings voiceManagerSettings) {
        if (voiceManagerSettings == null) {
            return 0L;
        }
        return voiceManagerSettings.swigCPtr;
    }

    protected void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                Audio360JNI.delete_VoiceManagerSettings(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void setMaxPhysicalVoices(long j) {
        Audio360JNI.VoiceManagerSettings_maxPhysicalVoices_set(this.swigCPtr, this, j);
    }

    public long getMaxPhysicalVoices() {
        return Audio360JNI.VoiceManagerSettings_maxPhysicalVoices_get(this.swigCPtr, this);
    }

    public void setMaxVirtualVoices(long j) {
        Audio360JNI.VoiceManagerSettings_maxVirtualVoices_set(this.swigCPtr, this, j);
    }

    public long getMaxVirtualVoices() {
        return Audio360JNI.VoiceManagerSettings_maxVirtualVoices_get(this.swigCPtr, this);
    }

    public VoiceManagerSettings() {
        this(Audio360JNI.new_VoiceManagerSettings(), true);
    }
}
