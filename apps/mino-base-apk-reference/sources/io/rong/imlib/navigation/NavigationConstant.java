package io.rong.imlib.navigation;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class NavigationConstant {
    private static final String NAVI_EQUALS_SYMBOL = "=";
    private static final String NAVI_HEADER_APP_KEY = "RC-Appkey";
    private static final String NAVI_HEADER_NEGOTIATE = "RC-Negotiate";
    static final String NAVI_IN_TOKEN_SPLIT_SYMBOL = "@";
    public static final String NAVI_QUERY_SYMBOL = "?";
    private static final String NAVI_SPLITS_SYMBOL = ",";
    static final String NAVI_SPLIT_SYMBOL = ";";
    public static final String NAVI_SUFFIX = "navi.json";
    public static final String NAVI_SUFFIX_V2 = "v2/navi.json";
    public static final String NAVI_SUFFIX_V2_QUERY_CLOUD = "cloud=";
    private static final String RONG_RTC_ENGINE_IMPL_CLASS_NAME = "cn.rongcloud.rtc.engine.RTCEngineImpl";
    private static final String RONG_RTC_MODULE_CLASS_NAME = "cn.rongcloud.rtc.RongRTCExtensionModule";
    private static Boolean useRTCLib;

    public static String getNaviSuffix() {
        return "v2/navi.json?cloud=0";
    }

    static void adapterV2Connection(HttpURLConnection conn, String appKey) {
        if (userNaviV2()) {
            addRCAppKey(conn, appKey);
            addRCNegotiate(conn);
        }
    }

    private static void addRCAppKey(HttpURLConnection conn, String appKey) {
        conn.setRequestProperty(NAVI_HEADER_APP_KEY, appKey);
    }

    private static void addRCNegotiate(HttpURLConnection conn) {
        ArrayList<NegotiateHeader> arrayList = new ArrayList();
        arrayList.add(NegotiateHeader.CONN);
        arrayList.add(NegotiateHeader.LOG);
        if (useRTCLib()) {
            arrayList.add(NegotiateHeader.RTC);
        }
        StringBuilder sb = new StringBuilder();
        for (NegotiateHeader negotiateHeader : arrayList) {
            String value = negotiateHeader.getValue();
            if (negotiateHeader == NegotiateHeader.CONN) {
                value = getConnTypes();
            }
            sb.append(negotiateHeader.getName()).append(NAVI_EQUALS_SYMBOL).append(value).append(";");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(";iptype=v4,v6");
        conn.setRequestProperty(NAVI_HEADER_NEGOTIATE, sb.toString());
    }

    private static String getConnTypes() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(NegotiateConnectionType.CONN_RTMP);
        arrayList.add(NegotiateConnectionType.CONN_TLS);
        if (NegotiateConnectionType.canSupportQuic()) {
            arrayList.add(NegotiateConnectionType.CONN_QUIC);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((NegotiateConnectionType) it.next()).getType()).append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    private static boolean useRTCLib() {
        Boolean bool = useRTCLib;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(classForName(RONG_RTC_MODULE_CLASS_NAME) || classForName(RONG_RTC_ENGINE_IMPL_CLASS_NAME));
        useRTCLib = boolValueOf;
        return boolValueOf.booleanValue();
    }

    private static boolean classForName(String clzName) throws ClassNotFoundException {
        try {
            Class.forName(clzName);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    static boolean userNaviV2() {
        return getNaviSuffix().startsWith(NAVI_SUFFIX_V2);
    }
}
