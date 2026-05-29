package io.rong.imlib.filetransfer.sse;

/* loaded from: classes2.dex */
public class SSEDataModel {
    private int completeReason;
    private String content;
    private boolean isComplete;
    private int stopReason;

    public SSEDataModel() {
    }

    public SSEDataModel(String content, int completeReason, int stopReason) {
        this.content = content;
        this.completeReason = completeReason;
        this.stopReason = stopReason;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getCompleteReason() {
        return this.completeReason;
    }

    public void setCompleteReason(int completeReason) {
        this.completeReason = completeReason;
    }

    public int getStopReason() {
        return this.stopReason;
    }

    public void setStopReason(int stopReason) {
        this.stopReason = stopReason;
    }

    public boolean isComplete() {
        return this.isComplete;
    }

    public void setComplete(boolean complete) {
        this.isComplete = complete;
    }
}
