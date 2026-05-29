package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class SearchConversationResult implements Parcelable {
    public static final Parcelable.Creator<SearchConversationResult> CREATOR = new Parcelable.Creator<SearchConversationResult>() { // from class: io.rong.imlib.model.SearchConversationResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchConversationResult createFromParcel(Parcel source) {
            return new SearchConversationResult(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchConversationResult[] newArray(int size) {
            return new SearchConversationResult[size];
        }
    };
    private Conversation mConversation;
    private int mMatchCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SearchConversationResult() {
    }

    public Conversation getConversation() {
        return this.mConversation;
    }

    public void setConversation(Conversation mConversation) {
        this.mConversation = mConversation;
    }

    public int getMatchCount() {
        return this.mMatchCount;
    }

    public void setMatchCount(int mMatchCount) {
        this.mMatchCount = mMatchCount;
    }

    public SearchConversationResult(Parcel in) {
        this.mConversation = (Conversation) ParcelUtils.readFromParcel(in, Conversation.class);
        this.mMatchCount = ParcelUtils.readIntFromParcel(in).intValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.mConversation);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.mMatchCount));
    }
}
