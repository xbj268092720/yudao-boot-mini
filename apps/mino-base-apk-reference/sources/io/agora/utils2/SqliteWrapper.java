package io.agora.utils2;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import android.text.TextUtils;
import io.agora.utils2.internal.Logging;
import java.io.File;

/* loaded from: classes2.dex */
class SqliteWrapper {
    private static final String TAG = "SQLITE";
    private final Object lock = new Object();
    private SQLiteDatabase db = null;

    static class StorageItem {
        long actualSize;
        byte[] data;
        long expired;
        String key;

        public StorageItem() {
            this.key = null;
            this.data = null;
            this.actualSize = 0L;
            this.expired = 0L;
        }

        public StorageItem(String key, byte[] data, long size, long exp) {
            this.key = key;
            this.data = data;
            this.actualSize = size;
            this.expired = exp;
        }

        public long getActualSize() {
            return this.actualSize;
        }

        public byte[] getData() {
            return this.data;
        }

        public long getExpired() {
            return this.expired;
        }

        public String getKey() {
            return this.key;
        }
    }

    private boolean executeCommandOnPath(String path, String cmd) {
        if (!isDatabaseValid() || !isPathValid(path)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                try {
                    this.db.execSQL(cmd);
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    private boolean isDatabaseValid() {
        SQLiteDatabase sQLiteDatabase = this.db;
        return (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || this.db.isReadOnly()) ? false : true;
    }

    private boolean isPathValid(String path) {
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        for (int i = 0; i < path.length(); i++) {
            char cCharAt = path.charAt(i);
            if (cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\'' || cCharAt == ';') {
                return false;
            }
        }
        return !path.toLowerCase().contains("sqlite_master");
    }

    public void close() {
        if (isDatabaseValid()) {
            synchronized (this.lock) {
                this.db.close();
                this.db = null;
            }
        }
    }

    boolean delete(String path, String key) {
        if (!isDatabaseValid() || !isPathValid(path) || !isPathValid(key)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                this.db.execSQL("delete from \"" + path + "\" where key = \"" + key + "\";");
            } catch (Exception unused) {
                return false;
            }
        }
        return true;
    }

    public void dispose() {
        synchronized (this.lock) {
            SQLiteDatabase sQLiteDatabase = this.db;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.db.close();
            }
            this.db = null;
        }
    }

    boolean drop(String path) {
        return executeCommandOnPath(path, "drop table if exists \"" + path + "\";");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076 A[Catch: all -> 0x005a, TryCatch #3 {, blocks: (B:9:0x0015, B:11:0x0021, B:14:0x002b, B:35:0x0069, B:39:0x0076, B:40:0x0078, B:37:0x006d, B:15:0x002f, B:17:0x0035, B:20:0x003c, B:22:0x0041, B:25:0x004e, B:32:0x005d), top: B:46:0x0015, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String[] findAllTableNames() {
        String[] strArr;
        String[] strArr2;
        Cursor cursorRawQuery;
        int count;
        String str;
        String str2;
        if (!isDatabaseValid()) {
            Logging.w(TAG, "database is invalid");
            return new String[0];
        }
        synchronized (this.lock) {
            strArr = null;
            try {
                cursorRawQuery = this.db.rawQuery("select DISTINCT tbl_name from sqlite_master;", new String[0]);
            } catch (Exception unused) {
                strArr2 = null;
            }
            if (cursorRawQuery != 0) {
                try {
                    count = cursorRawQuery.getCount();
                } catch (Exception unused2) {
                    strArr2 = null;
                    strArr = cursorRawQuery;
                    Logging.w(TAG, "findAllTableNames exception");
                    String[] strArr3 = strArr2;
                    cursorRawQuery = strArr;
                    strArr = strArr3;
                    if (cursorRawQuery != 0) {
                    }
                }
                if (count != 0) {
                    if (!cursorRawQuery.isClosed() && cursorRawQuery.moveToFirst()) {
                        strArr = new String[count];
                        for (int i = 0; i < count; i++) {
                            strArr[i] = cursorRawQuery.getString(0);
                            if (!cursorRawQuery.moveToNext()) {
                                break;
                            }
                        }
                    }
                    if (cursorRawQuery != 0) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception unused3) {
                            Logging.w(TAG, "cursor close exception");
                        }
                        if (strArr == null) {
                            strArr = new String[0];
                        }
                    } else if (strArr == null) {
                    }
                }
                str = TAG;
                str2 = "findAllTableNames table count is zero";
            } else {
                str = TAG;
                str2 = "findAllTableNames cursor is null";
            }
            Logging.w(str, str2);
            if (cursorRawQuery != 0) {
            }
        }
        return strArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1 A[Catch: all -> 0x00a7, TryCatch #2 {, blocks: (B:17:0x003f, B:20:0x004b, B:24:0x0054, B:28:0x005f, B:51:0x00b2, B:56:0x00c1, B:59:0x00c5, B:60:0x00cb, B:62:0x00cd, B:63:0x00d2, B:53:0x00b6, B:30:0x006b, B:32:0x0079, B:34:0x007f, B:37:0x0086, B:38:0x008a, B:39:0x0093, B:42:0x009c), top: B:68:0x003f, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    StorageItem load(String query, String cmd, boolean testSize) {
        byte[] bArr;
        Cursor cursor;
        byte[] bArr2;
        Cursor cursorRawQuery;
        long length;
        long j;
        ?? r3;
        boolean z;
        if (!isDatabaseValid()) {
            Logging.w(TAG, "database is invalid");
            return new StorageItem();
        }
        if (TextUtils.isEmpty(query)) {
            Logging.w(TAG, "query is invalid");
            return new StorageItem();
        }
        if (TextUtils.isEmpty(cmd)) {
            Logging.w(TAG, "cmd is invalid");
            return new StorageItem();
        }
        synchronized (this.lock) {
            byte[] blob = null;
            try {
                cursorRawQuery = this.db.rawQuery(query, new String[0]);
                if (cursorRawQuery != null) {
                    try {
                        z = cursorRawQuery.getCount() > 0;
                        cursorRawQuery.close();
                        cursorRawQuery = null;
                    } catch (Exception unused) {
                        cursor = cursorRawQuery;
                        bArr = null;
                        bArr2 = bArr;
                        cursorRawQuery = cursor;
                        length = 0;
                        j = 0;
                        r3 = blob;
                        if (cursorRawQuery != null) {
                        }
                        if (length != 0) {
                        }
                        return new StorageItem();
                    }
                } else {
                    z = false;
                }
            } catch (Exception unused2) {
                bArr = null;
                cursor = null;
            }
            if (z) {
                cursorRawQuery = this.db.rawQuery(cmd, new String[0]);
                if (!cursorRawQuery.isClosed() && cursorRawQuery.moveToFirst() && cursorRawQuery.getCount() == 1) {
                    ?? string = cursorRawQuery.getString(0);
                    try {
                        blob = cursorRawQuery.getBlob(1);
                        long j2 = cursorRawQuery.getLong(2);
                        length = blob.length > 524288 ? 524288L : blob.length;
                        j = j2;
                        r3 = string;
                        bArr2 = blob;
                    } catch (Exception unused3) {
                        cursor = cursorRawQuery;
                        bArr = blob;
                        blob = string;
                        bArr2 = bArr;
                        cursorRawQuery = cursor;
                        length = 0;
                        j = 0;
                        r3 = blob;
                        if (cursorRawQuery != null) {
                        }
                        if (length != 0) {
                        }
                        return new StorageItem();
                    }
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused4) {
                        Logging.w(TAG, "cursor close exception");
                    }
                }
                if (length != 0 && bArr2.length != 0) {
                    return new StorageItem(r3, bArr2, length, j);
                }
                return new StorageItem();
            }
            Logging.w(TAG, "table is not exist");
            length = 0;
            j = 0;
            r3 = 0;
            bArr2 = null;
            if (cursorRawQuery != null) {
            }
            if (length != 0) {
                return new StorageItem(r3, bArr2, length, j);
            }
            return new StorageItem();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007d A[Catch: all -> 0x006b, TryCatch #2 {, blocks: (B:13:0x0020, B:15:0x002a, B:17:0x0030, B:20:0x0037, B:22:0x0040, B:26:0x0059, B:25:0x0057, B:34:0x0070, B:38:0x007d, B:39:0x007f, B:36:0x0074), top: B:46:0x0020, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    StorageItem[] loadWholeTable(String cmd) {
        StorageItem[] storageItemArr;
        Cursor cursorRawQuery;
        String str;
        String str2;
        if (!isDatabaseValid()) {
            str = TAG;
            str2 = "database is invalid";
        } else {
            if (!TextUtils.isEmpty(cmd)) {
                synchronized (this.lock) {
                    storageItemArr = null;
                    try {
                        cursorRawQuery = this.db.rawQuery(cmd, new String[0]);
                        if (cursorRawQuery != null) {
                            try {
                                if (!cursorRawQuery.isClosed() && cursorRawQuery.moveToFirst()) {
                                    int count = cursorRawQuery.getCount();
                                    storageItemArr = new StorageItem[count];
                                    for (int i = 0; i < count; i++) {
                                        String string = cursorRawQuery.getString(0);
                                        byte[] blob = cursorRawQuery.getBlob(1);
                                        storageItemArr[i] = new StorageItem(string, blob, blob.length > 524288 ? 524288L : blob.length, cursorRawQuery.getLong(2));
                                        if (!cursorRawQuery.moveToNext()) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                        cursorRawQuery = null;
                    }
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception unused3) {
                            Logging.w(TAG, "cursor close exception");
                        }
                        if (storageItemArr == null) {
                            storageItemArr = new StorageItem[0];
                        }
                    } else if (storageItemArr == null) {
                    }
                }
                return storageItemArr;
            }
            str = TAG;
            str2 = "cmd is invalid";
        }
        Logging.w(str, str2);
        return new StorageItem[0];
    }

    public boolean open(String path) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        if (!isPathValid(path)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        SQLiteDatabase.OpenParams.Builder builder = new SQLiteDatabase.OpenParams.Builder();
                        builder.setOpenFlags(268435456);
                        builder.setJournalMode("off");
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(new File(path), builder.build());
                    } else {
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(path, null, 268435456);
                    }
                    this.db = sQLiteDatabaseOpenDatabase;
                    try {
                        this.db.execSQL("PRAGMA TEMP_STORE = MEMORY;");
                        this.db.execSQL("PRAGMA SYNCHRONOUS = OFF;");
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (this.db.isOpen()) {
                            this.db.close();
                        }
                        this.db = null;
                        Logging.d(TAG, "Can not open database: " + path);
                        return false;
                    }
                } catch (Exception unused) {
                    SQLiteDatabase sQLiteDatabase = this.db;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                        this.db.close();
                    }
                    this.db = null;
                    Logging.d(TAG, "Can not open database: " + path);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    long save(String path, String key, byte[] buffer, long expired) {
        SQLiteStatement sQLiteStatementCompileStatement;
        long length = 0;
        if (!isPathValid(path) || !isPathValid(key) || buffer == null || buffer.length == 0 || buffer.length >= 524288 || !touch(path)) {
            return 0L;
        }
        synchronized (this.lock) {
            String str = "replace into \"" + path + "\" (key, value, expired) values (\"" + key + "\", ?, " + expired + ");";
            this.db.beginTransaction();
            try {
                sQLiteStatementCompileStatement = this.db.compileStatement(str);
                try {
                    sQLiteStatementCompileStatement.bindBlob(1, buffer);
                    sQLiteStatementCompileStatement.execute();
                    length = buffer.length;
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                sQLiteStatementCompileStatement = null;
            }
            this.db.setTransactionSuccessful();
            this.db.endTransaction();
            if (sQLiteStatementCompileStatement != null) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return length;
    }

    boolean touch(String path) {
        return executeCommandOnPath(path, "create table if not exists \"" + path + "\" (key text primary key, value text, expired INTEGER);");
    }
}
