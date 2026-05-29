package io.rong.imlib.statistics.delivery;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.EncryptUtil;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.SignatureUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.imlib.statistics.Statistics;
import io.rong.imlib.thread.IAction;
import io.rong.imlib.thread.UploadThreadPool;
import io.rong.push.common.PushConst;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushDeliveryUpload {
    private static final String TAG = "PushDeliveryUpload";
    private static final String UP_PUSH_ARRIVE_PATH = "pusharrived.json";
    private static final String UP_PUSH_DELIVERY_PATH = "pushdelivery.json";
    private Random random = new Random();

    private Map<String, String> createHeader(PushDeliveryBean pushDeliveryBean) throws NoSuchAlgorithmException {
        HashMap map = new HashMap(4);
        String string = Integer.toString(this.random.nextInt(10000));
        String string2 = Long.toString(System.currentTimeMillis());
        String strHexSHA1 = SignatureUtils.hexSHA1(new StringBuffer(pushDeliveryBean.getAppKey()).reverse().toString() + string + string2);
        map.put(SSEManager.APP_KEY, pushDeliveryBean.getAppKey());
        map.put("Nonce", string);
        map.put(RtspHeaders.TIMESTAMP, string2);
        map.put(RequestParameters.SIGNATURE, strHexSHA1);
        map.put("Content-Type", "application/json");
        return map;
    }

    private ArrayMap<String, Object> buildRequestParams(PushDeliveryBean pushDeliveryBean) {
        ArrayMap<String, Object> arrayMap = new ArrayMap<>();
        arrayMap.put("fromId", pushDeliveryBean.getFromId());
        arrayMap.put("targetId", pushDeliveryBean.getGroupId());
        arrayMap.put("receiverId", pushDeliveryBean.getReceiverId());
        arrayMap.put("conversationType", Integer.valueOf(pushDeliveryBean.getConversationType()));
        arrayMap.put("busChannel", pushDeliveryBean.getBusChannel());
        arrayMap.put("pId", pushDeliveryBean.getPid());
        arrayMap.put("msgId", pushDeliveryBean.getMsgId());
        arrayMap.put(PushConst.PUSH_TYPE, pushDeliveryBean.getPushType());
        arrayMap.put("sourceType", pushDeliveryBean.getSourceType());
        arrayMap.put(SSEManager.SDK_VERSION, pushDeliveryBean.getSdkVersion());
        arrayMap.put("osName", pushDeliveryBean.getOsName());
        arrayMap.put("deviceId", pushDeliveryBean.getDeviceId());
        arrayMap.put("voip", Integer.valueOf(pushDeliveryBean.getVoip()));
        arrayMap.put("deliveryTime", Long.valueOf(pushDeliveryBean.getDeliveryTime()));
        arrayMap.put("objectName", pushDeliveryBean.getObjectName());
        return arrayMap;
    }

    private List<ArrayMap<String, Object>> buildRequestParams(List<PushDeliveryBean> list) {
        ArrayList arrayList = new ArrayList();
        for (PushDeliveryBean pushDeliveryBean : list) {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("fromId", pushDeliveryBean.getFromId());
            arrayMap.put("targetId", pushDeliveryBean.getGroupId());
            arrayMap.put("receiverId", pushDeliveryBean.getReceiverId());
            arrayMap.put("conversationType", Integer.valueOf(pushDeliveryBean.getConversationType()));
            arrayMap.put("busChannel", pushDeliveryBean.getBusChannel());
            arrayMap.put("pId", pushDeliveryBean.getPid());
            arrayMap.put("msgId", pushDeliveryBean.getMsgId());
            arrayMap.put(PushConst.PUSH_TYPE, pushDeliveryBean.getPushType());
            arrayMap.put("sourceType", pushDeliveryBean.getSourceType());
            arrayMap.put(SSEManager.SDK_VERSION, pushDeliveryBean.getSdkVersion());
            arrayMap.put("osName", pushDeliveryBean.getOsName());
            arrayMap.put("deviceId", pushDeliveryBean.getDeviceId());
            arrayMap.put("voip", Integer.valueOf(pushDeliveryBean.getVoip()));
            arrayMap.put("deliveryTime", Long.valueOf(pushDeliveryBean.getDeliveryTime()));
            arrayMap.put("objectName", pushDeliveryBean.getObjectName());
            arrayList.add(arrayMap);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HttpURLConnection createConnection(Context context, PushDeliveryBean pushDeliveryBean) throws IOException {
        HttpURLConnection httpURLConnectionCreateURLConnection = null;
        if (TextUtils.isEmpty(pushDeliveryBean.getTokenServer())) {
            return null;
        }
        try {
            httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(NetUtils.formatServerAddress(pushDeliveryBean.getTokenServer(), UP_PUSH_ARRIVE_PATH));
            httpURLConnectionCreateURLConnection.setConnectTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
            httpURLConnectionCreateURLConnection.setReadTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
            httpURLConnectionCreateURLConnection.setUseCaches(false);
            httpURLConnectionCreateURLConnection.setDoInput(true);
            httpURLConnectionCreateURLConnection.setDoOutput(true);
            httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
            Map<String, String> mapCreateHeader = createHeader(pushDeliveryBean);
            for (Map.Entry<String, String> entry : mapCreateHeader.entrySet()) {
                httpURLConnectionCreateURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            String strEncrypt = EncryptUtil.getInstance(context).encrypt(encryptKey(pushDeliveryBean.getAppKey(), mapCreateHeader.get(RtspHeaders.TIMESTAMP)), new JSONObject(buildRequestParams(pushDeliveryBean)).toString());
            httpURLConnectionCreateURLConnection.setRequestProperty("Content-Length", "" + strEncrypt.length());
            httpURLConnectionCreateURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStream outputStream = httpURLConnectionCreateURLConnection.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
            bufferedWriter.write(strEncrypt);
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStream.close();
        } catch (Exception e) {
            RLog.e(TAG, "Exception when createConnection.");
            e.printStackTrace();
        }
        return httpURLConnectionCreateURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HttpURLConnection createConnection(Context context, List<PushDeliveryBean> list) throws IOException {
        HttpURLConnection httpURLConnectionCreateURLConnection = null;
        if (list != null && list.size() != 0) {
            PushDeliveryBean pushDeliveryBean = list.get(0);
            if (TextUtils.isEmpty(pushDeliveryBean.getTokenServer())) {
                return null;
            }
            try {
                httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(NetUtils.formatServerAddress(pushDeliveryBean.getTokenServer(), UP_PUSH_DELIVERY_PATH));
                httpURLConnectionCreateURLConnection.setConnectTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
                httpURLConnectionCreateURLConnection.setReadTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
                httpURLConnectionCreateURLConnection.setUseCaches(false);
                httpURLConnectionCreateURLConnection.setDoInput(true);
                httpURLConnectionCreateURLConnection.setDoOutput(true);
                httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                Map<String, String> mapCreateHeader = createHeader(pushDeliveryBean);
                for (Map.Entry<String, String> entry : mapCreateHeader.entrySet()) {
                    httpURLConnectionCreateURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                String strEncrypt = EncryptUtil.getInstance(context).encrypt(encryptKey(pushDeliveryBean.getAppKey(), mapCreateHeader.get(RtspHeaders.TIMESTAMP)), new JSONArray((Collection) buildRequestParams(list)).toString());
                httpURLConnectionCreateURLConnection.setRequestProperty("Content-Length", "" + strEncrypt.length());
                httpURLConnectionCreateURLConnection.setRequestProperty("Content-Type", "application/json");
                OutputStream outputStream = httpURLConnectionCreateURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
                bufferedWriter.write(strEncrypt);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
            } catch (Exception e) {
                RLog.e(TAG, "Exception when createConnection.");
                e.printStackTrace();
            }
        }
        return httpURLConnectionCreateURLConnection;
    }

    public final void uploadPushArriveEvent(final Context context, final PushDeliveryBean pushDeliveryBean) {
        UploadThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.statistics.delivery.PushDeliveryUpload.1
            @Override // io.rong.imlib.thread.IAction
            public void action() throws IOException {
                HttpURLConnection httpURLConnectionCreateConnection = PushDeliveryUpload.this.createConnection(context, pushDeliveryBean);
                if (httpURLConnectionCreateConnection == null) {
                    RLog.i(PushDeliveryUpload.TAG, "HttpURLConnection is null");
                    return;
                }
                try {
                    try {
                        httpURLConnectionCreateConnection.connect();
                        int responseCode = httpURLConnectionCreateConnection.getResponseCode();
                        if (responseCode == 200) {
                            Statistics.removeArrived(context, pushDeliveryBean);
                        }
                        RLog.d(PushDeliveryUpload.TAG, "uploadPushArriveEvent responseCode: " + responseCode);
                    } catch (Exception unused) {
                        RLog.e(PushDeliveryUpload.TAG, "Exception when uploadPushArriveEvent.");
                    }
                } finally {
                    httpURLConnectionCreateConnection.disconnect();
                }
            }
        });
    }

    public final void uploadPushArriveEvent(final Context context, final List<PushDeliveryBean> pushDeliveryBeanList) {
        UploadThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.statistics.delivery.PushDeliveryUpload.2
            @Override // io.rong.imlib.thread.IAction
            public void action() throws IOException {
                HttpURLConnection httpURLConnectionCreateConnection = PushDeliveryUpload.this.createConnection(context, (List<PushDeliveryBean>) pushDeliveryBeanList);
                if (httpURLConnectionCreateConnection == null) {
                    RLog.i(PushDeliveryUpload.TAG, "HttpURLConnection is null");
                    return;
                }
                try {
                    try {
                        httpURLConnectionCreateConnection.connect();
                        int responseCode = httpURLConnectionCreateConnection.getResponseCode();
                        if (responseCode == 200) {
                            Statistics.removeArrived(context, (List<PushDeliveryBean>) pushDeliveryBeanList);
                        }
                        RLog.d(PushDeliveryUpload.TAG, "uploadPushArriveEvent responseCode: " + responseCode);
                    } catch (Exception unused) {
                        RLog.e(PushDeliveryUpload.TAG, "Exception when uploadPushArriveEvent.");
                    }
                } finally {
                    httpURLConnectionCreateConnection.disconnect();
                }
            }
        });
    }

    private String encryptKey(String appKey, String timestamp) {
        if (TextUtils.isEmpty(appKey) || appKey.length() < 8) {
            return String.valueOf(System.currentTimeMillis()).substring(timestamp.length() - 8);
        }
        if (TextUtils.isEmpty(timestamp)) {
            return appKey.substring(0, 8);
        }
        return appKey.substring(0, 8) + timestamp.substring(timestamp.length() - 8);
    }
}
