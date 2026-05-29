package faceverify;

import android.hardware.Camera;
import android.os.Handler;
import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.CameraSurfaceView;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.Chameleon;
import com.dtf.face.config.Coll;
import com.dtf.face.config.Upload;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: classes2.dex */
public class m {
    public CameraSurfaceView a;
    public Handler b;
    public List<String> c;
    public long f;
    public int[] h;
    public float i;
    public JSONObject r;
    public int d = -1;
    public String e = "whiteBalanceFormer";
    public boolean g = false;
    public Runnable j = new a();
    public String k = "";
    public String l = "";
    public String m = "";
    public int n = -1;
    public List<byte[]> o = new ArrayList();
    public List<String> p = new ArrayList();
    public List<String> q = new ArrayList();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.g = true;
        }
    }

    public class b implements ICamCallback<Camera.Parameters> {
        public final /* synthetic */ ICamCallback a;

        public b(ICamCallback iCamCallback) {
            this.a = iCamCallback;
        }

        @Override // com.dtf.face.camera.ICamCallback
        public void onResult(Camera.Parameters parameters) {
            Camera.Parameters parameters2 = parameters;
            if (parameters2 != null) {
                m.this.c = parameters2.getSupportedWhiteBalance();
                this.a.onResult(m.this.c);
            }
        }
    }

    public class c implements ICamCallback<Camera.Parameters> {
        public final /* synthetic */ ICamCallback a;

        public c(m mVar, ICamCallback iCamCallback) {
            this.a = iCamCallback;
        }

        @Override // com.dtf.face.camera.ICamCallback
        public void onResult(Camera.Parameters parameters) {
            Camera.Parameters parameters2 = parameters;
            ICamCallback iCamCallback = this.a;
            if (iCamCallback != null) {
                iCamCallback.onResult(parameters2);
            } else {
                RecordService.getInstance().recordEvent(3, "Chameleon", "getCameraParams", "callbackIsNull");
            }
        }
    }

    public m() {
        Chameleon chameleon;
        this.f = 600L;
        this.i = 0.6f;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig != null) {
            Upload upload = androidClientConfig.getUpload();
            if (upload != null) {
                float f = upload.chameleonUploadCompressRate;
                if (f <= 0.0f || f > 1.0f) {
                    this.i = 1.0f;
                    RecordService.getInstance().recordEvent(4, "Chameleon", RecordConst.LOG_ERR_MSG, "chameleonUploadCompressRate=" + upload.chameleonUploadCompressRate);
                } else {
                    this.i = f;
                }
            }
            Coll coll = androidClientConfig.getColl();
            if (coll != null && (chameleon = coll.chameleon) != null) {
                Long l = chameleon.maxWaitTime;
                if (l == null || l.longValue() <= 0 || chameleon.maxWaitTime.longValue() > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    this.f *= 2;
                    RecordService.getInstance().recordEvent(4, "Chameleon", RecordConst.LOG_ERR_MSG, "maxWaitTime=" + chameleon.maxWaitTime);
                } else {
                    this.f = chameleon.maxWaitTime.longValue();
                }
                this.h = chameleon.triggering;
            }
        }
        a();
        this.b = new Handler();
    }

    public static String a(m mVar, Map map) {
        mVar.getClass();
        Random random = new Random();
        if (map.size() <= 0) {
            return null;
        }
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        return strArr[strArr.length > 1 ? random.nextInt(strArr.length) : 0];
    }

    public static /* synthetic */ boolean b(m mVar, boolean z) {
        mVar.getClass();
        return z;
    }

    public final void b(ICamCallback<List<String>> iCamCallback) {
        List<String> list = this.c;
        if (list != null) {
            iCamCallback.onResult(list);
        } else {
            a(new b(iCamCallback));
        }
    }

    public final void a(HashMap<String, String> map, String str) {
        CameraSurfaceView cameraSurfaceView;
        JSONObject jSONObject = this.r;
        if (jSONObject == null) {
            u uVar = new u(this, map, str);
            if (TextUtils.isEmpty("") && (cameraSurfaceView = this.a) != null) {
                cameraSurfaceView.getDeviceInfo(uVar);
                return;
            } else {
                uVar.onResult("");
                return;
            }
        }
        a(jSONObject.getJSONArray("chameleon"), map, str);
    }

    public void a(JSONArray jSONArray, HashMap<String, String> map, String str) {
        JSONObject jSONObject;
        if (map != null) {
            jSONObject = (JSONObject) JSON.toJSON(map);
        } else {
            jSONObject = new JSONObject();
        }
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put(RecordConst.LOG_ERR_CODE, (Object) str);
        }
        jSONArray.add(jSONObject);
        if (this.r == null) {
            this.r = new JSONObject();
        }
        this.r.put("chameleon", (Object) jSONArray);
    }

    public void a() {
        this.r = null;
        this.g = false;
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.j);
        }
        this.o.clear();
        this.p.clear();
        this.q.clear();
        this.b = null;
    }

    public void a(Camera.Parameters parameters) {
        CameraSurfaceView cameraSurfaceView = this.a;
        if (cameraSurfaceView != null) {
            cameraSurfaceView.setCameraParams(parameters);
        } else {
            RecordService.getInstance().recordEvent(3, "Chameleon", "setCameraParams", "mCameraSurfaceViewIsNull");
        }
    }

    public void a(ICamCallback<Camera.Parameters> iCamCallback) {
        CameraSurfaceView cameraSurfaceView = this.a;
        if (cameraSurfaceView != null) {
            cameraSurfaceView.getCameraParams(new c(this, iCamCallback));
        } else {
            RecordService.getInstance().recordEvent(3, "Chameleon", "getCameraParams", "mCameraSurfaceViewIsNull");
        }
    }
}
