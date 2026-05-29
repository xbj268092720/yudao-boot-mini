package io.rong.imlib.cloudcontroller;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.dtf.face.config.IConstValues;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ConnectionService;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.thread.DownloadThreadPool;
import io.rong.imlib.thread.IAction;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
final class CloudUpdater {
    private static final String PATH = "v1/config";
    private static final String TAG = "CloudUpdater";
    private final AtomicBoolean fetching = new AtomicBoolean(false);
    private CloudUpdaterListener mListener;

    private String testGetConf() {
        return "{\n\t\"code\": 200,\n\t\"data\": {\n\t\t\"timestamp\": 1685588802149,\n\t\t\"cc\": {\n\t\t\t\"temporary\": false,\n\t\t\t\"expire\": 7200000,\n\t\t\t\"enable\": true,\n\t\t\t\"interval\": 600000\n\t\t},\n\t\t\"uploadLog\": {\n\t\t\t\"temporary\": true,\n\t\t\t\"tasks\": [{\n\t\t\t\t\t\"objectName\": \"RC:LogCmdMsg\",\n\t\t\t\t\t\"uri\": \"logcollection.ronghub.com\\/upload\",\n\t\t\t\t\t\"logId\": \"d010a239-76a7-450b-92d9-4b1cd098df1d\",\n\t\t\t\t\t\"startTime\": 1690947322000,\n\t\t\t\t\t\"endTime\": 1690949158000,\n\t\t\t\t\t\"platform\": \"Android\",\n\t\t\t\t\t\"packageName\": \"\",\n\t\t\t\t\t\"logType\": \"NORMAL\"\n\t\t\t\t},\n\t\t\t\t{\n\t\t\t\t\t\"objectName\": \"RC:QueryUidMsg\",\n\t\t\t\t\t\"uri\": \"logcollection.ronghub.com\\/upload\",\n\t\t\t\t\t\"logId\": \"6cc9f592-a2b2-475c-b0a2-e5f441cde215\",\n\t\t\t\t\t\"startTime\": 1689840000000,\n\t\t\t\t\t\"endTime\": 1689843900000,\n\t\t\t\t\t\"conversationType\": 1,\n\t\t\t\t\t\"channelId\": \"\",\n\t\t\t\t\t\"targetId\": \"lFVuoM7Jx\"\n\t\t\t\t},\n\t\t\t\t{\n\t\t\t\t\t\"objectName\": \"RC:QueryContMsg\",\n\t\t\t\t\t\"uri\": \"logcollection.ronghub.com\\/upload\",\n\t\t\t\t\t\"logId\": \"9fd62eee-5908-4704-8b8e-392d61933654\",\n\t\t\t\t\t\"msgUids\": \"C9JF-UJN2-5VM4-K9TB\"\n\t\t\t\t}\n\t\t\t]\n\t\t}\n\t}\n}";
    }

    private String testGetDataCenterNotMatchConf() {
        return "{\"code\": 20512, \"data\": { \"targetRegion\": 1}, \"msg\":\"\"}";
    }

    private String testGetUrl() {
        return "http://cloudcontrol.rongcloud.net/v1/config";
    }

    CloudUpdater() {
    }

    void config(CloudUpdaterListener listener) {
        this.mListener = listener;
    }

    void requestAsync(String token, long timestamp) {
        requestAsyncInternal(token, timestamp);
    }

