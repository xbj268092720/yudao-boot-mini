package com.twobigears.audio360;

/* loaded from: classes2.dex */
public class Experimental {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Experimental(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(Experimental experimental) {
        if (experimental == null) {
            return 0L;
        }
        return experimental.swigCPtr;
    }

    protected void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                Audio360JNI.delete_Experimental(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void setAmbisonicRenderer(AmbisonicRenderer ambisonicRenderer) {
        Audio360JNI.Experimental_ambisonicRenderer_set(this.swigCPtr, this, ambisonicRenderer.swigValue());
    }

    public AmbisonicRenderer getAmbisonicRenderer() {
        return AmbisonicRenderer.swigToEnum(Audio360JNI.Experimental_ambisonicRenderer_get(this.swigCPtr, this));
    }

    public void setUseFba(boolean z) {
        Audio360JNI.Experimental_useFba_set(this.swigCPtr, this, z);
    }

    public boolean getUseFba() {
        return Audio360JNI.Experimental_useFba_get(this.swigCPtr, this);
    }

    public void setFbaNumThreads(short s) {
        Audio360JNI.Experimental_fbaNumThreads_set(this.swigCPtr, this, s);
    }

    public short getFbaNumThreads() {
        return Audio360JNI.Experimental_fbaNumThreads_get(this.swigCPtr, this);
    }

    public Experimental() {
        this(Audio360JNI.new_Experimental(), true);
    }
}
