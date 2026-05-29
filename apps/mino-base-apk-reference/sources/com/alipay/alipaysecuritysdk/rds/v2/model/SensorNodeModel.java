package com.alipay.alipaysecuritysdk.rds.v2.model;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.alipaysecuritysdk.rds.v2.face.RDSClient;
import java.lang.Thread;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SensorNodeModel extends BaseNodeModel {
    public static final String[] mapKeys = {DynamicModel.KEY_ABBR_DYNAMIC_TRACE, "data"};
    private Thread mRunningThread;
    private LinkedList<RunningTask> mTaskQueue;
    private Map<String, Object> map;
    private String sensorResult;

    public class RunningTask {
        private Context context;
        private String result = "";

        public RunningTask(Context context) {
            this.context = context;
        }

        public String getResult() {
            return this.result;
        }

        public void run() {
        }
    }

    public SensorNodeModel(Context context) {
        this();
    }

    public synchronized void start(Context context) {
        this.map.put(DynamicModel.KEY_ABBR_DYNAMIC_TRACE, String.valueOf(System.currentTimeMillis()));
        this.map.put("data", this.sensorResult);
        if (this.mTaskQueue.isEmpty()) {
            this.mTaskQueue.addLast(new RunningTask(context));
            if (this.mRunningThread == null) {
                Thread thread = new Thread(new Runnable() { // from class: com.alipay.alipaysecuritysdk.rds.v2.model.SensorNodeModel.1
                    @Override // java.lang.Runnable
                    public void run() {
                        while (!SensorNodeModel.this.mTaskQueue.isEmpty()) {
                            try {
                                RunningTask runningTask = (RunningTask) SensorNodeModel.this.mTaskQueue.pollFirst();
                                if (runningTask != null) {
                                    runningTask.run();
                                    SensorNodeModel.this.sensorResult = runningTask.getResult();
                                    if (RDSClient.isDebug()) {
                                        String str = "sensorResult=" + SensorNodeModel.this.sensorResult;
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        SensorNodeModel.this.mRunningThread = null;
                    }
                });
                this.mRunningThread = thread;
                thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.alipay.alipaysecuritysdk.rds.v2.model.SensorNodeModel.2
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public void uncaughtException(Thread thread2, Throwable th) {
                    }
                });
                this.mRunningThread.start();
            }
        }
    }

    private SensorNodeModel() {
        this.sensorResult = "";
        this.mTaskQueue = new LinkedList<>();
        this.map = new HashMap();
    }

    @Override // com.alipay.alipaysecuritysdk.rds.v2.model.BaseNodeModel
    public JSONObject buildJsonNode() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.map.put("data", this.sensorResult);
        for (String str : mapKeys) {
            Object obj = this.map.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException e) {
                    z.a.e("SEC_SDK-rds", e);
                }
            } else if (obj != null && (obj instanceof BaseNodeModel)) {
                try {
                    jSONObject.put(str, ((BaseNodeModel) obj).buildJsonNode());
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }
}
