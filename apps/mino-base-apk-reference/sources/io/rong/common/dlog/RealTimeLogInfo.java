package io.rong.common.dlog;

@Deprecated
/* loaded from: classes2.dex */
public class RealTimeLogInfo {
    int code;
    String method;
    int nativeCode;
    int seqId;
    String sessionId;
    String tag;
    String type;

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public int getNativeCode() {
        return this.nativeCode;
    }

    public void setNativeCode(int nativeCode) {
        this.nativeCode = nativeCode;
    }

    public int getSeqId() {
        return this.seqId;
    }

    public void setSeqId(int seqId) {
        this.seqId = seqId;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getMethod() {
        return this.method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }
}
