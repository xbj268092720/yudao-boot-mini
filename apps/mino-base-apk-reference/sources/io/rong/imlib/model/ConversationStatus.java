package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.Conversation;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes3.dex */
public class ConversationStatus implements Parcelable {
    public static final Parcelable.Creator<ConversationStatus> CREATOR = new Parcelable.Creator<ConversationStatus>() { // from class: io.rong.imlib.model.ConversationStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationStatus createFromParcel(Parcel source) {
            return new ConversationStatus(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationStatus[] newArray(int size) {
            return new ConversationStatus[size];
        }
    };
    public static final String NOTIFICATION_KEY = "1";
    public static final String TOP_KEY = "2";
    public static final String TRANSLATION_KEY = "4";
    private String channelId;
    private int conversationType;
    private IRongCoreEnum.PushNotificationLevel notificationLevel;
    private HashMap<String, String> status;
    private String targetId;
    private IRongCoreEnum.TranslateStrategy translateStrategy;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public enum TopStatus {
        UNTOP("0"),
        TOP("1");

        public String value;

        TopStatus(String key) {
            this.value = key;
        }
    }

    public String getTargetId() {
        return this.targetId;
    }

    public Conversation.ConversationType getConversationType() {
        return Conversation.ConversationType.setValue(this.conversationType);
    }

    public HashMap<String, String> getStatus() {
        return this.status;
    }

    public void setTargetId(String sid) {
        this.targetId = sid;
    }

    public void setConversationType(int sType) {
        this.conversationType = sType;
    }

    public void setStatus(HashMap<String, String> status) {
        this.status = status;
    }

    public boolean isTop() {
        return TopStatus.TOP.value.equals(this.status.get("2"));
    }

    public String getChannelId() {
        return this.channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public Conversation.ConversationNotificationStatus getNotifyStatus() {
        if (this.status.get("1") == null) {
            return Conversation.ConversationNotificationStatus.NOTIFY;
        }
        if (Integer.parseInt(this.status.get("1")) > 0) {
            return Conversation.ConversationNotificationStatus.DO_NOT_DISTURB;
        }
        return Conversation.ConversationNotificationStatus.NOTIFY;
    }

    public IRongCoreEnum.PushNotificationLevel getNotificationLevel() {
        IRongCoreEnum.PushNotificationLevel pushNotificationLevel = this.notificationLevel;
        if (pushNotificationLevel != null) {
            return pushNotificationLevel;
        }
        HashMap<String, String> map = this.status;
        if (map == null || map.isEmpty() || this.status.get("1") == null) {
            IRongCoreEnum.PushNotificationLevel pushNotificationLevel2 = IRongCoreEnum.PushNotificationLevel.NONE;
            this.notificationLevel = pushNotificationLevel2;
            return pushNotificationLevel2;
        }
        try {
            this.notificationLevel = IRongCoreEnum.PushNotificationLevel.setValue(Integer.parseInt(this.status.get("1")));
        } catch (NumberFormatException unused) {
            this.notificationLevel = IRongCoreEnum.PushNotificationLevel.NONE;
        }
        return this.notificationLevel;
    }

    public IRongCoreEnum.TranslateStrategy getTranslateStrategy() {
        HashMap<String, String> map = this.status;
        if (map == null || map.isEmpty() || this.status.get("4") == null) {
            return null;
        }
        IRongCoreEnum.TranslateStrategy translateStrategy = this.translateStrategy;
        if (translateStrategy != null) {
            return translateStrategy;
        }
        if (Objects.equals(this.status.get("4"), String.valueOf(IRongCoreEnum.TranslateStrategy.AUTO_ON.getValue()))) {
            return IRongCoreEnum.TranslateStrategy.AUTO_ON;
        }
        if (Objects.equals(this.status.get("4"), String.valueOf(IRongCoreEnum.TranslateStrategy.AUTO_OFF.getValue()))) {
            return IRongCoreEnum.TranslateStrategy.AUTO_OFF;
        }
        return IRongCoreEnum.TranslateStrategy.DEFAULT;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.targetId);
        dest.writeInt(this.conversationType);
        dest.writeString(this.channelId);
        dest.writeSerializable(this.status);
    }

    public ConversationStatus() {
    }

    protected ConversationStatus(Parcel in) {
        this.targetId = in.readString();
        this.conversationType = in.readInt();
        this.channelId = in.readString();
        this.status = (HashMap) in.readSerializable();
    }
}
