package com.twobigears.audio360;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class IOStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected IOStream(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(IOStream iOStream) {
        if (iOStream == null) {
            return 0L;
        }
        return iOStream.swigCPtr;
    }

    protected void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                Audio360JNI.delete_IOStream(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public long getPosition() {
        return Audio360JNI.IOStream_getPosition(this.swigCPtr, this);
    }

    public boolean setPosition(long j) {
        return Audio360JNI.IOStream_setPosition__SWIG_0(this.swigCPtr, this, j);
    }

    public boolean setPosition(long j, int i) {
        return Audio360JNI.IOStream_setPosition__SWIG_1(this.swigCPtr, this, j, i);
    }

    public int pushBackByte(int i) {
        return Audio360JNI.IOStream_pushBackByte(this.swigCPtr, this, i);
    }

    public long getSize() {
        return Audio360JNI.IOStream_getSize(this.swigCPtr, this);
    }

    public boolean canSeek() {
        return Audio360JNI.IOStream_canSeek(this.swigCPtr, this);
    }

    public boolean ready() {
        return Audio360JNI.IOStream_ready(this.swigCPtr, this);
    }

    public boolean endOfStream() {
        return Audio360JNI.IOStream_endOfStream(this.swigCPtr, this);
    }

    public int getFD() {
        return Audio360JNI.IOStream_getFD(this.swigCPtr, this);
    }

    public static IOStream createFileStream(String str, StreamOptions streamOptions, AssetDescriptor assetDescriptor) {
        long jIOStream_createFileStream__SWIG_0 = Audio360JNI.IOStream_createFileStream__SWIG_0(str, streamOptions.swigValue(), AssetDescriptor.getCPtr(assetDescriptor), assetDescriptor);
        if (jIOStream_createFileStream__SWIG_0 == 0) {
            return null;
        }
        return new IOStream(jIOStream_createFileStream__SWIG_0, true);
    }

    public static IOStream createFileStream(String str, StreamOptions streamOptions) {
        long jIOStream_createFileStream__SWIG_1 = Audio360JNI.IOStream_createFileStream__SWIG_1(str, streamOptions.swigValue());
        if (jIOStream_createFileStream__SWIG_1 == 0) {
            return null;
        }
        return new IOStream(jIOStream_createFileStream__SWIG_1, true);
    }

    public static IOStream createMemoryStream(SWIGTYPE_p_void sWIGTYPE_p_void, long j, long j2) {
        long jIOStream_createMemoryStream__SWIG_0 = Audio360JNI.IOStream_createMemoryStream__SWIG_0(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), j, j2);
        if (jIOStream_createMemoryStream__SWIG_0 == 0) {
            return null;
        }
        return new IOStream(jIOStream_createMemoryStream__SWIG_0, true);
    }

    public static IOStream createMemoryStream(SWIGTYPE_p_void sWIGTYPE_p_void, long j) {
        long jIOStream_createMemoryStream__SWIG_1 = Audio360JNI.IOStream_createMemoryStream__SWIG_1(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), j);
        if (jIOStream_createMemoryStream__SWIG_1 == 0) {
            return null;
        }
        return new IOStream(jIOStream_createMemoryStream__SWIG_1, true);
    }

    public long read(ByteBuffer byteBuffer, long j) {
        return Audio360JNI.IOStream_read(this.swigCPtr, this, byteBuffer, j);
    }

    public long write(ByteBuffer byteBuffer, long j) {
        return Audio360JNI.IOStream_write(this.swigCPtr, this, byteBuffer, j);
    }

    public enum StreamOptions {
        READ_BINARY,
        WRITE_BINARY,
        READ_WRITE_BINARY;

        private final int swigValue;

        public final int swigValue() {
            return this.swigValue;
        }

        public static StreamOptions swigToEnum(int i) {
            StreamOptions[] streamOptionsArr = (StreamOptions[]) StreamOptions.class.getEnumConstants();
            if (i < streamOptionsArr.length && i >= 0) {
                StreamOptions streamOptions = streamOptionsArr[i];
                if (streamOptions.swigValue == i) {
                    return streamOptions;
                }
            }
            for (StreamOptions streamOptions2 : streamOptionsArr) {
                if (streamOptions2.swigValue == i) {
                    return streamOptions2;
                }
            }
            throw new IllegalArgumentException("No enum " + StreamOptions.class + " with value " + i);
        }

        StreamOptions() {
            this.swigValue = SwigNext.access$008();
        }

        StreamOptions(int i) {
            this.swigValue = i;
            int unused = SwigNext.next = i + 1;
        }

        StreamOptions(StreamOptions streamOptions) {
            int i = streamOptions.swigValue;
            this.swigValue = i;
            int unused = SwigNext.next = i + 1;
        }

        private static class SwigNext {
            private static int next;

            private SwigNext() {
            }

            static /* synthetic */ int access$008() {
                int i = next;
                next = i + 1;
                return i;
            }
        }
    }
}
