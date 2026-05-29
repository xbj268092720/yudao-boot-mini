package io.rong.imlib.model;

/* loaded from: classes3.dex */
public class AppSettings {
    private final boolean isFriendOnlineStatusSubscribeEnable;
    private final boolean isOnlineStatusSubscribeEnable;
    private final boolean isSpeechToTextEnable;
    private final boolean isUserProfileEnabled;
    private final int messageModifiableMinutes;
    private final MessageReadReceiptVersion readReceiptVersion;

    public AppSettings() {
        this.isSpeechToTextEnable = false;
        this.messageModifiableMinutes = 0;
        this.readReceiptVersion = MessageReadReceiptVersion.UNKNOWN;
        this.isFriendOnlineStatusSubscribeEnable = false;
        this.isOnlineStatusSubscribeEnable = false;
        this.isUserProfileEnabled = false;
    }

    public AppSettings(boolean isSpeechToTextEnable, int messageModifiableMinutes, MessageReadReceiptVersion readReceiptVersion, boolean isFriendOnlineStatusSubscribeEnable, boolean isOnlineStatusSubscribeEnable, boolean isUserProfileEnabled) {
        this.isSpeechToTextEnable = isSpeechToTextEnable;
        this.messageModifiableMinutes = messageModifiableMinutes;
        this.readReceiptVersion = readReceiptVersion;
        this.isFriendOnlineStatusSubscribeEnable = isFriendOnlineStatusSubscribeEnable;
        this.isOnlineStatusSubscribeEnable = isOnlineStatusSubscribeEnable;
        this.isUserProfileEnabled = isUserProfileEnabled;
    }

    public boolean isSpeechToTextEnable() {
        return this.isSpeechToTextEnable;
    }

    public int getMessageModifiableMinutes() {
        return this.messageModifiableMinutes;
    }

    public MessageReadReceiptVersion getReadReceiptVersion() {
        return this.readReceiptVersion;
    }

    public boolean isFriendOnlineStatusSubscribeEnable() {
        return this.isFriendOnlineStatusSubscribeEnable;
    }

    public boolean isOnlineStatusSubscribeEnable() {
        return this.isOnlineStatusSubscribeEnable;
    }

    public boolean isUserProfileEnabled() {
        return this.isUserProfileEnabled;
    }

    public String toString() {
        return "AppSettings{isSpeechToTextEnable=" + this.isSpeechToTextEnable + ", messageModifiableMinutes=" + this.messageModifiableMinutes + ", readReceiptVersion=" + this.readReceiptVersion + ", isFriendOnlineStatusSubscribeEnable=" + this.isFriendOnlineStatusSubscribeEnable + ", isOnlineStatusSubscribeEnable=" + this.isOnlineStatusSubscribeEnable + ", isUserProfileEnabled=" + this.isUserProfileEnabled + '}';
    }
}
