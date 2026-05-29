package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alipay.sdk.m.c0.d;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, value = "RC:ImgTextMsg")
/* loaded from: classes3.dex */
public class RichContentMessage extends MessageContent implements Parcelable {
    public static final Parcelable.Creator<RichContentMessage> CREATOR = new Parcelable.Creator<RichContentMessage>() { // from class: io.rong.message.RichContentMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RichContentMessage createFromParcel(Parcel source) {
            return new RichContentMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RichContentMessage[] newArray(int size) {
            return new RichContentMessage[size];
        }
    };
    private static final String TAG = "RichContentMessage";
    private String content;
    private String imgUrl;
    private String title;
    private String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RichContentMessage() {
        this.url = "";
    }

    public RichContentMessage(String title, String content, String imageUrl) {
        this.url = "";
        this.title = title;
        this.content = content;
        this.imgUrl = imageUrl;
    }

    public RichContentMessage(String title, String content, String imageUrl, String url) {
        this.title = title;
        this.content = content;
        this.imgUrl = imageUrl;
        this.url = url;
    }

    public static RichContentMessage obtain(String title, String content, String imageUrl) {
        return new RichContentMessage(title, content, imageUrl);
    }

    public static RichContentMessage obtain(String title, String content, String imageUrl, String url) {
        return new RichContentMessage(title, content, imageUrl, url);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put(d.w, getExpression(getTitle()));
            baseJsonObject.put("content", getExpression(getContent()));
            baseJsonObject.put("imageUri", getImgUrl());
            baseJsonObject.put("url", getUrl());
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public RichContentMessage(byte[] data) {
        this.url = "";
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data);
        if (!StringUtils.isStrictValidJson(str)) {
            RLog.e(TAG, "jsonStr is not a valid JSON string.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            this.title = jSONObject.optString(d.w);
            this.content = jSONObject.optString("content");
            this.imgUrl = jSONObject.optString("imageUri");
            this.url = jSONObject.optString("url");
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.title);
        ParcelUtils.writeToParcel(dest, this.content);
        ParcelUtils.writeToParcel(dest, this.imgUrl);
        ParcelUtils.writeToParcel(dest, this.url);
    }

    protected RichContentMessage(Parcel in) {
        this.url = "";
        super.readFromBaseInfoParcel(in);
        setTitle(ParcelUtils.readFromParcel(in));
        setContent(ParcelUtils.readFromParcel(in));
        setImgUrl(ParcelUtils.readFromParcel(in));
        setUrl(ParcelUtils.readFromParcel(in));
    }

    @Override // io.rong.imlib.model.MessageContent
    public List<String> getSearchableWord() {
        ArrayList arrayList = new ArrayList();
        String str = this.title;
        if (str != null) {
            arrayList.add(str);
        }
        String str2 = this.content;
        if (str2 != null) {
            arrayList.add(str2);
        }
        return arrayList;
    }

    private String getExpression(String content) {
        if (TextUtils.isEmpty(content)) {
            return "";
        }
        Matcher matcher = Pattern.compile("\\[/u([0-9A-Fa-f]+)\\]").matcher(content);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, toExpressionChar(matcher.group(1)));
        }
        matcher.appendTail(stringBuffer);
        RLog.d("getExpression--", stringBuffer.toString());
        return stringBuffer.toString();
    }

    private String toExpressionChar(String expChar) {
        return String.valueOf(Character.toChars(Integer.parseInt(expChar, 16)));
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String url) {
        this.imgUrl = url;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
