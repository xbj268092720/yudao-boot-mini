package io.rong.imlib.navigation;

import android.text.TextUtils;
import com.alipay.sdk.m.n.a;
import com.alipay.sdk.m.n.b;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.ExecutorFactory;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public class DNSResolve {
    private static final String TAG = "DNSResolve";

    private DNSResolve() {
    }

    public static String getIP(final String host) {
        if (TextUtils.isEmpty(host)) {
            return null;
        }
        try {
            return (String) ExecutorFactory.getInstance().PriorityExecutor().submit(new Callable<String>() { // from class: io.rong.imlib.navigation.DNSResolve.1
                @Override // java.util.concurrent.Callable
                public String call() throws UnknownHostException {
                    String host2 = host;
                    try {
                        if (host2.toLowerCase().startsWith(a.s) || host2.toLowerCase().startsWith(b.a)) {
                            host2 = new URL(host2).getHost();
                        }
                        InetAddress byName = InetAddress.getByName(host2);
                        if (byName != null) {
                            return byName.getHostAddress();
                        }
                        return null;
                    } catch (MalformedURLException e) {
                        FwLog.write(2, 0, FwLog.LogTag.L_DNS_PARSE_F.getTag(), "catch", "MalformedURLException");
                        RLog.e(DNSResolve.TAG, "MalformedURLException ", e);
                        return null;
                    } catch (UnknownHostException e2) {
                        FwLog.write(2, 0, FwLog.LogTag.L_DNS_PARSE_F.getTag(), "catch", "UnknownHostException");
                        RLog.e(DNSResolve.TAG, "UnknownHostException ", e2);
                        return null;
                    } catch (Exception e3) {
                        FwLog.write(2, 0, FwLog.LogTag.L_DNS_PARSE_F.getTag(), "catch|stacks", "Exception", FwLog.stackToString(e3));
                        return null;
                    }
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            RLog.e(TAG, "getIP InterruptedException");
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e) {
            RLog.e(TAG, "getIP ExecutionException", e);
            return null;
        } catch (TimeoutException unused2) {
            RLog.e(TAG, "getIP TimeoutException");
            return null;
        }
    }
}
