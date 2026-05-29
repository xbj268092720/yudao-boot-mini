package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class GetGroupMembersOption extends PagingQueryOption implements Parcelable {
    public static final Parcelable.Creator<GetGroupMembersOption> CREATOR = new Parcelable.Creator<GetGroupMembersOption>() { // from class: io.rong.imlib.model.GetGroupMembersOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetGroupMembersOption createFromParcel(Parcel source) {
            return new GetGroupMembersOption(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetGroupMembersOption[] newArray(int size) {
            return new GetGroupMembersOption[size];
        }
    };
    private FilterRobotType filterRobotType;

    public GetGroupMembersOption() {
        this.filterRobotType = FilterRobotType.ALL;
    }

    public GetGroupMembersOption(FilterRobotType type) {
        FilterRobotType filterRobotType = FilterRobotType.ALL;
        this.filterRobotType = type;
    }

    public GetGroupMembersOption(FilterRobotType type, String pageToken, int count, boolean order) {
        super(pageToken, count, order);
        FilterRobotType filterRobotType = FilterRobotType.ALL;
        this.filterRobotType = type;
    }

    public GetGroupMembersOption(Parcel in) {
        super(in);
        this.filterRobotType = FilterRobotType.ALL;
        this.filterRobotType = FilterRobotType.fromValue(in.readInt());
    }

    @Override // io.rong.imlib.model.PagingQueryOption, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        int value;
        super.writeToParcel(dest, flags);
        FilterRobotType filterRobotType = this.filterRobotType;
        if (filterRobotType != null) {
            value = filterRobotType.getValue();
        } else {
            value = FilterRobotType.ALL.getValue();
        }
        dest.writeInt(value);
    }

    public FilterRobotType getFilterRobotType() {
        return this.filterRobotType;
    }

    public void setFilterRobotType(FilterRobotType filterRobotType) {
        this.filterRobotType = filterRobotType;
    }

    @Override // io.rong.imlib.model.PagingQueryOption
    public String toString() {
        return "GetGroupMembersOption{filterRobotType=" + getFilterRobotType().getValue() + ", pageToken='" + getPageToken() + ", count=" + getCount() + ", order=" + getOrderValue() + '}';
    }
}
