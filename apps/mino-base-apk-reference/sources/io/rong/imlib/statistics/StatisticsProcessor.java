package io.rong.imlib.statistics;

import com.google.common.net.HttpHeaders;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ConnectionService;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.model.InitOption;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* loaded from: classes3.dex */
public class StatisticsProcessor {
    private static final int CONNECT_TIMEOUT_IN_MILLISECONDS = 30000;
    private static final int NUMBER_TO_TRY = 3;
    private static final int READ_TIMEOUT_IN_MILLISECONDS = 30000;
    private final String mDeviceID;
    private final StatisticsStore mStore;

    public StatisticsProcessor(InitOption initOption, StatisticsStore mStore, String mDeviceID) {
        this.mStore = mStore;
        this.mDeviceID = mDeviceID;
        ConnectionService.getInstance().getUrlCenter().updateIntiOption(initOption);
    }

    public void upload() throws IOException {
        if (this.mStore.isEmptyConnections()) {
            RLog.e(Statistics.TAG, "no connections data locally.");
            return;
        }
        try {
            HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(getServerUrl());
            httpURLConnectionCreateURLConnection.setConnectTimeout(30000);
            httpURLConnectionCreateURLConnection.setReadTimeout(30000);
            httpURLConnectionCreateURLConnection.setUseCaches(false);
            httpURLConnectionCreateURLConnection.setDoInput(true);
            httpURLConnectionCreateURLConnection.setDoOutput(true);
            httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
            httpURLConnectionCreateURLConnection.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
            doReuseConnection(httpURLConnectionCreateURLConnection);
            httpURLConnectionCreateURLConnection.disconnect();
        } catch (Exception e) {
            RLog.e(Statistics.TAG, e.toString());
            RLog.e(Statistics.TAG, "createURLConnection has exception. ");
        }
    }

    private void doReuseConnection(HttpURLConnection conn) throws IOException {
        String[] connections;
        int i = 3;
        while (i > 0) {
            i--;
            try {
                connections = this.mStore.getConnections();
            } catch (Exception e) {
                RLog.e(Statistics.TAG, "exception :" + e.getMessage());
            }
            if (connections != null && connections.length != 0) {
                String str = this.mDeviceID;
                if (str != null && str.length() != 0) {
                    String str2 = connections[0];
                    OutputStream outputStream = conn.getOutputStream();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
                    bufferedWriter.write(str2);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStream.close();
                    conn.connect();
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(conn.getInputStream());
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
                    while (true) {
                        int i2 = bufferedInputStream.read();
                        if (i2 == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(i2);
                        }
                    }
                    bufferedInputStream.close();
                    int responseCode = conn.getResponseCode();
                    boolean z = responseCode >= 200 && responseCode < 300;
                    RLog.d(Statistics.TAG, "code=" + responseCode);
                    if (!z && Statistics.sharedInstance().isLoggingEnabled()) {
                        RLog.w(Statistics.TAG, "HTTP error response code was " + responseCode + " from submitting event data: " + str2);
                    }
                    if (z) {
                        this.mStore.removeConnection(connections[0]);
                    }
                }
                if (Statistics.sharedInstance().isLoggingEnabled()) {
                    RLog.i(Statistics.TAG, "No Device ID available yet, skipping request " + connections[0]);
                    return;
                }
                return;
            }
            return;
        }
    }

    private String getServerUrl() {
        List<String> statsUrlList = ConnectionService.getInstance().getUrlCenter().getStatsUrlList();
        if (!statsUrlList.isEmpty()) {
            return statsUrlList.get(0);
        }
        RLog.e(Statistics.TAG, "getServerUrl is null");
        return "";
    }
}
