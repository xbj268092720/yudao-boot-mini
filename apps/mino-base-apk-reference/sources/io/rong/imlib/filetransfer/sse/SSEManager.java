package io.rong.imlib.filetransfer.sse;

import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.alipay.sdk.m.w.a;
import io.rong.common.rlog.RLog;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.navigation.NavigationConstant;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class SSEManager {
    public static final String APP_KEY = "App-Key";
    public static final String AUTHORIZATION = "Authorization";
    public static final String BEARER = "Bearer ";
    public static final int MAX_CONCURRENT_REQUESTS = 3;
    public static final String MESSAGE_UID = "messageUID";
    public static final String PLATFORM = "platform";
    public static final String PLATFORM_VALUE = "Android";
    public static final String SDK_VERSION = "sdkVersion";
    private static final String TAG = "SSEManager";
    private static final int TIME_OUT = 30000;
    private int currentRequests;
    private final ExecutorService executorService;
    private final int maxConcurrentRequests;
    private final Queue<SSERequest> pendingQueue;

    private SSEManager(int maxConcurrent) {
        this.pendingQueue = new LinkedList();
        this.currentRequests = 0;
        this.maxConcurrentRequests = maxConcurrent;
        this.executorService = Executors.newFixedThreadPool(maxConcurrent);
    }

    private static class SSEManagerHolder {
        private static final SSEManager INSTANCE = new SSEManager(3);

        private SSEManagerHolder() {
        }
    }

    public static SSEManager getInstance() {
        return SSEManagerHolder.INSTANCE;
    }

    public void addRequest(SSERequest request) {
        synchronized (this) {
            if (this.currentRequests < this.maxConcurrentRequests) {
                executeRequest(request);
            } else {
                RLog.i(TAG, "addRequest: " + request.url);
            }
        }
    }

    public int getCurrentRequests() {
        return this.currentRequests;
    }

    private void executeRequest(SSERequest request) {
        this.currentRequests++;
        this.executorService.execute(new SSEWorker(request));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestCompleted() {
        synchronized (this) {
            this.currentRequests--;
            if (!this.pendingQueue.isEmpty()) {
                executeRequest(this.pendingQueue.poll());
            }
        }
    }

    private class SSEWorker implements Runnable {
        private final SSERequest request;

        SSEWorker(SSERequest request) {
            this.request = request;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    processRequest();
                } catch (IOException e) {
                    notifyFailure(e);
                }
            } finally {
                SSEManager.this.requestCompleted();
            }
        }

        private void processRequest() throws Throwable {
            HttpURLConnection httpURLConnectionCreateConnection;
            try {
                httpURLConnectionCreateConnection = createConnection();
                try {
                    handleResponse(httpURLConnectionCreateConnection);
                    if (httpURLConnectionCreateConnection != null) {
                        httpURLConnectionCreateConnection.disconnect();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (httpURLConnectionCreateConnection != null) {
                        httpURLConnectionCreateConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnectionCreateConnection = null;
            }
        }

        private HttpURLConnection createConnection() throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(buildUrlWithParams()).openConnection();
            httpURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
            httpURLConnection.setRequestProperty("Accept", "text/event-stream");
            httpURLConnection.setConnectTimeout(SSEManager.TIME_OUT);
            for (Map.Entry entry : this.request.headers.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            return httpURLConnection;
        }

        private String buildUrlWithParams() throws IOException {
            StringBuilder sb = new StringBuilder(this.request.url);
            String str = this.request.url;
            String str2 = NavigationConstant.NAVI_QUERY_SYMBOL;
            if (str.contains(NavigationConstant.NAVI_QUERY_SYMBOL)) {
                str2 = a.p;
            }
            sb.append(str2);
            for (Map.Entry entry : this.request.params.entrySet()) {
                sb.append(URLEncoder.encode((String) entry.getKey(), "UTF-8")).append("=").append(URLEncoder.encode((String) entry.getValue(), "UTF-8")).append(a.p);
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }

        private void handleResponse(HttpURLConnection connection) throws IOException {
            int responseCode = connection.getResponseCode();
            String responseMessage = connection.getResponseMessage();
            InputStream errorStream = null;
            try {
                if (responseCode == 200) {
                    errorStream = connection.getInputStream();
                    notifyConnectionSuccess();
                    parseEventStream(new BufferedReader(new InputStreamReader(errorStream)));
                } else {
                    RLog.e(SSEManager.TAG, "Response code: " + responseCode + " Message: " + responseMessage);
                    errorStream = connection.getErrorStream();
                    notifyConnectionFailure(responseCode, readStreamContent(errorStream));
                }
                if (errorStream != null) {
                    try {
                        errorStream.close();
                    } catch (IOException e) {
                        RLog.d(SSEManager.TAG, "handleResponse: " + e.getMessage());
                    }
                }
            } catch (Throwable th) {
                if (errorStream != null) {
                    try {
                        errorStream.close();
                    } catch (IOException e2) {
                        RLog.d(SSEManager.TAG, "handleResponse: " + e2.getMessage());
                    }
                }
                throw th;
            }
        }

        private void parseEventStream(BufferedReader reader) throws IOException {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String strTrim = null;
                while (true) {
                    String line = reader.readLine();
                    if (line == null) {
                        return;
                    }
                    if (line.startsWith("event:")) {
                        strTrim = line.substring(6).trim();
                    } else if (line.startsWith("data:")) {
                        sb.append(line.substring(5)).append(SignParameters.NEW_LINE);
                    } else if (line.isEmpty()) {
                        break;
                    }
                }
                processCompleteEvent(parseEvent(strTrim), sb.toString().trim());
                sb.setLength(0);
            }
        }

        private SSEEventType parseEvent(String eventType) {
            if (eventType == null) {
                return SSEEventType.DATA;
            }
            if (eventType.contains("init")) {
                return SSEEventType.INIT;
            }
            if (eventType.contains("complete")) {
                return SSEEventType.COMPLETE;
            }
            return SSEEventType.DATA;
        }

        private void processCompleteEvent(SSEEventType eventType, String data) {
            this.request.callback.onEvent(this.request.tag, eventType, data);
        }

        private void handleRetry() {
            if (this.request.retryCount < 3) {
                SSERequest.access$808(this.request);
                SSEManager.this.addRequest(this.request);
            } else {
                notifyFailure(new IOException("Max retries reached"));
            }
        }

        private String readStreamContent(InputStream stream) throws IOException {
            if (stream == null) {
                return "";
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(stream));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line).append(SignParameters.NEW_LINE);
                } else {
                    return sb.toString().trim();
                }
            }
        }

        private void notifyConnectionSuccess() {
            SSERequest sSERequest = this.request;
            if (sSERequest == null || sSERequest.callback == null) {
                return;
            }
            this.request.callback.onConnected();
        }

        private void notifyConnectionFailure(int statusCode, String errorBody) {
            if (this.request.callback != null) {
                this.request.callback.onConnectionFailure(statusCode, errorBody);
            }
        }

        private void notifyFailure(Exception ex) {
            RLog.d(SSEManager.TAG, "notifyFailure: " + ex.getMessage());
            this.request.callback.onFailure(ex);
        }
    }

    public static class SSERequest {
        private final SSECallback callback;
        private final Map<String, String> headers;
        private final Map<String, String> params;
        private int retryCount;
        private final Object tag;
        private final String url;

        static /* synthetic */ int access$808(SSERequest sSERequest) {
            int i = sSERequest.retryCount;
            sSERequest.retryCount = i + 1;
            return i;
        }

        private SSERequest(Builder builder) {
            this.retryCount = 0;
            this.url = builder.url;
            this.tag = builder.tag;
            this.headers = builder.headers;
            this.params = builder.params;
            this.callback = builder.callback;
        }

        public static class Builder {
            private SSECallback callback;
            private final Map<String, String> headers = new HashMap();
            private final Map<String, String> params = new HashMap();
            private Object tag;
            private String url;

            public Builder() {
            }

            public Builder(String url) {
                this.url = url;
            }

            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Builder setTag(Object tag) {
                this.tag = tag;
                return this;
            }

            public Builder addHeader(String key, String value) {
                this.headers.put(key, value);
                return this;
            }

            public Builder addParam(String key, String value) {
                this.params.put(key, value);
                return this;
            }

            public Builder setCallback(SSECallback callback) {
                this.callback = callback;
                return this;
            }

            public SSERequest build() {
                return new SSERequest(this);
            }
        }
    }
}
