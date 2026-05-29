package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.dtf.face.nfc.NFCConst;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.TranslateInfo;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, value = "RC:TxtMsg")
/* loaded from: classes3.dex */
public class TextMessage extends MessageContent {
    public static final Parcelable.Creator<TextMessage> CREATOR = new Parcelable.Creator<TextMessage>() { // from class: io.rong.message.TextMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TextMessage createFromParcel(Parcel source) {
            return new TextMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TextMessage[] newArray(int size) {
            return new TextMessage[size];
        }
    };
    private static final String TAG = "TextMessage";
    private String content;
    private TranslateInfo translateInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected TextMessage() {
    }

    public TextMessage(String content) {
        setContent(content);
    }

    public static TextMessage obtain(String text) {
        TextMessage textMessage = new TextMessage();
        textMessage.setContent(text);
        return textMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (TextUtils.isEmpty(getContent())) {
                this.content = "";
            }
            baseJsonObject.put("content", getEmotion(getContent()));
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        try {
            return baseJsonObject.toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            RLog.e(TAG, "UnsupportedEncodingException ", e2);
            return null;
        }
    }

    public TextMessage(byte[] data) {
        String str;
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            if (data.length >= 40960) {
                RLog.e(TAG, "TextMessage length is larger than 40KB, length :" + data.length);
            }
            str = new String(data, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "UnsupportedEncodingException ", e);
            str = null;
        }
        if (!StringUtils.isStrictValidJson(str)) {
            RLog.e(TAG, "jsonStr is not a valid JSON string.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("content")) {
                setContent(jSONObject.optString("content"));
            }
        } catch (JSONException e2) {
            RLog.e(TAG, "JSONException " + e2.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.content);
        ParcelUtils.writeToParcel(dest, this.translateInfo);
    }

    public TextMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setContent(ParcelUtils.readFromParcel(in));
        setTranslateInfo((TranslateInfo) ParcelUtils.readFromParcel(in, TranslateInfo.class));
    }

    @Override // io.rong.imlib.model.MessageContent
    public List<String> getSearchableWord() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.content);
        return arrayList;
    }

    private String getEmotion(String content) {
        Matcher matcher = Pattern.compile("\\[/u([0-9A-Fa-f]+)\\]").matcher(content);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            matcher.appendReplacement(stringBuffer, String.valueOf(Character.toChars(strGroup != null ? Integer.parseInt(strGroup, 16) : 0)));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return this.content;
    }

    public TranslateInfo getTranslateInfo() {
        return this.translateInfo;
    }

    public void setTranslateInfo(TranslateInfo translateInfo) {
        this.translateInfo = translateInfo;
    }

    public static TranslateInfo jsonToTranslateInfo(String convertExt) throws JSONException {
        if (TextUtils.isEmpty(convertExt)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(convertExt);
            if (!jSONObject.has(NFCConst.DOC_INPUT_MODE_TRANS)) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(NFCConst.DOC_INPUT_MODE_TRANS);
            TranslateInfo translateInfo = new TranslateInfo();
            if (jSONObject2.has("targetLanguage")) {
                translateInfo.setTargetLanguage(jSONObject2.optString("targetLanguage"));
            }
            if (jSONObject2.has("translatedText")) {
                translateInfo.setTranslatedText(jSONObject2.optString("translatedText"));
            }
            if (jSONObject2.has("translateStatus")) {
                translateInfo.setStatus(TranslateInfo.TranslateStatus.fromValue(jSONObject2.optInt("translateStatus", 0)));
            }
            return translateInfo;
        } catch (JSONException e) {
            RLog.e(TAG, "parseConvertExtToTranslateInfo JSONException: " + e.getMessage());
            return null;
        }
    }

    public String toString() {
        return "TextMessage{content='" + this.content + "'translateInfo='" + getTranslateInfo() + "', extra='" + getExtra() + "'}";
    }
}
