package io.rong.rtlog.upload;

import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.rtlog.RtCronListener;
import io.rong.rtlog.RtFullListener;

/* loaded from: classes3.dex */
public class RtLogNativeProxy {
    private static final String TAG = "RtLogNativeProxy";
    private RtCronListener cronListener;
    private final RtCronListener cronListenerProxy;
    private RtFullListener fullListener;
    private final RtFullListener fullListenerProxy;

    private RtLogNativeProxy() {
        this.cronListenerProxy = new RtCronListener() { // from class: io.rong.rtlog.upload.RtLogNativeProxy.1
            @Override // io.rong.rtlog.RtCronListener
            public void notifyCron(String recordItem) {
                RtCronListener rtCronListener = RtLogNativeProxy.this.cronListener;
                if (rtCronListener != null) {
                    rtCronListener.notifyCron(recordItem);
                }
            }

            @Override // io.rong.rtlog.RtCronListener
            public void notifyCronEnd(int result, String firstTableName, String lastTableName, int lastRecordId) {
                RtCronListener rtCronListener = RtLogNativeProxy.this.cronListener;
                if (rtCronListener != null) {
                    rtCronListener.notifyCronEnd(result, firstTableName, lastTableName, lastRecordId);
                }
            }
        };
        this.fullListenerProxy = new RtFullListener() { // from class: io.rong.rtlog.upload.RtLogNativeProxy.2
            @Override // io.rong.rtlog.RtFullListener
            public void notifyFull(String recordItem) {
                RtFullListener rtFullListener = RtLogNativeProxy.this.fullListener;
                if (rtFullListener != null) {
                    rtFullListener.notifyFull(recordItem);
                }
            }

            @Override // io.rong.rtlog.RtFullListener
            public void notifyFullEnd(int result, long timestamp, int count) {
                RtFullListener rtFullListener = RtLogNativeProxy.this.fullListener;
                if (rtFullListener != null) {
                    rtFullListener.notifyFullEnd(result, timestamp, count);
                }
            }
        };
    }

    private static class SingletonHolder {
        private static final RtLogNativeProxy instance = new RtLogNativeProxy();

        private SingletonHolder() {
        }
    }

    public static RtLogNativeProxy getInstance() {
        return SingletonHolder.instance;
    }

    public static void setQueryTimingLogListener(RtCronListener listener) {
        try {
            SingletonHolder.instance.cronListener = listener;
        } catch (Exception e) {
            RLog.d(TAG, "setQueryTimingLogListener - native call exception :" + e.toString());
        }
    }

    public static void queryTimingLog(int level) {
        try {
            NativeClient.getInstance().getCronLog(level, false, new NativeObject.RCJGetCronLogCallback() { // from class: io.rong.rtlog.upload.RtLogNativeProxy.3
                @Override // io.rong.imlib.NativeObject.RCJGetCronLogCallback
                public void OnLogMessageCronAsync(String recordItem) {
                    RtCronListener rtCronListener = SingletonHolder.instance.cronListenerProxy;
                    if (rtCronListener != null) {
                        rtCronListener.notifyCron(recordItem);
                    }
                }

                @Override // io.rong.imlib.NativeObject.RCJGetCronLogCallback
                public void OnLogMessageCronAsyncEnd(int result, String firstTableName, String lastTableName, int lastRecordId) {
                    RtCronListener rtCronListener = SingletonHolder.instance.cronListenerProxy;
                    if (rtCronListener != null) {
                        rtCronListener.notifyCronEnd(result, firstTableName, lastTableName, lastRecordId);
                    }
                }
            });
        } catch (Exception e) {
            RLog.d(TAG, "queryTimingLog - native call exception :" + e.toString());
        }
    }

    public static void reportTimingUploadFinished(String fromTable, String toTable, int lastRecordId, long timeStamp) {
        try {
            NativeClient.getInstance().updateCronUploadTime(fromTable, toTable, lastRecordId, timeStamp);
        } catch (Exception e) {
            RLog.d(TAG, "reportTimingUploadFinished - native call exception :" + e.toString());
        }
    }

    public static void setQueryFullLogListener(RtFullListener listener) {
        try {
            SingletonHolder.instance.fullListener = listener;
        } catch (Exception e) {
            RLog.d(TAG, "setQueryFullLogListener - native call exception :" + e.toString());
        }
    }

    public static boolean queryFullLog(int level, String logId, long startTime, long endTime) {
        try {
            NativeClient.getInstance().getFullLog(level, startTime, endTime, true, new NativeObject.RCJGetFullLogCallback() { // from class: io.rong.rtlog.upload.RtLogNativeProxy.4
                @Override // io.rong.imlib.NativeObject.RCJGetFullLogCallback
                public void OnLogMessageFullAsync(String recordItem) {
                    RtFullListener rtFullListener = SingletonHolder.instance.fullListenerProxy;
                    if (rtFullListener != null) {
                        rtFullListener.notifyFull(recordItem);
                    }
                }

                @Override // io.rong.imlib.NativeObject.RCJGetFullLogCallback
                public void OnLogMessageFullAsyncEnd(int result, long timestamp, int count) {
                    RtFullListener rtFullListener = SingletonHolder.instance.fullListenerProxy;
                    if (rtFullListener != null) {
                        rtFullListener.notifyFullEnd(result, timestamp, count);
                    }
                }
            });
        } catch (Exception e) {
            RLog.d(TAG, "queryFullLog - native call exception :" + e.toString());
        }
        FwLog.write(3, 0, FwLog.LogTag.L_FullLog_R.getTag(), "logId|result", logId, false);
        return false;
    }
}
