package io.rong.push.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.c0.d;
import com.alipay.sdk.m.y.l;
import com.google.android.gms.common.GoogleApiAvailability;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorUtils;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.url.URLCenter;
import io.rong.push.PushType;
import io.rong.push.RongPushClient;
import io.rong.push.common.RLog;
import io.rong.push.notification.PushNotificationMessage;
import io.rong.push.pushconfig.PushConfig;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushUtils {
    private static final String TAG = "PushUtils";
    private static String pushNotificationReceiver;
    private static InitOption.AreaCode areaCode = InitOption.AreaCode.BJ;
    public static int IMMUTABLE_FLAGS = 67;

    static {
        IMMUTABLE_FLAGS |= 128;
    }

    public static String getDefaultNavi() {
        return getNaviFromAreaCode(areaCode);
    }

    public static String getNavi(InitOption initOption) {
        if (initOption == null) {
            return getDefaultNavi();
        }
        if (initOption.getAreaCode() != null) {
            areaCode = initOption.getAreaCode();
        }
        if (!TextUtils.isEmpty(initOption.getNaviServer())) {
            return initOption.getNaviServer();
        }
        return getDefaultNavi();
    }

    public static PushType getPreferPushType(Context context, PushConfig pushConfig) {
        String lowerCase = DeviceUtils.getDeviceManufacturer().toLowerCase();
        Set<PushType> enabledPushTypes = pushConfig.getEnabledPushTypes();
        if (lowerCase.contains("Xiaomi".toLowerCase()) && enabledPushTypes.contains(PushType.XIAOMI)) {
            return PushType.XIAOMI;
        }
        if (lowerCase.contains("HUAWEI".toLowerCase()) && enabledPushTypes.contains(PushType.HUAWEI)) {
            return PushType.HUAWEI;
        }
        if (lowerCase.contains("Meizu".toLowerCase()) && enabledPushTypes.contains(PushType.MEIZU)) {
            return PushType.MEIZU;
        }
        if ((lowerCase.contains(HardwareEarMonitorUtils.MANUFACTURER_OPPO.toLowerCase()) || lowerCase.contains("realme") || lowerCase.contains("oneplus")) && enabledPushTypes.contains(PushType.OPPO)) {
            return PushType.OPPO;
        }
        if (lowerCase.contains("VIVO".toLowerCase()) && enabledPushTypes.contains(PushType.VIVO)) {
            return PushType.VIVO;
        }
        if (!enabledPushTypes.contains(PushType.GOOGLE_GCM) && !enabledPushTypes.contains(PushType.GOOGLE_FCM)) {
            return PushType.RONG;
        }
        return PushType.UNKNOWN;
    }

    public static long checkPlayServices(Context context) {
        return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context);
    }

    public static PushNotificationMessage transformToPushMessage(String jsonStr) throws JSONException {
        JSONObject jSONObject;
        PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
        if (TextUtils.isEmpty(jsonStr)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jsonStr);
            if (jSONObject2.get("rc") instanceof JSONObject) {
                jSONObject = jSONObject2.getJSONObject("rc");
            } else if (jSONObject2.get("rc") instanceof String) {
                jSONObject = new JSONObject(jSONObject2.getString("rc"));
            } else {
                jSONObject = new JSONObject();
            }
            transformRcPushData(pushNotificationMessage, jSONObject, jSONObject2.optString("appData"));
            pushNotificationMessage.setReceivedTime(jSONObject2.optLong("timeStamp"));
            pushNotificationMessage.setSenderPortrait(TextUtils.isEmpty(jSONObject2.optString("fromUserPo")) ? null : Uri.parse(jSONObject2.optString("fromUserPo")));
            pushNotificationMessage.setPushTitle(jSONObject2.optString(d.w));
            pushNotificationMessage.setPushContent(jSONObject2.optString("content"));
            pushNotificationMessage.setSenderName(jSONObject2.optString("fromUserName"));
            pushNotificationMessage.setImageUrlFCM(jSONObject2.optString("image"));
            String strOptString = jSONObject2.optString("pushExt");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject3 = new JSONObject(strOptString);
                if (jSONObject3.has("pushConfigs")) {
                    setChannelInfoFromJson(jSONObject3.optJSONArray("pushConfigs"), pushNotificationMessage);
                }
            }
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e(TAG, "transformToPushMessage:" + e.getMessage());
            return null;
        }
    }

    private static void setChannelInfoFromJson(JSONArray jsonArray, PushNotificationMessage pushNotificationMessage) throws JSONException {
        try {
            if (jsonArray == null) {
                io.rong.common.rlog.RLog.e(TAG, "setChannelFromJson jsonStr is null");
                return;
            }
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jSONObject = jsonArray.getJSONObject(i);
                if (jSONObject.has("FCM")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("FCM");
                    if (jSONObject2.has("collapse_key")) {
                        pushNotificationMessage.setCollapseKeyFCM(jSONObject2.getString("collapse_key"));
                    }
                    if (jSONObject2.has("imageUrl")) {
                        pushNotificationMessage.setImageUrlFCM(jSONObject2.getString("imageUrl"));
                    }
                    if (jSONObject2.has("channelId")) {
                        pushNotificationMessage.setChannelIdFCM(jSONObject2.getString("channelId"));
                    }
                }
                if (jSONObject.has("HW")) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject("HW");
                    if (jSONObject3.has("image")) {
                        pushNotificationMessage.setImageUrlHW(jSONObject3.getString("HW"));
                    }
                }
                if (jSONObject.has("MI")) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject("MI");
                    if (jSONObject4.has("large_icon_uri")) {
                        pushNotificationMessage.setImageUrlMi(jSONObject4.getString("large_icon_uri"));
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void transformRcPushData(PushNotificationMessage pushNotificationMessage, JSONObject rcJson, String pushData) throws JSONException {
        pushNotificationMessage.setConversationType(RongPushClient.ConversationType.setValue(rcJson.optInt("conversationType", 9)));
        pushNotificationMessage.setSourceType(getType(rcJson.optInt("sourceType")));
        pushNotificationMessage.setTargetId(rcJson.optString("targetId"));
        pushNotificationMessage.setSenderId(rcJson.optString("fromUserId"));
        pushNotificationMessage.setObjectName(rcJson.optString("objectName"));
        pushNotificationMessage.setPushId(rcJson.optString(TtmlNode.ATTR_ID));
        pushNotificationMessage.setToId(rcJson.optString("tId"));
        if (rcJson.has("bId")) {
            pushNotificationMessage.setBusChannel(rcJson.optString("bId"));
        }
        if (rcJson.has("intent")) {
            pushNotificationMessage.setIntent(rcJson.optString("intent"));
        }
        if (pushData != null) {
            pushNotificationMessage.setPushData(pushData);
        }
        if (rcJson.has("ext")) {
            pushNotificationMessage.setExtra(rcJson.getJSONObject("ext").toString());
        }
        if (rcJson.has("voip")) {
            pushNotificationMessage.setVoip(rcJson.optInt("voip"));
        }
    }

    public static PushNotificationMessage transformVivo(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.get("rc") == null) {
            RLog.d(TAG, "transformVivo handlePushIntent: rc is null");
            return null;
        }
        PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
        try {
            transformRcPushData(pushNotificationMessage, new JSONObject(extras.getString("rc")), extras.getString("appData"));
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e(TAG, "transformVivo:" + e.getMessage());
            return null;
        }
    }

    public static PushNotificationMessage transformHuaWei(Intent intent) throws JSONException {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.get("rc") == null) {
            RLog.d(TAG, "transformHuaWei handlePushIntent: rc is null");
            return null;
        }
        processHwOptions(intent);
        PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
        try {
            transformRcPushData(pushNotificationMessage, new JSONObject(extras.getString("rc")), extras.getString("appData"));
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e(TAG, "transformHuaWei:" + e.getMessage());
            return null;
        }
    }

    public static PushNotificationMessage transformHonor(Intent intent) throws JSONException {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.get("rc") == null) {
            RLog.d(TAG, "transformHuaWei handlePushIntent: rc is null");
            return null;
        }
        processHonorOptions(intent);
        PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
        try {
            transformRcPushData(pushNotificationMessage, new JSONObject(extras.getString("rc")), extras.getString("appData"));
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e(TAG, "transformHuaWei:" + e.getMessage());
            return null;
        }
    }

    private static void processHwOptions(Intent intent) throws JSONException {
        String stringExtra = intent.getStringExtra("rc");
        String stringExtra2 = intent.getStringExtra("appData");
        try {
            JSONObject jSONObject = new JSONObject();
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = "";
            }
            jSONObject.put("rc", stringExtra);
            if (TextUtils.isEmpty(stringExtra2)) {
                stringExtra2 = "";
            }
            jSONObject.put("appData", stringExtra2);
            intent.putExtra("options", jSONObject.toString());
        } catch (JSONException unused) {
            RLog.e(TAG, "processOptions error");
        }
    }

    private static void processHonorOptions(Intent intent) throws JSONException {
        String stringExtra = intent.getStringExtra("rc");
        String stringExtra2 = intent.getStringExtra("appData");
        try {
            JSONObject jSONObject = new JSONObject();
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = "";
            }
            jSONObject.put("rc", stringExtra);
            if (TextUtils.isEmpty(stringExtra2)) {
                stringExtra2 = "";
            }
            jSONObject.put("appData", stringExtra2);
            intent.putExtra("options", jSONObject.toString());
        } catch (JSONException unused) {
            RLog.e(TAG, "processOptions error");
        }
    }

    public static PushNotificationMessage transformMeizu(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.get("rc") == null) {
            RLog.d(TAG, "transformMeizu handlePushIntent: rc is null");
            return null;
        }
        PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
        try {
            transformRcPushData(pushNotificationMessage, new JSONObject(extras.getString("rc")), extras.getString("appData"));
            pushNotificationMessage.setReceivedTime(extras.getLong("timestamp"));
            pushNotificationMessage.setPushContent(extras.getString("content"));
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e(TAG, "transformMeizu:" + e.getMessage());
            return null;
        }
    }

    public static PushNotificationMessage transformOppo(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.get("rc") == null) {
            RLog.d(TAG, "transformOppo handlePushIntent: rc is null");
            return null;
        }
        PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
        try {
            transformRcPushData(pushNotificationMessage, new JSONObject(extras.getString("rc")), extras.getString("appData"));
            pushNotificationMessage.setSenderPortrait(TextUtils.isEmpty(extras.getString("fromUserPo")) ? null : Uri.parse(extras.getString("fromUserPo")));
            pushNotificationMessage.setReceivedTime(extras.getLong("timestamp"));
            pushNotificationMessage.setPushContent(extras.getString("content"));
            pushNotificationMessage.setSenderName(extras.getString("fromUserName"));
            pushNotificationMessage.setTargetUserName(extras.getString("receiverUserName"));
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e(TAG, "transformOppo:" + e.getMessage());
            return null;
        }
    }

    public static PushNotificationMessage transformXiaomi(Intent intent) {
        return transformXiaomi(intent.getSerializableExtra("key_message"));
    }

    public static PushNotificationMessage transformXiaomi(MiPushMessage pushMessage) throws JSONException {
        JSONObject jSONObject;
        if (pushMessage == null) {
            return null;
        }
        PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
        try {
            JSONObject jSONObject2 = new JSONObject(pushMessage.getContent());
            if (jSONObject2.get("rc") instanceof JSONObject) {
                jSONObject = jSONObject2.getJSONObject("rc");
            } else if (jSONObject2.get("rc") instanceof String) {
                jSONObject = new JSONObject(jSONObject2.getString("rc"));
            } else {
                jSONObject = new JSONObject();
            }
            transformRcPushData(pushNotificationMessage, jSONObject, jSONObject2.optString("appData"));
            pushNotificationMessage.setReceivedTime(jSONObject2.optLong("timeStamp"));
            pushNotificationMessage.setSenderPortrait(TextUtils.isEmpty(jSONObject2.optString("fromUserPo")) ? null : Uri.parse(jSONObject2.optString("fromUserPo")));
            pushNotificationMessage.setPushTitle(jSONObject2.optString(d.w));
            pushNotificationMessage.setPushContent(jSONObject2.optString("content"));
            pushNotificationMessage.setSenderName(jSONObject2.optString("fromUserName"));
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e(TAG, "transformXiaomi:" + e.getMessage());
            return null;
        }
    }

    public static PushNotificationMessage transformRcMapToPushMessage(String title, String content, Map<String, String> params) {
        String str;
        if (params == null || (str = params.get("rc")) == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
            pushNotificationMessage.setPushTitle(title);
            pushNotificationMessage.setPushContent(content);
            pushNotificationMessage.setConversationType(RongPushClient.ConversationType.setValue(jSONObject.optInt("conversationType")));
            pushNotificationMessage.setSourceType(getType(jSONObject.optInt("sourceType")));
            pushNotificationMessage.setSenderId(jSONObject.optString("fromUserId"));
            pushNotificationMessage.setObjectName(jSONObject.optString("objectName"));
            pushNotificationMessage.setPushId(jSONObject.optString(TtmlNode.ATTR_ID));
            pushNotificationMessage.setToId(jSONObject.optString("tId"));
            pushNotificationMessage.setTargetId(jSONObject.optString("targetId"));
            if (jSONObject.has("intent")) {
                pushNotificationMessage.setIntent(jSONObject.optString("intent"));
            }
            String str2 = params.get("appData");
            if (str2 != null) {
                pushNotificationMessage.setPushData(str2);
            }
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e(TAG, "transformToPushMessage:" + e.getMessage());
            return null;
        }
    }

    private static PushNotificationMessage.PushSourceType getType(int type) {
        for (PushNotificationMessage.PushSourceType pushSourceType : PushNotificationMessage.PushSourceType.values()) {
            if (pushSourceType.ordinal() == type) {
                return pushSourceType;
            }
        }
        return PushNotificationMessage.PushSourceType.UNKNOWN;
    }

    public static String getPackageName(String str) {
        try {
            return new JSONObject(str).optString("packageName");
        } catch (JSONException e) {
            io.rong.common.rlog.RLog.e(TAG, "getPackageName", e);
            return "";
        }
    }

    public static String getPushBroadcastReceiverInfo(Context context, String action) {
        if (!TextUtils.isEmpty(pushNotificationReceiver)) {
            return pushNotificationReceiver;
        }
        for (ResolveInfo resolveInfo : context.getPackageManager().queryBroadcastReceivers(new Intent(action), 0)) {
            if (resolveInfo.activityInfo.packageName.equals(context.getPackageName())) {
                String str = resolveInfo.activityInfo.name;
                pushNotificationReceiver = str;
                return str;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e3, code lost:
    
        r5 = r7 + ':' + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0202, code lost:
    
        if (r5.startsWith("android-app:") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x020c, code lost:
    
        if (r5.charAt(12) != '/') goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0214, code lost:
    
        if (r5.charAt(13) != '/') goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0216, code lost:
    
        r6 = r5.indexOf(47, 14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x021e, code lost:
    
        if (r6 >= 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0220, code lost:
    
        r0.setPackage(r5.substring(14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0227, code lost:
    
        if (r9 != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0229, code lost:
    
        r0.setAction("android.intent.action.MAIN");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022e, code lost:
    
        r0.setPackage(r5.substring(14, r6));
        r2 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x023b, code lost:
    
        if (r2 >= r5.length()) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x023d, code lost:
    
        r7 = r5.indexOf(47, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0241, code lost:
    
        if (r7 < 0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0243, code lost:
    
        r2 = r5.substring(r2, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x024b, code lost:
    
        if (r7 >= r5.length()) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x024d, code lost:
    
        r6 = r7 + 1;
        r3 = r5.indexOf(47, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0253, code lost:
    
        if (r3 < 0) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0255, code lost:
    
        r4 = r5.substring(r6, r3);
        r7 = r2;
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x025c, code lost:
    
        r6 = r7;
        r7 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x025f, code lost:
    
        r7 = r5.substring(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0263, code lost:
    
        if (r7 != null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0265, code lost:
    
        if (r9 != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0267, code lost:
    
        r0.setAction("android.intent.action.MAIN");
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x026b, code lost:
    
        if (r4 != null) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x026d, code lost:
    
        r2 = r7 + ":";
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x027f, code lost:
    
        r2 = r7 + "://" + r4 + r5.substring(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x029e, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02a0, code lost:
    
        r5 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02a5, code lost:
    
        if (r5.length() <= 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02a7, code lost:
    
        r0.setData(android.net.Uri.parse(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02af, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02b9, code lost:
    
        throw new java.net.URISyntaxException(r16, r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02ba, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c7, code lost:
    
        if (r6 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01cd, code lost:
    
        if (r0.getPackage() != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01cf, code lost:
    
        r0.setSelector(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d3, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01da, code lost:
    
        if (r5.startsWith("intent:") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01dc, code lost:
    
        r5 = r5.substring(7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e1, code lost:
    
        if (r7 == null) goto L131;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent parseFromUri(String uri, int flags) throws URISyntaxException {
        Intent intent;
        String strSubstring;
        Intent intent2 = new Intent("android.intent.action.VIEW");
        int iLastIndexOf = uri.lastIndexOf("#");
        String strSubstring2 = null;
        if (iLastIndexOf >= 0) {
            strSubstring = uri.substring(0, iLastIndexOf);
            iLastIndexOf += 8;
            intent = intent2;
        } else {
            intent = intent2;
            strSubstring = uri;
        }
        boolean z = false;
        boolean z2 = false;
        String strSubstring3 = null;
        while (true) {
            if (iLastIndexOf < 0 || uri.startsWith(TtmlNode.END, iLastIndexOf)) {
                break;
            }
            int iIndexOf = uri.indexOf(61, iLastIndexOf);
            if (iIndexOf < 0) {
                iIndexOf = iLastIndexOf - 1;
            }
            int iIndexOf2 = uri.indexOf(59, iLastIndexOf);
            String strDecode = iIndexOf < iIndexOf2 ? Uri.decode(uri.substring(iIndexOf + 1, iIndexOf2)) : "";
            if (uri.startsWith("action=", iLastIndexOf)) {
                intent.setAction(strDecode);
                if (!z) {
                    z2 = true;
                }
            } else if (uri.startsWith("category=", iLastIndexOf)) {
                intent.addCategory(strDecode);
            } else if (uri.startsWith("type=", iLastIndexOf)) {
                intent.setType(strDecode);
            } else if (uri.startsWith("identifier=", iLastIndexOf)) {
                if (Build.VERSION.SDK_INT >= 29) {
                    intent.setIdentifier(strDecode);
                }
            } else if (uri.startsWith("launchFlags=", iLastIndexOf)) {
                intent.setFlags(Integer.decode(strDecode).intValue());
                if ((flags & 4) == 0) {
                    intent.setFlags(intent.getFlags() & (~IMMUTABLE_FLAGS));
                }
            } else if (uri.startsWith("package=", iLastIndexOf)) {
                intent.setPackage(strDecode);
            } else if (uri.startsWith("component=", iLastIndexOf)) {
                intent.setComponent(ComponentName.unflattenFromString(strDecode));
            } else if (uri.startsWith("scheme=", iLastIndexOf)) {
                if (z) {
                    intent.setData(Uri.parse(strDecode + ":"));
                } else {
                    strSubstring3 = strDecode;
                }
            } else if (uri.startsWith("sourceBounds=", iLastIndexOf)) {
                intent.setSourceBounds(Rect.unflattenFromString(strDecode));
            } else if (iIndexOf2 == iLastIndexOf + 3 && uri.startsWith("SEL", iLastIndexOf)) {
                intent = new Intent();
                z = true;
            } else {
                String strDecode2 = Uri.decode(uri.substring(iLastIndexOf + 2, iIndexOf));
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                if (uri.startsWith("S.", iLastIndexOf)) {
                    extras.putString(strDecode2, strDecode);
                } else if (uri.startsWith("B.", iLastIndexOf)) {
                    extras.putBoolean(strDecode2, Boolean.parseBoolean(strDecode));
                } else if (uri.startsWith("b.", iLastIndexOf)) {
                    extras.putByte(strDecode2, Byte.parseByte(strDecode));
                } else if (uri.startsWith("c.", iLastIndexOf)) {
                    extras.putChar(strDecode2, strDecode.charAt(0));
                } else if (uri.startsWith("d.", iLastIndexOf)) {
                    extras.putDouble(strDecode2, Double.parseDouble(strDecode));
                } else if (uri.startsWith("f.", iLastIndexOf)) {
                    extras.putFloat(strDecode2, Float.parseFloat(strDecode));
                } else if (uri.startsWith("i.", iLastIndexOf)) {
                    extras.putInt(strDecode2, Integer.parseInt(strDecode));
                } else if (uri.startsWith("l.", iLastIndexOf)) {
                    extras.putLong(strDecode2, Long.parseLong(strDecode));
                } else {
                    if (!uri.startsWith("s.", iLastIndexOf)) {
                        throw new URISyntaxException(uri, "unknown EXTRA type", iLastIndexOf);
                    }
                    extras.putShort(strDecode2, Short.parseShort(strDecode));
                }
                intent.putExtras(extras);
            }
            iLastIndexOf = iIndexOf2 + 1;
        }
    }

    public static void setComponentStateDisabled(Context context, Class<?> cls) {
        if (context == null || cls == null) {
            io.rong.common.rlog.RLog.e(TAG, "setComponentEnabledStateDisabled error params is not valid");
            return;
        }
        ComponentName componentName = new ComponentName(context, cls);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            io.rong.common.rlog.RLog.e(TAG, "setComponentEnabledStateDisabled error packageManager is null");
            return;
        }
        try {
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Exception e) {
            io.rong.common.rlog.RLog.e(TAG, "setComponentEnabledStateDisabled exception , e=" + e);
        }
    }

    private static String getNaviFromAreaCode(InitOption.AreaCode code) {
        if (code == null) {
            code = InitOption.AreaCode.BJ;
        }
        List<String> defaultNaviListFromAreaCode = URLCenter.getDefaultNaviListFromAreaCode(code);
        if (defaultNaviListFromAreaCode == null || defaultNaviListFromAreaCode.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : defaultNaviListFromAreaCode) {
            if (z) {
                z = false;
            } else {
                sb.append(l.b);
            }
            sb.append(str);
        }
        return sb.toString();
    }
}
