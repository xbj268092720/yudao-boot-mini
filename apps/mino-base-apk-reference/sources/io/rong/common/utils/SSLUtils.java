package io.rong.common.utils;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes2.dex */
public class SSLUtils {
    private static HostnameVerifier sHostnameVerifier;
    private static SSLContext sSSLContext;
    private static SSLSocketFactory sslSocketFactory;

    public static SSLContext getSSLContext() {
        return sSSLContext;
    }

    public static void setSSLContext(SSLContext sslContext) {
        sSSLContext = sslContext;
    }

    public static void setHostnameVerifier(HostnameVerifier verifier) {
        sHostnameVerifier = verifier;
    }

    public static HostnameVerifier getHostVerifier() {
        return sHostnameVerifier;
    }

    public static SSLSocketFactory getSslSocketFactory() {
        return sslSocketFactory;
    }

    public static void setSslSocketFactory(SSLSocketFactory factory) {
        sslSocketFactory = factory;
    }
}
