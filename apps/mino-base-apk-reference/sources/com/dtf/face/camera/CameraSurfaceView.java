package com.dtf.face.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.config.DeviceSetting;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.thread.HandlerThreadPool;
import com.dtf.face.utils.StringUtil;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.rtslog.RtsLogConst;

/* loaded from: classes.dex */
public class CameraSurfaceView extends SurfaceView implements SurfaceHolder.Callback {
    private static final String TAG = "CameraSurfaceView";
    public static ICameraInterface mCameraInterface;
    private Handler camHandler;
    private HandlerThread camThread;
    public ICameraCallback mCameraCallback;
    public Context mContext;
    private DeviceSetting mDeviceSetting;
    public float mPreviewRate;
    public SurfaceHolder mSurfaceHolder;

    public class a implements ICamCallback<Camera.Parameters> {
        public final /* synthetic */ ICamCallback a;

        public a(CameraSurfaceView cameraSurfaceView, ICamCallback iCamCallback) {
            this.a = iCamCallback;
        }

        @Override // com.dtf.face.camera.ICamCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Camera.Parameters parameters) {
            if (this.a == null) {
                RecordService.getInstance().recordEvent(3, "SurfaceView", "getDeviceInfo", "callbackIsNull");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (parameters != null) {
                jSONObject.put("supportWhiteBalance", (Object) StringUtil.join(parameters.getSupportedWhiteBalance(), RtsLogConst.COMMA));
                jSONObject.put("horizontalViewAngle", (Object) Float.valueOf(parameters.getHorizontalViewAngle()));
                jSONObject.put("verticalViewAngle", (Object) Float.valueOf(parameters.getVerticalViewAngle()));
                jSONObject.put("supportedfocusModes", (Object) StringUtil.join(parameters.getSupportedFocusModes(), RtsLogConst.COMMA));
                jSONObject.put("focusMode", (Object) parameters.getFocusMode());
                Camera.Size previewSize = parameters.getPreviewSize();
                if (previewSize != null) {
                    jSONObject.put("previewWidth", (Object) Integer.valueOf(previewSize.width));
                    jSONObject.put("previewHeight", (Object) Integer.valueOf(previewSize.height));
                }
                jSONObject.put("jpegQuality", (Object) Integer.valueOf(parameters.getJpegQuality()));
                jSONObject.put("maxZoom", (Object) Integer.valueOf(parameters.getMaxZoom()));
            }
            this.a.onResult(jSONObject.toJSONString());
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraSurfaceView.this.mContext = this.a.getApplicationContext();
            CameraSurfaceView cameraSurfaceView = CameraSurfaceView.this;
            cameraSurfaceView.mPreviewRate = DisplayUtil.getScreenRate(cameraSurfaceView.mContext);
            CameraSurfaceView cameraSurfaceView2 = CameraSurfaceView.this;
            cameraSurfaceView2.mSurfaceHolder = cameraSurfaceView2.getHolder();
            CameraSurfaceView.this.mSurfaceHolder.setFormat(-2);
            CameraSurfaceView.this.mSurfaceHolder.setType(3);
            CameraSurfaceView cameraSurfaceView3 = CameraSurfaceView.this;
            cameraSurfaceView3.mSurfaceHolder.addCallback(cameraSurfaceView3);
            CameraSurfaceView.this.setTag(":" + b.class);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ DeviceSetting[] a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;

        public c(DeviceSetting[] deviceSettingArr, Context context, boolean z, boolean z2) {
            this.a = deviceSettingArr;
            this.b = context;
            this.c = z;
            this.d = z2;
        }

        @Override // java.lang.Runnable
        public void run() throws NumberFormatException {
            DeviceSetting deviceSetting;
            CameraSurfaceView cameraSurfaceView = CameraSurfaceView.this;
            DeviceSetting[] deviceSettingArr = this.a;
            if (deviceSettingArr != null) {
                int i = Integer.parseInt(Build.VERSION.SDK);
                int length = deviceSettingArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    deviceSetting = deviceSettingArr[i2];
                    if (i >= deviceSetting.getMinApiLevel() && i <= deviceSetting.getMaxApiLevel()) {
                        break;
                    }
                }
                deviceSetting = null;
            } else {
                deviceSetting = null;
            }
            if (deviceSetting == null) {
                deviceSetting = new DeviceSetting();
            }
            cameraSurfaceView.mDeviceSetting = deviceSetting;
            ICameraInterface cameraImpl = CameraSurfaceView.getCameraImpl();
            CameraSurfaceView.mCameraInterface = cameraImpl;
            if (cameraImpl != null) {
                cameraImpl.initCamera(this.b, this.c, this.d, CameraSurfaceView.this.mDeviceSetting);
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ ICamCallback b;

        public d(CameraSurfaceView cameraSurfaceView, boolean z, ICamCallback iCamCallback) {
            this.a = z;
            this.b = iCamCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a) {
                CameraSurfaceView.mCameraInterface.turnOnTakePhotoFlash();
            } else {
                CameraSurfaceView.mCameraInterface.turnOffTakePhotoFlash();
            }
            String flashMode = CameraSurfaceView.mCameraInterface.getFlashMode();
            ICamCallback iCamCallback = this.b;
            if (iCamCallback != null) {
                iCamCallback.onResult(Boolean.valueOf("torch".equals(flashMode)));
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ICameraInterface iCameraInterface = CameraSurfaceView.mCameraInterface;
            if (iCameraInterface != null) {
                iCameraInterface.setCallback(CameraSurfaceView.this.mCameraCallback);
            }
            ICameraInterface iCameraInterface2 = CameraSurfaceView.mCameraInterface;
            if (iCameraInterface2 != null) {
                iCameraInterface2.startCamera();
            } else {
                RecordService.getInstance().recordEvent(3, "surfaceCreated", RecordConst.LOG_ERR_MSG, "mCameraInterface is null");
            }
            ICameraCallback iCameraCallback = CameraSurfaceView.this.mCameraCallback;
            if (iCameraCallback != null) {
                iCameraCallback.onSurfaceCreated();
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public f(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ICameraInterface iCameraInterface = CameraSurfaceView.mCameraInterface;
            if (iCameraInterface != null) {
                CameraSurfaceView cameraSurfaceView = CameraSurfaceView.this;
                iCameraInterface.startPreview(cameraSurfaceView.mSurfaceHolder, cameraSurfaceView.mPreviewRate, this.a, this.b);
                if (CameraSurfaceView.this.mCameraCallback != null) {
                    int cameraViewRotation = CameraSurfaceView.mCameraInterface.getCameraViewRotation();
                    int previewHeight = this.a;
                    int previewWidth = this.b;
                    if (cameraViewRotation == 90 || cameraViewRotation == 270) {
                        previewHeight = CameraSurfaceView.mCameraInterface.getPreviewHeight();
                        previewWidth = CameraSurfaceView.mCameraInterface.getPreviewWidth();
                    } else if (cameraViewRotation == 0 || cameraViewRotation == 180) {
                        previewHeight = CameraSurfaceView.mCameraInterface.getPreviewWidth();
                        previewWidth = CameraSurfaceView.mCameraInterface.getPreviewHeight();
                    }
                    CameraSurfaceView.this.mCameraCallback.onSurfaceChanged(previewHeight, previewWidth);
                }
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ICameraInterface iCameraInterface = CameraSurfaceView.mCameraInterface;
            if (iCameraInterface != null) {
                iCameraInterface.stopCamera();
                CameraSurfaceView.mCameraInterface.setCallback(null);
                CameraSurfaceView.mCameraInterface.releaseCamera();
            }
            ICameraCallback iCameraCallback = CameraSurfaceView.this.mCameraCallback;
            if (iCameraCallback != null) {
                iCameraCallback.onSurfaceDestroyed();
            }
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ ICamCallback a;

        public h(CameraSurfaceView cameraSurfaceView, ICamCallback iCamCallback) {
            this.a = iCamCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onResult(CameraSurfaceView.mCameraInterface);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ ICamCallback a;

        public i(CameraSurfaceView cameraSurfaceView, ICamCallback iCamCallback) {
            this.a = iCamCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onResult(CameraSurfaceView.mCameraInterface.getCamParams());
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ Camera.Parameters a;

        public j(CameraSurfaceView cameraSurfaceView, Camera.Parameters parameters) {
            this.a = parameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraSurfaceView.mCameraInterface.setCamParams(this.a);
        }
    }

    public CameraSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        RecordService.getInstance().recordEvent(2, TAG, "msg", "constructor");
        HandlerThread handlerThreadBorrowHandlerThread = HandlerThreadPool.borrowHandlerThread("CameraThread");
        this.camThread = handlerThreadBorrowHandlerThread;
        if (handlerThreadBorrowHandlerThread == null) {
            RecordService.getInstance().recordEvent(4, TAG, RecordConst.LOG_ERR_MSG, "camThreadIsNull");
            return;
        }
        Handler handler = new Handler(this.camThread.getLooper());
        this.camHandler = handler;
        handler.post(new b(context));
    }

    public static synchronized ICameraInterface getCameraImpl() {
        baseverify.a aVar;
        if (mCameraInterface == null) {
            synchronized (baseverify.a.class) {
                if (baseverify.a.a == null) {
                    baseverify.a.a = new baseverify.a();
                }
                aVar = baseverify.a.a;
            }
            mCameraInterface = aVar;
        }
        return mCameraInterface;
    }

    public static String getCameraName() {
        return SSEManager.PLATFORM_VALUE;
    }

    public void enableTakePhotoFlash(boolean z, ICamCallback<Boolean> iCamCallback) {
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.post(new d(this, z, iCamCallback));
        }
    }

    public void getCameraInterface(ICamCallback<ICameraInterface> iCamCallback) {
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.post(new h(this, iCamCallback));
        }
    }

    public void getCameraParams(ICamCallback<Camera.Parameters> iCamCallback) {
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.post(new i(this, iCamCallback));
        }
    }

    public void getDeviceInfo(ICamCallback<String> iCamCallback) {
        getCameraParams(new a(this, iCamCallback));
    }

    public SurfaceHolder getSurfaceHolder() {
        return this.mSurfaceHolder;
    }

    public void init(Context context, boolean z, boolean z2, DeviceSetting[] deviceSettingArr) {
        RecordService.getInstance().recordEvent(2, TAG, "msg", "init");
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.post(new c(deviceSettingArr, context, z, z2));
        }
    }

    public void releaseThread() {
        RecordService.getInstance().recordEvent(2, TAG, "msg", "releaseThread");
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.camThread;
        if (handlerThread != null) {
            HandlerThreadPool.returnHandlerThread(handlerThread);
            this.camThread = null;
        }
        this.camHandler = null;
    }

    public void setCameraCallback(ICameraCallback iCameraCallback) {
        this.mCameraCallback = iCameraCallback;
    }

    public void setCameraParams(Camera.Parameters parameters) {
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.post(new j(this, parameters));
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        RecordService.getInstance().recordEvent(2, TAG, "msg", "surfaceChanged");
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.post(new f(i3, i4));
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        RecordService.getInstance().recordEvent(2, TAG, "msg", "surfaceCreated");
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.post(new e());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        RecordService.getInstance().recordEvent(2, TAG, "msg", "surfaceDestroyed");
        Handler handler = this.camHandler;
        if (handler != null) {
            handler.post(new g());
        }
    }
}
