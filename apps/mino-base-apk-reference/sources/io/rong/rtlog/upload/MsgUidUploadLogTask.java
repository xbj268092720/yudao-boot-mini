package io.rong.rtlog.upload;

import android.os.Process;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeObject;
import io.rong.rtslog.RtsLogConst;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
class MsgUidUploadLogTask extends PassiveUploadLogTask {
    private static final String TAG = "MsgUidUploadLogTask";
    private final String logFile;

    private interface FileWriter {
        void onWrite(OutputStream outputStream) throws IOException;
    }

    @Override // io.rong.rtlog.upload.UploadLogTask
    protected void onUploadResponse(String response) {
    }

    public MsgUidUploadLogTask(String version, String deviceId, String appKey, String uploadUrl, String userId, String logId, String logFile, boolean isCloudControl) {
        super(version, deviceId, appKey, uploadUrl, userId, logId);
        this.logFile = logFile;
        this.isCloudControl = isCloudControl;
    }

    @Override // io.rong.rtlog.upload.PassiveUploadLogTask
    protected ArrayList<String> getLogFiles() {
        ArrayList<String> arrayList = new ArrayList<>();
        String str = this.logFile;
        if (str != null) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // io.rong.rtlog.upload.PassiveUploadLogTask
    protected String getLogFile() {
        return this.logFile;
    }

    public static String writeCSVFile(final String[] msgUids, final NativeObject.Message[] msgArr, final String sessionId, String logCacheDir, final long lastedTime) {
        return onWriteFile(logCacheDir, "msg_content_" + System.currentTimeMillis() + "_log_cache", new FileWriter() { // from class: io.rong.rtlog.upload.MsgUidUploadLogTask.1
            @Override // io.rong.rtlog.upload.MsgUidUploadLogTask.FileWriter
            public void onWrite(OutputStream outputStream) throws IOException {
                NativeObject.Message message;
                NativeObject.Message[] messageArr = msgArr;
                if (messageArr == null || messageArr.length == 0) {
                    outputStream.write(("no data,-21," + lastedTime).getBytes());
                    return;
                }
                outputStream.write("sessionId,time,type,level,tag,content\r\n".getBytes());
                int iMyPid = Process.myPid();
                long id = Thread.currentThread().getId();
                Gson gsonCreate = new GsonBuilder().registerTypeHierarchyAdapter(byte[].class, new JsonSerializer<byte[]>() { // from class: io.rong.rtlog.upload.MsgUidUploadLogTask.1.1
                    @Override // com.google.gson.JsonSerializer
                    public JsonElement serialize(byte[] bytes, Type type, JsonSerializationContext jsonSerializationContext) {
                        return new JsonPrimitive(new String(bytes, StandardCharsets.UTF_8));
                    }
                }).create();
                for (int i = 0; i < msgUids.length; i++) {
                    NativeObject.Message[] messageArr2 = msgArr;
                    int length = messageArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            message = null;
                            break;
                        }
                        message = messageArr2[i2];
                        if (msgUids[i].equals(message.getUId())) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(sessionId).append(RtsLogConst.COMMA).append(System.currentTimeMillis()).append(",IM,-1,").append(FwLog.LogTag.L_QUERY_MSG_S.getTag()).append(",\"{\"ptid\":\"").append(iMyPid).append("-").append(id).append("\",");
                    if (message == null) {
                        sb.append("\"UId\":\"").append(msgUids[i]).append("\",\"content\":\"not matched\"");
                    } else {
                        String json = gsonCreate.toJson(message);
                        if (json.startsWith("{")) {
                            json = json.substring(1, json.length() - 1);
                        }
                        sb.append(json);
                    }
                    sb.append("}\"\r\n");
                    outputStream.write(sb.toString().getBytes());
                }
            }
        });
    }

    public static String writeCSVFile(final List<NativeObject.MsgUidInfo> infoList, final long lastedMessageTimestamp, final String sessionId, String logCacheDir) {
        return onWriteFile(logCacheDir, "msg_uid_" + System.currentTimeMillis() + "_log_cache", new FileWriter() { // from class: io.rong.rtlog.upload.MsgUidUploadLogTask.2
            @Override // io.rong.rtlog.upload.MsgUidUploadLogTask.FileWriter
            public void onWrite(OutputStream outputStream) throws IOException {
                List list = infoList;
                if (list == null || list.isEmpty()) {
                    outputStream.write(("no data,-11," + lastedMessageTimestamp).getBytes());
                    return;
                }
                outputStream.write("sessionId,time,type,level,tag,content\r\n".getBytes());
                int iMyPid = Process.myPid();
                long id = Thread.currentThread().getId();
                int size = infoList.size();
                int i = 0;
                while (i < size) {
                    StringBuilder sb = new StringBuilder();
                    NativeObject.MsgUidInfo msgUidInfo = (NativeObject.MsgUidInfo) infoList.get(i);
                    i++;
                    sb.append(sessionId).append(RtsLogConst.COMMA).append(System.currentTimeMillis()).append(",IM,-1,").append(FwLog.LogTag.L_QUERY_MSG_UID_S.getTag()).append(",\"{\"ptid\":\"").append(iMyPid).append("-").append(id).append("\",\"serial\":\"").append(i).append("-").append(size).append("\",\"uids\":\"").append(msgUidInfo.getMsgUid()).append("\",\"count\":").append(msgUidInfo.getCount()).append("}\"\r\n");
                    outputStream.write(sb.toString().getBytes());
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String onWriteFile(String logCacheDir, String fileName, FileWriter fileWriter) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        File file = new File(logCacheDir, fileName);
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            RLog.d(TAG, "getLogFile mkdirs return false");
            return null;
        }
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    fileWriter.onWrite(fileOutputStream);
                    fileOutputStream.flush();
                    String absolutePath = file.getAbsolutePath();
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                    }
                    return absolutePath;
                } catch (IOException e) {
                    e = e;
                    RLog.e(TAG, e.toString());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }

    public static String createNoDataFile(String logCacheDir, int reason, long timestamp) throws Throwable {
        FileOutputStream fileOutputStream;
        File file = new File(logCacheDir, "msg_uid_" + System.currentTimeMillis() + "_log_no_data");
        FileOutputStream fileOutputStream2 = null;
        if (!((File) Objects.requireNonNull(file.getParentFile())).exists() && !file.getParentFile().mkdirs()) {
            RLog.d(TAG, "getLogFile mkdirs return false");
            return null;
        }
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    fileOutputStream.write(("no data," + reason + RtsLogConst.COMMA + timestamp).getBytes());
                    fileOutputStream.flush();
                    String absolutePath = file.getAbsolutePath();
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                    }
                    return absolutePath;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                RLog.e(TAG, e.toString());
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            }
        } catch (IOException e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
