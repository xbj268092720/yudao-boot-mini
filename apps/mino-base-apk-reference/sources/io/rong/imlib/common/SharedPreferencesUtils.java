package io.rong.imlib.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import java.io.File;

/* loaded from: classes2.dex */
public class SharedPreferencesUtils {
    private static final String IS_INIT = "isInit";
    private static final String SECURE_PRE = "secure_";
    private static final String TAG = "SharedPreferencesUtils";
    private static Context applicationContext;
    private static volatile Boolean result;

    public enum EncryptionType {
        ENCRYPTION,
        NO_ENCRYPTION
    }

    public static void init(Context applicationContext2) {
        applicationContext = applicationContext2;
    }

    /* renamed from: io.rong.imlib.common.SharedPreferencesUtils$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$common$SharedPreferencesUtils$EncryptionType;

        static {
            int[] iArr = new int[EncryptionType.values().length];
            $SwitchMap$io$rong$imlib$common$SharedPreferencesUtils$EncryptionType = iArr;
            try {
                iArr[EncryptionType.ENCRYPTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$imlib$common$SharedPreferencesUtils$EncryptionType[EncryptionType.NO_ENCRYPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static SharedPreferences getSharedPreferences(final String name, final int mode, final EncryptionType type) {
        if (AnonymousClass2.$SwitchMap$io$rong$imlib$common$SharedPreferencesUtils$EncryptionType[type.ordinal()] == 1) {
            return getSecureSharedPreferences(applicationContext, name, mode);
        }
        return get(applicationContext, name, mode);
    }

    public static SharedPreferences get(final Context context, final String name, final int mode) {
        if (getInvalid(context)) {
            FwLog.write(4, 0, FwLog.LogTag.IM_SP_ERROR.getTag(), "error", Log.getStackTraceString(new Throwable()));
            return null;
        }
        if (context == null) {
            context = applicationContext;
        }
        if (result == null) {
            try {
                result = Boolean.valueOf(context.getResources().getBoolean(context.getResources().getIdentifier("rc_secure_shared_preferences", "bool", context.getPackageName())));
            } catch (Exception unused) {
                RLog.e(TAG, "not found rc_secure_shared_preferences");
                result = false;
            }
        }
        try {
            if (!result.booleanValue()) {
                return context.getSharedPreferences(name, mode);
            }
            final SecureSharedPreferences secureSharedPreferences = SecureSharedPreferences.get(context, SECURE_PRE + name, mode);
            if (!secureSharedPreferences.getBoolean(IS_INIT, false)) {
                ExecutorFactory.getInstance().PriorityExecutor().execute(new Runnable() { // from class: io.rong.imlib.common.SharedPreferencesUtils.1
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (SharedPreferencesUtils.class) {
                            File file = new File(context.getCacheDir().getParent() + "/shared_prefs", name + ".xml");
                            if (file.exists() && !file.delete()) {
                                RLog.w(SharedPreferencesUtils.TAG, "delete failed");
                            }
                        }
                        secureSharedPreferences.edit().putBoolean(SharedPreferencesUtils.IS_INIT, true).apply();
                    }
                });
            }
            return secureSharedPreferences;
        } catch (Exception e) {
            RLog.e(TAG, "getSharedPreferences exception", e);
            return null;
        }
    }

    private static boolean getInvalid(Context context) {
        return context == null && applicationContext == null;
    }

    private static SharedPreferences getSecureSharedPreferences(Context context, String name, int mode) {
        if (context == null) {
            return null;
        }
        return SecureSharedPreferences.get(context, SECURE_PRE + name, mode);
    }

    public static String getVoIPCallInfo(SharedPreferences sp, String key, String defValue) {
        if (sp == null) {
            FwLog.write(2, 0, FwLog.LogTag.IM_SP_ERROR.getTag(), "error|key", "getVoIPCallInfo().SharedPreferences is empty", key);
            return defValue;
        }
        try {
            String string = sp.getString(key, defValue);
            if (!"null".equals(string)) {
                return string;
            }
            FwLog.write(2, 0, FwLog.LogTag.IM_SP_ERROR.getTag(), "error|key", "getVoIPCallInfo().SharedPreferences obtains null data", key);
            return defValue;
        } catch (Exception e) {
            FwLog.write(2, 0, FwLog.LogTag.IM_SP_ERROR.getTag(), "error|key", "getVoIPCallInfo().SharedPreferencesException:" + e.getMessage(), key);
            return defValue;
        }
    }

    public static String getString(SharedPreferences sp, String key, String defValue) {
        if (sp == null) {
            return defValue;
        }
        try {
            String string = sp.getString(key, defValue);
            return "null".equals(string) ? defValue : string;
        } catch (Exception unused) {
            return defValue;
        }
    }

    public static int getInt(SharedPreferences sp, String key, int defValue) {
        if (sp == null) {
            return defValue;
        }
        try {
            return sp.getInt(key, defValue);
        } catch (Exception unused) {
            return defValue;
        }
    }

    public static long getLong(SharedPreferences sp, String key, long defValue) {
        if (sp == null) {
            return defValue;
        }
        try {
            return sp.getLong(key, defValue);
        } catch (Exception unused) {
            return defValue;
        }
    }

    public static boolean getBoolean(SharedPreferences sp, String key, boolean defValue) {
        if (sp == null) {
            return defValue;
        }
        try {
            return sp.getBoolean(key, defValue);
        } catch (Exception unused) {
            return defValue;
        }
    }

    public static Boolean toBoolean(Object value) {
        if (value instanceof Boolean) {
            return (Boolean) value;
        }
        return null;
    }

    public static Integer toInteger(Object value) {
        if (value instanceof Integer) {
            return (Integer) value;
        }
        if (value instanceof Number) {
            return Integer.valueOf(((Number) value).intValue());
        }
        return null;
    }

    public static Long toLong(Object value) {
        if (value instanceof Long) {
            return (Long) value;
        }
        if (value instanceof Number) {
            return Long.valueOf(((Number) value).longValue());
        }
        return null;
    }

    public static String toString(Object value) {
        if (value instanceof String) {
            return (String) value;
        }
        return value != null ? String.valueOf(value) : "";
    }
}
