package io.rong.imlib.cs.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.alipay.sdk.m.y.o;
import io.rong.common.ParcelUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.cs.model.CSCustomServiceInfo;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:CsHs")
/* loaded from: classes2.dex */
public class CSHandShakeMessage extends MessageContent {
    public static final Parcelable.Creator<CSHandShakeMessage> CREATOR = new Parcelable.Creator<CSHandShakeMessage>() { // from class: io.rong.imlib.cs.message.CSHandShakeMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSHandShakeMessage createFromParcel(Parcel source) {
            return new CSHandShakeMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSHandShakeMessage[] newArray(int size) {
            return new CSHandShakeMessage[size];
        }
    };
    private static final String TAG = "CSHandShakeMessage";
    private CSCustomServiceInfo customServiceInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CSHandShakeMessage() {
    }

    public static CSHandShakeMessage obtain() {
        return new CSHandShakeMessage();
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("userId", this.customServiceInfo.getUserId());
            jSONObject.put("nickName", this.customServiceInfo.getNickName());
            jSONObject.put("loginName", this.customServiceInfo.getLoginName());
            jSONObject.put("name", this.customServiceInfo.getName());
            jSONObject.put("grade", this.customServiceInfo.getGrade());
            jSONObject.put("gender", this.customServiceInfo.getGender());
            jSONObject.put("birthday", this.customServiceInfo.getBirthday());
            jSONObject.put("age", this.customServiceInfo.getAge());
            jSONObject.put("profession", this.customServiceInfo.getProfession());
            jSONObject.put("portraitUrl", this.customServiceInfo.getPortraitUrl());
            jSONObject.put("province", this.customServiceInfo.getProvince());
            jSONObject.put("city", this.customServiceInfo.getCity());
            jSONObject.put(o.b, this.customServiceInfo.getMemo());
            baseJsonObject.putOpt("userInfo", jSONObject);
            jSONObject2.put("mobileNo", this.customServiceInfo.getMobileNo());
            jSONObject2.put("email", this.customServiceInfo.getEmail());
            jSONObject2.put("address", this.customServiceInfo.getAddress());
            jSONObject2.put("QQ", this.customServiceInfo.getQQ());
            jSONObject2.put("weibo", this.customServiceInfo.getWeibo());
            jSONObject2.put("weixin", this.customServiceInfo.getWeixin());
            baseJsonObject.putOpt("contactInfo", jSONObject2);
            jSONObject3.put("page", this.customServiceInfo.getPage());
            jSONObject3.put("referrer", this.customServiceInfo.getReferrer());
            jSONObject3.put("enterUrl", this.customServiceInfo.getEnterUrl());
            jSONObject3.put("skillId", this.customServiceInfo.getSkillId());
            JSONArray jSONArray = new JSONArray();
            List<String> listUrl = this.customServiceInfo.getListUrl();
            if (listUrl != null && !listUrl.isEmpty()) {
                Iterator<String> it = listUrl.iterator();
                int i = 0;
                while (it.hasNext()) {
                    jSONArray.put(i, it.next());
                    i++;
                }
            }
            jSONObject3.put("listUrl", jSONArray);
            jSONObject3.put("define", this.customServiceInfo.getDefine());
            jSONObject3.put("productId", this.customServiceInfo.getProductId());
            baseJsonObject.put("requestInfo", jSONObject3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public CSHandShakeMessage(byte[] data) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.customServiceInfo);
    }

    public CSHandShakeMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.customServiceInfo = (CSCustomServiceInfo) ParcelUtils.readFromParcel(in, CSCustomServiceInfo.class);
    }

    public void setCustomInfo(CSCustomServiceInfo customInfo) {
        this.customServiceInfo = customInfo;
    }
}