    private void requestAsyncInternal(final String token, final long timestamp) {
        String str = TAG;
        RLog.d(str, "requestAsyncInternal");
        if (isEnvInvalid()) {
            RLog.d(str, "requestAsyncInternal stop: isEnvInvalid");
        } else {
            DownloadThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudUpdater.1
                @Override // io.rong.imlib.thread.IAction
                public void action() throws Throwable {
                    if (CloudUpdater.this.fetching.get()) {
                        return;
                    }
                    CloudUpdater.this.fetching.set(true);
                    CloudUpdater.this.doRequest(token, timestamp);
                    CloudUpdater.this.fetching.set(false);
                }
            });
        }
    }

    boolean isFetching() {
        return this.fetching.get();
    }

    private boolean isEnvInvalid() {
        return TextUtils.isEmpty(CloudController.getAppKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRequest(String token, long timestamp) throws Throwable {
        InputStream bufferedInputStream;
        String url = getUrl();
        if (TextUtils.isEmpty(url)) {
            RLog.d(TAG, "doRequest stop: url is null");
            return;
        }
        InitOption.AreaCode areaCode = ConnectionService.getInstance().getUrlCenter().getAreaCode();
        logStart(token, timestamp, url, areaCode);
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnectionCreateUrlConnection = createUrlConnection(url, token, timestamp);
            try {
                if (httpURLConnectionCreateUrlConnection == null) {
                    notifyFailed(-1);
                    freeSafety(httpURLConnectionCreateUrlConnection, null);
                    return;
                }
                httpURLConnectionCreateUrlConnection.connect();
                int responseCode = httpURLConnectionCreateUrlConnection.getResponseCode();
                if (responseCode >= 200 && responseCode <= 300) {
                    InputStream inputStream = httpURLConnectionCreateUrlConnection.getInputStream();
                    String headerField = httpURLConnectionCreateUrlConnection.getHeaderField("Content-Encoding");
                    bufferedInputStream = (TextUtils.isEmpty(headerField) || !headerField.equals(BaseRequest.CONTENT_ENCODING_GZIP)) ? new BufferedInputStream(inputStream) : new GZIPInputStream(inputStream);
                    try {
                        String strTrim = new String(getByteArrayOutputStream(bufferedInputStream).toByteArray(), StandardCharsets.UTF_8).trim();
                        RLog.d(TAG, "request result " + strTrim);
                        notifySuccessIfNeed(token, timestamp, strTrim, areaCode);
                        freeSafety(httpURLConnectionCreateUrlConnection, bufferedInputStream);
                        return;
                    } catch (Exception e) {
                        e = e;
                        httpURLConnection = httpURLConnectionCreateUrlConnection;
                        try {
                            notifyFailed(-2);
                            RLog.d(TAG, "request exception " + Arrays.toString(e.getStackTrace()));
                            freeSafety(httpURLConnection, bufferedInputStream);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            freeSafety(httpURLConnection, bufferedInputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnectionCreateUrlConnection;
                        freeSafety(httpURLConnection, bufferedInputStream);
                        throw th;
                    }
                }
                RLog.d(TAG, "request error " + responseCode);
                notifyFailed(responseCode);
                freeSafety(httpURLConnectionCreateUrlConnection, null);
            } catch (Exception e2) {
                e = e2;
                bufferedInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
        }
    }

    private String getUrl() {
        String str;
        if (!TextUtils.isEmpty(CloudController.getServerUrl())) {
            return NetUtils.formatServerAddress(CloudController.getServerUrl(), PATH);
        }
        List<String> couldConfigUrlList = ConnectionService.getInstance().getUrlCenter().getCouldConfigUrlList();
        int i = 0;
        while (true) {
            if (i >= couldConfigUrlList.size()) {
                str = null;
                break;
            }
            str = couldConfigUrlList.get(i);
            if (!TextUtils.isEmpty(str)) {
                break;
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return NetUtils.formatServerAddress(str, PATH);
    }

    private HttpURLConnection createUrlConnection(String url, String token, long timestamp) throws IOException {
        HttpURLConnection httpURLConnectionCreateURLConnection = null;
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        String str = TAG;
        RLog.d(str, "createUrlConnection url " + url);
        try {
            httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(url);
            httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
            httpURLConnectionCreateURLConnection.setConnectTimeout(5000);
            httpURLConnectionCreateURLConnection.setReadTimeout(5000);
            httpURLConnectionCreateURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnectionCreateURLConnection.setRequestProperty("RC-App-Key", CloudController.getAppKey());
            httpURLConnectionCreateURLConnection.setRequestProperty("Accept-Encoding", BaseRequest.CONTENT_ENCODING_GZIP);
            if (!TextUtils.isEmpty(token)) {
                httpURLConnectionCreateURLConnection.setRequestProperty("RC-Token", token);
            }
            RLog.d(str, "createUrlConnection headers " + httpURLConnectionCreateURLConnection.getRequestProperties());
            OutputStream outputStream = httpURLConnectionCreateURLConnection.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
            bufferedWriter.write(getBody(timestamp).toString());
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
            RLog.d(TAG, "createUrlConnection exception " + Arrays.toString(e.getStackTrace()));
        }
        return httpURLConnectionCreateURLConnection;
    }

    private JSONObject getBody(long timestamp) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            Context context = CloudController.getContext();
            jSONObject.put(IConstValues.VERSION, RongCoreClient.getVersion());
            jSONObject.put(SSEManager.PLATFORM, SSEManager.PLATFORM_VALUE);
            jSONObject.put("deviceId", DeviceUtils.getDeviceId(context));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("mccmnc", DeviceUtils.getTelephonyNetworkOperator(context));
            jSONObject.put("network", DeviceUtils.getNetworkType(context));
            jSONObject.put("timestamp", timestamp);
        } catch (JSONException e) {
            e.printStackTrace();
            RLog.d(TAG, "getBody exception " + Arrays.toString(e.getStackTrace()));
        }
        RLog.d(TAG, "getBody " + jSONObject.toString());
        return jSONObject;
    }

    private ByteArrayOutputStream getByteArrayOutputStream(InputStream responseStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        while (true) {
            int i = responseStream.read();
            if (i == -1) {
                return byteArrayOutputStream;
            }
            byteArrayOutputStream.write(i);
        }
    }

    private void freeSafety(HttpURLConnection connection, InputStream responseStream) throws IOException {
        if (connection != null) {
            connection.disconnect();
        }
        if (responseStream != null) {
            try {
                responseStream.close();
            } catch (IOException e) {
                e.printStackTrace();
                RLog.d(TAG, "freeSafety exception " + Arrays.toString(e.getStackTrace()));
            }
        }
    }

    private InitOption.AreaCode getAreaCode() {
        return ConnectionService.getInstance().getUrlCenter().getAreaCode();
    }

    private void notifySuccessIfNeed(String token, long timestamp, String conf, InitOption.AreaCode curAreaCode) {
        if (TextUtils.isEmpty(conf)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(conf);
            int iOptInt = jSONObject.optInt("code");
            String str = TAG;
            RLog.d(str, "notifySuccessIfNeed code=" + iOptInt);
            if (iOptInt != IRongCoreEnum.CoreErrorCode.CLOUD_DATA_CENTER_INVALID.getCode()) {
                notifySuccess(conf);
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            InitOption.AreaCode areaCodeValueOf = InitOption.AreaCode.valueOf(jSONObjectOptJSONObject.optInt("targetRegion"));
            RLog.d(str, "notifySuccessIfNeed areaCode is same");
            if (areaCodeValueOf != null && areaCodeValueOf.equals(curAreaCode)) {
                notifyFailed(iOptInt);
            } else {
                ConnectionService.getInstance().getUrlCenter().updateAreaCode(areaCodeValueOf);
                requestAsyncInternal(token, timestamp);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            RLog.d(TAG, "notifySuccessIfNeed exception " + Arrays.toString(e.getStackTrace()));
        }
    }

    private void notifySuccess(String conf) {
        logResult(conf, 0);
        CloudUpdaterListener cloudUpdaterListener = this.mListener;
        if (cloudUpdaterListener != null) {
            cloudUpdaterListener.onFetchCloudInfoSuccess(conf);
        }
    }

    private void notifyFailed(int code) {
        logResult(null, code);
        CloudUpdaterListener cloudUpdaterListener = this.mListener;
        if (cloudUpdaterListener != null) {
            cloudUpdaterListener.onFetchCloudInfoFailed(code);
        }
    }

    private void logStart(String token, long timestamp, String url, InitOption.AreaCode areaCode) {
        String appKey = CloudController.getAppKey();
        HashMap map = new HashMap(5);
        map.put("appKey", appKey);
        map.put("token", token);
        map.put("timestamp", Long.valueOf(timestamp));
        map.put("uri", url);
        map.put("areaCode", areaCode);
        FwLog.write(-2, 0, FwLog.LogTag.L_CLOUD_INFO_FETCH_T.getTag(), "data", new JSONObject(map));
    }

    private void logResult(String conf, int code) {
        String appKey = CloudController.getAppKey();
        HashMap map = new HashMap(3);
        map.put("appKey", appKey);
        map.put("conf", conf);
        map.put("code", Integer.valueOf(code));
        FwLog.write(-2, 0, FwLog.LogTag.L_CLOUD_INFO_FETCH_R.getTag(), "data", new JSONObject(map));
    }

    private void testNotifySuccess() {
        notifySuccess(testGetConf());
    }
}
