package io.rong.imlib.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.model.MentionedInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class MessageContent implements Parcelable {
    protected static final List<String> BASE_KEYS;
    private static final String KEY_ALIAS = "alias";
    private static final String KEY_AUDIT = "audit";
    private static final String KEY_AUDIT_TYPE = "auditType";
    private static final String KEY_BURN_DURATION = "burnDuration";
    private static final String KEY_EXTRA = "extra";
    private static final String KEY_ICON = "icon";
    private static final String KEY_ID = "id";
    private static final String KEY_IS_BURN_AFTER_READ = "isBurnAfterRead";
    private static final String KEY_MENTIONED_CONTENT = "mentionedContent";
    private static final String KEY_MENTIONED_INFO = "mentionedInfo";
    private static final String KEY_NAME = "name";
    private static final String KEY_PORTRAIT = "portrait";
    private static final String KEY_PORTRAIT_URI = "portraitUri";
    private static final String KEY_PROJECT = "project";
    private static final String KEY_STRATEGY = "strategy";
    private static final String KEY_TYPE = "type";
    private static final String KEY_USER = "user";
    private static final String KEY_USER_ID_LIST = "userIdList";
    private static final String KEY_USER_TYPE = "userType";
    private static final String TAG = "MessageContent";
    private MessageAuditInfo auditInfo;
    private String baseExtra;
    private long destructTime;
    private boolean isDestruct;
    private MentionedInfo mentionedInfo;
    private byte[] rawJsonData;
    private UserInfo userInfo;

    public abstract byte[] encode();

    static {
        ArrayList arrayList = new ArrayList();
        BASE_KEYS = arrayList;
        arrayList.add(KEY_MENTIONED_INFO);
        arrayList.add("user");
        arrayList.add(KEY_EXTRA);
        arrayList.add(KEY_IS_BURN_AFTER_READ);
        arrayList.add(KEY_BURN_DURATION);
        arrayList.add(KEY_AUDIT);
    }

    protected MessageContent() {
    }

    public MessageContent(byte[] data) {
    }

    public JSONObject getBaseJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (getJsonMentionInfo() != null) {
                jSONObject.putOpt(KEY_MENTIONED_INFO, getJsonMentionInfo());
            }
            if (getJSONUserInfo() != null) {
                jSONObject.putOpt("user", getJSONUserInfo());
            }
            if (!TextUtils.isEmpty(getExtra())) {
                jSONObject.put(KEY_EXTRA, getExtra());
            }
            if (this.destructTime > 0) {
                jSONObject.put(KEY_IS_BURN_AFTER_READ, this.isDestruct);
                jSONObject.put(KEY_BURN_DURATION, this.destructTime);
            }
            if (getJsonAuditInfo() != null) {
                jSONObject.putOpt(KEY_AUDIT, getJsonAuditInfo());
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public void parseBaseJsonObject(JSONObject jsonObject) {
        try {
            if (jsonObject.has(KEY_MENTIONED_INFO)) {
                setMentionedInfo(parseJsonToMention(jsonObject));
            }
            if (jsonObject.has("user")) {
                setUserInfo(parseJsonToUser(jsonObject));
            }
            if (jsonObject.has(KEY_EXTRA)) {
                setExtra(jsonObject.optString(KEY_EXTRA));
            }
            if (jsonObject.has(KEY_IS_BURN_AFTER_READ)) {
                setDestruct(jsonObject.getBoolean(KEY_IS_BURN_AFTER_READ));
            }
            if (jsonObject.has(KEY_BURN_DURATION)) {
                setDestructTime(jsonObject.getLong(KEY_BURN_DURATION));
            }
            if (jsonObject.has(KEY_AUDIT)) {
                setAuditInfo(parseJsonToAuditInfo(jsonObject.getJSONObject(KEY_AUDIT)));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    public void writeToBaseInfoParcel(Parcel parcel) {
        ParcelUtils.writeToParcel(parcel, getExtra());
        ParcelUtils.writeToParcel(parcel, getUserInfo());
        ParcelUtils.writeToParcel(parcel, getMentionedInfo());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isDestruct() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getDestructTime()));
        ParcelUtils.writeToParcel(parcel, getAuditInfo());
    }

    public void readFromBaseInfoParcel(Parcel in) {
        setExtra(ParcelUtils.readFromParcel(in));
        setUserInfo((UserInfo) ParcelUtils.readFromParcel(in, UserInfo.class));
        setMentionedInfo((MentionedInfo) ParcelUtils.readFromParcel(in, MentionedInfo.class));
        setDestruct(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setDestructTime(ParcelUtils.readLongFromParcel(in).longValue());
        setAuditInfo((MessageAuditInfo) ParcelUtils.readFromParcel(in, MessageAuditInfo.class));
    }

    public byte[] getRawJsonData() {
        return this.rawJsonData;
    }

    public void setRawJsonData(byte[] rawJsonData) {
        this.rawJsonData = rawJsonData;
    }

    public JSONObject getJSONDestructInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(KEY_IS_BURN_AFTER_READ, this.isDestruct);
            jSONObject.put(KEY_BURN_DURATION, this.destructTime);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void parseJsonToDestructInfo(JSONObject jsonObject) {
        try {
            this.isDestruct = jsonObject.getBoolean(KEY_IS_BURN_AFTER_READ);
            this.destructTime = jsonObject.getLong(KEY_BURN_DURATION);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public JSONObject getJSONUserInfo() throws JSONException {
        if (getUserInfo() == null || getUserInfo().getUserId() == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", getUserInfo().getUserId());
            if (!TextUtils.isEmpty(getUserInfo().getName())) {
                jSONObject.put("name", getUserInfo().getName());
            }
            if (getUserInfo().getPortraitUri() != null) {
                jSONObject.put(KEY_PORTRAIT, getUserInfo().getPortraitUri());
                jSONObject.put(KEY_PORTRAIT_URI, getUserInfo().getPortraitUri());
            }
            if (!TextUtils.isEmpty(getUserInfo().getAlias())) {
                jSONObject.put(KEY_ALIAS, getUserInfo().getAlias());
            }
            if (!TextUtils.isEmpty(getUserInfo().getExtra())) {
                jSONObject.put(KEY_EXTRA, getUserInfo().getExtra());
            }
            if (getUserInfo().getUserType() != null) {
                jSONObject.put(KEY_USER_TYPE, getUserInfo().getUserType().getValue());
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return jSONObject;
    }

    private UserInfo parseJsonToUser(JSONObject jsonObj) {
        try {
            return parseJsonToUserInfo(jsonObj.getJSONObject("user"));
        } catch (JSONException unused) {
            return null;
        }
    }

    public UserInfo parseJsonToUserInfo(JSONObject jsonObj) {
        String strOptString = jsonObj.optString("id");
        String strOptString2 = jsonObj.optString("name");
        String strOptString3 = jsonObj.optString(KEY_PORTRAIT);
        String strOptString4 = jsonObj.optString(KEY_ALIAS);
        String strOptString5 = jsonObj.optString(KEY_EXTRA);
        int iOptInt = jsonObj.optInt(KEY_USER_TYPE);
        if (TextUtils.isEmpty(strOptString3)) {
            strOptString3 = jsonObj.optString(KEY_PORTRAIT_URI);
        }
        if (TextUtils.isEmpty(strOptString3)) {
            strOptString3 = jsonObj.optString(KEY_ICON);
        }
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        UserInfo userInfo = new UserInfo(strOptString, strOptString2, Uri.parse(strOptString3));
        userInfo.setAlias(strOptString4);
        userInfo.setExtra(strOptString5);
        userInfo.setUserType(UserType.fromValue(iOptInt));
        return userInfo;
    }

    protected JSONObject getJsonMentionInfo() throws JSONException {
        if (getMentionedInfo() == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", getMentionedInfo().getType().getValue());
            if (getMentionedInfo().getMentionedUserIdList() == null) {
                jSONObject.put(KEY_USER_ID_LIST, (Object) null);
            } else {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = getMentionedInfo().getMentionedUserIdList().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(KEY_USER_ID_LIST, jSONArray);
            }
            jSONObject.put(KEY_MENTIONED_CONTENT, getMentionedInfo().getMentionedContent());
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return jSONObject;
    }

    private MentionedInfo parseJsonToMention(JSONObject jsonObject) {
        try {
            return parseJsonToMentionInfo(jsonObject.getJSONObject(KEY_MENTIONED_INFO));
        } catch (JSONException unused) {
            return null;
        }
    }

    protected MentionedInfo parseJsonToMentionInfo(JSONObject jsonObject) {
        MentionedInfo.MentionedType mentionedTypeValueOf = MentionedInfo.MentionedType.valueOf(jsonObject.optInt("type"));
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray(KEY_USER_ID_LIST);
        String strOptString = jsonObject.optString(KEY_MENTIONED_CONTENT);
        if (MentionedInfo.MentionedType.NONE.equals(mentionedTypeValueOf)) {
            return null;
        }
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return new MentionedInfo(mentionedTypeValueOf, null, strOptString);
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                arrayList.add((String) jSONArrayOptJSONArray.get(i));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return new MentionedInfo(mentionedTypeValueOf, arrayList, strOptString);
    }

    private JSONObject getJsonAuditInfo() throws JSONException {
        MessageAuditInfo auditInfo = getAuditInfo();
        if (auditInfo == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(KEY_AUDIT_TYPE, auditInfo.getType().getValue());
            String project = auditInfo.getProject();
            String str = "";
            if (TextUtils.isEmpty(project)) {
                project = "";
            }
            jSONObject.put(KEY_PROJECT, project);
            String strategy = auditInfo.getStrategy();
            if (!TextUtils.isEmpty(strategy)) {
                str = strategy;
            }
            jSONObject.put("strategy", str);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private MessageAuditInfo parseJsonToAuditInfo(JSONObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        return new MessageAuditInfo(MessageAuditType.valueOf(jsonObject.optInt(KEY_AUDIT_TYPE)), jsonObject.optString(KEY_PROJECT), jsonObject.optString("strategy"));
    }

    public List<String> getSearchableWord() {
        return Collections.emptyList();
    }

    public UserInfo getUserInfo() {
        return this.userInfo;
    }

    public void setUserInfo(UserInfo info) {
        this.userInfo = info;
    }

    public MentionedInfo getMentionedInfo() {
        return this.mentionedInfo;
    }

    public void setMentionedInfo(MentionedInfo info) {
        this.mentionedInfo = info;
    }

    public String getExtra() {
        return this.baseExtra;
    }

    public void setExtra(String extra) {
        this.baseExtra = extra;
    }

    public boolean isDestruct() {
        return this.destructTime > 0;
    }

    public long getDestructTime() {
        return this.destructTime;
    }

    public void setDestruct(boolean destruct) {
        this.isDestruct = destruct;
    }

    public void setDestructTime(long destructTime) {
        this.destructTime = destructTime;
    }

    public MessageAuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(MessageAuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }
}
