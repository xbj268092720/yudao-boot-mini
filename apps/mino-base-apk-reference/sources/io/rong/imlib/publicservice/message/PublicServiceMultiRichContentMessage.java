package io.rong.imlib.publicservice.message;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.UserInfo;
import io.rong.message.RichContentItem;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, value = "RC:PSMultiImgTxtMsg")
/* loaded from: classes3.dex */
public class PublicServiceMultiRichContentMessage extends MessageContent {
    public static final Parcelable.Creator<PublicServiceMultiRichContentMessage> CREATOR = new Parcelable.Creator<PublicServiceMultiRichContentMessage>() { // from class: io.rong.imlib.publicservice.message.PublicServiceMultiRichContentMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceMultiRichContentMessage createFromParcel(Parcel source) {
            return new PublicServiceMultiRichContentMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceMultiRichContentMessage[] newArray(int size) {
            return new PublicServiceMultiRichContentMessage[size];
        }
    };
    private ArrayList<RichContentItem> mRichContentItems;
    private UserInfo mUser;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return new byte[0];
    }

    public PublicServiceMultiRichContentMessage() {
        this.mRichContentItems = new ArrayList<>();
    }

    public PublicServiceMultiRichContentMessage(byte[] data) throws JSONException {
        this.mRichContentItems = new ArrayList<>();
        try {
            JSONObject jSONObject = new JSONObject(new String(data));
            super.parseBaseJsonObject(jSONObject);
            JSONArray jSONArray = jSONObject.getJSONArray("articles");
            for (int i = 0; i < jSONArray.length(); i++) {
                this.mRichContentItems.add(new RichContentItem(jSONArray.getJSONObject(i)));
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(DictionaryKeys.V2_USER);
            if (jSONObject2 == null || TextUtils.isEmpty(jSONObject2.optString("portrait"))) {
                return;
            }
            this.mUser = new UserInfo(jSONObject2.optString(TtmlNode.ATTR_ID), jSONObject2.optString("name"), Uri.parse(jSONObject2.optString("portrait")));
        } catch (JSONException e) {
            RLog.e("PSMultiImgTxtMsg", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeListToParcel(dest, this.mRichContentItems);
    }

    public PublicServiceMultiRichContentMessage(Parcel in) {
        this.mRichContentItems = new ArrayList<>();
        super.readFromBaseInfoParcel(in);
        this.mRichContentItems = ParcelUtils.readListFromParcel(in, RichContentItem.class);
    }

    public ArrayList<RichContentItem> getMessages() {
        return this.mRichContentItems;
    }

    public UserInfo getPublicServiceUserInfo() {
        return this.mUser;
    }
}
