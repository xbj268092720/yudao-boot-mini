package com.dtf.face;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConst;
import com.dtf.face.camera.CameraData;
import com.dtf.face.camera.CameraParams;
import com.dtf.face.camera.CameraSurfaceView;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.camera.ICameraCallback;
import com.dtf.face.camera.ICameraInterface;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.DeviceSetting;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.config.Upload;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.model.FaceInfo;
import com.dtf.face.photinus.PhotinusHelper;
import com.dtf.face.photinus.VideoFormatConfig;
import com.dtf.face.thread.ThreadControl;
import com.dtf.face.utils.CameraUtil;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.FileUtil;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.ModelDownloadUtil;
import com.dtf.face.utils.OSSUploadUtils;
import com.dtf.face.utils.StringUtil;
import com.dtf.face.verify.IVerifyResultCallBack;
import com.dtf.toyger.base.ToygerAttr;
import com.dtf.toyger.base.algorithm.TGDepthFrame;
import com.dtf.toyger.base.algorithm.TGFrame;
import com.dtf.toyger.base.algorithm.ToygerCameraConfig;
import com.dtf.toyger.base.face.ToygerFaceAlgorithmConfig;
import com.dtf.toyger.base.face.ToygerFaceAttr;
import com.dtf.toyger.base.face.ToygerFaceCallback;
import com.dtf.toyger.base.face.ToygerFaceInfo;
import com.dtf.toyger.base.face.ToygerFaceService;
import com.dtf.toyger.base.face.ToygerFaceState;
import com.dtf.toyger.base.face.ToygerPairFaceInfo;
import faceverify.a0;
import faceverify.c0;
import faceverify.g;
import faceverify.i;
import faceverify.j;
import faceverify.k;
import faceverify.l;
import faceverify.m;
import faceverify.q;
import faceverify.t;
import io.rong.push.common.PushConst;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class ToygerPresenter implements ToygerFaceCallback, ICameraCallback {
    public static ToygerPresenter a = new ToygerPresenter();
    public m B;
    public CameraSurfaceView E;
    public ICameraInterface b;
    public ToygerFaceService c;
    public i d;
    public Handler g;
    public IVerifyResultCallBack h;
    public CameraData p;
    public CopyOnWriteArrayList<CameraData> q;
    public CopyOnWriteArrayList<CameraData> r;
    public PhotinusHelper z;
    public int e = 0;
    public faceverify.e f = new faceverify.e();
    public WorkState i = WorkState.INIT;
    public int j = 0;
    public AtomicBoolean k = new AtomicBoolean(false);
    public boolean l = false;
    public boolean m = false;
    public Map<String, Object> n = new HashMap();
    public boolean o = false;
    public int s = 30;
    public int t = 5;
    public boolean u = false;
    public boolean v = false;
    public AtomicInteger w = new AtomicInteger(0);
    public List<String> x = new ArrayList();
    public boolean y = false;
    public String A = "";
    public boolean C = false;
    public int D = 0;

    public class a implements Runnable {

        /* renamed from: com.dtf.face.ToygerPresenter$a$a, reason: collision with other inner class name */
        public class RunnableC0041a implements Runnable {
            public RunnableC0041a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ToygerPresenter toygerPresenter = ToygerPresenter.this;
                if (toygerPresenter.g != null) {
                    if (!ToygerPresenter.getInstance().o || toygerPresenter.d != null) {
                        toygerPresenter.b(ToygerConst.TOYGER_UI_MSG_FACE_COMPLETE);
                        return;
                    }
                    try {
                        new l(toygerPresenter.r, ToygerConst.TOYGER_VERIFY_VIDEO_NAME_NO_EXT, new faceverify.c(toygerPresenter)).b();
                    } catch (Throwable unused) {
                        toygerPresenter.b(ToygerConst.TOYGER_UI_MSG_FACE_COMPLETE);
                    }
                }
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ThreadControl.runOnMultiThread(new RunnableC0041a());
        }
    }

    public class b implements ICamCallback<Boolean> {
        public b() {
        }

        @Override // com.dtf.face.camera.ICamCallback
        public void onResult(Boolean bool) {
            Boolean bool2 = bool;
            if (bool2 == null || !bool2.booleanValue()) {
                ToygerPresenter.this.c();
            }
        }
    }

    public class c implements Runnable {

        public class a implements APICallback<String> {
            public a() {
            }

            @Override // com.dtf.face.network.APICallback
            public void onError(String str, String str2, String str3) {
                if ("stopPreviewError".equals(str3)) {
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    RecordService.getInstance().recordEvent(4, "photinusException", RecordConst.LOG_ERR_MSG, str2);
                    return;
                }
                ToygerFaceService toygerFaceService = ToygerPresenter.this.c;
                if (toygerFaceService != null) {
                    try {
                        toygerFaceService.updateNativeState(111, "");
                    } catch (Exception e) {
                        RecordService.getInstance().recordException(e);
                    }
                }
            }

            @Override // com.dtf.face.network.APICallback
            public void onSuccess(String str) {
                String str2 = str;
                ToygerFaceService toygerFaceService = ToygerPresenter.this.c;
                if (toygerFaceService != null) {
                    try {
                        toygerFaceService.updateNativeState(111, str2);
                    } catch (Exception unused) {
                    }
                }
            }
        }

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ToygerPresenter toygerPresenter = ToygerPresenter.this;
            toygerPresenter.z.getCameraExif(toygerPresenter.b.getCamera(), new a());
        }
    }

    public class d implements j {
        public final /* synthetic */ APICallback a;

        public d(APICallback aPICallback) {
            this.a = aPICallback;
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ Map b;

        public class a implements k {
            public a() {
            }

            @Override // faceverify.k
            public void a(String str, String str2) {
                e eVar = e.this;
                eVar.a(str, ((ToygerPairFaceInfo) eVar.a.get(0)).faceInfos.get(0).frame.rotation);
            }

            @Override // faceverify.k
            public void a() {
                e.this.a(null, 0);
            }
        }

        public e(List list, Map map) {
            this.a = list;
            this.b = map;
        }

        public void a(String str, int i) {
            OSSUploadUtils.OssInteralCB ossInteralCBOssUploadFile;
            OSSUploadUtils.OssInteralCB ossInteralCBOssUploadFile2;
            String strGenOssFileName;
            String strGenOssFileName2;
            OSSConfig oSSConfig = ToygerConfig.getInstance().getOSSConfig();
            String str2 = null;
            if (oSSConfig != null) {
                if (str != null) {
                    strGenOssFileName2 = MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, "faceCollect_" + i, ToygerConst.TOYGER_VERIFY_FILE_EXT_MP4);
                    ossInteralCBOssUploadFile = OSSUploadUtils.ossUploadFile(oSSConfig.OssEndPoint, oSSConfig.AccessKeyId, oSSConfig.AccessKeySecret, oSSConfig.SecurityToken, oSSConfig.BucketName, strGenOssFileName2, FileUtil.fileToBytes(new File(str)));
                } else {
                    ossInteralCBOssUploadFile = null;
                    strGenOssFileName2 = null;
                }
                strGenOssFileName = MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, "faceCollect", "json");
                String str3 = strGenOssFileName2;
                ossInteralCBOssUploadFile2 = this.b.get("metaInfo") != null ? OSSUploadUtils.ossUploadFile(oSSConfig.OssEndPoint, oSSConfig.AccessKeyId, oSSConfig.AccessKeySecret, oSSConfig.SecurityToken, oSSConfig.BucketName, strGenOssFileName, ((String) this.b.get("metaInfo")).getBytes()) : null;
                str2 = str3;
            } else {
                ossInteralCBOssUploadFile = null;
                ossInteralCBOssUploadFile2 = null;
                strGenOssFileName = "NULL";
            }
            RecordService recordService = RecordService.getInstance();
            String[] strArr = new String[10];
            strArr[0] = "bucketName";
            strArr[1] = oSSConfig != null ? oSSConfig.BucketName : "NULL";
            strArr[2] = "videoFileName";
            if (str2 == null) {
                str2 = "Null";
            }
            strArr[3] = str2;
            strArr[4] = "isVideoSuccess";
            strArr[5] = ossInteralCBOssUploadFile == null ? "Null" : String.valueOf(ossInteralCBOssUploadFile.success);
            strArr[6] = "metaInfoFileName";
            if (ossInteralCBOssUploadFile2 == null) {
                strGenOssFileName = "Null";
            }
            strArr[7] = strGenOssFileName;
            strArr[8] = "isMetaInfoSuccess";
            strArr[9] = ossInteralCBOssUploadFile2 != null ? String.valueOf(ossInteralCBOssUploadFile2.success) : "Null";
            recordService.recordEvent(2, "faceCaseCollect", strArr);
            ToygerPresenter.this.w.decrementAndGet();
            ToygerPresenter toygerPresenter = ToygerPresenter.this;
            toygerPresenter.getClass();
            ThreadControl.runOnSingleThread(new faceverify.b(toygerPresenter));
            RecordService.getInstance().flush(false);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((ToygerPairFaceInfo) this.a.get(0)).faceInfos == null || ((ToygerPairFaceInfo) this.a.get(0)).faceInfos.size() <= 0 || ((ToygerPairFaceInfo) this.a.get(0)).faceInfos.get(0).frame.data == null || ((ToygerPairFaceInfo) this.a.get(0)).faceInfos.get(0).frame.data.length <= 0) {
                a(null, 0);
                return;
            }
            l lVar = new l(i.a(((ToygerPairFaceInfo) this.a.get(0)).faceInfos), "" + System.currentTimeMillis(), new a());
            int i = ((ToygerPairFaceInfo) this.a.get(0)).faceInfos.get(0).frame.width;
            int i2 = ((ToygerPairFaceInfo) this.a.get(0)).faceInfos.get(0).frame.height;
            lVar.d = 0;
            lVar.e = i;
            lVar.f = i2;
            lVar.j = VideoFormatConfig.S;
            lVar.b();
        }
    }

    public static ToygerPresenter getInstance() {
        return a;
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback, faceverify.b0
    public PointF onAlignDepthPoint(PointF pointF) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        ICameraInterface iCameraInterface = this.b;
        if (iCameraInterface != null) {
            int colorWidth = iCameraInterface.getColorWidth();
            int colorHeight = this.b.getColorHeight();
            int depthWidth = this.b.getDepthWidth();
            int depthHeight = this.b.getDepthHeight();
            PointF pointF3 = new PointF();
            pointF3.x = pointF.x * colorWidth;
            pointF3.y = pointF.y * colorHeight;
            PointF pointFColorToDepth = this.b.colorToDepth(pointF3);
            pointF2.x = pointFColorToDepth.x / depthWidth;
            pointF2.y = pointFColorToDepth.y / depthHeight;
        }
        return pointF2;
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback
    public void onAsyncUpload(int i, byte[] bArr, byte[] bArr2, boolean z) {
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback
    public boolean onComplete(int i, byte[] bArr, byte[] bArr2, boolean z) {
        faceverify.e eVar = this.f;
        eVar.j = bArr;
        eVar.k = bArr2;
        SgomInfoManager.updateSgomInfo(-129750822, null);
        b(ToygerConst.TOYGER_UI_MSG_START_LOADING);
        m mVar = this.B;
        if (mVar == null) {
            c();
        } else {
            b bVar = new b();
            int[] iArr = mVar.h;
            boolean z2 = false;
            if (iArr != null) {
                int length = iArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (iArr[i2] == 4) {
                        z2 = true;
                        break;
                    }
                    i2++;
                }
            }
            if (z2) {
                mVar.k = "";
                mVar.l = "";
                mVar.m = "";
                mVar.n = -1;
                if (mVar.a != null) {
                    mVar.a(new q(mVar, bVar));
                }
            } else {
                bVar.onResult(Boolean.FALSE);
            }
        }
        return true;
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback
    public void onEncodeFaceInfo(List<ToygerFaceInfo> list, APICallback<String> aPICallback) {
        if (!ClientConfigUtil.enablePictureCapture()) {
            aPICallback.onSuccess(null);
            return;
        }
        if (list == null || list.size() <= 0) {
            aPICallback.onSuccess(null);
            return;
        }
        if (this.d == null) {
            this.d = new i();
        }
        i iVar = this.d;
        ToygerFaceInfo toygerFaceInfo = list.get(0);
        CameraData cameraData = this.p;
        int i = this.e;
        d dVar = new d(aPICallback);
        if ((iVar.c == -1 || iVar.d == -1 || iVar.e == -1) && cameraData != null) {
            iVar.c = cameraData.getRotateAngle();
            iVar.d = cameraData.getPreviewWidth();
            iVar.e = cameraData.getPreviewHeight();
        }
        iVar.b = i;
        iVar.a = toygerFaceInfo;
        iVar.l = dVar;
        i iVar2 = this.d;
        synchronized (iVar2) {
            if (iVar2.f <= 0) {
                iVar2.f = System.currentTimeMillis();
                iVar2.m = false;
                iVar2.a();
            }
        }
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback
    public void onEncodeLoading() {
        b(ToygerConst.TOYGER_UI_MSG_START_LOADING);
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback
    public void onEncryptUploadInfo(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get(a0.KEY_ELEMENT_CONTENT);
            if (obj != null) {
                this.f.h = (byte[]) obj;
            }
            Object obj2 = map.get(a0.KEY_CONTENT_MD5);
            if (obj2 != null) {
                this.f.d = (String) obj2;
            }
            Object obj3 = map.get(a0.KEY_CONTENT_BITMAP);
            if (obj3 != null) {
                this.f.c = (byte[]) obj3;
            }
            Object obj4 = map.get(a0.KEY_CONTENT_ATTR);
            if (obj4 != null) {
                this.f.e = (ToygerFaceAttr) obj4;
            }
            Object obj5 = map.get(a0.KEY_CONTENT_FACE_ATTR);
            if (obj5 != null) {
                this.f.f = (FaceInfo) obj5;
            }
            Object obj6 = map.get(a0.KEY_COLLECT_SIG);
            if (obj6 != null) {
                this.f.l = (String) obj6;
            }
            Object obj7 = map.get(a0.KEY_PREVIEW_TRACE);
            if (obj7 != null) {
                ToygerConfig.getInstance().setPreviewTrace(obj7.toString());
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onError(int i, Throwable th) {
        String str;
        switch (i) {
            case 100:
                str = ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_NO_DEVICE;
                break;
            case 101:
                if (th != null) {
                    RecordService.getInstance().recordException(th);
                }
                str = ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_OPEN_FAILED;
                break;
            case 102:
                str = ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_STREAM_ERROR;
                break;
            default:
                str = "Z7001";
                break;
        }
        a(str);
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback, faceverify.b0
    public boolean onEvent(int i, Map<String, Object> map) {
        String str = "";
        this.j = this.i == WorkState.FACE_CAPTURING ? 0 : 1;
        if (i != 1001) {
            switch (i) {
                case -48:
                    if (ToygerFaceAlgorithmConfig.ZFACE_PHOTINUS_LIVENESS.equals((String) map.get(PushConst.MESSAGE))) {
                        b(ToygerConst.TOYGER_UI_MSG_END_PHOTINUS);
                    }
                    Handler handler = this.g;
                    if (this.z != null && this.b != null && handler != null) {
                        String string = Arrays.toString(this.x.toArray());
                        if (!TextUtils.isEmpty(string)) {
                            string = string.replace("[", "").replace("]", "");
                        }
                        RecordService.getInstance().recordEvent(2, "nativePhotinus", "usedPhotinus", string);
                        handler.post(new c());
                        break;
                    } else {
                        ToygerFaceService toygerFaceService = this.c;
                        if (toygerFaceService != null) {
                            try {
                                toygerFaceService.updateNativeState(111, "");
                                break;
                            } catch (Exception unused) {
                                break;
                            }
                        }
                    }
                    break;
                case -47:
                    if (ToygerFaceAlgorithmConfig.ZFACE_PHOTINUS_LIVENESS.equals((String) map.get(PushConst.MESSAGE))) {
                        b(ToygerConst.TOYGER_UI_MSG_PHOTINUS_INTERRUPT);
                        break;
                    }
                    break;
                case -46:
                    if (ToygerFaceAlgorithmConfig.ZFACE_PHOTINUS_LIVENESS.equals((String) map.get(PushConst.MESSAGE))) {
                        b(ToygerConst.TOYGER_UI_MSG_END_PHOTINUS);
                        break;
                    }
                    break;
                case -45:
                    List<String> list = this.x;
                    if (list != null) {
                        list.clear();
                    }
                    if (ToygerFaceAlgorithmConfig.ZFACE_PHOTINUS_LIVENESS.equals((String) map.get(PushConst.MESSAGE))) {
                        b(ToygerConst.TOYGER_UI_MSG_START_PHOTINUS);
                        break;
                    }
                    break;
                case -44:
                    String str2 = (String) map.get(PushConst.MESSAGE);
                    this.A = str2;
                    this.x.add(str2);
                    int color = Color.parseColor(this.A);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = ToygerConst.TOYGER_UI_MSG_CHANGE_PHOTINUS_COLOR;
                    messageObtain.arg1 = color;
                    synchronized (this) {
                        Handler handler2 = this.g;
                        if (handler2 != null) {
                            handler2.sendMessage(messageObtain);
                        }
                        break;
                    }
                case -43:
                    a(1);
                    break;
                case -42:
                    a(11);
                    break;
                default:
                    if (i == -4) {
                        if (map != null && map.get("errSubCode") != null && (map.get("errSubCode") instanceof String)) {
                            str = (String) map.get("errSubCode");
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = ToygerConst.ZcodeConstants.ZCODE_INIT_TOYGER_ERROR;
                            break;
                        }
                    } else if (i == -3) {
                        str = ToygerConst.ZcodeConstants.ZCODE_LIVENESS_ERROR;
                        break;
                    } else if (i == -2) {
                        str = ToygerConst.ZcodeConstants.ZCODE_MODEL_LOAD_ERROR;
                        break;
                    } else if (i == -1) {
                        this.j = 1;
                        break;
                    }
                    break;
            }
        } else {
            Object obj = map.get(a0.KEY_COLLECT_SIG);
            if (obj != null) {
                this.f.l = obj.toString();
            }
            c();
        }
        if (!TextUtils.isEmpty(str)) {
            a(str);
        }
        return true;
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback
    public boolean onHighQualityFrame(Bitmap bitmap, ToygerAttr toygerAttr) {
        this.f.b = bitmap;
        return true;
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback
    public void onNativeDataUpdate(int i, List<ToygerPairFaceInfo> list, Map<String, String> map) {
        if (i != 100 || list == null || list.size() <= 0) {
            return;
        }
        this.w.addAndGet(1);
        ThreadControl.runOnMultiThread(new e(list, map));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:116|(1:121)(1:120)|122|(1:125)|126|(6:131|(1:133)|135|157|136|140)(1:130)|134|135|157|136|140) */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0267, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0268, code lost:
    
        com.dtf.face.log.RecordService.getInstance().recordException(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    @Override // com.dtf.face.camera.ICameraCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPreviewFrame(CameraData cameraData) {
        int algorithmAngle;
        ArrayList arrayList;
        int i;
        Upload upload;
        CopyOnWriteArrayList<CameraData> copyOnWriteArrayList;
        if (this.p == null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = ToygerConst.TOYGER_UI_MSG_FIRST_FRAME;
            synchronized (this) {
                Handler handler = this.g;
                if (handler != null) {
                    handler.sendMessage(messageObtain);
                }
            }
        }
        this.p = cameraData;
        if (this.l) {
            return;
        }
        boolean z = true;
        if (!this.m) {
            a();
            this.m = true;
        }
        WorkState workState = this.i;
        if ((workState == WorkState.FACE_CAPTURING || workState == WorkState.FACE_CAPTURING_DARK || workState == WorkState.PHOTINUS) && !this.k.getAndSet(true)) {
            ICameraInterface iCameraInterface = this.b;
            if (iCameraInterface != null) {
                algorithmAngle = iCameraInterface.getCameraViewRotation();
                if (!b()) {
                    algorithmAngle = (360 - algorithmAngle) % 360;
                }
            } else {
                algorithmAngle = 0;
            }
            AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
            if (androidClientConfig != null && androidClientConfig.getDeviceSettings() != null && androidClientConfig.getDeviceSettings().length > 0) {
                DeviceSetting deviceSetting = androidClientConfig.getDeviceSettings()[0];
                if (deviceSetting.isAlgorithmAuto()) {
                    ICameraInterface iCameraInterface2 = this.b;
                    if (iCameraInterface2 != null) {
                        algorithmAngle = iCameraInterface2.getCameraViewRotation();
                        if (!b()) {
                            algorithmAngle = (360 - algorithmAngle) % 360;
                        }
                    }
                } else {
                    algorithmAngle = deviceSetting.getAlgorithmAngle();
                }
            }
            cameraData.setRotateAngle(algorithmAngle);
            if (getInstance().o && !ClientConfigUtil.enablePictureCapture() && ((copyOnWriteArrayList = this.r) == null || copyOnWriteArrayList.size() <= 0)) {
                if (this.u) {
                    int i2 = this.t - 1;
                    this.t = i2;
                    if (i2 < 0) {
                        faceverify.d dVar = new faceverify.d(this);
                        synchronized (this) {
                            Handler handler2 = this.g;
                            if (handler2 != null) {
                                handler2.post(dVar);
                            }
                        }
                    } else {
                        if (this.q == null) {
                            this.q = new CopyOnWriteArrayList<>();
                        }
                        if (this.q.size() > Math.max(this.s, 0)) {
                            this.q.remove(0);
                        }
                        this.q.add(cameraData);
                    }
                }
            }
            try {
                byte[] bArrArray = cameraData.getColorData().array();
                ZIMFinallImage zIMFinallImage = ZIMFinallImage.getInstance();
                int colorWidth = cameraData.getColorWidth();
                int colorHeight = cameraData.getColorHeight();
                zIMFinallImage.getClass();
                if (bArrArray != null) {
                    zIMFinallImage.b = bArrArray;
                    zIMFinallImage.c = colorWidth;
                    zIMFinallImage.d = colorHeight;
                    zIMFinallImage.e = algorithmAngle;
                }
            } catch (Exception unused) {
            }
            ByteBuffer colorData = cameraData.getColorData();
            if (colorData != null) {
                arrayList = new ArrayList();
                TGFrame tGFrame = new TGFrame(colorData, cameraData.getColorWidth(), cameraData.getColorHeight(), algorithmAngle, cameraData.getColorFrameMode(), this.j);
                if (this.z != null && this.D == 6) {
                    JSONObject jSONObject = new JSONObject();
                    if (!StringUtil.isNullorEmpty(this.A)) {
                        jSONObject.put("color", (Object) this.A);
                        jSONObject.put("status", (Object) "normal");
                    }
                    if (this.z.isReady()) {
                        jSONObject.put("light-sensor", (Object) Float.valueOf(this.z.getReading()));
                        jSONObject.put("accuracy", (Object) Integer.valueOf(this.z.getSensorAccuracy()));
                    }
                    tGFrame.meta = jSONObject.toJSONString();
                }
                arrayList.add(tGFrame);
            } else {
                arrayList = null;
            }
            ByteBuffer depthData = cameraData.getDepthData();
            TGDepthFrame tGDepthFrame = depthData != null ? new TGDepthFrame(depthData, cameraData.getDepthWidth(), cameraData.getDepthHeight(), algorithmAngle) : null;
            ToygerFaceService toygerFaceService = this.c;
            if (toygerFaceService != null) {
                toygerFaceService.processImage(arrayList, tGDepthFrame);
            }
            this.k.set(false);
            m mVar = this.B;
            if (mVar != null) {
                if (mVar.g) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("whiteBalance", mVar.k);
                    map.put("zoom", mVar.m);
                    OSSConfig dtOssConfig = ToygerConfig.getInstance().getDtOssConfig();
                    if (dtOssConfig == null) {
                        RecordService.getInstance().recordEvent(4, "Chameleon", RecordConst.LOG_ERR_MSG, "ossConfig is null");
                        z = false;
                    } else {
                        String strGenOssFileName = MiscUtil.genOssFileName(dtOssConfig.chameleonFileNamePrefix, "chameleon", "jpeg");
                        mVar.p.add("/" + dtOssConfig.BucketName + "/" + strGenOssFileName);
                        mVar.q.add(strGenOssFileName);
                        mVar.a(map, "");
                        try {
                            Bitmap bitmap = CameraUtil.toBitmap(cameraData);
                            if (bitmap != null) {
                                AndroidClientConfig androidClientConfig2 = ToygerConfig.getInstance().getAndroidClientConfig();
                                int i3 = (androidClientConfig2 == null || (upload = androidClientConfig2.getUpload()) == null) ? 480 : upload.desiredWidth;
                                if (bitmap.getWidth() > i3 && i3 > 0) {
                                    bitmap = g.a(bitmap, i3);
                                }
                                float f = mVar.i;
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                if (f > 1.0f || f <= 0.0f) {
                                    if (f <= 0.0f) {
                                        i = 70;
                                    }
                                    bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                                    byteArrayOutputStream.flush();
                                    byteArrayOutputStream.close();
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    bitmap.recycle();
                                    mVar.o.add(byteArray);
                                } else {
                                    f *= 100.0f;
                                }
                                i = (int) f;
                                bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                                byteArrayOutputStream.flush();
                                byteArrayOutputStream.close();
                                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                                bitmap.recycle();
                                mVar.o.add(byteArray2);
                            } else {
                                RecordService.getInstance().recordEvent(4, "Chameleon", RecordConst.LOG_ERR_MSG, "bitmap is null");
                                mVar.o.add(null);
                            }
                        } catch (Throwable th) {
                            RecordService.getInstance().recordException(th);
                        }
                        mVar.g = false;
                        CameraSurfaceView cameraSurfaceView = mVar.a;
                        if (cameraSurfaceView != null) {
                            cameraSurfaceView.getCameraParams(new t(mVar));
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    c();
                }
            }
        }
    }

    @Override // com.dtf.toyger.base.face.ToygerFaceCallback
    public /* bridge */ /* synthetic */ boolean onStateUpdated(c0 c0Var, ToygerAttr toygerAttr, Map map) {
        return a((ToygerFaceState) c0Var, (ToygerFaceAttr) toygerAttr);
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onSurfaceChanged(double d2, double d3) {
        Message messageObtain = Message.obtain();
        messageObtain.what = ToygerConst.TOYGER_UI_MSG_SURFACE_CHANGE;
        messageObtain.arg1 = (int) d2;
        messageObtain.arg2 = (int) d3;
        synchronized (this) {
            Handler handler = this.g;
            if (handler != null) {
                handler.sendMessage(messageObtain);
            }
        }
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onSurfaceCreated() {
        m mVar;
        ICameraInterface iCameraInterface = this.b;
        if (iCameraInterface == null) {
            RecordService.getInstance().recordEvent(2, "onSurfaceCreated", RecordConst.LOG_ERR_MSG, "mCameraInterfaceIsNULL");
        } else {
            if (iCameraInterface.getCamera() == null || (mVar = this.B) == null) {
                return;
            }
            mVar.a = this.E;
        }
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onSurfaceDestroyed() {
    }

    public WorkState setWorkState(WorkState workState) {
        WorkState workState2 = this.i;
        this.i = workState;
        return workState2;
    }

    public void setZimRetCallback(IVerifyResultCallBack iVerifyResultCallBack) {
        this.h = iVerifyResultCallBack;
    }

    public final void a(String str) {
        Message messageObtain = Message.obtain();
        messageObtain.what = ToygerConst.TOYGER_UI_MSG_ERROR_CODE;
        messageObtain.obj = str;
        synchronized (this) {
            Handler handler = this.g;
            if (handler != null) {
                handler.sendMessage(messageObtain);
            }
        }
    }

    public final synchronized void b(int i) {
        Handler handler = this.g;
        if (handler != null) {
            handler.sendEmptyMessage(i);
        }
    }

    public void c() {
        if (this.g != null) {
            a(ToygerConst.TOYGER_UI_MSG_FACE_COMPLETE);
            a aVar = new a();
            synchronized (this) {
                Handler handler = this.g;
                if (handler != null) {
                    handler.post(aVar);
                }
            }
        }
        this.i = WorkState.FACE_COMPLETED;
    }

    public final boolean b() {
        DeviceSetting deviceSetting;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig == null) {
            return false;
        }
        DeviceSetting[] deviceSettings = androidClientConfig.getDeviceSettings();
        return deviceSettings.length > 0 && (deviceSetting = deviceSettings[0]) != null && !deviceSetting.isCameraAuto() && deviceSetting.getCameraID() == 0;
    }

    public boolean a(ToygerFaceState toygerFaceState, ToygerFaceAttr toygerFaceAttr) {
        int i = toygerFaceState.messageCode;
        int i2 = toygerFaceState.staticMessage;
        this.D = i2;
        if (!this.C && i == 24) {
            this.C = true;
            ModelDownloadUtil.cleanLocalModel(ToygerConfig.getInstance().getContext());
            RecordService.getInstance().recordEvent(4, "faceServiceConfig", "msg", "QUALITY_ERROR");
            a(ToygerConst.ZcodeConstants.ZCODE_FACE_QUALITY_ERROR);
            return true;
        }
        toygerFaceAttr.setCurrentAction(g.a(i2));
        ZIMFinallImage zIMFinallImage = ZIMFinallImage.getInstance();
        if (zIMFinallImage.g != null && ClientConfigUtil.getAttrCollectSize() > 0) {
            try {
                if (zIMFinallImage.g.size() > ClientConfigUtil.getAttrCollectSize()) {
                    zIMFinallImage.g.remove(0);
                }
                zIMFinallImage.g.add(toygerFaceAttr);
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
        }
        ZIMFinallImage zIMFinallImage2 = ZIMFinallImage.getInstance();
        if (zIMFinallImage2.h == null) {
            zIMFinallImage2.h = zIMFinallImage2.b;
            zIMFinallImage2.i = toygerFaceAttr;
        } else {
            ToygerFaceAttr toygerFaceAttr2 = zIMFinallImage2.i;
            if ((toygerFaceAttr2 != null && toygerFaceAttr.hasFace && toygerFaceAttr.quality > toygerFaceAttr2.quality) || toygerFaceAttr2 == null) {
                zIMFinallImage2.i = toygerFaceAttr;
                zIMFinallImage2.h = zIMFinallImage2.b;
            }
        }
        if (this.g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = ToygerConst.TOYGER_UI_MSG_SHOW_TIPS;
            messageObtain.arg1 = i;
            messageObtain.arg2 = this.D;
            faceverify.e eVar = this.f;
            eVar.getClass();
            if (eVar.a == null) {
                eVar.a = new Bundle();
            }
            eVar.a.putBoolean(ToygerConst.TOYGER_UI_MSG_LIP_MOVEMENT, toygerFaceAttr.lipMovement);
            eVar.a.putBoolean(ToygerConst.TOYGER_UI_MSG_HAS_FACE, toygerFaceAttr.hasFace);
            eVar.a.putInt(ToygerConst.TOYGER_UI_FACE_ID, toygerFaceAttr.faceId);
            eVar.a.putInt(ToygerConst.TOYGER_UI_ACTION_CODE, toygerFaceState.staticMessage);
            eVar.a.putInt(ToygerConst.TOYGER_UI_MESSAGE_CODE, toygerFaceState.messageCode);
            eVar.a.putFloat(ToygerConst.TOYGER_UI_TARGET_FACE_RATIO, toygerFaceState.targetFaceRegion);
            Bundle bundle = this.f.a;
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            synchronized (this) {
                Handler handler = this.g;
                if (handler != null) {
                    handler.sendMessage(messageObtain);
                }
            }
        }
        return true;
    }

    public final void a(int i) {
        if (this.g == null || !this.o || this.r == null) {
            return;
        }
        if (i == 11 || i == 14 || i == 15) {
            this.t = 5;
            this.u = true;
            return;
        }
        if (i == 902) {
            faceverify.d dVar = new faceverify.d(this);
            synchronized (this) {
                Handler handler = this.g;
                if (handler != null) {
                    handler.post(dVar);
                }
            }
            return;
        }
        if (i == 1) {
            if (!TextUtils.isEmpty(this.A)) {
                RecordService.getInstance().recordEvent(3, "photinusFaceLost", "currentColor", this.A);
                this.A = "";
            }
            this.t = 0;
            this.u = false;
            a(this.r);
            FaceDataFrameInfo.info_cache_bak = "";
        }
    }

    public final void a() {
        Upload upload;
        Boolean bool;
        ToygerCameraConfig toygerCameraConfig = new ToygerCameraConfig();
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        Boolean boolValueOf = null;
        if (androidClientConfig != null) {
            upload = androidClientConfig.getUpload();
            if (upload != null && (bool = upload.isMirror) != null) {
                boolValueOf = bool;
            }
        } else {
            upload = null;
        }
        ICameraInterface iCameraInterface = this.b;
        if (iCameraInterface != null) {
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(iCameraInterface.isMirror());
                if (upload != null) {
                    upload.isMirror = boolValueOf;
                }
            }
            this.n.put(a0.KEY_IS_MIRROR, Boolean.toString(boolValueOf.booleanValue()));
            CameraParams cameraParams = this.b.getCameraParams();
            if (cameraParams != null) {
                toygerCameraConfig.colorIntrin = cameraParams.color_intrin;
                toygerCameraConfig.depthIntrin = cameraParams.depth_intrin;
                toygerCameraConfig.color2depthExtrin = cameraParams.extrin;
                toygerCameraConfig.isAligned = cameraParams.isAligned;
            }
            toygerCameraConfig.roiRect = this.b.getROI();
        }
        this.n.put(a0.KEY_CAMERA_CONFIG, toygerCameraConfig);
        ToygerFaceService toygerFaceService = this.c;
        if (toygerFaceService != null) {
            if (!toygerFaceService.config(this.n)) {
                RecordService.getInstance().recordEvent(4, "faceServiceConfig", "status", "false");
                a(ToygerConst.ZcodeConstants.ZCODE_INIT_TOYGER_ERROR);
                return;
            }
            try {
                if (ToygerConfig.getInstance().getWishConfig() != null) {
                    ToygerFaceService toygerFaceService2 = this.c;
                    if (toygerFaceService2 != null) {
                        try {
                            toygerFaceService2.updateNativeState(103, String.valueOf(false));
                        } catch (Exception unused) {
                        }
                    }
                    ToygerFaceService toygerFaceService3 = this.c;
                    if (toygerFaceService3 == null) {
                    } else {
                        toygerFaceService3.updateNativeState(104, String.valueOf(false));
                    }
                } else {
                    ToygerFaceService toygerFaceService4 = this.c;
                    if (toygerFaceService4 == null) {
                    } else {
                        toygerFaceService4.updateNativeState(105, String.valueOf(false));
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    public void a(String str, String str2) {
        RecordService.getInstance().recordEvent(2, "sendErrorCode", RecordConst.LOG_ERR_CODE, str);
        if (!RecordService.NEED_FILE_LOG) {
            RecordService.getInstance().flush(true);
        }
        WorkState workState = WorkState.RET;
        if (workState == getInstance().i) {
            return;
        }
        getInstance().setWorkState(workState);
        IVerifyResultCallBack iVerifyResultCallBack = getInstance().h;
        if (iVerifyResultCallBack != null) {
            iVerifyResultCallBack.sendResAndExit(str, str2);
        }
    }

    public final void a(List<CameraData> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        list.clear();
    }
}
