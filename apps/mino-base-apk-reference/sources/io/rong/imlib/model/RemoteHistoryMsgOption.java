package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.model.Conversation;

/* loaded from: classes3.dex */
public class RemoteHistoryMsgOption implements Parcelable {
    public static final Parcelable.Creator<RemoteHistoryMsgOption> CREATOR = new Parcelable.Creator<RemoteHistoryMsgOption>() { // from class: io.rong.imlib.model.RemoteHistoryMsgOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteHistoryMsgOption createFromParcel(Parcel in) {
            return new RemoteHistoryMsgOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteHistoryMsgOption[] newArray(int size) {
            return new RemoteHistoryMsgOption[size];
        }
    };
    private static final int PULL_MAX_COUNT = 100;
    private static final int PULL_MIN_COUNT = 0;
    private String TAG;
    private int count;
    private long dataTime;
    private boolean includeLocalExistMessage;
    private boolean needList;
    private int pullOrder;

    public enum PullOrder {
        DESCEND,
        ASCEND
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RemoteHistoryMsgOption() {
        this(0L, 5, PullOrder.DESCEND, false);
    }

    public RemoteHistoryMsgOption(long dataTime, int count, PullOrder pullOrder, boolean includeLocalExistMessage) {
        this.TAG = getClass().getSimpleName();
        this.needList = true;
        if (count < 0) {
            count = 0;
        } else if (count > 100) {
            count = 100;
        }
        this.dataTime = dataTime;
        this.count = count;
        this.pullOrder = pullOrder.ordinal();
        this.includeLocalExistMessage = includeLocalExistMessage;
    }

    @Deprecated
    public RemoteHistoryMsgOption(long dataTime, int count, int pullOrder, boolean includeLocalExistMessage) {
        this.TAG = getClass().getSimpleName();
        this.needList = true;
        if (pullOrder != PullOrder.DESCEND.ordinal() && pullOrder != PullOrder.ASCEND.ordinal()) {
            RLog.e(this.TAG, "the parameter of pullOrder is invalid. Use default value of PullOrder.DESCEND");
            pullOrder = PullOrder.DESCEND.ordinal();
        }
        if (count < 0) {
            count = 0;
        } else if (count > 100) {
            count = 100;
        }
        this.dataTime = dataTime;
        this.count = count;
        this.pullOrder = pullOrder;
        this.includeLocalExistMessage = includeLocalExistMessage;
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

    @Deprecated
    public void setOrder(int pullOrder) {
        if (pullOrder != PullOrder.DESCEND.ordinal() && pullOrder != PullOrder.ASCEND.ordinal()) {
            RLog.e(this.TAG, "the parameter of pullOrder is invalid. Use default value of PullOrder.DESCEND");
            pullOrder = PullOrder.DESCEND.ordinal();
        }
        this.pullOrder = pullOrder;
    }

    public void setOrder(PullOrder pullOrder) {
        this.pullOrder = pullOrder.ordinal();
    }

    public boolean isIncludeLocalExistMessage() {
        return this.includeLocalExistMessage;
    }

    public void setIncludeLocalExistMessage(boolean includeLocalExistMessage) {
        this.includeLocalExistMessage = includeLocalExistMessage;
    }

    protected RemoteHistoryMsgOption(Parcel in) {
        this.TAG = getClass().getSimpleName();
        this.needList = true;
        setDataTime(ParcelUtils.readLongFromParcel(in).longValue());
        setCount(ParcelUtils.readIntFromParcel(in).intValue());
        setOrder(ParcelUtils.readIntFromParcel(in).intValue());
        setIncludeLocalExistMessage(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setNeedList(ParcelUtils.readIntFromParcel(in).intValue() == 1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getDataTime()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getCount()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getOrder()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isIncludeLocalExistMessage() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isNeedList() ? 1 : 0));
    }

    public int getConversationCount(Conversation.ConversationType type) {
        if (this.count < 0) {
            this.count = 0;
        }
        if (this.count > 100) {
            this.count = 100;
        }
        return this.count;
    }

    public boolean isNeedList() {
        return this.needList;
    }

    public void setNeedList(boolean needList) {
        this.needList = needList;
    }

    public String toString() {
        return "RemoteHistoryMsgOption{dataTime=" + this.dataTime + ", count=" + this.count + ", pullOrder=" + this.pullOrder + ", includeLocalExistMessage=" + this.includeLocalExistMessage + ", needList=" + this.needList + '}';
    }
}
