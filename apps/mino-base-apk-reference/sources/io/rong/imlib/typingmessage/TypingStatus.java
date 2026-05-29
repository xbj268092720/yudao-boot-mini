package io.rong.imlib.typingmessage;

/* loaded from: classes3.dex */
public class TypingStatus {
    private long sentTime;
    private String typingContentType;
    private String userId;

    public TypingStatus(String userId, String typingContentType, long sentTime) {
        setUserId(userId);
        setTypingContentType(typingContentType);
        setSentTime(sentTime);
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getTypingContentType() {
        return this.typingContentType;
    }

    public void setTypingContentType(String typingContentType) {
        this.typingContentType = typingContentType;
    }

    public long getSentTime() {
        return this.sentTime;
    }

    public void setSentTime(long sentTime) {
        this.sentTime = sentTime;
    }
}
