package io.rong.message;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import io.rong.common.FileUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.NativeClient;
import io.rong.imlib.model.CombineMsgInfo;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.CustomMessageInfo;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.UnknownMessage;
import io.rong.imlib.model.UserInfo;
import io.rong.message.custommessage.CustomMediaMessageContent;
import io.rong.message.custommessage.CustomMessageContent;
import io.rong.message.custommessage.CustomMessageType;
import io.rong.message.custommessage.ICustomMessageContent;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, messageHandler = CombineV2MessageHandler.class, value = "RC:CombineV2Msg")
/* loaded from: classes3.dex */
public class CombineV2Message extends MediaMessageContent {
    private static final int BUFFER_MAX_SIZE = 122880;
    private static final String TAG = "CombineV2Message";
    private Conversation.ConversationType conversationType;
    private String jsonMsgKey;
    private List<Map<String, Object>> messages;
    private List<CombineMsgInfo> msgList;
    private int msgNum;
    private List<String> nameList;
    private List<String> summaryList;
    private static final HashMap<String, MessageHandler> MESSAGE_HANDLER_MAP = new HashMap<>();
    public static final Parcelable.Creator<CombineV2Message> CREATOR = new Parcelable.Creator<CombineV2Message>() { // from class: io.rong.message.CombineV2Message.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CombineV2Message createFromParcel(Parcel source) {
            return new CombineV2Message(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CombineV2Message[] newArray(int size) {
            return new CombineV2Message[size];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private CombineV2Message() {
        this.conversationType = Conversation.ConversationType.PRIVATE;
        this.nameList = new ArrayList();
        this.summaryList = new ArrayList();
        this.msgList = new ArrayList();
        this.messages = new ArrayList();
    }

    public static CombineV2Message obtain(Context context, Conversation.ConversationType conversationType, List<String> nameList, List<String> summaryList, List<CombineMsgInfo> msgList) throws Throwable {
        CombineV2Message combineV2Message = new CombineV2Message();
        combineV2Message.conversationType = conversationType;
        combineV2Message.nameList = nameList;
        combineV2Message.summaryList = summaryList;
        combineV2Message.msgNum = msgList.size();
        if (combineV2Message.checkMsgList(msgList)) {
            String strGenerateKey = FileUtils.generateKey();
            combineV2Message.setJsonMsgKey(strGenerateKey);
            combineV2Message.setName(strGenerateKey);
            String jsonOutPath = FileUtils.getJsonOutPath(context);
            FileUtils.saveFile(combineV2Message.getJSONMsgList(msgList).toString(), jsonOutPath);
            combineV2Message.setLocalPath(Uri.fromFile(new File(jsonOutPath)));
        }
        Collections.sort(msgList, new Comparator() { // from class: io.rong.message.CombineV2Message$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return CombineV2Message.lambda$obtain$0((CombineMsgInfo) obj, (CombineMsgInfo) obj2);
            }
        });
        combineV2Message.setMsgList(msgList);
        return combineV2Message;
    }

    static /* synthetic */ int lambda$obtain$0(CombineMsgInfo combineMsgInfo, CombineMsgInfo combineMsgInfo2) {
        return (int) (combineMsgInfo.getTimestamp() - combineMsgInfo2.getTimestamp());
    }

    private static CombineV2Message obtainWithMessages(Context context, Conversation.ConversationType conversationType, List<String> nameList, List<String> summaryList, List<Message> messageList) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (messageList != null) {
            for (Message message : messageList) {
                if (message != null && message.getContent() != null) {
                    arrayList.add(CombineMsgInfo.obtain(message.getSenderUserId(), message.getTargetId(), message.getSentTime(), message.getContent()));
                    HashMap map = new HashMap();
                    map.put("fromUserId", message.getSenderUserId());
                    map.put("targetId", message.getTargetId());
                    map.put("timestamp", Long.valueOf(message.getSentTime()));
                    map.put("objectName", message.getObjectName());
                    try {
                        map.put("content", jsonObjectToMap(new JSONObject(new String(message.getContent().encode(), StandardCharsets.UTF_8))));
                    } catch (JSONException e) {
                        RLog.e(TAG, "Convert MessageContent to Map failed: " + e.getMessage());
                    }
                    arrayList2.add(map);
                }
            }
        }
        CombineV2Message combineV2MessageObtain = obtain(context, conversationType, nameList, summaryList, arrayList);
        combineV2MessageObtain.messages = arrayList2;
        return combineV2MessageObtain;
    }

    public CombineV2Message(byte[] data) {
        this.conversationType = Conversation.ConversationType.PRIVATE;
        this.nameList = new ArrayList();
        this.summaryList = new ArrayList();
        this.msgList = new ArrayList();
        this.messages = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            if (jSONObject.has("name")) {
                setName(jSONObject.optString("name"));
            }
            if (jSONObject.has("localPath")) {
                setLocalPath(Uri.parse(jSONObject.optString("localPath")));
            }
            if (jSONObject.has("remoteUrl")) {
                setMediaUrl(Uri.parse(jSONObject.optString("remoteUrl")));
            }
            if (jSONObject.has("extra")) {
                setExtra(jSONObject.optString("extra"));
            }
            if (jSONObject.has("jsonMsgKey")) {
                setJsonMsgKey(jSONObject.optString("jsonMsgKey"));
            }
            if (jSONObject.has("msgNum")) {
                setMsgNum(jSONObject.optInt("msgNum"));
            }
            if (jSONObject.has(DictionaryKeys.V2_USER)) {
                setUserInfo(parseJsonToUserInfo(jSONObject.getJSONObject(DictionaryKeys.V2_USER)));
            }
            setConversationType(Conversation.ConversationType.setValue(jSONObject.optInt("conversationType")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("nameList");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add((String) jSONArrayOptJSONArray.get(i));
            }
            setNameList(arrayList);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("summaryList");
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList2.add((String) jSONArrayOptJSONArray2.get(i2));
            }
            setSummaryList(arrayList2);
            if (jSONObject.has("msgList")) {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("msgList");
                setMsgList(parseJsonToMsgList(jSONArrayOptJSONArray3));
                setMessages(parseJsonToMessages(jSONArrayOptJSONArray3));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(getName())) {
                jSONObject.put("name", getName());
            }
            if (getMediaUrl() != null) {
                jSONObject.put("remoteUrl", getMediaUrl().toString());
            }
            if (!TextUtils.isEmpty(getExtra())) {
                jSONObject.put("extra", getExtra());
            }
            if (getJSONUserInfo() != null) {
                jSONObject.putOpt(DictionaryKeys.V2_USER, getJSONUserInfo());
            }
            Conversation.ConversationType conversationType = this.conversationType;
            if (conversationType != null) {
                jSONObject.put("conversationType", conversationType.getValue());
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = this.nameList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("nameList", jSONArray);
            if (getJsonMsgKey() != null) {
                jSONObject.put("jsonMsgKey", getJsonMsgKey());
            }
            JSONArray jSONArray2 = new JSONArray();
            Iterator<String> it2 = this.summaryList.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
            jSONObject.put("summaryList", jSONArray2);
            JSONArray jSONMsgList = getJSONMsgList(getMsgList());
            if (jSONMsgList != null) {
                jSONObject.put("msgList", jSONMsgList);
                List<Map<String, Object>> list = this.messages;
                if (list == null || list.isEmpty()) {
                    setMessages(parseJsonToMessages(jSONMsgList));
                }
            }
            jSONObject.put("msgNum", getMsgNum());
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return jSONObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    JSONArray getJSONMsgList(List<CombineMsgInfo> msgList) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (msgList != null && !msgList.isEmpty()) {
            for (CombineMsgInfo combineMsgInfo : msgList) {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!TextUtils.isEmpty(combineMsgInfo.getFromUserId())) {
                        jSONObject.put("fromUserId", combineMsgInfo.getFromUserId());
                    }
                    if (!TextUtils.isEmpty(combineMsgInfo.getTargetId())) {
                        jSONObject.put("targetId", combineMsgInfo.getTargetId());
                    }
                    jSONObject.put("timestamp", combineMsgInfo.getTimestamp());
                    if (!TextUtils.isEmpty(combineMsgInfo.getObjectName())) {
                        jSONObject.put("objectName", combineMsgInfo.getObjectName());
                    }
                    if (combineMsgInfo.getContent() != null) {
                        MessageHandler messageHandler = getMessageHandler(combineMsgInfo.getObjectName());
                        if (messageHandler != null) {
                            Message messageObtain = Message.obtain(combineMsgInfo.getTargetId(), getConversationType(), combineMsgInfo.getContent());
                            messageObtain.setSentTime(combineMsgInfo.getTimestamp());
                            messageHandler.encodeMessage(messageObtain);
                        }
                        jSONObject.put("content", new JSONObject(new String(combineMsgInfo.getContent().encode(), StandardCharsets.UTF_8)));
                    }
                } catch (JSONException e) {
                    RLog.e("MessageContent", "JSONException " + e.getMessage());
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    List<CombineMsgInfo> parseJsonToMsgList(JSONArray jsonArray) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        MessageContent messageContentNewMessageContent;
        ArrayList arrayList = new ArrayList();
        if (jsonArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jsonArray.length(); i++) {
            try {
                JSONObject jSONObject = (JSONObject) jsonArray.get(i);
                String strOptString = jSONObject.optString("fromUserId");
                String strOptString2 = jSONObject.optString("targetId");
                long jOptLong = jSONObject.optLong("timestamp");
                String strOptString3 = jSONObject.optString("objectName");
                if (!jSONObject.has("content") || TextUtils.isEmpty(strOptString3)) {
                    messageContentNewMessageContent = null;
                } else {
                    messageContentNewMessageContent = NativeClient.getInstance().newMessageContent(strOptString3, ((JSONObject) jSONObject.get("content")).toString().getBytes(StandardCharsets.UTF_8));
                    MessageHandler messageHandler = getMessageHandler(strOptString3);
                    if (messageHandler != null) {
                        Message messageObtain = Message.obtain(strOptString2, getConversationType(), messageContentNewMessageContent);
                        messageObtain.setSentTime(jOptLong);
                        messageHandler.decodeMessage(messageObtain, messageContentNewMessageContent);
                    }
                }
                arrayList.add(CombineMsgInfo.obtain(strOptString, strOptString2, jOptLong, messageContentNewMessageContent));
            } catch (JSONException e) {
                RLog.e(TAG, "JSONException, " + e.getMessage());
            }
        }
        return arrayList;
    }

    List<Map<String, Object>> parseJsonToMessages(JSONArray jsonArray) {
        ArrayList arrayList = new ArrayList();
        if (jsonArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jsonArray.length(); i++) {
            try {
                JSONObject jSONObject = (JSONObject) jsonArray.get(i);
                HashMap map = new HashMap();
                if (jSONObject.has("fromUserId")) {
                    map.put("fromUserId", jSONObject.optString("fromUserId"));
                }
                if (jSONObject.has("targetId")) {
                    map.put("targetId", jSONObject.optString("targetId"));
                }
                if (jSONObject.has("timestamp")) {
                    map.put("timestamp", Long.valueOf(jSONObject.optLong("timestamp")));
                }
                if (jSONObject.has("objectName")) {
                    map.put("objectName", jSONObject.optString("objectName"));
                }
                if (jSONObject.has("content")) {
                    map.put("content", jsonObjectToMap(jSONObject.getJSONObject("content")));
                }
                arrayList.add(map);
            } catch (JSONException e) {
                RLog.e(TAG, "parseJsonToMessages JSONException: " + e.getMessage());
            }
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getExtra());
        ParcelUtils.writeToParcel(dest, getName());
        ParcelUtils.writeToParcel(dest, getLocalPath());
        ParcelUtils.writeToParcel(dest, getMediaUrl());
        ParcelUtils.writeToParcel(dest, getUserInfo());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getConversationType().getValue()));
        ParcelUtils.writeToParcel(dest, getNameList());
        ParcelUtils.writeToParcel(dest, getSummaryList());
        ParcelUtils.writeToParcel(dest, getJsonMsgKey());
        ParcelUtils.writeToParcel(dest, getMsgList());
        List<Map<String, Object>> list = this.messages;
        dest.writeInt(list != null ? list.size() : 0);
        List<Map<String, Object>> list2 = this.messages;
        if (list2 != null) {
            Iterator<Map<String, Object>> it = list2.iterator();
            while (it.hasNext()) {
                dest.writeMap(it.next());
            }
        }
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getMsgNum()));
    }

    private CombineV2Message(Parcel in) {
        this.conversationType = Conversation.ConversationType.PRIVATE;
        this.nameList = new ArrayList();
        this.summaryList = new ArrayList();
        this.msgList = new ArrayList();
        this.messages = new ArrayList();
        setExtra(ParcelUtils.readFromParcel(in));
        setName(ParcelUtils.readFromParcel(in));
        setLocalPath((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setMediaUrl((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setUserInfo((UserInfo) ParcelUtils.readFromParcel(in, UserInfo.class));
        setConversationType(Conversation.ConversationType.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
        setNameList(ParcelUtils.readListFromParcel(in, String.class));
        setSummaryList(ParcelUtils.readListFromParcel(in, String.class));
        setJsonMsgKey(ParcelUtils.readFromParcel(in));
        setMsgList(ParcelUtils.readListFromParcel(in, CombineMsgInfo.class));
        int i = in.readInt();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(in.readHashMap(getClass().getClassLoader()));
        }
        setMessages(arrayList);
        setMsgNum(ParcelUtils.readIntFromParcel(in).intValue());
    }

    public Conversation.ConversationType getConversationType() {
        return this.conversationType;
    }

    public void setConversationType(Conversation.ConversationType conversationType) {
        this.conversationType = conversationType;
    }

    public List<String> getNameList() {
        return this.nameList;
    }

    public void setNameList(List<String> nameList) {
        this.nameList = nameList;
    }

    public List<String> getSummaryList() {
        return this.summaryList;
    }

    public void setSummaryList(List<String> summaryList) {
        this.summaryList = summaryList;
    }

    public List<CombineMsgInfo> getMsgList() {
        return this.msgList;
    }

    public void setMsgList(List<CombineMsgInfo> msgList) {
        this.msgList = msgList;
    }

    private List<Map<String, Object>> getMessages() {
        return this.messages;
    }

    private void setMessages(List<Map<String, Object>> messages) {
        this.messages = messages;
        if (messages == null || messages.isEmpty()) {
            return;
        }
        this.msgList = convertMessagesToMsgList(messages);
    }

    public String getJsonMsgKey() {
        return this.jsonMsgKey;
    }

    private void setJsonMsgKey(String jsonMsgKey) {
        this.jsonMsgKey = jsonMsgKey;
    }

    public int getMsgNum() {
        return this.msgNum;
    }

    private void setMsgNum(int msgNum) {
        this.msgNum = msgNum;
    }

    private boolean checkMsgList(List<CombineMsgInfo> msgList) {
        return getJSONMsgList(msgList).toString().getBytes().length > BUFFER_MAX_SIZE;
    }

    private List<CombineMsgInfo> convertMessagesToMsgList(List<Map<String, Object>> messages) {
        Map map;
        ArrayList arrayList = new ArrayList();
        if (messages != null && !messages.isEmpty()) {
            try {
                for (Map<String, Object> map2 : messages) {
                    String str = (String) map2.get("fromUserId");
                    String str2 = (String) map2.get("targetId");
                    Long l = (Long) map2.get("timestamp");
                    String str3 = (String) map2.get("objectName");
                    if (l == null) {
                        l = 0L;
                    }
                    MessageContent messageContentNewMessageContentFromCache = null;
                    if (map2.containsKey("content") && !TextUtils.isEmpty(str3) && (map = (Map) map2.get("content")) != null) {
                        try {
                            messageContentNewMessageContentFromCache = newMessageContentFromCache(str3, mapToJsonObject(map).toString().getBytes(StandardCharsets.UTF_8));
                            MessageHandler messageHandler = getMessageHandler(str3);
                            if (messageHandler != null) {
                                Message messageObtain = Message.obtain(str2, getConversationType(), messageContentNewMessageContentFromCache);
                                messageObtain.setSentTime(l.longValue());
                                messageHandler.decodeMessage(messageObtain, messageContentNewMessageContentFromCache);
                            }
                        } catch (Exception e) {
                            RLog.e(TAG, "Convert content Map to MessageContent failed: " + e.getMessage());
                        }
                    }
                    arrayList.add(CombineMsgInfo.obtain(str, str2, l.longValue(), messageContentNewMessageContentFromCache));
                }
            } catch (Exception e2) {
                RLog.e(TAG, "convertMessagesToMsgList Exception: " + e2.getMessage());
            }
        }
        return arrayList;
    }

    private static Map<String, Object> jsonObjectToMap(JSONObject jsonObject) throws JSONException {
        HashMap map = new HashMap();
        if (jsonObject == null) {
            return map;
        }
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objJsonArrayToList = jsonObject.get(next);
            if (objJsonArrayToList instanceof JSONObject) {
                objJsonArrayToList = jsonObjectToMap((JSONObject) objJsonArrayToList);
            } else if (objJsonArrayToList instanceof JSONArray) {
                objJsonArrayToList = jsonArrayToList((JSONArray) objJsonArrayToList);
            }
            map.put(next, objJsonArrayToList);
        }
        return map;
    }

    private static List<Object> jsonArrayToList(JSONArray jsonArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jsonArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jsonArray.length(); i++) {
            Object objJsonArrayToList = jsonArray.get(i);
            if (objJsonArrayToList instanceof JSONObject) {
                objJsonArrayToList = jsonObjectToMap((JSONObject) objJsonArrayToList);
            } else if (objJsonArrayToList instanceof JSONArray) {
                objJsonArrayToList = jsonArrayToList((JSONArray) objJsonArrayToList);
            }
            arrayList.add(objJsonArrayToList);
        }
        return arrayList;
    }

    private static JSONObject mapToJsonObject(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Map) {
                    value = mapToJsonObject((Map) value);
                } else if (value instanceof List) {
                    value = listToJsonArray((List) value);
                }
                jSONObject.put(key, value);
            }
        }
        return jSONObject;
    }

    private static JSONArray listToJsonArray(List<Object> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            for (Object objListToJsonArray : list) {
                if (objListToJsonArray instanceof Map) {
                    objListToJsonArray = mapToJsonObject((Map) objListToJsonArray);
                } else if (objListToJsonArray instanceof List) {
                    objListToJsonArray = listToJsonArray((List) objListToJsonArray);
                }
                jSONArray.put(objListToJsonArray);
            }
        }
        return jSONArray;
    }

    private MessageHandler getMessageHandler(String objectName) {
        HashMap<String, MessageHandler> map = MESSAGE_HANDLER_MAP;
        MessageHandler messageHandler = map.get(objectName);
        if (messageHandler != null) {
            return messageHandler;
        }
        if (NativeClient.getApplicationContext() != null) {
            objectName.hashCode();
            switch (objectName) {
                case "RC:ReferenceMsg":
                    map.put("RC:ReferenceMsg", new ReferenceMessageHandler(NativeClient.getApplicationContext()));
                    break;
                case "RC:HQVCMsg":
                    map.put("RC:HQVCMsg", new HQVoiceMessageHandler(NativeClient.getApplicationContext()));
                    break;
                case "RC:GIFMsg":
                    map.put("RC:GIFMsg", new GIFMessageHandler(NativeClient.getApplicationContext()));
                    break;
                case "RC:ImgMsg":
                    map.put("RC:ImgMsg", new ImageMessageHandler(NativeClient.getApplicationContext()));
                    break;
                case "RC:SightMsg":
                    map.put("RC:SightMsg", new SightMessageHandler(NativeClient.getApplicationContext()));
                    break;
            }
        }
        return map.get(objectName);
    }

    private MessageContent newMessageContentFromCache(String objectName, byte[] content) throws NoSuchMethodException, SecurityException, ClassNotFoundException {
        MessageContent messageContentBuildCustomMessageContent = buildCustomMessageContent(objectName, content);
        if (messageContentBuildCustomMessageContent == null) {
            messageContentBuildCustomMessageContent = buildRegisteredMessageContent(objectName, content);
        }
        if (messageContentBuildCustomMessageContent == null) {
            messageContentBuildCustomMessageContent = new UnknownMessage(content);
        }
        messageContentBuildCustomMessageContent.setRawJsonData(content);
        if (messageContentBuildCustomMessageContent instanceof ICustomMessageContent) {
            ((ICustomMessageContent) messageContentBuildCustomMessageContent).setObjectName(objectName);
        }
        return messageContentBuildCustomMessageContent;
    }

    private MessageContent buildCustomMessageContent(String objectName, byte[] content) throws NoSuchMethodException, SecurityException {
        CustomMessageInfo customMessageInfo;
        Object rongCoreClientImpl = getRongCoreClientImpl();
        if (rongCoreClientImpl != null && !TextUtils.isEmpty(objectName)) {
            try {
                Map map = (Map) getField(rongCoreClientImpl, "mRegCustomCache");
                if (map != null && !map.isEmpty() && (customMessageInfo = (CustomMessageInfo) map.get(objectName)) != null && customMessageInfo.getCustomMessageType() != null) {
                    CustomMessageType customMessageType = customMessageInfo.getCustomMessageType();
                    if (customMessageType == CustomMessageType.MEDIA) {
                        return new CustomMediaMessageContent(content);
                    }
                    if (customMessageType == CustomMessageType.NORMAL) {
                        return new CustomMessageContent(content);
                    }
                }
                return null;
            } catch (Exception e) {
                RLog.e(TAG, "buildCustomMessageContent failed: " + e.getMessage());
            }
        }
        return null;
    }

    private MessageContent buildRegisteredMessageContent(String objectName, byte[] content) throws NoSuchMethodException, SecurityException, ClassNotFoundException {
        String str;
        Object rongCoreClientImpl = getRongCoreClientImpl();
        if (rongCoreClientImpl != null && !TextUtils.isEmpty(objectName)) {
            try {
                Map map = (Map) getField(rongCoreClientImpl, "mRegCache");
                if (map != null && !map.isEmpty()) {
                    Iterator it = map.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = null;
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (objectName.equals(entry.getValue())) {
                            str = (String) entry.getKey();
                            break;
                        }
                    }
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    Class<?> cls = Class.forName(str);
                    if (!MessageContent.class.isAssignableFrom(cls)) {
                        return null;
                    }
                    Constructor<?> declaredConstructor = cls.getDeclaredConstructor(byte[].class);
                    declaredConstructor.setAccessible(true);
                    return (MessageContent) declaredConstructor.newInstance(content);
                }
                return null;
            } catch (Exception e) {
                RLog.e(TAG, "buildRegisteredMessageContent failed: " + e.getMessage());
            }
        }
        return null;
    }

    private Object getRongCoreClientImpl() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("io.rong.imlib.RongCoreClientImpl").getDeclaredMethod("getInstanceForInterior", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, new Object[0]);
        } catch (Exception e) {
            RLog.e(TAG, "getRongCoreClientImpl failed: " + e.getMessage());
            return null;
        }
    }

    private Object getField(Object target, String fieldName) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = target.getClass().getDeclaredField(fieldName);
        declaredField.setAccessible(true);
        return declaredField.get(target);
    }
}
