package io.rong.rtlog;

import io.rong.rtlog.upload.RtLogBean;

@Deprecated
/* loaded from: classes3.dex */
public class RtLogNative {
    public static final int D = 4;
    public static final int E = 1;
    public static final int F = 0;
    public static final int I = 3;
    public static final int W = 2;
    public static final int rt_debug = 1;
    public static final int rt_error = 4;
    public static final int rt_info = 2;
    public static final int rt_none = 5;
    public static final int rt_warning = 3;

    public native void dispose();

    public native int initialize(String db_folder_path, String app_key, String session_id);

    public native int queryCronMessage(int level, boolean need_col_name);

    public native int queryFullMessage(int level, long time_start, long time_end, boolean need_col_name);

    public native int setCronListener(RtCronListener listener);

    public native int setFullListener(RtFullListener listener);

    public native int setRtLogDebugLevel(int rt_log_level);

    public native int setRtLogListener(RtLogListener listener);

    public native int updateCronUploadTime(String first_table, String last_table, int last_record_id, long time_stamp);

    public native void writeMessage(int level, String type, String tag, String content, long time_stamp);

    public native void writeMessages(RtLogBean[] rtLogBeans);
}
