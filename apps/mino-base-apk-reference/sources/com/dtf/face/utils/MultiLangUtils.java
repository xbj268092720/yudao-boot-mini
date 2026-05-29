package com.dtf.face.utils;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.m.u0.b;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTFacade;
import com.dtf.face.baseverify.R;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.AndroidDocConfig;
import com.dtf.face.config.Coll;
import com.dtf.face.config.IConstValues;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.thread.ThreadControl;
import com.dtf.face.ui.ZimActivityLifeCircle;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class MultiLangUtils {
    private static final String DEFAULT_LAN = "en";
    private static final String DEFAULT_VERSION = "v000000";
    private static String DOC_PREFIX = "DOC_";
    private static final String DOWNLOAD_LANG_PATH = "/dtf/lang/";
    private static String FACE_PREFIX = "FACE_";
    private static String GUIDE_PREFIX = "GUIDE_";
    private static final String LANG_FILE_FORMATER = "DTF_%s_%s_%s.json";
    private static final String LANG_UPDATE_KEY_FORMATER = "%s_%s";
    public static final String LAN_TYPE_DOC = "DOC";
    private static String NFC_PREFIX = "NFC_";
    private static String appLanguage = "";
    private static Map<String, Object> customLanConfigMap = null;
    private static String fileLan = "en";
    private static Map<String, Object> lanMap = null;
    private static boolean sLanguageDefault = false;
    private static Resources sLanguageResources;
    private static List<String> supportTypes;

    public static void addJSONObject(JSONObject jSONObject, String str) {
        if (lanMap == null || jSONObject == null) {
            return;
        }
        for (String str2 : jSONObject.keySet()) {
            if (str2 != null) {
                lanMap.put(str + "_" + str2, jSONObject.get(str2));
            }
        }
    }

    public static String buildCustomLanConfigMap(int i, String str) {
        JSONObject object;
        RecordService.getInstance().recordEvent(2, "customContent", "type", "text");
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = new StringBuilder();
        if (i == 0) {
            try {
                object = JSONObject.parseObject(str);
                jSONObject = object;
            } catch (Throwable unused) {
                sb.append("格式非法");
                jSONObject = null;
            }
        } else if (2 == i) {
            try {
                object = JSONObject.parseObject(InputStreamUtils.input2String(ToygerConfig.getInstance().getContext().getAssets().open(str)));
                jSONObject = object;
            } catch (Throwable th) {
                sb.append(RecordService.getStackTraceString(th));
                RecordService.getInstance().recordException(th);
            }
        } else {
            if (1 != i) {
                sb.append("参数类型非法");
                return sb.toString();
            }
            try {
                object = fileToJSON(new File(str));
                jSONObject = object;
            } catch (Throwable th2) {
                sb.append(RecordService.getStackTraceString(th2));
                RecordService.getInstance().recordException(th2);
            }
        }
        if (jSONObject != null) {
            setCustomLanConfigMap(jSONObject);
        }
        return sb.toString();
    }

    public static void customerLanguage(Map<String, Object> map, String str) {
        if (map == null || !map.containsKey(IDTFacade.ZIM_EXT_PARAMS_KEY_LANGUAGE)) {
            return;
        }
        Object obj = map.get(IDTFacade.ZIM_EXT_PARAMS_KEY_LANGUAGE);
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            boolean z = "en".equals(str2) || IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_IN.equals(str2) || IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_JA.equals(str2) || IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_KO.equals(str2) || IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH.equals(str2) || IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH_HK.equals(str2) || IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH_TW.equals(str2);
            RecordService recordService = RecordService.getInstance();
            String[] strArr = new String[8];
            strArr[0] = "status";
            strArr[1] = "init";
            strArr[2] = "caller";
            if (str == null) {
                str = "NONE";
            }
            strArr[3] = str;
            strArr[4] = "acceptConfig";
            strArr[5] = z ? "1" : "0";
            strArr[6] = b.d;
            strArr[7] = str2;
            recordService.recordEvent(4, "zimLan", strArr);
            if (z) {
                appLanguage = str2;
                ToygerConfig.getInstance().setCustomerLan(str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void deleteDeprecatedFile(Context context, String str, String str2, String str3) {
        File[] fileArrListFiles;
        if (context == null || (fileArrListFiles = new File(context.getCacheDir(), DOWNLOAD_LANG_PATH).listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            String versionFromFileName = getVersionFromFileName(name);
            if (str.toUpperCase().equals(getLangFromFileName(name, str3)) && !versionFromFileName.equals(str2)) {
                FileUtil.deleteFile(file);
            }
        }
    }

    private static void downloadLang(final Context context, String str, final String str2, final String str3) {
        if (StringUtil.isNullorEmpty(str)) {
            str = DEFAULT_VERSION;
        }
        final String str4 = str;
        if (hasLocalLangFile(context, str4, str2, str3) || context == null) {
            return;
        }
        String string = ResourceUtil.getString(context, R.string.dtf_multi_lan_download_url);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        final String str5 = String.format(LANG_FILE_FORMATER, str3, str2.toUpperCase(), str4);
        final String str6 = String.format(string, str3.toLowerCase(), str2);
        File file = new File(context.getCacheDir() + DOWNLOAD_LANG_PATH);
        if (!file.exists()) {
            file.mkdirs();
        }
        final File file2 = new File(file.getAbsolutePath(), str5);
        try {
            ThreadControl.runOnMultiThread(new Runnable() { // from class: com.dtf.face.utils.MultiLangUtils.1
                @Override // java.lang.Runnable
                public void run() throws IOException {
                    if (!DownloadUtil.downloadFileSync(str6, context.getCacheDir() + MultiLangUtils.DOWNLOAD_LANG_PATH, str5, null, 0)) {
                        LocalPreferencesUtil.putBoolean(String.format(MultiLangUtils.LANG_UPDATE_KEY_FORMATER, str3, str2), true);
                        RecordService.getInstance().recordEvent(4, "MultiLanException", "downloadErrMsg", str6);
                        return;
                    }
                    if (MultiLangUtils.DEFAULT_VERSION.equals(str4)) {
                        String strFileRenameAndGetVersion = MultiLangUtils.fileRenameAndGetVersion(file2);
                        if (!StringUtil.isNullorEmpty(strFileRenameAndGetVersion)) {
                            MultiLangUtils.deleteDeprecatedFile(context, str2, strFileRenameAndGetVersion, str3);
                        }
                    } else {
                        MultiLangUtils.deleteDeprecatedFile(context, str2, str4, str3);
                    }
                    LocalPreferencesUtil.putBoolean(String.format(MultiLangUtils.LANG_UPDATE_KEY_FORMATER, str3, str2), false);
                }
            });
        } catch (Exception e) {
            FileUtil.deleteFile(file2);
            RecordService.getInstance().recordEvent(4, "MultiLanException", "DownloadErrMsg", e.getMessage());
            LocalPreferencesUtil.putBoolean(String.format(LANG_UPDATE_KEY_FORMATER, str3, str2), true);
        }
    }

    private static void fileJSONToMap(JSONObject jSONObject, String str) {
        for (String str2 : jSONObject.keySet()) {
            Object obj = jSONObject.get(str2);
            if (obj instanceof JSONObject) {
                addJSONObject((JSONObject) obj, str);
            } else {
                synchronized (lanMap) {
                    lanMap.put(str + "_" + str2, obj);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String fileRenameAndGetVersion(File file) throws IOException {
        try {
            JSONObject jSONObjectFileToJSON = fileToJSON(file);
            if (jSONObjectFileToJSON.containsKey(IConstValues.VERSION)) {
                String string = jSONObjectFileToJSON.getString(IConstValues.VERSION);
                if (file.renameTo(new File(file.getAbsolutePath().replace(DEFAULT_VERSION, string)))) {
                    return string;
                }
            }
        } catch (JSONException unused) {
        }
        return "";
    }

    private static JSONObject fileToJSON(File file) throws IOException {
        try {
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                JSONObject object = JSONObject.parseObject(InputStreamUtils.input2String(fileInputStream));
                fileInputStream.close();
                return object;
            }
        } catch (Exception e) {
            RecordService.getInstance().recordEvent(4, "MultiLanException", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(e));
        }
        return new JSONObject();
    }

    public static String geLanguageForWeb() {
        String customerLan = ToygerConfig.getInstance().getCustomerLan();
        return (customerLan == null || "zh-hans".equalsIgnoreCase(customerLan)) ? IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH : customerLan.startsWith("en-") ? "en" : (IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH_HK.equals(customerLan) || IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH_TW.equals(customerLan) || "zh-hant".equals(customerLan)) ? "zh-Hant" : (IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_IN.equals(customerLan) || customerLan.startsWith("id-")) ? TtmlNode.ATTR_ID : customerLan.startsWith("ja-") ? IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_JA : customerLan.startsWith("ko-") ? IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_KO : customerLan;
    }

    public static String getCustomValue(Context context, String str, int i) {
        Map<String, Object> map = customLanConfigMap;
        return (map == null || !map.containsKey(str)) ? getLanguageValue(context, str, i) : String.valueOf(customLanConfigMap.get(str));
    }

    public static String getDocLanguageValue(Context context, int i, String str) {
        return getDocLanguageValue(context, str, i);
    }

    public static String getFaceLanguageValue(Context context, String str, int i) {
        String str2 = FACE_PREFIX + str;
        return ToygerConfig.getInstance().getWishConfig() == null ? getCustomValue(context, str2, i) : getLanguageValue(context, str2, i);
    }

    public static String getGuideLanguageValue(Context context, int i, String str) {
        String str2 = GUIDE_PREFIX + str;
        return ToygerConfig.getInstance().getWishConfig() == null ? getCustomValue(context, str2, i) : getLanguageValue(context, str2, i);
    }

    private static String getLangFileVersion(Context context, String str, String str2) {
        File[] fileArrListFiles;
        if (context != null && (fileArrListFiles = new File(context.getCacheDir(), DOWNLOAD_LANG_PATH).listFiles()) != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                if (str.toUpperCase().equals(getLangFromFileName(name, str2))) {
                    return getVersionFromFileName(name);
                }
            }
        }
        return "";
    }

    private static String getLangFromFileName(String str, String str2) {
        String strReplace;
        int iLastIndexOf;
        return (!str.contains(str2) || (iLastIndexOf = (strReplace = str.replace(new StringBuilder("DTF_").append(str2).append("_").toString(), "")).lastIndexOf("_")) <= 0) ? "" : strReplace.substring(0, iLastIndexOf);
    }

    public static String getLanguageValue(Context context, int i, String str) {
        return getLanguageValue(context, str, i);
    }

    public static String getNFCLanguageValue(Context context, String str, int i) {
        return getCustomValue(context, NFC_PREFIX + str, i);
    }

    public static org.json.JSONObject getOcrResultLabel(Context context) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        if (context == null) {
            return jSONObject;
        }
        try {
            jSONObject = new org.json.JSONObject(InputStreamUtils.input2String(fileLan.equals("en") ? context.getAssets().open(String.format(LANG_FILE_FORMATER, LAN_TYPE_DOC, "en".toUpperCase(), DEFAULT_VERSION)) : new FileInputStream(new File(context.getCacheDir() + DOWNLOAD_LANG_PATH, String.format(LANG_FILE_FORMATER, LAN_TYPE_DOC, fileLan.toUpperCase(), getLangFileVersion(context, fileLan, LAN_TYPE_DOC))))));
        } catch (Throwable unused) {
        }
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        try {
            jSONObject2 = jSONObject.getJSONObject("docField");
        } catch (Throwable unused2) {
        }
        Map<String, Object> map = customLanConfigMap;
        if (map != null && map.get(DOC_PREFIX + "identifyResultInfo") != null && (customLanConfigMap.get(DOC_PREFIX + "identifyResultInfo") instanceof JSONObject)) {
            for (Map.Entry<String, Object> entry : ((JSONObject) customLanConfigMap.get(DOC_PREFIX + "identifyResultInfo")).entrySet()) {
                try {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                } catch (Throwable unused3) {
                }
            }
        }
        try {
            jSONObject.put("docField", jSONObject2);
        } catch (Throwable unused4) {
        }
        return jSONObject;
    }

    public static String getProtocolVersion(String str) {
        Coll coll;
        Coll coll2;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig != null && (coll2 = androidClientConfig.getColl()) != null) {
            String str2 = coll2.multiLangVer;
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        AndroidDocConfig docConfig = ToygerConfig.getInstance().getDocConfig();
        return (docConfig == null || (coll = docConfig.getColl()) == null) ? "" : coll.multiLangVer;
    }

    private static List<String> getSupportTypes(Context context) {
        if (supportTypes == null) {
            synchronized (MultiLangUtils.class) {
                if (supportTypes == null) {
                    supportTypes = Arrays.asList(ResourceUtil.getStringArray(context, R.array.type_list));
                }
            }
        }
        return supportTypes;
    }

    public static String getUrlLan(Context context) throws IOException {
        List<String> supportTypes2 = getSupportTypes(context);
        if (supportTypes2 != null && supportTypes2.size() == 3 && lanMap == null) {
            setLanMap(context);
        }
        String systemLanguageWithoutRegion = fileLan;
        if (MobileUtil.getSystemLanguageWithoutRegion().equals(systemLanguageWithoutRegion)) {
            return MobileUtil.getLanguage(ToygerConfig.getInstance().getContext());
        }
        if (systemLanguageWithoutRegion.equals("en")) {
            systemLanguageWithoutRegion = MobileUtil.getSystemLanguageWithoutRegion();
        }
        return splitLan(systemLanguageWithoutRegion);
    }

    private static String getVersionFromFileName(String str) {
        try {
            return str.substring(0, str.lastIndexOf(".")).substring(str.lastIndexOf("_") + 1);
        } catch (StringIndexOutOfBoundsException e) {
            RecordService.getInstance().recordEvent(4, "MultiLanException", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(e));
            return "";
        }
    }

    private static boolean hasLocalLangFile(Context context, String str, String str2, String str3) {
        File[] fileArrListFiles;
        if (context == null) {
            return false;
        }
        if (!StringUtil.isNullorEmpty(str) && !DEFAULT_VERSION.equals(str)) {
            return new File(context.getCacheDir() + DOWNLOAD_LANG_PATH, String.format(LANG_FILE_FORMATER, str3, str2.toUpperCase(), str)).exists();
        }
        File file = new File(context.getCacheDir() + DOWNLOAD_LANG_PATH);
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (getLangFromFileName(file2.getName(), str3).equals(str2.toUpperCase())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean needChinese() {
        String lowerCase = MobileUtil.getSystemLanguageWithoutRegion().toLowerCase(Locale.ENGLISH);
        return appLanguage.startsWith("zh") || (TextUtils.isEmpty(appLanguage) && lowerCase.startsWith("zh")) || (TextUtils.isEmpty(appLanguage) && TextUtils.isEmpty(lowerCase));
    }

    public static boolean needSimpleChinese() {
        String lowerCase = MobileUtil.getSystemLanguageWithoutRegion().toLowerCase(Locale.ENGLISH);
        return IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH.equals(appLanguage) || (TextUtils.isEmpty(appLanguage) && ("zh-cn".equals(lowerCase) || "zh-hans".equals(lowerCase))) || (TextUtils.isEmpty(appLanguage) && TextUtils.isEmpty(lowerCase));
    }

    public static void preload(Context context) {
        String customerLan = ToygerConfig.getInstance().getCustomerLan();
        Iterator<String> it = getSupportTypes(context).iterator();
        while (it.hasNext()) {
            preload(context, customerLan, it.next());
        }
    }

    public static void resetLanMap() {
        if (ZimActivityLifeCircle.getInstance().hasVerifyActivity()) {
            return;
        }
        lanMap = null;
        sLanguageResources = null;
        customLanConfigMap = null;
        sLanguageDefault = false;
        appLanguage = "";
    }

    public static void setCustomLanConfigMap(JSONObject jSONObject) {
        customLanConfigMap = new HashMap();
        if (jSONObject != null) {
            for (String str : jSONObject.keySet()) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                if (jSONObject2 != null) {
                    if ("guideConfig".equals(str)) {
                        ToygerConfig.getInstance().setJsonCustomGuideConfig(jSONObject2);
                        for (String str2 : jSONObject2.keySet()) {
                            customLanConfigMap.put(GUIDE_PREFIX + str2, jSONObject2.get(str2));
                        }
                    } else if ("faceConfig".equals(str)) {
                        for (String str3 : jSONObject2.keySet()) {
                            customLanConfigMap.put(FACE_PREFIX + str3, jSONObject2.get(str3));
                        }
                    } else if ("docConfig".equals(str)) {
                        for (String str4 : jSONObject2.keySet()) {
                            customLanConfigMap.put(DOC_PREFIX + str4, jSONObject2.get(str4));
                        }
                    } else if ("nfcConfig".equals(str)) {
                        for (String str5 : jSONObject2.keySet()) {
                            customLanConfigMap.put(NFC_PREFIX + str5, jSONObject2.get(str5));
                        }
                    }
                }
            }
        }
    }

    private static JSONObject setLanMap(Context context) throws IOException {
        boolean z;
        if (lanMap == null) {
            synchronized (MultiLangUtils.class) {
                if (lanMap == null) {
                    lanMap = new HashMap();
                }
            }
        }
        String customerLan = ToygerConfig.getInstance().getCustomerLan();
        Iterator<String> it = getSupportTypes(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = true;
                break;
            }
            String next = it.next();
            String langFileVersion = getLangFileVersion(context, customerLan, next);
            if (StringUtil.isNullorEmpty(langFileVersion)) {
                customerLan = "en";
                langFileVersion = getLangFileVersion(context, "en", next);
            }
            if (StringUtil.isNullorEmpty(langFileVersion)) {
                z = false;
                break;
            }
        }
        JSONObject jSONObject = new JSONObject();
        if (!z || context == null) {
            fileLan = "en";
        } else {
            for (String str : getSupportTypes(context)) {
                try {
                    jSONObject = fileToJSON(new File(context.getCacheDir() + DOWNLOAD_LANG_PATH, String.format(LANG_FILE_FORMATER, str, customerLan.toUpperCase(), getLangFileVersion(context, customerLan, str))));
                    fileJSONToMap(jSONObject, str);
                } catch (JSONException unused) {
                }
            }
            fileLan = customerLan;
        }
        return jSONObject;
    }

    public static String splitLan(String str) {
        String[] strArrSplit = str.split("-");
        return strArrSplit.length == 2 ? ("TW".equals(strArrSplit[1]) || "HK".equals(strArrSplit[1])) ? strArrSplit[1].toUpperCase() : strArrSplit[0] : str;
    }

    public static void versionCheckAndDownload(Context context) {
        String customerLan = ToygerConfig.getInstance().getCustomerLan();
        Iterator<String> it = getSupportTypes(context).iterator();
        while (it.hasNext()) {
            versionCheckAndDownload(context, customerLan, it.next());
        }
    }

    public static String getDocLanguageValue(Context context, String str, int i) {
        return getCustomValue(context, DOC_PREFIX + str, i);
    }

    public static String getLanguageValue(Context context, String str, int i) throws IOException {
        if (!TextUtils.isEmpty(str)) {
            if (lanMap == null) {
                setLanMap(context);
            }
            Map<String, Object> map = lanMap;
            if (map != null && map.containsKey(str)) {
                try {
                    return lanMap.get(str).toString();
                } catch (JSONException unused) {
                }
            }
        }
        if (i == -1) {
            return "";
        }
        if (!sLanguageDefault && sLanguageResources == null) {
            String customerLan = ToygerConfig.getInstance().getCustomerLan();
            if (customerLan == null || customerLan.equals(MobileUtil.getSystemLanguageWithoutRegion())) {
                sLanguageDefault = true;
            } else {
                sLanguageResources = MobileUtil.createLocalizedResource(context, ToygerConfig.getInstance().getCustomerLan());
            }
        }
        if (sLanguageDefault) {
            return ResourceUtil.getString(context, i);
        }
        Resources resources = sLanguageResources;
        return resources == null ? "" : resources.getString(i);
    }

    private static void preload(Context context, String str, String str2) {
        if (LocalPreferencesUtil.getBoolean(String.format(LANG_UPDATE_KEY_FORMATER, str2, str), false) || !hasLocalLangFile(context, null, str, str2)) {
            downloadLang(context, DEFAULT_VERSION, str, str2);
        }
        if (hasLocalLangFile(context, null, "en", str2)) {
            return;
        }
        downloadLang(context, DEFAULT_VERSION, "en", str2);
    }

    public static void versionCheckAndDownload(Context context, String str, String str2) {
        String protocolVersion = getProtocolVersion(str2);
        downloadLang(context, protocolVersion, str, str2);
        if ("en".equals(str)) {
            return;
        }
        downloadLang(context, protocolVersion, "en", str2);
    }
}
