package io.rong.imlib;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.m.n.a;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.model.CmpData;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.navigation.NegotiateConnectionType;
import io.rong.rtslog.RtsLogConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class CMPStrategy {
    private static final String TAG = "CMPStrategy";
    private Context context;
    private volatile boolean isConnectedState;
    private String connectNetInfo = "";
    private List<CmpData> cmpDataList = new ArrayList();

    private static class SingletonHolder {
        private static final CMPStrategy sIns = new CMPStrategy();

        private SingletonHolder() {
        }
    }

    public static CMPStrategy getInstance() {
        return SingletonHolder.sIns;
    }

    void setEnvironment(Context context) {
        synchronized (this) {
            this.context = context;
        }
    }

    public void onGetCmpEntriesFromNavi() {
        synchronized (this) {
            List<CmpData> connectionCmpDataList = NavigationCacheHelper.getConnectionCmpDataList(this.context);
            boolean zCompareCmpList = compareCmpList(this.cmpDataList, connectionCmpDataList);
            if (!zCompareCmpList) {
                this.cmpDataList = connectionCmpDataList;
            }
            RLog.d(TAG, "get cmp list from navi:" + zCompareCmpList + RtsLogConst.COMMA + this.cmpDataList);
        }
    }

    void onConnected() {
        this.connectNetInfo = DeviceUtils.getNetworkType(this.context);
        this.isConnectedState = true;
    }

    void updateSuccessCmpData(String cmp, int protocol) {
        if (TextUtils.isEmpty(cmp)) {
            RLog.d(TAG, "updateSuccessCmpData cmp empty");
            return;
        }
        synchronized (this) {
            RLog.d(TAG, "updateSuccessCmpData start cmp:" + cmp + ",protocol:" + protocol + ",list:" + this.cmpDataList);
            ArrayList arrayList = new ArrayList(this.cmpDataList);
            for (CmpData cmpData : arrayList) {
                if (cmp.equals(cmpData.addr) && protocol == cmpData.protocol) {
                    CmpData cmpDataMaxWeightCmp = maxWeightCmp(arrayList);
                    if (cmpDataMaxWeightCmp != null && !TextUtils.equals(cmpDataMaxWeightCmp.addr, cmpData.addr)) {
                        cmpData.weight = cmpDataMaxWeightCmp.weight + 1;
                    }
                    RLog.d(TAG, "updateSuccessCmpData end cmp:" + cmp + ",protocol:" + protocol + ",list:" + this.cmpDataList);
                    return;
                }
            }
        }
    }

    void updateErrorCmpData() {
        synchronized (this) {
            String str = TAG;
            RLog.d(str, "updateErrorCmpData start list:" + this.cmpDataList);
            CmpData cmpDataMaxWeightCmp = maxWeightCmp(this.cmpDataList);
            if (cmpDataMaxWeightCmp != null) {
                cmpDataMaxWeightCmp.weight = minWeight(this.cmpDataList) - 1;
            }
            RLog.d(str, "updateErrorCmpData end list :" + this.cmpDataList);
        }
    }

    CmpData maxWeightCmp(List<CmpData> cmpDataList) {
        CmpData cmpData = null;
        if (cmpDataList != null && !cmpDataList.isEmpty()) {
            for (CmpData cmpData2 : new ArrayList(cmpDataList)) {
                if (cmpData == null || cmpData2.weight > cmpData.weight) {
                    cmpData = cmpData2;
                }
            }
        }
        return cmpData;
    }

    int minWeight(List<CmpData> cmpDataList) {
        if (cmpDataList == null || cmpDataList.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        Iterator it = new ArrayList(cmpDataList).iterator();
        int iMin = Integer.MAX_VALUE;
        while (it.hasNext()) {
            iMin = Math.min(((CmpData) it.next()).weight, iMin);
        }
        return iMin;
    }

    boolean compareCmpList(List<CmpData> source, List<CmpData> target) {
        if ((source == null || source.isEmpty()) && (target == null || target.isEmpty())) {
            return true;
        }
        if (source == null || target == null || source.size() != target.size()) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (CmpData cmpData : source) {
            if (cmpData != null) {
                hashSet.add(cmpData.addr + "" + cmpData.protocol);
            }
        }
        for (CmpData cmpData2 : target) {
            if (cmpData2 != null) {
                hashSet.remove(cmpData2.addr + "" + cmpData2.protocol);
            }
        }
        if (hashSet.isEmpty()) {
            RLog.d(TAG, "get cmp list from navi is same to current");
            return true;
        }
        hashSet.clear();
        return false;
    }

    public List<CmpData> getCmpList() {
        List<CmpData> list;
        synchronized (this) {
            updateCmpDataList();
            list = this.cmpDataList;
        }
        return list;
    }

    public boolean isQuicForConnectedCmp() {
        CmpData cmpDataMaxWeightCmp = maxWeightCmp(this.cmpDataList);
        return cmpDataMaxWeightCmp != null && cmpDataMaxWeightCmp.protocol == NegotiateConnectionType.CONN_QUIC.getType();
    }

    private void updateCmpDataList() {
        List<CmpData> list;
        String networkType = DeviceUtils.getNetworkType(this.context);
        if ((TextUtils.isEmpty(this.connectNetInfo) || networkType.equals(this.connectNetInfo)) && (list = this.cmpDataList) != null && !list.isEmpty()) {
            RLog.d(TAG, "getCmpEntries from cache." + this.connectNetInfo + "，" + networkType);
        } else {
            RLog.d(TAG, "getCmpEntries from SP." + this.connectNetInfo + "，" + networkType);
            this.cmpDataList = NavigationCacheHelper.getConnectionCmpDataList(this.context);
        }
    }

    public boolean isCMPValid(String cmp) {
        if (TextUtils.isEmpty(cmp)) {
            return false;
        }
        if (!cmp.startsWith(a.s)) {
            cmp = "http://" + cmp;
        }
        try {
            URL url = new URL(cmp);
            if (url.getHost() != null) {
                if (url.getPort() >= 0) {
                    return true;
                }
            }
        } catch (MalformedURLException e) {
            RLog.e(TAG, e.toString());
        }
        return false;
    }

    void clearCache(Context context) {
        synchronized (this) {
            this.cmpDataList.clear();
            NavigationCacheHelper.clearCache(context);
        }
    }
}
