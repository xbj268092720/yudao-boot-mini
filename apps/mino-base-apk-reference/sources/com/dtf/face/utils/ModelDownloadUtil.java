package com.dtf.face.utils;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import baseverify.e;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.sdk.m.k0.c;
import com.dtf.face.ToygerConfig;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.thread.ThreadControl;
import faceverify.a0;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class ModelDownloadUtil {
    private static final String ALI_FACE_MODEL_URL = "https://tianshu.alicdn.com/7504f3f0-aca8-4636-b486-e396559d3efb.png";
    private static final String ALI_QUALITY_MODEL_URL = "https://tianshu.alicdn.com/64ce83c2-97db-4024-9af3-ef6ffee08f52.png";
    private static final String ANT_FACE_MODEL_URL = "https://gw.alipayobjects.com/render/p/yuyan_npm/@alipay_dtfconfig/1.0.1/lib/toyger.face.android.wasm";
    private static final String ANT_QUALITY_MODEL_URL = "https://gw.alipayobjects.com/render/p/yuyan_npm/@alipay_dtfconfig/1.0.2/lib/toyger.quality.android.wasm";
    public static final String FACE_HIGH_MODEL_SPLIT = "_high";
    public static final String FACE_MODEL_MD5 = "fd4ddd72c85fd5fe2913be520df32ed0";
    private static final String OSS_FACE_MODEL_URL = "https://cn-shanghai-aliyun-cloudauth.oss-cn-shanghai.aliyuncs.com/model/toyger.face.dat";
    private static final String OSS_QUALITY_MODEL_URL = "https://cn-shanghai-aliyun-cloudauth.oss-cn-shanghai.aliyuncs.com/model/toyger.quality.2.2.7.android.dat";
    public static final String QUALITY_MODEL_MD5 = "e047462a83518c799c4082850d19c250";
    public static final String TYPE_FACE = "FACE";
    public static final String TYPE_QUALITY = "QUALITY";
    public static final String TYPE_RAW = "RAW";
    private static Map<String, CopyOnWriteArrayList<APICallback<String>>> downLoadCallBack = new ConcurrentHashMap();

    public static File chooseQualityFaceModel(Context context) {
        return chooseValidLocalModel(context, QUALITY_MODEL_MD5, false);
    }

    public static File chooseValidFaceModel(Context context) {
        return chooseValidLocalModel(context, FACE_MODEL_MD5, false);
    }

    public static File chooseValidHighFaceModel(Context context) {
        return chooseValidLocalModel(context, null, true);
    }

    public static File chooseValidLocalModel(Context context, String str, boolean z) {
        File[] fileArrListFiles;
        String localStoreDir = getLocalStoreDir(context);
        if (!TextUtils.isEmpty(localStoreDir) && ((str != null || z) && (fileArrListFiles = new File(localStoreDir).listFiles()) != null && fileArrListFiles.length > 0)) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                File file = fileArrListFiles[i];
                if ((!z || file.getName().endsWith(FACE_HIGH_MODEL_SPLIT)) && (TextUtils.isEmpty(str) || str.equals(MiscUtil.getFileMd5(file.getAbsolutePath())))) {
                    return file;
                }
            }
        }
        return null;
    }

    public static void cleanHighModel(Context context) {
        String localStoreDir = getLocalStoreDir(context);
        if (TextUtils.isEmpty(localStoreDir)) {
            return;
        }
        FileUtil.deleteDirChild(new File(localStoreDir), null, FACE_HIGH_MODEL_SPLIT);
    }

    public static void cleanLocalModel(Context context) {
        RecordService.getInstance().recordEvent(4, "modelDownload", "status", "clean");
        LocalPreferencesUtil.putString("faceModelURL", null);
        String localStoreDir = getLocalStoreDir(context);
        if (TextUtils.isEmpty(localStoreDir)) {
            return;
        }
        List<String> listDeleteDirChildren = FileUtil.deleteDirChildren(localStoreDir);
        if (listDeleteDirChildren.size() > 0) {
            RecordService.getInstance().recordEvent(2, "modelDownload", "deleteFailList", Arrays.toString(listDeleteDirChildren.toArray()));
        }
    }

    public static void cleanModel(Context context, String str) {
        String localStoreDir = getLocalStoreDir(context);
        if (TextUtils.isEmpty(localStoreDir)) {
            return;
        }
        FileUtil.deleteDirChild(new File(localStoreDir), str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void downLoadFailed(String str, String str2, String str3, String str4) {
        CopyOnWriteArrayList<APICallback<String>> copyOnWriteArrayListRemove;
        if (str == null) {
            RecordService.getInstance().recordEvent(2, "modelDownload", "msg", "type is null");
            return;
        }
        synchronized (ModelDownloadUtil.class) {
            copyOnWriteArrayListRemove = downLoadCallBack.remove(str);
        }
        if (copyOnWriteArrayListRemove != null) {
            Iterator<APICallback<String>> it = copyOnWriteArrayListRemove.iterator();
            while (it.hasNext()) {
                it.next().onError(str2, str3, str4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void downLoadSuccess(String str) {
        CopyOnWriteArrayList<APICallback<String>> copyOnWriteArrayListRemove;
        if (str == null) {
            return;
        }
        synchronized (ModelDownloadUtil.class) {
            copyOnWriteArrayListRemove = downLoadCallBack.remove(str);
        }
        if (copyOnWriteArrayListRemove != null) {
            Iterator<APICallback<String>> it = copyOnWriteArrayListRemove.iterator();
            while (it.hasNext()) {
                it.next().onSuccess(c.p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void downloadModel(Context context, String str, boolean z, Map<String, Object> map, APICallback<String> aPICallback) {
        char c = 0;
        if (str != null) {
            if ("FACE".equals(str) || TYPE_RAW.equals(str) || TYPE_QUALITY.equals(str)) {
                if (downLoadCallBack.get(str) != null) {
                    if (aPICallback != null) {
                        downLoadCallBack.get(str).add(aPICallback);
                    }
                    return;
                }
                CopyOnWriteArrayList<APICallback<String>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                if (aPICallback != null) {
                    copyOnWriteArrayList.add(aPICallback);
                }
                downLoadCallBack.put(str, copyOnWriteArrayList);
                int iHashCode = str.hashCode();
                if (iHashCode != 80904) {
                    if (iHashCode != 2149981) {
                        c = (iHashCode == 1369197791 && str.equals(TYPE_QUALITY)) ? (char) 2 : (char) 65535;
                    } else if (str.equals("FACE")) {
                        c = 1;
                    }
                } else if (!str.equals(TYPE_RAW)) {
                }
                if (c != 0) {
                    if (c == 1) {
                        List list = map != null ? (List) map.get(FACE_MODEL_MD5) : null;
                        ArrayList arrayList = new ArrayList();
                        if ("FACE".equals(str)) {
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            arrayList.add(ANT_FACE_MODEL_URL);
                            arrayList.add(ALI_FACE_MODEL_URL);
                            arrayList.add(OSS_FACE_MODEL_URL);
                        }
                        new e(FACE_MODEL_MD5, null).a(context, arrayList, z, new APICallback<String>() { // from class: com.dtf.face.utils.ModelDownloadUtil.2
                            @Override // com.dtf.face.network.APICallback
                            public void onError(String str2, String str3, String str4) {
                                ModelDownloadUtil.downLoadFailed("FACE", str2, str3, str4);
                            }

                            @Override // com.dtf.face.network.APICallback
                            public void onSuccess(String str2) {
                                ModelDownloadUtil.downLoadSuccess("FACE");
                            }
                        });
                    } else if (c != 2) {
                    }
                    return;
                }
                new e(map != null ? (String) map.get(Constant.IN_KEY_FACE_MD5) : null, map != null ? (String) map.get("fileName") : null).a(context, map != null ? (List) map.get("urls") : null, z, new APICallback<String>() { // from class: com.dtf.face.utils.ModelDownloadUtil.3
                    @Override // com.dtf.face.network.APICallback
                    public void onError(String str2, String str3, String str4) {
                        ModelDownloadUtil.downLoadFailed(ModelDownloadUtil.TYPE_RAW, str2, str3, str4);
                    }

                    @Override // com.dtf.face.network.APICallback
                    public void onSuccess(String str2) {
                        ModelDownloadUtil.downLoadSuccess(ModelDownloadUtil.TYPE_RAW);
                    }
                });
                ArrayList arrayList2 = new ArrayList();
                List list2 = map != null ? (List) map.get(QUALITY_MODEL_MD5) : null;
                if (TYPE_QUALITY.equals(str)) {
                    if (list2 != null) {
                        arrayList2.addAll(list2);
                    }
                    arrayList2.add(ANT_QUALITY_MODEL_URL);
                    arrayList2.add(ALI_QUALITY_MODEL_URL);
                    arrayList2.add(OSS_QUALITY_MODEL_URL);
                }
                new e(QUALITY_MODEL_MD5, null).a(context, arrayList2, z, new APICallback<String>() { // from class: com.dtf.face.utils.ModelDownloadUtil.4
                    @Override // com.dtf.face.network.APICallback
                    public void onError(String str2, String str3, String str4) {
                        ModelDownloadUtil.downLoadFailed(ModelDownloadUtil.TYPE_QUALITY, str2, str3, str4);
                    }

                    @Override // com.dtf.face.network.APICallback
                    public void onSuccess(String str2) {
                        ModelDownloadUtil.downLoadSuccess(ModelDownloadUtil.TYPE_QUALITY);
                    }
                });
                return;
            }
        }
        RecordService recordService = RecordService.getInstance();
        String[] strArr = new String[2];
        strArr[0] = "type";
        if (str == null) {
            str = "NULL";
        }
        strArr[1] = str;
        recordService.recordEvent(2, "modelDownload", strArr);
    }

    private static void downloadModelAsync(final Context context, final String str, final boolean z, final Map<String, Object> map, final APICallback<String> aPICallback) {
        ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.utils.ModelDownloadUtil.1
            @Override // java.lang.Runnable
            public void run() {
                ModelDownloadUtil.downloadModel(context, str, z, map, aPICallback);
            }
        });
    }

    public static String getLocalStoreDir(Context context) {
        String filePath;
        if (context == null || (filePath = FileUtil.getFilePath(context)) == null) {
            return null;
        }
        StringBuilder sbAppend = new StringBuilder().append(filePath);
        String str = File.separator;
        String string = sbAppend.append(str).append(FileUtil.FILE_TAG).append(str).append("model").toString();
        FileUtil.mkDir(new File(string));
        return string;
    }

    public static boolean hasAssetFaceModel(Context context) {
        return hasAssetModel(context, a0.ASSET_FACE);
    }

    private static boolean hasAssetModel(Context context, String str) {
        boolean z = false;
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str);
            if (assetFileDescriptorOpenFd == null) {
                return false;
            }
            z = true;
            assetFileDescriptorOpenFd.close();
            return true;
        } catch (Throwable unused) {
            return z;
        }
    }

    public static boolean hasAssetQualityModel(Context context) {
        return hasAssetModel(context, a0.ASSET_QUALITY);
    }

    public static boolean hasLocalFaceModel(Context context) {
        return chooseValidFaceModel(context) != null;
    }

    public static boolean hasLocalQualityModel(Context context) {
        return chooseQualityFaceModel(context) != null;
    }

    public static void checkAndDownloadModelAsync(final Context context, final List<String> list, final List<String> list2, final boolean z, final APICallback<String> aPICallback) {
        JSONObject jSONObject;
        final String[] strArr = new String[1];
        APICallback<String> aPICallback2 = new APICallback<String>() { // from class: com.dtf.face.utils.ModelDownloadUtil.5
            @Override // com.dtf.face.network.APICallback
            public void onError(String str, String str2, String str3) {
                if (aPICallback != null) {
                    if (ModelDownloadUtil.TYPE_RAW.equals(strArr[0])) {
                        aPICallback.onSuccess(c.p);
                    } else {
                        aPICallback.onError(str, str2, str3);
                    }
                }
            }

            @Override // com.dtf.face.network.APICallback
            public void onSuccess(String str) {
                if (!ModelDownloadUtil.TYPE_RAW.equals(strArr[0])) {
                    ModelDownloadUtil.checkAndDownloadModelAsync(context, list, list2, z, aPICallback);
                    return;
                }
                APICallback aPICallback3 = aPICallback;
                if (aPICallback3 != null) {
                    aPICallback3.onSuccess(str);
                }
            }
        };
        if ((hasAssetFaceModel(context) || hasLocalFaceModel(context)) ? false : true) {
            strArr[0] = "FACE";
            HashMap map = new HashMap();
            if (list != null && list.size() > 0) {
                map.put(FACE_MODEL_MD5, list);
            }
            downloadModelAsync(context, "FACE", z, map, aPICallback2);
            return;
        }
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if ((((androidClientConfig == null || !androidClientConfig.enableQualityConfig()) && !z) || hasAssetQualityModel(context) || hasLocalQualityModel(context)) ? false : true) {
            strArr[0] = QUALITY_MODEL_MD5;
            HashMap map2 = new HashMap();
            if (list2 != null && list2.size() > 0) {
                map2.put(QUALITY_MODEL_MD5, list2);
            }
            downloadModelAsync(context, TYPE_QUALITY, z, map2, aPICallback2);
            return;
        }
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null || !jSONObject.containsKey("LV_FACE_MODEL")) {
            strArr[0] = TYPE_RAW;
            aPICallback2.onSuccess(c.p);
            return;
        }
        strArr[0] = TYPE_RAW;
        JSONObject jSONObject2 = androidClientConfig.clientExtParams.getJSONObject("LV_FACE_MODEL");
        try {
            if (jSONObject2.getBooleanValue("disable")) {
                cleanHighModel(context);
                aPICallback2.onSuccess(c.p);
                return;
            }
            JSONArray jSONArray = jSONObject2.getJSONArray("urls");
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = jSONArray.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            String string = jSONObject2.getString(Constant.IN_KEY_FACE_MD5);
            HashMap map3 = new HashMap();
            map3.put("urls", arrayList);
            map3.put(Constant.IN_KEY_FACE_MD5, string);
            map3.put("fileName", string + FACE_HIGH_MODEL_SPLIT);
            File fileChooseValidHighFaceModel = chooseValidHighFaceModel(context);
            if (fileChooseValidHighFaceModel != null) {
                if (string.equals(MiscUtil.getFileMd5(fileChooseValidHighFaceModel.getAbsolutePath()))) {
                    aPICallback2.onSuccess(c.p);
                    return;
                }
                cleanHighModel(context);
            }
            downloadModelAsync(context, TYPE_RAW, z, map3, aPICallback2);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            aPICallback2.onSuccess(c.p);
        }
    }
}
