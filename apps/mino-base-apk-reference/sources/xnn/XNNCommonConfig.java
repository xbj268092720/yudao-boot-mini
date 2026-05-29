package xnn;

/* loaded from: classes3.dex */
public class XNNCommonConfig {
    private static String TAG = "XNNCommonConfig";
    private static String jsonstr = null;
    private static int lastUpdateDay = -1;
    private static Object mylock = new Object();

    public static String fetchCommonSwitch() {
        return jsonstr;
    }

    public static synchronized void setXCommonConfig(String str) {
    }
}
