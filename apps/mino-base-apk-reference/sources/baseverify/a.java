package baseverify;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.CameraConstants;
import com.dtf.face.camera.CameraData;
import com.dtf.face.camera.CameraParams;
import com.dtf.face.camera.ICameraCallback;
import com.dtf.face.camera.ICameraInterface;
import com.dtf.face.camera.ICameraTakePicture;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.config.DeviceSetting;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.security.SecurityExt;
import com.dtf.face.utils.ClientConfigUtil;
import io.agora.rtc2.Constants;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class a implements ICameraInterface {
    public static a a;
    public Context b;
    public Camera c;
    public Camera.Parameters d;
    public ICameraCallback e;
    public int g;
    public int j;
    public Camera.CameraInfo k;
    public int f = 90;
    public boolean h = true;
    public DeviceSetting i = new DeviceSetting();
    public final Object l = new Object();
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public boolean t = false;
    public int u = 0;
    public long v = 0;
    public boolean w = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;

    /* renamed from: baseverify.a$a, reason: collision with other inner class name */
    public class C0003a implements Camera.PreviewCallback {
        public C0003a() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            if (bArr != null) {
                a aVar = a.this;
                if (aVar.e != null) {
                    aVar.u++;
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    a aVar2 = a.this;
                    CameraData cameraData = new CameraData(byteBufferWrap, aVar2.m, aVar2.n, 0, null, 0, 0, aVar2.o, aVar2.p);
                    cameraData.setRotateAngle(a.this.f);
                    cameraData.setIndex(a.this.u);
                    a.this.e.onPreviewFrame(cameraData);
                    SecurityExt.lp(-824112624, null);
                    return;
                }
            }
            String str = bArr == null ? "data is null" : "";
            if (a.this.e == null) {
                str = str + "mCameraCallback is null";
            }
            RecordService.getInstance().recordEvent(2, "cameraPreviewEx", "msg", str);
        }
    }

    public class b implements Camera.PictureCallback {
        public final /* synthetic */ ICameraTakePicture a;

        public b(ICameraTakePicture iCameraTakePicture) {
            this.a = iCameraTakePicture;
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) throws Exception {
            try {
                SecurityExt.lp(-824112622, null);
                if (bArr == null) {
                    throw new Exception("taken photo exception, image data null");
                }
                a aVar = a.this;
                int iA = aVar.a(aVar.i);
                aVar.f = iA;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                if (a.this.w && bitmapDecodeByteArray.getWidth() > a.this.o) {
                    SecurityExt.lp(-824112621, null);
                    int width = bitmapDecodeByteArray.getWidth();
                    int height = bitmapDecodeByteArray.getHeight();
                    float f = a.this.o / width;
                    Matrix matrix = new Matrix();
                    matrix.postScale(f, f);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height, matrix, true);
                    if (bitmapCreateBitmap != bitmapDecodeByteArray) {
                        bitmapDecodeByteArray.recycle();
                    }
                    bitmapDecodeByteArray = bitmapCreateBitmap;
                }
                if (bitmapDecodeByteArray != null) {
                    Matrix matrix2 = new Matrix();
                    matrix2.setRotate(iA);
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix2, false);
                    if (bitmapCreateBitmap2 != bitmapDecodeByteArray) {
                        bitmapDecodeByteArray.recycle();
                    }
                    ICameraTakePicture iCameraTakePicture = this.a;
                    if (iCameraTakePicture != null) {
                        iCameraTakePicture.onTakenPicture(bitmapCreateBitmap2);
                    }
                }
                a.this.c.startPreview();
            } catch (Exception e) {
                RecordService.getInstance().recordException(e);
                ICameraTakePicture iCameraTakePicture2 = this.a;
                if (iCameraTakePicture2 != null) {
                    iCameraTakePicture2.onTakenPicture(null);
                }
            }
        }
    }

    public final boolean a(int i) {
        try {
            Camera cameraOpen = Camera.open(i);
            this.c = cameraOpen;
            if (cameraOpen == null) {
                ICameraCallback iCameraCallback = this.e;
                if (iCameraCallback != null) {
                    iCameraCallback.onError(101, new Throwable("mCamera == null"));
                }
                return false;
            }
            this.g = i;
            this.d = cameraOpen.getParameters();
            a();
            this.c.setParameters(this.d);
            return true;
        } catch (Exception e) {
            ICameraCallback iCameraCallback2 = this.e;
            if (iCameraCallback2 != null) {
                iCameraCallback2.onError(101, e);
            }
            return false;
        } catch (Throwable th) {
            ICameraCallback iCameraCallback3 = this.e;
            if (iCameraCallback3 != null) {
                iCameraCallback3.onError(101, th);
            }
            return false;
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public boolean beautifyAvatar(Bitmap bitmap) {
        return true;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void closeCamera() {
        if (this.q) {
            this.q = false;
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public PointF colorToDepth(PointF pointF) {
        return null;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public PointF depthToColor(PointF pointF) {
        return null;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public Camera.Parameters getCamParams() {
        Camera camera = this.c;
        if (camera != null) {
            return camera.getParameters();
        }
        RecordService.getInstance().recordEvent(3, "getCamParams", RecordConst.LOG_ERR_MSG, "mCamera is null");
        return null;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public Camera getCamera() {
        return this.c;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public CameraParams getCameraParams() {
        return null;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getCameraPictureAngle() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.g, cameraInfo);
        return cameraInfo.orientation;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getCameraRotation() {
        return a(this.i);
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public String getCameraSN() {
        return null;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getCameraViewRotation() {
        return this.f;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getColorHeight() {
        return this.n;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getColorMode() {
        return 0;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getColorWidth() {
        return this.m;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getDepthHeight() {
        return 0;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getDepthWidth() {
        return 0;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public String getFirmwareVersion() {
        return null;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public String getFlashMode() {
        Camera camera = this.c;
        if (camera == null) {
            return "";
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            return parameters != null ? parameters.getFlashMode() : "";
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(4, "cameraError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            return "";
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getPreviewHeight() {
        return this.p;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public int getPreviewWidth() {
        return this.o;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public Rect getROI() {
        return null;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public Object getUVCCamera() {
        return null;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void initCamera(Context context, boolean z, boolean z2, DeviceSetting deviceSetting) {
        if (context != null) {
            if (context instanceof Activity) {
            }
            context = context.getApplicationContext();
        }
        this.h = z;
        this.t = z2;
        if (deviceSetting != null) {
            this.i = deviceSetting;
        }
        if (!z) {
            this.f = Constants.VIDEO_ORIENTATION_270;
            DeviceSetting deviceSetting2 = this.i;
            if (deviceSetting2 != null && this.r) {
                this.f = a(deviceSetting2);
            }
        }
        this.b = context;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public boolean isMirror() {
        return false;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void lockCameraWhiteBalanceAndExposure() {
        synchronized (this.l) {
            Camera camera = this.c;
            if (camera != null) {
                try {
                    Camera.Parameters parameters = camera.getParameters();
                    parameters.setAutoExposureLock(true);
                    parameters.setAutoWhiteBalanceLock(true);
                    this.c.setParameters(parameters);
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void openCamera(DeviceSetting deviceSetting) {
        if (this.q) {
            return;
        }
        if (deviceSetting != null) {
            this.i = deviceSetting;
        }
        this.q = true;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void releaseCamera() {
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void setCallback(ICameraCallback iCameraCallback) {
        this.e = iCameraCallback;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void setCamParams(Camera.Parameters parameters) {
        Camera camera = this.c;
        if (camera != null) {
            camera.setParameters(parameters);
        } else {
            RecordService.getInstance().recordEvent(3, "getCamParams", RecordConst.LOG_ERR_MSG, "mCamera is null");
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public boolean setDrawCapturing(boolean z) {
        return false;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void setFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) {
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void setGLSurfaceViewListener(baseverify.b bVar) {
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void setRenderLayers(Map<String, Object> map) {
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void setTakeAsPreviewSize(boolean z) {
        this.w = z;
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void startCamera() {
        synchronized (this.l) {
            if (this.r) {
                return;
            }
            int iA = 0;
            int iA2 = c.a(0);
            if (iA2 != -1) {
                iA = iA2;
            }
            if (this.h && (iA = c.a(1)) == -1) {
                iA = 1;
            }
            if (a(iA)) {
                this.r = true;
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void startFpsCheck() {
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void startPreview(SurfaceHolder surfaceHolder, float f, int i, int i2) {
        synchronized (this.l) {
            if (this.s) {
                return;
            }
            Camera camera = this.c;
            if (camera != null) {
                if (surfaceHolder != null) {
                    try {
                        camera.setPreviewDisplay(surfaceHolder);
                    } catch (Exception e) {
                        ICameraCallback iCameraCallback = this.e;
                        if (iCameraCallback != null) {
                            iCameraCallback.onError(101, e);
                        }
                        return;
                    }
                }
                this.c.setPreviewCallback(new C0003a());
                this.u = 0;
                this.v = System.currentTimeMillis();
                this.c.startPreview();
                this.s = true;
            } else {
                RecordService.getInstance().recordEvent(2, "cameraPreviewEx", "msg", "camera is null");
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void stopCamera() {
        synchronized (this.l) {
            if (this.s) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.v;
                    if (jCurrentTimeMillis != 0) {
                        float f = this.u / ((jCurrentTimeMillis * 1.0f) / 1000.0f);
                        RecordService recordService = RecordService.getInstance();
                        String[] strArr = new String[8];
                        strArr[0] = "previewFrameCount";
                        strArr[1] = String.valueOf(this.u);
                        strArr[2] = "cost";
                        strArr[3] = String.valueOf(jCurrentTimeMillis);
                        strArr[4] = "frameRatio";
                        strArr[5] = String.valueOf(f);
                        strArr[6] = "status";
                        strArr[7] = f < 20.0f ? "exception" : "normal";
                        recordService.recordEvent(2, "stopPreview", strArr);
                    }
                } catch (Throwable th) {
                    RecordService.getInstance().recordException(th);
                }
                if (this.c != null) {
                    synchronized (this.l) {
                        try {
                            this.c.setOneShotPreviewCallback(null);
                            this.c.setPreviewCallback(null);
                            this.c.stopPreview();
                        } catch (Exception e) {
                            RecordService.getInstance().recordException(e);
                        }
                    }
                    this.s = false;
                }
            }
        }
        synchronized (this.l) {
            if (this.r) {
                this.e = null;
                Camera camera = this.c;
                if (camera != null) {
                    try {
                        camera.release();
                        this.c = null;
                        this.r = false;
                    } catch (Exception e2) {
                        RecordService.getInstance().recordException(e2);
                    }
                }
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void stopFpsCheck() {
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0076 A[Catch: all -> 0x009c, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:23:0x0072, B:25:0x0076, B:26:0x0078, B:34:0x0095, B:37:0x0099, B:38:0x009a, B:22:0x006b, B:27:0x0079, B:33:0x0094, B:32:0x008d, B:9:0x000a, B:11:0x0017, B:13:0x002b, B:19:0x0064), top: B:48:0x0003, inners: #1, #2 }] */
    @Override // com.dtf.face.camera.ICameraInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void stopPreview() {
        long jCurrentTimeMillis;
        synchronized (this.l) {
            if (this.s) {
                try {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.v;
                } catch (Throwable th) {
                    RecordService.getInstance().recordException(th);
                }
                if (jCurrentTimeMillis == 0) {
                    if (this.c != null) {
                    }
                    return;
                }
                float f = this.u / ((jCurrentTimeMillis * 1.0f) / 1000.0f);
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[8];
                strArr[0] = "previewFrameCount";
                strArr[1] = String.valueOf(this.u);
                strArr[2] = "cost";
                strArr[3] = String.valueOf(jCurrentTimeMillis);
                strArr[4] = "frameRatio";
                strArr[5] = String.valueOf(f);
                strArr[6] = "status";
                strArr[7] = f < 20.0f ? "exception" : "normal";
                recordService.recordEvent(2, "stopPreview", strArr);
                if (this.c != null) {
                    synchronized (this.l) {
                        try {
                            this.c.setOneShotPreviewCallback(null);
                            this.c.setPreviewCallback(null);
                            this.c.stopPreview();
                        } catch (Exception e) {
                            RecordService.getInstance().recordException(e);
                        }
                    }
                    this.s = false;
                }
                return;
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void takePhoto(ICameraTakePicture iCameraTakePicture) {
        Camera camera = this.c;
        if (camera != null) {
            camera.takePicture(null, null, new b(iCameraTakePicture));
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void turnOffTakePhotoFlash() {
        Camera camera = this.c;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (parameters == null) {
                    return;
                }
                parameters.setFlashMode("off");
                this.c.setParameters(parameters);
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "cameraError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void turnOnTakePhotoFlash() {
        Camera camera = this.c;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (parameters == null) {
                    return;
                }
                parameters.setFlashMode("torch");
                this.c.setParameters(parameters);
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "cameraError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraInterface
    public void unlockCameraWhiteBalanceAndExposure() {
        synchronized (this.l) {
            Camera camera = this.c;
            if (camera != null) {
                try {
                    Camera.Parameters parameters = camera.getParameters();
                    parameters.setAutoExposureLock(false);
                    parameters.setAutoWhiteBalanceLock(false);
                    this.c.setParameters(parameters);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final int a(DeviceSetting deviceSetting) {
        int displayAngle;
        if (deviceSetting != null) {
            if (deviceSetting.isDisplayAuto()) {
                int i = this.g;
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                this.k = cameraInfo;
                Camera.getCameraInfo(i, cameraInfo);
                this.j = DisplayUtil.getRotation(this.b);
                int i2 = 0;
                if (ClientConfigUtil.isRotationFixEnable() && !DisplayUtil.isExpandedExceptionDevices() && this.j == 1 && !ToygerConfig.getInstance().isLand()) {
                    this.j = 0;
                    RecordService.getInstance().recordEvent(2, "rotationFix", new String[0]);
                }
                int i3 = this.j;
                if (i3 != 0) {
                    if (i3 == 1) {
                        i2 = 90;
                    } else if (i3 == 2) {
                        i2 = 180;
                    } else if (i3 == 3) {
                        i2 = Constants.VIDEO_ORIENTATION_270;
                    }
                }
                Camera.CameraInfo cameraInfo2 = this.k;
                if (cameraInfo2.facing == 1) {
                    displayAngle = (360 - ((cameraInfo2.orientation + i2) % 360)) % 360;
                } else {
                    displayAngle = ((cameraInfo2.orientation - i2) + 360) % 360;
                }
            } else {
                displayAngle = deviceSetting.getDisplayAngle();
            }
            if (DisplayUtil.isExpandedExceptionDevices()) {
                return 90;
            }
            return displayAngle;
        }
        throw new IllegalArgumentException("deviceSetting can't be null");
    }

    public final void a() {
        Camera.Size sizeA;
        int iMin;
        Camera.Size sizeA2;
        if (this.d != null) {
            DeviceSetting deviceSetting = this.i;
            if (deviceSetting != null) {
                this.f = a(deviceSetting);
            }
            Camera camera = this.c;
            if (camera != null) {
                camera.setDisplayOrientation(this.f);
            }
            DeviceSetting deviceSetting2 = this.i;
            if (deviceSetting2 != null && !deviceSetting2.isWidthAuto()) {
                sizeA = c.a().a(this.d.getSupportedPreviewSizes(), this.i.getWidth(), this.i.getHeight(), this.f, this.i, this.j, this.k);
            } else if (this.t) {
                sizeA = c.a().a(this.d.getSupportedPreviewSizes(), CameraConstants.CAMERA_MIN_WIDTH, CameraConstants.CAMERA_MIN_HEIGHT, this.f, this.i, this.j, this.k);
            } else {
                sizeA = c.a().a(this.d.getSupportedPreviewSizes(), DisplayUtil.getScreenRate(this.b), CameraConstants.CAMERA_MIN_WIDTH, this.f);
            }
            if (sizeA != null) {
                int i = sizeA.width;
                this.o = i;
                int i2 = sizeA.height;
                this.p = i2;
                this.m = i;
                this.n = i2;
                this.d.setPreviewSize(i, i2);
                if (!this.t && (sizeA2 = c.a().a(this.d.getSupportedPictureSizes(), DisplayUtil.getScreenRate(this.b), CameraConstants.CAMERA_MIN_WIDTH, this.f)) != null) {
                    this.d.setPictureSize(sizeA2.width, sizeA2.height);
                }
            }
            if (this.i != null && this.d.isZoomSupported() && (iMin = Math.min(Math.max(this.i.getZoom(), 0), this.d.getMaxZoom())) != this.d.getZoom()) {
                this.d.setZoom(iMin);
            }
            List<String> supportedFocusModes = this.d.getSupportedFocusModes();
            if (supportedFocusModes != null) {
                if (supportedFocusModes.contains("continuous-video")) {
                    this.d.setFocusMode("continuous-video");
                } else if (supportedFocusModes.contains(TtmlNode.TEXT_EMPHASIS_AUTO)) {
                    this.d.setFocusMode(TtmlNode.TEXT_EMPHASIS_AUTO);
                }
            }
        }
    }
}
