package io.rong.push.core;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.alipay.sdk.app.AlipayApi;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.push.PushErrorCode;
import io.rong.push.PushEventListener;
import io.rong.push.RongPushClient;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.RLog;
import io.rong.push.pushconfig.PushNaviObserver;
import io.rong.push.rongpush.RongPushCacheHelper;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushNaviClient {
    private static final String IP_SPLIT = ",";
    private static final String NAVI_PATH = "navipush.json";
    private static final String NAVI_SPLIT = ";";
    private static final String TAG = "PushNaviClient";
    private boolean isPushProcess;
    private Set<String> naviList = new LinkedHashSet();
    private PushNaviObserver pushNaviObserver;

    public PushNaviClient(Context context) {
    }

    public void setPushNaviUrl(String naviAddress) {
        String str = TAG;
        RLog.i(str, "setPushNaviUrl " + naviAddress);
        if (TextUtils.isEmpty(naviAddress)) {
            RLog.e(str, "navi address is empty! Use default navi address!");
            naviAddress = PushUtils.getDefaultNavi();
        }
        this.naviList.addAll(naviStrToList(naviAddress));
    }

    private List<String> naviStrToList(String naviStr) {
        if (TextUtils.isEmpty(naviStr)) {
            return new ArrayList();
        }
        String[] strArrSplit = naviStr.split(";");
        ArrayList arrayList = new ArrayList();
        if (strArrSplit.length > 0) {
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str)) {
                    String serverAddress = NetUtils.formatServerAddress(str, NAVI_PATH);
                    if (!arrayList.contains(serverAddress)) {
                        arrayList.add(serverAddress);
                    }
                }
            }
        }
        return arrayList;
    }

    public void getPushServerInfo(Context context, String appKey, boolean isPushProcess, PushNaviObserver observer, long configId) {
        this.pushNaviObserver = observer;
        this.isPushProcess = isPushProcess;
        if (isPushProcess && RongPushCacheHelper.getInstance().isCacheValid(context, appKey)) {
            observer.onSuccess(RongPushCacheHelper.getInstance().getCachedAddressList(context));
        } else if (!isPushProcess && PushCacheHelper.getInstance().isCacheValid(context, appKey)) {
            observer.onSuccess(PushCacheHelper.getInstance().getCachedAddressList(context));
        } else {
            connectToNavi(context, appKey, configId);
        }
    }

    private void connectToNavi(Context context, String appKey, long configId) {
        boolean z;
        ArrayList arrayList = new ArrayList(naviStrToList(PushCacheHelper.getInstance().getPushServerInfoInIMToken(context)));
        for (String str : this.naviList) {
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        PushEventListener pushEventListener = RongPushClient.getPushEventListener();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            z = true;
            if (connect(context, (String) it.next(), appKey, !it.hasNext(), configId)) {
                if (pushEventListener != null) {
                    pushEventListener.onGetTokenServer(true);
                }
            }
        }
        if (z || pushEventListener == null) {
            return;
        }
        pushEventListener.onGetTokenServer(false);
    }

    private boolean connect(Context context, String str, String str2, boolean z, long j) throws Throwable {
        InputStream inputStream;
        InputStream bufferedInputStream;
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_GET_NAVI_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(j)).add("naviUrl", str).add("appKey", str2));
        HttpURLConnection httpURLConnection = null;
        inputStream = null;
        InputStream inputStream2 = null;
        httpURLConnection = null;
        boolean z2 = false;
        try {
            URL url = new URL(str);
            String str3 = TAG;
            RLog.i(str3, "navigation url : " + url);
            HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(str);
            try {
                try {
                    httpURLConnectionCreateURLConnection.setConnectTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
                    httpURLConnectionCreateURLConnection.setReadTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
                    httpURLConnectionCreateURLConnection.setUseCaches(false);
                    httpURLConnectionCreateURLConnection.setDoInput(true);
                    httpURLConnectionCreateURLConnection.setDoOutput(true);
                    httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                    httpURLConnectionCreateURLConnection.setRequestProperty(AlipayApi.c, str2);
                    httpURLConnectionCreateURLConnection.setRequestProperty("Accept-Encoding", BaseRequest.CONTENT_ENCODING_GZIP);
                    OutputStream outputStream = httpURLConnectionCreateURLConnection.getOutputStream();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
                    bufferedWriter.write("deviceId=" + DeviceUtils.getDeviceId(context));
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStream.close();
                    httpURLConnectionCreateURLConnection.connect();
                    int responseCode = httpURLConnectionCreateURLConnection.getResponseCode();
                    if (responseCode >= 100 && responseCode <= 300) {
                        String headerField = httpURLConnectionCreateURLConnection.getHeaderField("Content-Encoding");
                        if (!TextUtils.isEmpty(headerField) && headerField.equals(BaseRequest.CONTENT_ENCODING_GZIP)) {
                            bufferedInputStream = new GZIPInputStream(httpURLConnectionCreateURLConnection.getInputStream());
                        } else {
                            bufferedInputStream = new BufferedInputStream(httpURLConnectionCreateURLConnection.getInputStream());
                        }
                        inputStream2 = bufferedInputStream;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
                        while (true) {
                            int i = inputStream2.read();
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(i);
                        }
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString("UTF-8"));
                        String strOptString = jSONObject.optString("code");
                        if (!strOptString.equalsIgnoreCase("200")) {
                            String str4 = "responseCode:" + responseCode + "code:" + strOptString;
                            RLog.e(TAG, "Fail to get navi. isLastNavi:" + z + str4);
                            onError(z, str4);
                            onFinally(httpURLConnectionCreateURLConnection, inputStream2);
                            return false;
                        }
                        try {
                            ArrayList<String> arrayList = new ArrayList<>();
                            String strOptString2 = jSONObject.optString("server");
                            arrayList.add(strOptString2);
                            String strOptString3 = jSONObject.optString("bs");
                            String strOptString4 = jSONObject.optString("upTokenServer");
                            RLog.d(TAG, "server:" + strOptString2 + ";bs server:" + strOptString3 + ";token server:" + strOptString4);
                            if (!TextUtils.isEmpty(strOptString3)) {
                                String[] strArrSplit = strOptString3.split(",");
                                if (strArrSplit.length > 0) {
                                    arrayList.addAll(Arrays.asList(strArrSplit));
                                }
                            }
                            cacheIPs(context, arrayList);
                            saveTokenServer(context, strOptString4);
                            saveAppKey(context, str2);
                            this.pushNaviObserver.onSuccess(arrayList);
                            z2 = true;
                        } catch (Exception e) {
                            e = e;
                            z2 = true;
                            InputStream inputStream3 = inputStream2;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            inputStream = inputStream3;
                            try {
                                RLog.e(TAG, "Exception when get navigation address.Retry again." + e.getMessage());
                                onException(z, e);
                                onFinally(httpURLConnection, inputStream);
                                return z2;
                            } catch (Throwable th) {
                                th = th;
                                onFinally(httpURLConnection, inputStream);
                                throw th;
                            }
                        }
                    } else {
                        String str5 = "responseCode:" + responseCode;
                        RLog.e(str3, "Fail to get navi. isLastNavi:" + z + str5);
                        onError(z, str5);
                    }
                    onFinally(httpURLConnectionCreateURLConnection, inputStream2);
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnectionCreateURLConnection;
                    inputStream = null;
                    onFinally(httpURLConnection, inputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
        return z2;
    }

    private void onFinally(HttpURLConnection conn, InputStream responseStream) throws IOException {
        if (responseStream != null) {
            try {
                responseStream.close();
            } catch (IOException e) {
                RLog.i(TAG, "IOException : " + e);
            }
        }
        if (conn != null) {
            conn.disconnect();
        }
    }

    private void onException(boolean isLastNavi, Exception e) {
        PushNaviObserver pushNaviObserver = this.pushNaviObserver;
        if (pushNaviObserver == null || !isLastNavi) {
            return;
        }
        pushNaviObserver.onError(PushErrorCode.IO_EXCEPTION, e.getMessage());
    }

    private void cacheIPs(Context context, ArrayList<String> addressList) {
        if (this.isPushProcess) {
            RongPushCacheHelper.getInstance().cacheRongPushIPs(context, addressList, System.currentTimeMillis());
        } else {
            PushCacheHelper.getInstance().saveAllAddress(context, addressList, System.currentTimeMillis());
        }
    }

    private void onError(boolean isLastNavi, String errorInfo) {
        PushNaviObserver pushNaviObserver = this.pushNaviObserver;
        if (pushNaviObserver == null || !isLastNavi) {
            return;
        }
        pushNaviObserver.onError(PushErrorCode.IO_EXCEPTION, errorInfo);
    }

    private void saveTokenServer(Context context, String tokenServer) {
        if (TextUtils.isEmpty(tokenServer)) {
            return;
        }
        PushCacheHelper.getInstance().saveTokenServer(context, tokenServer);
    }

    private void saveAppKey(Context context, String appKey) {
        if (TextUtils.isEmpty(appKey)) {
            return;
        }
        PushCacheHelper.getInstance().saveAppKey(context, appKey);
    }
}
