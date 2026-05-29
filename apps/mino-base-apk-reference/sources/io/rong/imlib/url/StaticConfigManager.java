package io.rong.imlib.url;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ConnectionService;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.thread.IAction;
import io.rong.imlib.thread.SingleThreadPool;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes3.dex */
public class StaticConfigManager {
    private static final String SP_NAME = "rc_static_conf";
    private static final String TAG = "StaticConfigManager";
    private String mAppKey;
    private Context mContext;
    private final List<String> mInnerStaticConfUrls;
    private long mLastUpdateTimestamp;
    private final StaticConfig mStaticConf;

    public static StaticConfigManager getInstance() {
        return SingletonHolder.sInstance;
    }

    private static class SingletonHolder {
        static StaticConfigManager sInstance = new StaticConfigManager();

        private SingletonHolder() {
        }
    }

    private StaticConfigManager() {
        this.mInnerStaticConfUrls = new ArrayList();
        this.mStaticConf = new StaticConfig();
        this.mLastUpdateTimestamp = -1L;
    }

    public void update(final Context context, final String appKey) {
        if (context == null || TextUtils.isEmpty(appKey)) {
            return;
        }
        SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.url.StaticConfigManager$$ExternalSyntheticLambda1
            @Override // io.rong.imlib.thread.IAction
            public final void action() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                this.f$0.m429lambda$update$0$iorongimliburlStaticConfigManager(context, appKey);
            }
        });
    }

    /* renamed from: lambda$update$0$io-rong-imlib-url-StaticConfigManager, reason: not valid java name */
    /* synthetic */ void m429lambda$update$0$iorongimliburlStaticConfigManager(Context context, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        this.mContext = context;
        this.mAppKey = str;
        loadLocalStaticConf();
        initInnerStaticUrls();
    }

    public void notifyUpdateConfig() {
        SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.url.StaticConfigManager$$ExternalSyntheticLambda0
            @Override // io.rong.imlib.thread.IAction
            public final void action() {
                this.f$0.m428xe1344c7d();
            }
        });
    }

    /* renamed from: lambda$notifyUpdateConfig$1$io-rong-imlib-url-StaticConfigManager, reason: not valid java name */
    /* synthetic */ void m428xe1344c7d() {
        if (isNeedUpdate()) {
            requestStaticConfig();
        }
    }

    protected StaticConfig getStaticConfig() {
        return this.mStaticConf;
    }

    private void requestStaticConfig() {
        Iterator<String> it = getStaticConfUrlList().iterator();
        while (it.hasNext() && !requestOneStaticConfig(it.next())) {
        }
    }

    private boolean requestOneStaticConfig(String urlStr) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(urlStr);
            if (httpURLConnectionCreateURLConnection == null) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            FwLog.info(FwLog.LogTag.L_GET_STATIC_CONF_T, FwLog.param("url", urlStr));
            httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
            httpURLConnectionCreateURLConnection.setConnectTimeout(5000);
            httpURLConnectionCreateURLConnection.setReadTimeout(5000);
            httpURLConnectionCreateURLConnection.connect();
            int responseCode = httpURLConnectionCreateURLConnection.getResponseCode();
            if (responseCode != 200) {
                return false;
            }
            String strTrim = new String(getByteArrayOutputStream(new BufferedInputStream(httpURLConnectionCreateURLConnection.getInputStream())).toByteArray(), StandardCharsets.UTF_8).trim();
            this.mStaticConf.decodeCiphertext(strTrim);
            if (this.mStaticConf.isValid()) {
                saveStaticConf(strTrim);
            }
            RLog.i(TAG, "requestOneStaticConfig data = " + strTrim);
            FwLog.info(FwLog.LogTag.L_GET_STATIC_CONF_R, FwLog.param("url", urlStr).add("code", Integer.valueOf(responseCode)).add("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)).add("valid", Boolean.valueOf(this.mStaticConf.isValid())));
            return true;
        } catch (IOException e) {
            RLog.w(TAG, "requestOneStaticConfig url = " + urlStr + " error = " + e + " stacks = " + e.getStackTrace());
            e.printStackTrace();
            return false;
        }
    }

    private ByteArrayOutputStream getByteArrayOutputStream(BufferedInputStream responseStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        while (true) {
            int i = responseStream.read();
            if (i == -1) {
                return byteArrayOutputStream;
            }
            byteArrayOutputStream.write(i);
        }
    }

    private boolean isNeedUpdate() {
        return isEnvValid() && !RongCoreClientImpl.isPrivateSDK() && isTimeOut() && !ConnectionService.getInstance().getUrlCenter().hasManualProfile();
    }

    private boolean isTimeOut() {
        return this.mLastUpdateTimestamp <= 0 || System.currentTimeMillis() - this.mLastUpdateTimestamp > 1800000;
    }

    private boolean isEnvValid() {
        return (TextUtils.isEmpty(this.mAppKey) || this.mContext == null) ? false : true;
    }

    private List<String> getStaticConfUrlList() {
        List<String> bootstrapList;
        ArrayList arrayList = new ArrayList();
        if (this.mStaticConf.isValid() && (bootstrapList = this.mStaticConf.getBootstrapList()) != null && !bootstrapList.isEmpty()) {
            arrayList.addAll(bootstrapList);
        }
        arrayList.addAll(this.mInnerStaticConfUrls);
        return arrayList;
    }

    private void initInnerStaticUrls() {
        initOnlineStaticUrls();
    }

    private void initOnlineStaticUrls() {
        String str = new String(Base64.decode("aHR0cHM6Ly9ib290c3RyYXBwcm9maWxlLWMtMS5vc3MtY24tYmVpamluZy5hbGl5dW5jcy5jb20=", 0)) + "/" + this.mAppKey;
        String str2 = new String(Base64.decode("aHR0cHM6Ly9ib290c3RyYXBwcm9maWxlLWItMi5zMy5hcC1zb3V0aGVhc3QtMS5hbWF6b25hd3MuY29t", 0)) + "/" + this.mAppKey;
        this.mInnerStaticConfUrls.add(str);
        this.mInnerStaticConfUrls.add(str2);
    }

    private void initTestStaticUrls() {
        String str = "https://test-bootstrapprofile-c-1.oss-cn-beijing.aliyuncs.com/" + this.mAppKey;
        String str2 = "https://test-bootstrapprofile-b-2.s3.ap-southeast-1.amazonaws.com/" + this.mAppKey;
        this.mInnerStaticConfUrls.add(str);
        this.mInnerStaticConfUrls.add(str2);
    }

    private void loadLocalStaticConf() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (isEnvValid()) {
            SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("rc_static_conf_" + this.mAppKey, 0);
            String string = sharedPreferences.getString("config", "");
            long j = sharedPreferences.getLong("lastTs", 0L);
            if (!TextUtils.isEmpty(string)) {
                this.mStaticConf.decodeCiphertext(string);
            }
            if (j > 0) {
                this.mLastUpdateTimestamp = j;
            }
        }
    }

    private void saveStaticConf(String conf) {
        if (!TextUtils.isEmpty(conf) && isEnvValid()) {
            SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences("rc_static_conf_" + this.mAppKey, 0).edit();
            editorEdit.putString("config", conf);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mLastUpdateTimestamp = jCurrentTimeMillis;
            editorEdit.putLong("lastTs", jCurrentTimeMillis);
            editorEdit.commit();
        }
    }
}
