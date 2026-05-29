package io.rong.imlib.cloudcontroller;

import android.content.Context;
import android.text.TextUtils;
import io.rong.common.LibStorageUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.thread.DownloadThreadPool;
import io.rong.imlib.thread.IAction;
import io.rong.message.QueryContentMessage;
import io.rong.message.QueryUidMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
final class DbModule {
    private static final String TAG = "CloudDbModule";
    private DbQueryListener mListener;

    private String testGetDbPath() {
        return "/data/data/cn.rongcloud.im/files/n19jmcy59f1q9/R0zowp7aX/storage";
    }

    DbModule() {
    }

    void start(CloudUploadLogModel model) {
        if (model == null) {
            RLog.d(TAG, "start error: mModel is null");
        } else {
            queryUidAllIfNeed(model);
            queryContentAllIfNeed(model);
        }
    }

    void setQueryListener(DbQueryListener listener) {
        if (listener == null) {
            return;
        }
        this.mListener = listener;
    }

    private void queryUidAllIfNeed(CloudUploadLogModel model) {
        List<UploadLogUidTask> listPopUploadLogUidTaskList = model.popUploadLogUidTaskList();
        if (listPopUploadLogUidTaskList.isEmpty()) {
            RLog.d(TAG, "queryUidAllIfNeed: uidTaskList is empty");
            return;
        }
        Iterator<UploadLogUidTask> it = listPopUploadLogUidTaskList.iterator();
        while (it.hasNext()) {
            queryUidOneIfNeed(it.next());
        }
    }

