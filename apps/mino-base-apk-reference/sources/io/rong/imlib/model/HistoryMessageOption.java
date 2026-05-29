package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class HistoryMessageOption implements Parcelable {
    public static final Parcelable.Creator<HistoryMessageOption> CREATOR = new Parcelable.Creator<HistoryMessageOption>() { // from class: io.rong.imlib.model.HistoryMessageOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryMessageOption createFromParcel(Parcel in) {
            return new HistoryMessageOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryMessageOption[] newArray(int size) {
            return new HistoryMessageOption[size];
        }
    };
    private static final int PULL_MAX_COUNT = 100;
    private static final int PULL_MIN_COUNT = 0;
    private static final int REMOTE_APPEND_COUNT = 10;
    private int count;
    private long dataTime;
    private int pullOrder;

    public enum PullOrder {
        DESCEND,
        ASCEND
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HistoryMessageOption() {
        this(0L, 5, PullOrder.ASCEND);
    }

    public HistoryMessageOption(long dataTime, int count, PullOrder pullOrder) {
        if (count < 0) {
            count = 0;
        } else if (count > 100) {
            count = 100;
        }
        this.dataTime = dataTime;
        this.count = count;
        this.pullOrder = pullOrder.ordinal();
    }

    public long getDataTime() {
        return this.dataTime;
    }

    public void setDataTime(long dataTime) {
        this.dataTime = dataTime;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getOrder() {
        return this.pullOrder;
    }

    public void setOrder(PullOrder pullOrder) {
        this.pullOrder = pullOrder.ordinal();
    }

    private HistoryMessageOption(Parcel in) {
        setDataTime(ParcelUtils.readLongFromParcel(in).longValue());
        setCount(ParcelUtils.readIntFromParcel(in).intValue());
        this.pullOrder = ParcelUtils.readIntFromParcel(in).intValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, Long.valueOf(getDataTime()));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getCount()));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getOrder()));
    }

    public int getRemoteCount() {
        return Math.min(this.count + 10, 100);
    }

    public boolean isForward() {
        return this.pullOrder == PullOrder.DESCEND.ordinal();
    }

    public int getFirstLocalCount() {
        return this.count + 1;
    }

    public long getFirstTime() {
        long j = this.dataTime;
        if (j == 0) {
            return j;
        }
        boolean zIsForward = isForward();
        long j2 = this.dataTime;
        return zIsForward ? j2 + 1 : j2 - 1;
    }

    public String toString() {
        return "HistoryMessageOption{dataTime=" + this.dataTime + ", count=" + this.count + ", pullOrder=" + this.pullOrder + '}';
    }
}
