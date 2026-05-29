package io.rong.push.pushconfig;

import android.content.Context;
import android.text.TextUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.DeviceUtils;
import io.rong.push.PushEventListener;
import io.rong.push.PushType;
import io.rong.push.RongPushClient;
import io.rong.push.TokenBean;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.RLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class PushConfigCenter {
    private static final long FCM_EXPIRED_TIME = 7200000;
    private static final String TAG = "PushConfigCenter";

    public List<PushType> getPreferPushType(Context context, PushConfig pushConfig) {
        ArrayList arrayList = new ArrayList();
        Set<PushType> enabledPushTypes = pushConfig.getEnabledPushTypes();
        String lowerCase = DeviceUtils.getDeviceManufacturer().toLowerCase();
        boolean z = false;
        if (enabledPushTypes != null && !enabledPushTypes.isEmpty()) {
            for (PushType pushType : enabledPushTypes) {
                if (pushType == PushType.GOOGLE_FCM) {
                    arrayList.add(pushType);
                } else {
                    String[] strArrSplit = pushType.getOs().split("\\|");
                    int length = strArrSplit.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (lowerCase.contains(strArrSplit[i])) {
                            arrayList.add(pushType);
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        if (pushConfig.isEnableRongPush()) {
            for (TokenBean tokenBean : PushCacheHelper.getInstance().getToken(context)) {
                if (tokenBean.isReport() && !tokenBean.getType().equals(PushType.RONG)) {
                    z = true;
                }
            }
            if (!z) {
                arrayList.add(PushType.RONG);
            }
        }
        return arrayList;
    }

    public boolean isNeedReportToken(Context context, final PushType pushType, final String token) {
        List<TokenBean> token2 = PushCacheHelper.getInstance().getToken(context);
        boolean zIsNeedReport = isNeedReport(context, token2, pushType, token);
        if (zIsNeedReport) {
            updateCacheToken(context, token2);
        } else {
            RLog.d(TAG, "token is same with cached, do nothing!");
        }
        return zIsNeedReport;
    }

    private boolean isNeedReport(Context context, List<TokenBean> tokenList, final PushType pushType, final String token) {
        if (!TextUtils.equals(PushCacheHelper.getInstance().getReportedPushSdkVersion(context), RongCoreClient.getVersion())) {
            updateTokenBean(tokenList, pushType, token);
            return true;
        }
        if (PushCacheHelper.getInstance().getConfigPushType(context).equals(PushType.RONG) && !pushType.equals(PushType.RONG)) {
            updateTokenBean(tokenList, pushType, token);
            return true;
        }
        String token2 = getToken(tokenList, pushType);
        if (TextUtils.isEmpty(token2)) {
            updateTokenBean(tokenList, pushType, token);
            return true;
        }
        if (!token2.equals(token)) {
            updateTokenBean(tokenList, pushType, token);
            return true;
        }
        if (PushType.RONG.equals(pushType)) {
            for (TokenBean tokenBean : tokenList) {
                if (PushType.RONG.equals(tokenBean.getType()) && !tokenBean.isReport()) {
                    return true;
                }
            }
            return false;
        }
        Iterator<TokenBean> it = tokenList.iterator();
        while (it.hasNext()) {
            if (!it.next().isReport()) {
                return true;
            }
        }
        return false;
    }

    private void updateCacheToken(Context context, List<TokenBean> list) {
        boolean z;
        PushEventListener pushEventListener = RongPushClient.getPushEventListener();
        if ((pushEventListener != null ? pushEventListener.onStartTokenReport(list) : null) != null) {
            list = pushEventListener.onStartTokenReport(list);
            RLog.e(TAG, "onStartTokenReport returned a non-null list.");
            z = true;
        } else {
            z = false;
        }
        if (list == null) {
            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param("info", "list is null, return.").add("isPerform", Boolean.valueOf(z)));
        } else {
            PushCacheHelper.getInstance().saveToken(context, list);
            PushCacheHelper.getInstance().saveReportedPushSdkVersion(context, RongCoreClient.getVersion());
        }
    }

    public static String getToken(List<TokenBean> list, PushType type) {
        for (TokenBean tokenBean : list) {
            if (tokenBean.getType().equals(type)) {
                return tokenBean.getToken();
            }
        }
        return null;
    }

    public static void updateTokenBean(List<TokenBean> list, PushType type, String token) {
        for (TokenBean tokenBean : list) {
            if (tokenBean.getType().equals(type)) {
                tokenBean.setToken(token);
                return;
            }
        }
        list.add(0, new TokenBean(type, token));
    }

    public static List<TokenBean> updateTokenBeanReport(List<TokenBean> list, Map<String, String> failMap) {
        for (TokenBean tokenBean : list) {
            if (!failMap.containsKey(tokenBean.getType().getName())) {
                tokenBean.updateReport();
            }
        }
        return list;
    }

    public static boolean containsType(List<TokenBean> list, PushType type) {
        Iterator<TokenBean> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getType().equals(type)) {
                return true;
            }
        }
        return false;
    }
}
