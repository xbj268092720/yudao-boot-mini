package io.rong.push.pushconfig;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.EncryptUtil;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.SignatureUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.push.PushErrorCode;
import io.rong.push.PushEventListener;
import io.rong.push.PushType;
import io.rong.push.RongPushClient;
import io.rong.push.TokenBean;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.core.PushNaviClient;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushRequestManager {
    private static final String TAG = "PushRequestClient";
    private static final String UP_TOKEN_SERVER_PATH = "setandroidpushtoken.json";
    private Context mContext;
    private PushConfig mPushConfig;
    private PushNaviClient pushNaviClient;
    private Random random = new Random();

    public interface IGetServerInfoCallback {
        void onError(PushErrorCode code);

        void onSuccess();
    }

    public interface ISetPushTokenResultCallback {
        void onError(PushErrorCode code, String errorInfo);

        void onFail(PushType pushType, PushErrorCode code);

        void onSuccess(PushType pushType, String pushToken, String message, Map<String, String> failMap);
    }

    public PushRequestManager(Context context, PushConfig pushConfig) {
        this.mContext = context;
        this.mPushConfig = pushConfig;
        if (this.pushNaviClient == null) {
            PushNaviClient pushNaviClient = new PushNaviClient(context);
            this.pushNaviClient = pushNaviClient;
            pushNaviClient.setPushNaviUrl(pushConfig.getPushDomain());
        }
    }

    public void reportToken(final List<TokenBean> tokenList, final String area, final ISetPushTokenResultCallback callback, final long configId) {
        if (!PushCacheHelper.getInstance().isCacheValid(this.mContext, this.mPushConfig.getAppKey())) {
            getPushServerInfo(new IGetServerInfoCallback() { // from class: io.rong.push.pushconfig.PushRequestManager.1
                @Override // io.rong.push.pushconfig.PushRequestManager.IGetServerInfoCallback
                public void onSuccess() throws Throwable {
                    RLog.i(PushRequestManager.TAG, "get token server info success !");
                    PushRequestManager.this.prepareTokenReport(tokenList, area, callback, configId);
                }

                @Override // io.rong.push.pushconfig.PushRequestManager.IGetServerInfoCallback
                public void onError(PushErrorCode code) {
                    RLog.e(PushRequestManager.TAG, "error when config push. Will reConfig when network changed!");
                }
            }, configId);
        } else {
            prepareTokenReport(tokenList, area, callback, configId);
        }
    }

    public void getPushServerInfo(final IGetServerInfoCallback callback, final long configId) {
        this.pushNaviClient.getPushServerInfo(this.mContext, this.mPushConfig.getAppKey(), false, new PushNaviObserver() { // from class: io.rong.push.pushconfig.PushRequestManager.2
            @Override // io.rong.push.pushconfig.PushNaviObserver
            public void onSuccess(ArrayList<String> addressList) {
                FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_GET_NAVI_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(configId)).add("code", 0));
                callback.onSuccess();
            }

            @Override // io.rong.push.pushconfig.PushNaviObserver
            public void onError(PushErrorCode errorCode, String errorInfo) {
                FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_GET_NAVI_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(configId)).add("code", Integer.valueOf(errorCode.getCode())).add("info", errorInfo));
                callback.onError(errorCode);
            }
        }, configId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareTokenReport(List<TokenBean> tokenList, final String area, final ISetPushTokenResultCallback callback, final long configId) throws Throwable {
        uploadToken(this.mContext, tokenList, area, callback, configId);
    }

    private void uploadToken(final Context context, List<TokenBean> tokenList, String area, final ISetPushTokenResultCallback callback, long configId) throws Throwable {
        setAndroidPushToken(context, tokenList, area, this.mPushConfig, new ISetPushTokenResultCallback() { // from class: io.rong.push.pushconfig.PushRequestManager.3
            @Override // io.rong.push.pushconfig.PushRequestManager.ISetPushTokenResultCallback
            public void onSuccess(PushType pushType, String pushToken, String message, Map<String, String> failMap) {
                ISetPushTokenResultCallback iSetPushTokenResultCallback = callback;
                if (iSetPushTokenResultCallback != null) {
                    iSetPushTokenResultCallback.onSuccess(pushType, pushToken, message, failMap);
                }
                PushEventListener pushEventListener = RongPushClient.getPushEventListener();
                if (pushEventListener != null) {
                    pushEventListener.onTokenReportResult(null, 200, pushType, pushToken, message, failMap);
                }
            }

            @Override // io.rong.push.pushconfig.PushRequestManager.ISetPushTokenResultCallback
            public void onError(PushErrorCode code, String errorInfo) {
                RLog.e(PushRequestManager.TAG, "setToken.onFailure.");
                ISetPushTokenResultCallback iSetPushTokenResultCallback = callback;
                if (iSetPushTokenResultCallback != null) {
                    iSetPushTokenResultCallback.onError(code, errorInfo);
                }
                PushEventListener pushEventListener = RongPushClient.getPushEventListener();
                if (pushEventListener != null) {
                    pushEventListener.onTokenReportResult(null, 200, null, null, errorInfo);
                }
            }

            @Override // io.rong.push.pushconfig.PushRequestManager.ISetPushTokenResultCallback
            public void onFail(PushType pushType, PushErrorCode code) {
                RLog.e(PushRequestManager.TAG, "setToken.onFailure.");
                ISetPushTokenResultCallback iSetPushTokenResultCallback = callback;
                if (iSetPushTokenResultCallback != null) {
                    iSetPushTokenResultCallback.onFail(pushType, code);
                }
                PushEventListener pushEventListener = RongPushClient.getPushEventListener();
                if (pushEventListener != null) {
                    pushEventListener.onTokenReportResult(null, 200, null, null, null);
                }
            }
        }, configId);
    }

    private void setAndroidPushToken(Context context, List<TokenBean> tokenList, String area, PushConfig pushConfig, ISetPushTokenResultCallback resultCallback, long configId) throws Throwable {
        Throwable th;
        IOException iOException;
        String tokenServer = PushCacheHelper.getInstance().getTokenServer(context);
        if (TextUtils.isEmpty(tokenServer)) {
            RLog.i(TAG, "tokenServer is null");
            resultCallback.onError(PushErrorCode.TOKEN_REPORT_SERVER_IS_NULL, PushErrorCode.TOKEN_REPORT_SERVER_IS_NULL.getMsg());
            return;
        }
        String registerType = PushCacheHelper.getInstance().getRegisterType(context);
        FwLog.LogInfo logInfoAdd = FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(configId)).add(PushConst.PUSH_TYPE, registerType).add("tokenServer", tokenServer);
        for (TokenBean tokenBean : tokenList) {
            logInfoAdd.add(tokenBean.getType().getName(), tokenBean.getToken());
        }
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REPORT_TOKEN_T, logInfoAdd);
        JsonObject jsonObjectBuildRequestParams = buildRequestParams(context, tokenList, area, pushConfig.getAppKey(), registerType);
        String serverAddress = NetUtils.formatServerAddress(tokenServer, UP_TOKEN_SERVER_PATH);
        HttpURLConnection httpURLConnectionCreateConnection = createConnection(context, jsonObjectBuildRequestParams, serverAddress, pushConfig, resultCallback);
        if (httpURLConnectionCreateConnection == null) {
            RLog.i(TAG, "HttpURLConnection is null");
            return;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                RLog.i(TAG, "setAndroidPushToken url : " + serverAddress);
                httpURLConnectionCreateConnection.connect();
                int responseCode = httpURLConnectionCreateConnection.getResponseCode();
                RLog.d(TAG, "setAndroidPushToken responseCode: " + responseCode);
                if (responseCode == 200) {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnectionCreateConnection.getInputStream());
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
                        while (true) {
                            int i = bufferedInputStream2.read();
                            if (i == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(i);
                            }
                        }
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString("UTF-8"));
                        int iOptInt = jSONObject.optInt("code");
                        String strOptString = jSONObject.optString("msg");
                        PushType type = PushType.getType(jSONObject.optString(PushConst.PUSH_TYPE));
                        HashMap map = new HashMap();
                        if (jSONObject.has("failType")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("failType");
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                map.put(next, jSONObject2.getString(next));
                            }
                        }
                        RLog.e(TAG, "setAndroidPushToken response body:code=" + iOptInt + " ;msg=" + strOptString + " ;pushType=" + type);
                        if (iOptInt == 200) {
                            resultCallback.onSuccess(type, PushConfigCenter.getToken(tokenList, type), strOptString, map);
                        } else if (iOptInt == 10000) {
                            resultCallback.onFail(type, PushErrorCode.NOT_REGISTER_IN_ADMIN);
                        } else if (iOptInt == 10001) {
                            resultCallback.onFail(type, PushErrorCode.PARAMETER_ERROR);
                        } else {
                            resultCallback.onFail(type, PushErrorCode.UNKNOWN);
                        }
                        bufferedInputStream = bufferedInputStream2;
                    } catch (Exception e) {
                        e = e;
                        bufferedInputStream = bufferedInputStream2;
                        resultCallback.onError(PushErrorCode.CONNECT_EXCEPTION, e.getMessage());
                        RLog.e(TAG, "Exception when set push token.Retry again.");
                        RLog.e(TAG, e.toString());
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e2) {
                                iOException = e2;
                                RLog.e(TAG, "Exception when call responseStream.close()!");
                                RLog.e(TAG, iOException.toString());
                                httpURLConnectionCreateConnection.disconnect();
                            }
                        }
                        httpURLConnectionCreateConnection.disconnect();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e3) {
                                RLog.e(TAG, "Exception when call responseStream.close()!");
                                RLog.e(TAG, e3.toString());
                            }
                        }
                        httpURLConnectionCreateConnection.disconnect();
                        throw th;
                    }
                } else {
                    resultCallback.onError(PushErrorCode.CONNECT_EXCEPTION, String.valueOf(responseCode));
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e4) {
                        iOException = e4;
                        RLog.e(TAG, "Exception when call responseStream.close()!");
                        RLog.e(TAG, iOException.toString());
                        httpURLConnectionCreateConnection.disconnect();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e5) {
            e = e5;
        }
        httpURLConnectionCreateConnection.disconnect();
    }

    private JsonObject buildRequestParams(Context context, List<TokenBean> tokenList, String area, String appKey, String pushTypeParam) {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        String token = null;
        String token2 = null;
        for (TokenBean tokenBean : tokenList) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("type", tokenBean.getType().getName());
            jsonObject2.addProperty("token", tokenBean.getToken());
            jsonArray.add(jsonObject2);
            if (token == null && (!PushType.RONG.equals(tokenBean.getType()) || !PushType.GOOGLE_FCM.equals(tokenBean.getType()))) {
                token = tokenBean.getToken();
            }
            if (token2 == null && PushType.GOOGLE_FCM.equals(tokenBean.getType())) {
                token2 = tokenBean.getToken();
            }
        }
        jsonObject.add("tokenList", jsonArray);
        jsonObject.addProperty("deviceId", DeviceUtils.getDeviceId(context));
        if (TextUtils.isEmpty(token)) {
            token = "";
        }
        jsonObject.addProperty("token", token);
        if (TextUtils.isEmpty(token2)) {
            token2 = "";
        }
        jsonObject.addProperty("fcmToken", token2);
        jsonObject.addProperty("packageName", context.getPackageName().replace("-", "_"));
        jsonObject.addProperty(PushConst.PUSH_TYPE, pushTypeParam);
        jsonObject.addProperty("osVersion", Build.MANUFACTURER + "_" + Build.MODEL);
        jsonObject.addProperty(SSEManager.SDK_VERSION, RongCoreClient.getVersion());
        jsonObject.addProperty(DynamicModel.KEY_DYNAMIC_OS, DeviceUtils.getDeviceManufacturer());
        if (!TextUtils.isEmpty(area)) {
            jsonObject.addProperty("areaCode", area);
        }
        return jsonObject;
    }

    private HttpURLConnection createConnection(Context context, JsonObject bodyMap, String upPushTokenServer, PushConfig pushConfig, ISetPushTokenResultCallback resultCallback) throws IOException {
        HttpURLConnection httpURLConnectionCreateURLConnection;
        try {
            httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(upPushTokenServer);
            try {
                httpURLConnectionCreateURLConnection.setConnectTimeout(5000);
                httpURLConnectionCreateURLConnection.setReadTimeout(5000);
                httpURLConnectionCreateURLConnection.setUseCaches(false);
                httpURLConnectionCreateURLConnection.setDoInput(true);
                httpURLConnectionCreateURLConnection.setDoOutput(true);
                httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                Map<String, String> mapCreateHeader = createHeader(pushConfig);
                for (Map.Entry<String, String> entry : mapCreateHeader.entrySet()) {
                    httpURLConnectionCreateURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                String strEncrypt = EncryptUtil.getInstance(context).encrypt(createSecretkey(pushConfig.getAppKey(), mapCreateHeader.get(RtspHeaders.TIMESTAMP)), bodyMap.toString());
                httpURLConnectionCreateURLConnection.setRequestProperty("Content-Length", "" + strEncrypt.length());
                httpURLConnectionCreateURLConnection.setRequestProperty("Content-Type", "application/json");
                OutputStream outputStream = httpURLConnectionCreateURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                bufferedWriter.write(strEncrypt);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
            } catch (Exception e) {
                e = e;
                RLog.e(TAG, "Exception when set push token.Retry again.");
                resultCallback.onError(PushErrorCode.CONNECT_EXCEPTION, e.getMessage());
                RLog.e(TAG, e.toString());
                return httpURLConnectionCreateURLConnection;
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnectionCreateURLConnection = null;
        }
        return httpURLConnectionCreateURLConnection;
    }

    private String getTokenToFinalPushType(JsonObject bodyMap, PushType finalPushType) {
        if (finalPushType == PushType.RONG) {
            return null;
        }
        return bodyMap.get(finalPushType.getName()).getAsString();
    }

    private Map<String, String> createHeader(PushConfig pushConfig) throws NoSuchAlgorithmException {
        HashMap map = new HashMap(4);
        String string = Integer.toString(this.random.nextInt(10000));
        String string2 = Long.toString(System.currentTimeMillis());
        String strHexSHA1 = SignatureUtils.hexSHA1(new StringBuffer(pushConfig.getAppKey()).reverse().toString() + string + string2);
        map.put(SSEManager.APP_KEY, pushConfig.getAppKey());
        map.put("Nonce", string);
        map.put(RtspHeaders.TIMESTAMP, string2);
        map.put(RequestParameters.SIGNATURE, strHexSHA1);
        return map;
    }

    private String createSecretkey(String appKey, String timestamp) {
        StringBuilder sb = new StringBuilder();
        sb.append(appKey.substring(0, 8)).append(timestamp.substring(timestamp.length() - 8));
        return sb.toString();
    }
}
