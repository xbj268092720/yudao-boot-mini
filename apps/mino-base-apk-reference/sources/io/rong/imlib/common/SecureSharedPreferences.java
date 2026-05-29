package io.rong.imlib.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class SecureSharedPreferences implements SharedPreferences {
    private static final String TAG = SharedPreferences.class.getName();
    private Context mContext;
    private SharedPreferences mSharedPreferences;

    public static SecureSharedPreferences get(Context context, String name, int mode) {
        return new SecureSharedPreferences(context, name, mode);
    }

    public static SecureSharedPreferences get(Context context, String name) {
        return get(context, name, 0);
    }

    public static SecureSharedPreferences get(Context context) {
        return get(context, null, 0);
    }

    public SecureSharedPreferences(Context context, String name, int mode) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        if (applicationContext == null) {
            this.mContext = context;
        }
        if (TextUtils.isEmpty(name)) {
            this.mSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        } else {
            this.mSharedPreferences = context.getSharedPreferences(name, mode);
        }
    }

    @Override // android.content.SharedPreferences
    public Map<String, String> getAll() {
        Map<String, ?> all = this.mSharedPreferences.getAll();
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() != null) {
                map.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String encryptPreference(String plainText) {
        return EncryptUtil.getInstance(this.mContext).encrypt(plainText);
    }

    private String decryptPreference(String cipherText) {
        return EncryptUtil.getInstance(this.mContext).decrypt(cipherText);
    }

    @Override // android.content.SharedPreferences
    public String getString(String key, String defValue) {
        String strDecryptPreference = decryptPreference(this.mSharedPreferences.getString(key, null));
        return strDecryptPreference == null ? defValue : strDecryptPreference;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String key, Set<String> defValues) {
        Set<String> stringSet = this.mSharedPreferences.getStringSet(key, null);
        if (stringSet == null) {
            return defValues;
        }
        HashSet hashSet = new HashSet();
        Iterator<String> it = stringSet.iterator();
        while (it.hasNext()) {
            hashSet.add(decryptPreference(it.next()));
        }
        return hashSet;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        try {
            String strDecryptPreference = decryptPreference(this.mSharedPreferences.getString(key, null));
            RLog.d(TAG, "int:::key:" + key + ":" + strDecryptPreference);
            return strDecryptPreference == null ? defValue : Integer.parseInt(strDecryptPreference);
        } catch (ClassCastException e) {
            RLog.e(TAG, "getInt", e);
            return defValue;
        }
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        try {
            String strDecryptPreference = decryptPreference(this.mSharedPreferences.getString(key, null));
            return strDecryptPreference == null ? defValue : Long.parseLong(strDecryptPreference);
        } catch (ClassCastException e) {
            RLog.e(TAG, "getLong", e);
            return defValue;
        }
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        try {
            String strDecryptPreference = decryptPreference(this.mSharedPreferences.getString(key, null));
            return strDecryptPreference == null ? defValue : Float.parseFloat(decryptPreference(strDecryptPreference));
        } catch (ClassCastException e) {
            RLog.e(TAG, "getFloat", e);
            return defValue;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        try {
            String strDecryptPreference = decryptPreference(this.mSharedPreferences.getString(key, null));
            return strDecryptPreference == null ? defValue : Boolean.parseBoolean(strDecryptPreference);
        } catch (ClassCastException e) {
            RLog.e(TAG, "getBoolean", e);
            return defValue;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        return this.mSharedPreferences.contains(key);
    }

    @Override // android.content.SharedPreferences
    public Editor edit() {
        return new Editor();
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        this.mSharedPreferences.registerOnSharedPreferenceChangeListener(listener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        this.mSharedPreferences.unregisterOnSharedPreferenceChangeListener(listener);
    }

    public void handleTransition() {
        Map<String, ?> all = this.mSharedPreferences.getAll();
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            map.put(entry.getKey(), encryptPreference(entry.getValue().toString()));
        }
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.clear().apply();
        for (Map.Entry entry2 : map.entrySet()) {
            editorEdit.putString((String) entry2.getKey(), (String) entry2.getValue());
        }
        editorEdit.commit();
    }

    public final class Editor implements SharedPreferences.Editor {
        private SharedPreferences.Editor mEditor;

        private Editor() {
            this.mEditor = SecureSharedPreferences.this.mSharedPreferences.edit();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String key, String value) {
            this.mEditor.putString(key, SecureSharedPreferences.this.encryptPreference(value));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String key, Set<String> values) {
            HashSet hashSet = new HashSet();
            Iterator<String> it = values.iterator();
            while (it.hasNext()) {
                hashSet.add(SecureSharedPreferences.this.encryptPreference(it.next()));
            }
            this.mEditor.putStringSet(key, hashSet);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String key, int value) {
            this.mEditor.putString(key, SecureSharedPreferences.this.encryptPreference(Integer.toString(value)));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String key, long value) {
            this.mEditor.putString(key, SecureSharedPreferences.this.encryptPreference(Long.toString(value)));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String key, float value) {
            this.mEditor.putString(key, SecureSharedPreferences.this.encryptPreference(Float.toString(value)));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String key, boolean value) {
            this.mEditor.putString(key, SecureSharedPreferences.this.encryptPreference(Boolean.toString(value)));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String key) {
            this.mEditor.remove(key);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.mEditor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.mEditor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.mEditor.apply();
        }
    }
}
