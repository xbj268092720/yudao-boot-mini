package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes3.dex */
public class ReadReceiptUsersResult implements Parcelable {
    public static final Parcelable.Creator<ReadReceiptUsersResult> CREATOR = new Parcelable.Creator<ReadReceiptUsersResult>() { // from class: io.rong.imlib.model.ReadReceiptUsersResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptUsersResult createFromParcel(Parcel in) {
            return new ReadReceiptUsersResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptUsersResult[] newArray(int size) {
            return new ReadReceiptUsersResult[size];
        }
    };
    private String pageToken;
    private int totalCount;
    private List<ReadReceiptUser> users;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReadReceiptUsersResult() {
    }

    public ReadReceiptUsersResult(List<ReadReceiptUser> users) {
        this.users = users;
    }

    public ReadReceiptUsersResult(String pageToken, int totalCount, List<ReadReceiptUser> users) {
        this.pageToken = pageToken;
        this.totalCount = totalCount;
        this.users = users;
    }

    protected ReadReceiptUsersResult(Parcel in) {
        this.pageToken = in.readString();
        this.totalCount = in.readInt();
        this.users = in.createTypedArrayList(ReadReceiptUser.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.pageToken);
        dest.writeInt(this.totalCount);
        dest.writeTypedList(this.users);
    }

    public String getPageToken() {
        return this.pageToken;
    }

    public void setPageToken(String pageToken) {
        this.pageToken = pageToken;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public List<ReadReceiptUser> getUsers() {
        return this.users;
    }

    public void setUsers(List<ReadReceiptUser> users) {
        this.users = users;
    }

    public String toString() {
        return "ReadReceiptUsersResult{pageToken='" + this.pageToken + "', totalCount=" + this.totalCount + ", users=" + this.users.toString() + '}';
    }
}
