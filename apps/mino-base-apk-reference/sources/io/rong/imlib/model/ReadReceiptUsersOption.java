package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class ReadReceiptUsersOption implements Parcelable {
    public static final Parcelable.Creator<ReadReceiptUsersOption> CREATOR = new Parcelable.Creator<ReadReceiptUsersOption>() { // from class: io.rong.imlib.model.ReadReceiptUsersOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptUsersOption createFromParcel(Parcel source) {
            return new ReadReceiptUsersOption(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptUsersOption[] newArray(int size) {
            return new ReadReceiptUsersOption[size];
        }
    };
    private int order;
    private int pageCount;
    private String pageToken;
    private int readStatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public enum Order {
        DESCEND(0),
        ASCEND(1);

        private final int value;

        Order(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static Order fromValue(int value) {
            for (Order order : values()) {
                if (order.getValue() == value) {
                    return order;
                }
            }
            return DESCEND;
        }
    }

    public enum ReadStatus {
        READ(0),
        UNREAD(1);

        private final int value;

        ReadStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ReadStatus fromValue(int value) {
            for (ReadStatus readStatus : values()) {
                if (readStatus.getValue() == value) {
                    return readStatus;
                }
            }
            return READ;
        }
    }

    public ReadReceiptUsersOption() {
        this.order = 0;
        this.readStatus = 0;
    }

    public ReadReceiptUsersOption(String pageToken, int pageCount, Order order, ReadStatus readStatus) {
        this.order = 0;
        this.readStatus = 0;
        this.pageToken = pageToken;
        this.pageCount = pageCount;
        this.order = order.getValue();
        this.readStatus = readStatus.getValue();
    }

    public String getPageToken() {
        return this.pageToken;
    }

    public void setPageToken(String pageToken) {
        this.pageToken = pageToken;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getOrder() {
        return this.order;
    }

    public void setOrder(Order order) {
        this.order = order.getValue();
    }

    public int getReadStatus() {
        return this.readStatus;
    }

    public void setReadStatus(ReadStatus readStatus) {
        this.readStatus = readStatus.getValue();
    }

    public ReadReceiptUsersOption(Parcel in) {
        this.order = 0;
        this.readStatus = 0;
        setPageToken(ParcelUtils.readFromParcel(in));
        setPageCount(ParcelUtils.readIntFromParcel(in).intValue());
        setOrder(ParcelUtils.readIntFromParcel(in).intValue() == 0 ? Order.DESCEND : Order.ASCEND);
        setReadStatus(ParcelUtils.readIntFromParcel(in).intValue() == 0 ? ReadStatus.READ : ReadStatus.UNREAD);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getPageToken());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getPageCount()));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getOrder()));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getReadStatus()));
    }

    public String toString() {
        return "ReadReceiptUsersOption{pageToken='" + this.pageToken + "', pageCount=" + this.pageCount + ", order=" + this.order + ", readStatus=" + this.readStatus + '}';
    }
}
