package xnn;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.text.format.Time;
import com.dtf.face.config.IConstValues;
import io.rong.rtslog.RtsLogConst;
import java.util.Map;

/* loaded from: classes3.dex */
public class XNNGuard {
    private static String NAME = "xGuard";
    private static String TAG = "XNNGuard";
    private static SharedPreferences sharedPreferences;

    public static class GuardInfo {
        public int crash_freq = -1;
        public int yearDay = -1;
        public int last_proc_fail_freq = -1;
    }

    private static void countCrashFreq() {
        SharedPreferences.Editor editorEdit;
        Map<String, ?> all = sharedPreferences.getAll();
        if (all == null) {
            return;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                GuardInfo info = getInfo(key);
                if (info.last_proc_fail_freq > 0 && (editorEdit = sharedPreferences.edit()) != null) {
                    editorEdit.putString(key, createGuardInfo(info.crash_freq + 1, 0, info.yearDay));
                    editorEdit.commit();
                }
            }
        }
    }

    private static String createGuardInfo(int i, int i2, int i3) {
        return i + RtsLogConst.COMMA + i2 + RtsLogConst.COMMA + i3;
    }

    private static Context getContext() {
        return null;
    }

    private static GuardInfo getInfo(String str) {
        String[] strArrSplit;
        GuardInfo guardInfo = new GuardInfo();
        try {
            String string = sharedPreferences.getString(str, "");
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(RtsLogConst.COMMA)) != null && strArrSplit.length == 3) {
                guardInfo.crash_freq = Integer.parseInt(strArrSplit[0]);
                guardInfo.last_proc_fail_freq = Integer.parseInt(strArrSplit[1]);
                guardInfo.yearDay = Integer.parseInt(strArrSplit[2]);
            }
        } catch (Throwable unused) {
        }
        return guardInfo;
    }

    private static synchronized void init() {
        SharedPreferences.Editor editorEdit;
        if (sharedPreferences != null) {
            return;
        }
        try {
            Context context = getContext();
            if (context != null) {
                if (sharedPreferences == null) {
                    sharedPreferences = context.getSharedPreferences(NAME, 0);
                }
                if (sharedPreferences == null) {
                    return;
                }
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                String str = packageInfo != null ? packageInfo.versionName : "10.1.65";
                if (!sharedPreferences.getString(IConstValues.VERSION, "null").equals(str) && (editorEdit = sharedPreferences.edit()) != null) {
                    editorEdit.clear();
                    editorEdit.putString(IConstValues.VERSION, str);
                    editorEdit.commit();
                }
                countCrashFreq();
            }
        } catch (Throwable unused) {
        }
    }

    public static synchronized boolean startGuard(byte[] bArr, int i, int i2) {
        Time time;
        String str;
        SharedPreferences.Editor editorEdit;
        String strCreateGuardInfo;
        SharedPreferences.Editor editorEdit2;
        if (sharedPreferences == null) {
            init();
        }
        if (sharedPreferences == null || bArr == null) {
            return true;
        }
        try {
            time = new Time();
            time.setToNow();
            str = new String(bArr, "utf-8");
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        GuardInfo info = getInfo(str);
        int i3 = info.crash_freq;
        if (i3 == -1) {
            editorEdit2 = sharedPreferences.edit();
            if (editorEdit2 != null) {
                editorEdit2.putString(str, createGuardInfo(0, 1, time.yearDay));
                editorEdit2.commit();
            }
        } else {
            if (i3 >= i) {
                int i4 = time.yearDay - info.yearDay;
                if (i4 < 0) {
                    i4 += 365;
                }
                if (i4 < i2) {
                    XNNBehavor.seedErr(XNNBehavor.EJAVA_XGUARD_PROTECT_SUCC);
                    return false;
                }
                editorEdit = sharedPreferences.edit();
                if (editorEdit != null) {
                    strCreateGuardInfo = createGuardInfo(0, info.last_proc_fail_freq + 1, time.yearDay);
                    editorEdit.putString(str, strCreateGuardInfo);
                    editorEdit2 = editorEdit;
                }
            } else {
                editorEdit = sharedPreferences.edit();
                if (editorEdit != null) {
                    strCreateGuardInfo = createGuardInfo(info.crash_freq, info.last_proc_fail_freq + 1, time.yearDay);
                    editorEdit.putString(str, strCreateGuardInfo);
                    editorEdit2 = editorEdit;
                }
            }
            editorEdit2.commit();
        }
        return true;
    }

    public static synchronized void stopGuard(byte[] bArr) {
        Time time;
        SharedPreferences.Editor editorEdit;
        try {
            time = new Time();
        } catch (Throwable unused) {
        }
        if (bArr == null) {
            return;
        }
        time.setToNow();
        String str = new String(bArr, "utf-8");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        GuardInfo info = getInfo(str);
        if (info.crash_freq != -1 && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putString(str, createGuardInfo(info.crash_freq, info.last_proc_fail_freq - 1, time.yearDay));
            editorEdit.commit();
        }
    }
}
