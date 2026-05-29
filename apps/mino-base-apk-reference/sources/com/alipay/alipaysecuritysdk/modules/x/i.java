package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.manager.ApdidManager;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* compiled from: UpdateManager.java */
/* loaded from: classes.dex */
public class i {
    public Context a;

    public i(Context context) {
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(Map<String, String> map, String str) {
        boolean z;
        String str2;
        boolean z2;
        long j;
        long j2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int iRandom = ((int) (Math.random() * 24.0d * 60.0d * 60.0d)) * 1;
        for (int i = 0; i < 3; i++) {
            try {
                String[] strArrSplit = strArr[i].split(" ");
                if (strArrSplit != null && strArrSplit.length == 2) {
                    Date date = new Date();
                    Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                    Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                    String str3 = "startTime = " + simpleDateFormat.format(date2);
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date3);
                    calendar.add(13, iRandom);
                    Date time = calendar.getTime();
                    String str4 = "delayTime = " + simpleDateFormat.format(time);
                    if (date.after(date2) && date.before(time)) {
                        String str5 = "current time:" + simpleDateFormat.format(date) + " is in rush hour.";
                        z = true;
                        break;
                    }
                    String str6 = "current time:" + simpleDateFormat.format(date) + " is NOT in rush hour.";
                }
            } catch (Throwable th) {
                z.a.e("SEC_SDK-apdid", "Unexpected error happened while judge whether now is in rush hour.", th);
            }
        }
        z = false;
        Context context = this.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(r.a(context, str, "apse_degrade"));
        boolean z3 = h.a((List<String>) arrayList) || h.a((List<String>) new g());
        if (z || z3) {
            return h.d(ApdidManager.getInstance().getLocalToken(str));
        }
        synchronized (m.class) {
            m.a.remove(str);
        }
        String strA = m.a(this.a, str, map);
        synchronized (s.class) {
            Map<String, t> map2 = s.a;
            if (map2.containsKey(str)) {
                str2 = map2.get(str).b;
                if (!h.e(str2)) {
                    str2 = "";
                }
            }
        }
        if (!h.c(strA, str2)) {
            String str7 = "old device hash:" + str2;
            String str8 = "new device hash:" + strA;
            return true;
        }
        String strA2 = h.a(map, "tid");
        String strA3 = h.a(map, "utdid");
        if (h.e(strA2) && !h.c(strA2, s.b(str))) {
            return true;
        }
        if (h.e(strA3) && !h.c(strA3, s.c(str))) {
            return true;
        }
        Context context2 = this.a;
        synchronized (s.class) {
            long j3 = 0;
            long j4 = 86400000;
            try {
                String strA4 = r.a(context2, str, "update_time_interval");
                if (h.e(strA4)) {
                    try {
                        j2 = Long.parseLong(strA4);
                    } catch (Exception e) {
                        z.a.e("SEC_SDK-tool", e);
                    }
                    if (j2 >= 0) {
                        j4 = j2;
                    }
                } else {
                    j2 = 86400000;
                    if (j2 >= 0) {
                    }
                }
            } catch (Throwable unused) {
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    String strA5 = n0.a(context2, "vkeyid_settings", "vkey_valid" + str);
                    if (!h.d(strA5)) {
                        j3 = Long.parseLong(strA5);
                    }
                } catch (Throwable th2) {
                    z.a.e("SEC_SDK-tool", th2);
                }
                String str9 = "TokenStorageCache::isTokenValid current time = " + jCurrentTimeMillis;
                String str10 = "TokenStorageCache::isTokenValid last    time = " + j3;
                j = jCurrentTimeMillis - j3;
                String str11 = "TokenStorageCache::isTokenValid time   diff  = " + j;
                String str12 = "TokenStorageCache::isTokenValid found timeInterval = " + j4;
            } catch (Throwable th3) {
                z.a.e("SEC_SDK-apdid", th3);
            }
            z2 = Math.abs(j) < j4;
        }
        return !z2 || h.d(ApdidManager.getInstance().getLocalToken(str));
    }
}
