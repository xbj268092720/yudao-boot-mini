package io.agora.utils2;

import android.text.TextUtils;
import android.util.Log;
import io.agora.utils2.internal.Logging;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;

/* loaded from: classes2.dex */
public class NetUtil {
    private static final String TAG = "NetUtil";

    public static boolean checkUrlEncoded(String urlStr) {
        try {
            return !TextUtils.equals(urlStr, URLDecoder.decode(urlStr, "UTF-8"));
        } catch (Exception e) {
            Log.e(TAG, "checkUrlEncoded failed: ", e);
            return false;
        }
    }

    public static String encodeUrl(String urlStr) {
        Logging.d(TAG, "encodedUrl()");
        try {
            URL url = new URL(urlStr);
            return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toASCIIString();
        } catch (Exception e) {
            Log.e(TAG, "encodeUrl failed: ", e);
            return urlStr;
        }
    }

    public static String getDecodedUrl(String urlStr) {
        try {
            return URLDecoder.decode(urlStr, "UTF-8");
        } catch (Exception e) {
            Log.e(TAG, "getDecodedUrl failed: ", e);
            return urlStr;
        }
    }

    public static String getEncodedUrl(String urlStr) {
        return checkUrlEncoded(urlStr) ? urlStr : encodeUrl(urlStr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031 A[PHI: r1 r5
  0x0031: PHI (r1v4 boolean) = (r1v2 boolean), (r1v6 boolean) binds: [B:20:0x0047, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]
  0x0031: PHI (r5v7 java.net.HttpURLConnection) = (r5v6 java.net.HttpURLConnection), (r5v9 java.net.HttpURLConnection) binds: [B:20:0x0047, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean testNetworkUrlAvailable(String encodedUrl) throws Throwable {
        Throwable th;
        Exception e;
        HttpURLConnection httpURLConnection;
        Logging.d(TAG, "testNetworkUrlAvailable encodedUrl");
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(encodedUrl).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(1000);
                    httpURLConnection.setReadTimeout(1000);
                    z = httpURLConnection.getResponseCode() != 404;
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Exception e2) {
                    e = e2;
                    Log.e(TAG, "testNetworkUrlAvailable failed: ", e);
                    if (httpURLConnection != null) {
                    }
                    return z;
                }
            } catch (Throwable th2) {
                th = th2;
                if (encodedUrl != 0) {
                    encodedUrl.disconnect();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            encodedUrl = 0;
            if (encodedUrl != 0) {
            }
            throw th;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        return z;
    }
}
