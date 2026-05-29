package io.rong.imlib.publicservice.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.UserInfo;
import io.rong.message.RichContentItem;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, value = "RC:PSImgTxtMsg")
/* loaded from: classes3.dex */
public class PublicServiceRichContentMessage extends MessageContent implements Parcelable {
    public static final Parcelable.Creator<PublicServiceRichContentMessage> CREATOR = new Parcelable.Creator<PublicServiceRichContentMessage>() { // from class: io.rong.imlib.publicservice.message.PublicServiceRichContentMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceRichContentMessage createFromParcel(Parcel source) {
            return new PublicServiceRichContentMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceRichContentMessage[] newArray(int size) {
            return new PublicServiceRichContentMessage[size];
        }
    };
    private RichContentItem mRichContentItem;
    private UserInfo mUser;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return new byte[0];
    }

    public PublicServiceRichContentMessage() {
    }

    public PublicServiceRichContentMessage(byte[] data) {
        try {
            JSONObject jSONObject = new JSONObject(new String(data));
            super.parseBaseJsonObject(jSONObject);
            this.mRichContentItem = new RichContentItem(jSONObject.getJSONArray("articles").getJSONObject(0));
        } catch (JSONException e) {
            RLog.e("PSImgTxtMsg", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.mRichContentItem);
    }

    public PublicServiceRichContentMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.mRichContentItem = (RichContentItem) ParcelUtils.readFromParcel(in, RichContentItem.class);
    }

    public RichContentItem getMessage() {
        return this.mRichContentItem;
    }
}
