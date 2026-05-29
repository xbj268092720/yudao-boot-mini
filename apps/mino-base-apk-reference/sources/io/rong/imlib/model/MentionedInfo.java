package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import java.util.List;

/* loaded from: classes3.dex */
public class MentionedInfo implements Parcelable {
    public static final Parcelable.Creator<MentionedInfo> CREATOR = new Parcelable.Creator<MentionedInfo>() { // from class: io.rong.imlib.model.MentionedInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MentionedInfo createFromParcel(Parcel source) {
            return new MentionedInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MentionedInfo[] newArray(int size) {
            return new MentionedInfo[size];
        }
    };
    private static final String TAG = "MentionedInfo";
    private String mentionedContent;
    private MentionedType type;
    private List<String> userIdList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MentionedInfo() {
    }

    public MentionedInfo(Parcel in) {
        setType(MentionedType.valueOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setMentionedUserIdList(ParcelUtils.readListFromParcel(in, String.class));
        setMentionedContent(ParcelUtils.readFromParcel(in));
    }

    public MentionedInfo(MentionedType type, List<String> userIdList, String mentionedContent) {
        if (userIdList == null || userIdList.isEmpty()) {
            RLog.e(TAG, "When mentioned parts of the group members, userIdList can't be null!");
        }
        this.userIdList = userIdList;
        this.type = type;
        this.mentionedContent = mentionedContent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getType().getValue()));
        ParcelUtils.writeToParcel(dest, getMentionedUserIdList());
        ParcelUtils.writeToParcel(dest, getMentionedContent());
    }

    public MentionedType getType() {
        return this.type;
    }

    public List<String> getMentionedUserIdList() {
        return this.userIdList;
    }

    public String getMentionedContent() {
        return this.mentionedContent;
    }

    public void setType(MentionedType type) {
        this.type = type;
    }

    public void setMentionedUserIdList(List<String> userList) {
        this.userIdList = userList;
    }

    public void setMentionedContent(String content) {
        this.mentionedContent = content;
    }

    public enum MentionedType {
        NONE(0),
        ALL(1),
        PART(2);

        private int value;

        MentionedType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static MentionedType valueOf(int value) {
            for (MentionedType mentionedType : values()) {
                if (mentionedType.getValue() == value) {
                    return mentionedType;
                }
            }
            return NONE;
        }
    }
}