    private void queryUidOneIfNeed(UploadLogUidTask uidTask) {
        final List<String> dbPathList = getDbPathList(CloudController.getAppKey(), uidTask.getUserId());
        if (dbPathList.isEmpty()) {
            RLog.d(TAG, "queryUidOneIfNeed: dbPathList is empty");
            return;
        }
        final QueryUidMessage uidMessage = uidTask.getUidMessage();
        if (uidMessage == null) {
            RLog.d(TAG, "queryUidOneIfNeed: queryUidMessage is null");
        } else {
            DownloadThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.DbModule.1
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    DbModule.this.doQueryUidAsync(dbPathList, uidMessage);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doQueryUidAsync(List<String> dbPathList, QueryUidMessage queryUidMessage) {
        for (int i = 0; i < dbPathList.size(); i++) {
            String str = dbPathList.get(i);
            if (TextUtils.isEmpty(str)) {
                RLog.d(TAG, "doQueryUidAsync: dbPath is empty");
            } else {
                DbHelper dbHelper = new DbHelper();
                dbHelper.open(str);
                dbHelper.queryMessageUidList(queryUidMessage, this.mListener);
                dbHelper.destroy();
            }
        }
    }

    private void queryContentAllIfNeed(CloudUploadLogModel model) {
        List<UploadLogContentTask> listPopUploadLogContentTaskList = model.popUploadLogContentTaskList();
        if (listPopUploadLogContentTaskList.isEmpty()) {
            RLog.d(TAG, "queryContentAllIfNeed: contentTaskList is empty");
            return;
        }
        Iterator<UploadLogContentTask> it = listPopUploadLogContentTaskList.iterator();
        while (it.hasNext()) {
            queryContentOneIfNeed(it.next());
        }
    }

    private void queryContentOneIfNeed(UploadLogContentTask contentTask) {
        final List<String> dbPathList = getDbPathList(CloudController.getAppKey(), contentTask.getUserId());
        if (dbPathList.isEmpty()) {
            RLog.d(TAG, "queryContentAllIfNeed: dbPathList is empty");
            return;
        }
        final QueryContentMessage contentMessage = contentTask.getContentMessage();
        if (contentMessage == null) {
            RLog.d(TAG, "queryContentAllIfNeed: queryContentMessage is null");
        } else {
            DownloadThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.DbModule.2
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    DbModule.this.doQueryContentAsync(dbPathList, contentMessage);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doQueryContentAsync(List<String> dbPathList, QueryContentMessage queryContentMessage) {
        for (int i = 0; i < dbPathList.size(); i++) {
            String str = dbPathList.get(i);
            if (TextUtils.isEmpty(str)) {
                RLog.d(TAG, "doQueryContentAsync: dbPath is empty");
            } else {
                DbHelper dbHelper = new DbHelper();
                dbHelper.open(str);
                dbHelper.queryMessage(queryContentMessage, this.mListener);
                dbHelper.destroy();
            }
        }
    }

    private List<String> getDbPathList(String appKey, String userId) {
        RLog.d(TAG, "getDbPathList: appKey = " + appKey + " userId = " + userId);
        ArrayList arrayList = new ArrayList();
        Context context = CloudController.getContext();
        if (context == null) {
            RLog.d(TAG, "getDbPathList: context is null");
            return arrayList;
        }
        if (TextUtils.isEmpty(appKey)) {
            RLog.d(TAG, "getDbPathList: appKey is empty");
            return arrayList;
        }
        File filesDir = context.getFilesDir();
        if (filesDir == null || !filesDir.exists()) {
            RLog.d(TAG, "getDbPathList: fileDir is null or not exists");
            return arrayList;
        }
        if (!TextUtils.isEmpty(userId)) {
            String explicitDbPath = getExplicitDbPath(filesDir, appKey, userId);
            if (TextUtils.isEmpty(explicitDbPath)) {
                RLog.d(TAG, "getDbPathList: path is empty");
                return arrayList;
            }
            arrayList.add(explicitDbPath);
            return arrayList;
        }
        return getImplicitDbPathList(filesDir, appKey);
    }

    private String getExplicitDbPath(File fileDir, String appKey, String userId) {
        try {
            File file = new File(fileDir, appKey);
            if (!file.exists()) {
                RLog.d(TAG, "getExplicitDbPath: appKeyDir is null or not exists");
                return "";
            }
            File file2 = new File(file, userId);
            if (!file2.exists()) {
                RLog.d(TAG, "getExplicitDbPath: userIdDir is null or not exists");
                return "";
            }
            File file3 = new File(file2, LibStorageUtils.DB_STORAGE);
            if (!file3.exists()) {
                RLog.d(TAG, "getExplicitDbPath: dbDir is null or not exists");
                return "";
            }
            RLog.d(TAG, "getExplicitDbPath: dbDir = " + file3.getPath());
            return file3.getPath();
        } catch (Exception e) {
            e.printStackTrace();
            RLog.d(TAG, "getExplicitDbPath: " + e.getMessage() + "\t stacks = " + Arrays.toString(e.getStackTrace()));
            RLog.d(TAG, "getExplicitDbPath: path = ");
            return "";
        }
    }

    private List<String> getImplicitDbPathList(File fileDir, String appKey) {
        File file;
        ArrayList arrayList = new ArrayList();
        try {
            file = new File(fileDir, appKey);
        } catch (Exception e) {
            e.printStackTrace();
            RLog.d(TAG, "getImplicitDbPathList: " + e.getMessage() + "\t stacks = " + Arrays.toString(e.getStackTrace()));
        }
        if (!file.exists()) {
            RLog.d(TAG, "getImplicitDbPathList: appKeyDir is null or not exists");
            return arrayList;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2 == null || !file2.exists()) {
                    RLog.d(TAG, "getImplicitDbPathList: subFile is null or not exists");
                } else {
                    File file3 = new File(file2, LibStorageUtils.DB_STORAGE);
                    if (!file3.exists()) {
                        RLog.d(TAG, "getImplicitDbPathList: dbDir is null or not exists");
                    } else {
                        arrayList.add(file3.getPath());
                    }
                }
            }
            RLog.d(TAG, "getImplicitDbPathList: list = " + arrayList);
            return arrayList;
        }
        RLog.d(TAG, "getImplicitDbPathList: subFiles is null or empty");
        return arrayList;
    }

    private void testQuery(CloudUploadLogModel model) {
        DbHelper dbHelper = new DbHelper();
        dbHelper.open(testGetDbPath());
        List<UploadLogUidTask> listPopUploadLogUidTaskList = model.popUploadLogUidTaskList();
        if (!listPopUploadLogUidTaskList.isEmpty()) {
            Iterator<UploadLogUidTask> it = listPopUploadLogUidTaskList.iterator();
            while (it.hasNext()) {
                dbHelper.queryMessageUidList(it.next().getUidMessage(), this.mListener);
            }
        }
        List<UploadLogContentTask> listPopUploadLogContentTaskList = model.popUploadLogContentTaskList();
        if (listPopUploadLogContentTaskList.isEmpty()) {
            return;
        }
        Iterator<UploadLogContentTask> it2 = listPopUploadLogContentTaskList.iterator();
        while (it2.hasNext()) {
            dbHelper.queryMessage(it2.next().getContentMessage(), this.mListener);
        }
    }
}
