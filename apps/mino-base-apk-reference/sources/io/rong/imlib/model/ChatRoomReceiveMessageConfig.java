package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ChatRoomReceiveMessageConfig implements Parcelable {
    public static final Parcelable.Creator<ChatRoomReceiveMessageConfig> CREATOR = new Parcelable.Creator<ChatRoomReceiveMessageConfig>() { // from class: io.rong.imlib.model.ChatRoomReceiveMessageConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomReceiveMessageConfig createFromParcel(Parcel source) {
            return new ChatRoomReceiveMessageConfig(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomReceiveMessageConfig[] newArray(int size) {
            return new ChatRoomReceiveMessageConfig[size];
        }
    };
    private String chatRoomId;
    private ChatRoomReceiveMessageLevel[] levels;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatRoomReceiveMessageConfig() {
    }

    public ChatRoomReceiveMessageConfig(String chatRoomId, ChatRoomReceiveMessageLevel[] levels) {
        this.chatRoomId = chatRoomId;
        this.levels = levels;
    }

    public String getChatRoomId() {
        return this.chatRoomId;
    }

    public void setChatRoomId(String chatRoomId) {
        this.chatRoomId = chatRoomId;
    }

    public ChatRoomReceiveMessageLevel[] getLevels() {
        return this.levels;
    }

    public void setLevels(ChatRoomReceiveMessageLevel[] levels) {
        this.levels = levels;
    }

    public int getLevelValue() {
        return convertFromLevels(getLevels());
    }

    public void setLevelValue(int level) {
        setLevels(convertToLevels(level));
    }

    private int convertFromLevels(ChatRoomReceiveMessageLevel[] levels) {
        if (levels == null) {
            return 0;
        }
        int value = 0;
        for (ChatRoomReceiveMessageLevel chatRoomReceiveMessageLevel : levels) {
            value |= chatRoomReceiveMessageLevel.getValue();
        }
        return value;
    }

    private ChatRoomReceiveMessageLevel[] convertToLevels(int type) {
        ArrayList arrayList = new ArrayList();
        for (ChatRoomReceiveMessageLevel chatRoomReceiveMessageLevel : ChatRoomReceiveMessageLevel.values()) {
            if (type == 0 || (chatRoomReceiveMessageLevel.getValue() & type) == chatRoomReceiveMessageLevel.getValue()) {
                arrayList.add(chatRoomReceiveMessageLevel);
            }
        }
        return (ChatRoomReceiveMessageLevel[]) arrayList.toArray(new ChatRoomReceiveMessageLevel[0]);
    }

    public ChatRoomReceiveMessageConfig(Parcel in) {
        this.chatRoomId = ParcelUtils.readFromParcel(in);
        this.levels = convertToLevels(ParcelUtils.readIntFromParcel(in).intValue());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.chatRoomId);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(convertFromLevels(this.levels)));
    }
}
