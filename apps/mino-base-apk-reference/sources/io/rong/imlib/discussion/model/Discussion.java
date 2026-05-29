package io.rong.imlib.discussion.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class Discussion implements Parcelable {
    public static final Parcelable.Creator<Discussion> CREATOR = new Parcelable.Creator<Discussion>() { // from class: io.rong.imlib.discussion.model.Discussion.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Discussion createFromParcel(Parcel source) {
            return new Discussion(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Discussion[] newArray(int size) {
            return new Discussion[size];
        }
    };
    private String creatorId;
    private String id;
    private boolean isOpen;
    private List<String> memberIdList;
    private String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Discussion(NativeObject.DiscussionInfo info) {
        this.isOpen = true;
        this.id = info.getDiscussionId();
        this.name = info.getDiscussionName();
        this.creatorId = info.getAdminId();
        if (!TextUtils.isEmpty(info.getUserIds())) {
            this.memberIdList = new ArrayList(Arrays.asList(info.getUserIds().split(SignParameters.NEW_LINE)));
        }
        RLog.d("Discussion", "info.getInviteStatus():" + info.getInviteStatus());
        this.isOpen = info.getInviteStatus() != 1;
    }

    public Discussion(Parcel in) {
        this(ParcelUtils.readFromParcel(in), ParcelUtils.readFromParcel(in), ParcelUtils.readFromParcel(in), ParcelUtils.readIntFromParcel(in).intValue() == 1, ParcelUtils.readListFromParcel(in, String.class));
    }

    public Discussion(String id, String name) {
        this.isOpen = true;
        this.id = id;
        this.name = name;
    }

    public Discussion(String id, String name, String creatorId, boolean isOpen, List<String> memberIdList) {
        this.id = id;
        this.name = name;
        this.creatorId = creatorId;
        this.isOpen = isOpen;
        this.memberIdList = memberIdList;
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public void setOpen(boolean isOpen) {
        this.isOpen = isOpen;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public List<String> getMemberIdList() {
        return this.memberIdList;
    }

    public void setMemberIdList(List<String> memberIdList) {
        this.memberIdList = memberIdList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, getId());
        ParcelUtils.writeToParcel(parcel, getName());
        ParcelUtils.writeToParcel(parcel, getCreatorId());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isOpen() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, getMemberIdList());
    }
}
