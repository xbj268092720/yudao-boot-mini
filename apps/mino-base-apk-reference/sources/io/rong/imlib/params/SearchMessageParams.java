package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class SearchMessageParams implements Parcelable {
    public static final Parcelable.Creator<SearchMessageParams> CREATOR = new Parcelable.Creator<SearchMessageParams>() { // from class: io.rong.imlib.params.SearchMessageParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchMessageParams createFromParcel(Parcel in) {
            return new SearchMessageParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchMessageParams[] newArray(int size) {
            return new SearchMessageParams[size];
        }
    };
    private ConversationFilter conversationFilter;
    private String keyword;
    private int limit;
    private MessageFilter messageFilter;
    private int offset;
    private Order order;
    private TimeRange timeRange;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SearchMessageParams() {
        this.order = Order.DESC;
    }

    protected SearchMessageParams(Parcel in) {
        this.order = Order.DESC;
        this.keyword = in.readString();
        this.limit = in.readInt();
        this.offset = in.readInt();
        this.order = Order.fromValue(in.readInt());
        this.timeRange = (TimeRange) in.readParcelable(TimeRange.class.getClassLoader());
        this.conversationFilter = (ConversationFilter) in.readParcelable(ConversationFilter.class.getClassLoader());
        this.messageFilter = (MessageFilter) in.readParcelable(MessageFilter.class.getClassLoader());
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public int getLimit() {
        return this.limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getOffset() {
        return this.offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public Order getOrder() {
        return this.order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public TimeRange getTimeRange() {
        return this.timeRange;
    }

    public void setTimeRange(TimeRange timeRange) {
        this.timeRange = timeRange;
    }

    public ConversationFilter getConversationFilter() {
        return this.conversationFilter;
    }

    public void setConversationFilter(ConversationFilter conversationFilter) {
        this.conversationFilter = conversationFilter;
    }

    public MessageFilter getMessageFilter() {
        return this.messageFilter;
    }

    public void setMessageFilter(MessageFilter messageFilter) {
        this.messageFilter = messageFilter;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.keyword);
        dest.writeInt(this.limit);
        dest.writeInt(this.offset);
        dest.writeInt(this.order.getValue());
        dest.writeParcelable(this.timeRange, flags);
        dest.writeParcelable(this.conversationFilter, flags);
        dest.writeParcelable(this.messageFilter, flags);
    }

    public String toString() {
        return "SearchMessageParams{keyword='" + this.keyword + "', count=" + this.limit + ", offset=" + this.offset + ", order=" + this.order + ", timeRange=" + this.timeRange + ", conversationFilter=" + this.conversationFilter + ", messageFilter=" + this.messageFilter + '}';
    }

    public enum Order {
        DESC(0),
        ASC(1);

        private final int value;

        Order(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static Order fromValue(int value) {
            for (Order order : values()) {
                if (order.value == value) {
                    return order;
                }
            }
            return ASC;
        }
    }
}
