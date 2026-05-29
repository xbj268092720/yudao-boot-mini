package faceverify;

import android.content.Context;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.ToygerPresenter;
import com.dtf.face.WorkState;
import com.dtf.face.camera.CameraData;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.camera.ICameraInterface;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.Upload;
import com.dtf.face.log.RecordService;
import com.dtf.face.photinus.PhotinusHelper;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.ModelDownloadUtil;
import com.dtf.toyger.base.face.ToygerFaceCallback;
import com.dtf.toyger.base.face.ToygerFaceService;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class a implements ICamCallback<ICameraInterface> {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ICamCallback b;
    public final /* synthetic */ ToygerPresenter c;

    public a(ToygerPresenter toygerPresenter, Context context, ICamCallback iCamCallback) {
        this.c = toygerPresenter;
        this.a = context;
        this.b = iCamCallback;
    }

    @Override // com.dtf.face.camera.ICamCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResult(ICameraInterface iCameraInterface) {
        byte[] fileContent;
        byte[] fileContent2;
        byte[] fileContent3;
        ToygerPresenter toygerPresenter = this.c;
        toygerPresenter.b = iCameraInterface;
        toygerPresenter.v = false;
        this.c.c = new ToygerFaceService();
        ToygerPresenter toygerPresenter2 = this.c;
        if (!toygerPresenter2.c.init(this.a, false, (ToygerFaceCallback) toygerPresenter2)) {
            this.b.onResult(Boolean.FALSE);
            return;
        }
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig != null) {
            Upload upload = androidClientConfig.getUpload();
            if (upload != null) {
                this.c.y = upload.photinusVideo;
                ToygerConfig.getInstance().setChameleonFrameEnable(upload.chameleonFrameEnable);
            }
            if (ToygerConfig.getInstance().isElemUI()) {
                this.c.l = true;
            }
        }
        ToygerPresenter toygerPresenter3 = this.c;
        if (toygerPresenter3.y) {
            toygerPresenter3.z = new PhotinusHelper(this.a);
        }
        if (ToygerConfig.getInstance().isChameleonFrameEnable()) {
            this.c.B = new m();
        }
        if (androidClientConfig == null) {
            RecordService.getInstance().recordEvent(4, "ClientConfigError", "status", "ClientCfg null");
            this.b.onResult(Boolean.FALSE);
            return;
        }
        ToygerPresenter toygerPresenter4 = this.c;
        boolean zNeedVideoEvidence = ToygerConfig.getInstance().needVideoEvidence();
        synchronized (toygerPresenter4) {
            toygerPresenter4.o = zNeedVideoEvidence;
            if (zNeedVideoEvidence) {
                CopyOnWriteArrayList<CameraData> copyOnWriteArrayList = toygerPresenter4.q;
                if (copyOnWriteArrayList == null) {
                    toygerPresenter4.q = new CopyOnWriteArrayList<>();
                } else {
                    toygerPresenter4.a(copyOnWriteArrayList);
                }
                CopyOnWriteArrayList<CameraData> copyOnWriteArrayList2 = toygerPresenter4.r;
                if (copyOnWriteArrayList2 == null) {
                    toygerPresenter4.r = new CopyOnWriteArrayList<>();
                } else {
                    toygerPresenter4.a(copyOnWriteArrayList2);
                }
                toygerPresenter4.t = 0;
                toygerPresenter4.u = false;
                toygerPresenter4.a(toygerPresenter4.r);
            }
        }
        this.c.s = ToygerConfig.getInstance().getCaptureFrameLimit();
        ToygerPresenter toygerPresenter5 = this.c;
        toygerPresenter5.getClass();
        File fileChooseValidHighFaceModel = ModelDownloadUtil.chooseValidHighFaceModel(ToygerConfig.getInstance().getContext());
        if (fileChooseValidHighFaceModel != null && (fileContent3 = MiscUtil.readFileContent(fileChooseValidHighFaceModel.getAbsolutePath())) != null) {
            toygerPresenter5.n.put(a0.ASSET_FACE_HIGH, fileContent3);
        }
        File fileChooseValidFaceModel = ModelDownloadUtil.chooseValidFaceModel(ToygerConfig.getInstance().getContext());
        if (fileChooseValidFaceModel != null && (fileContent2 = MiscUtil.readFileContent(fileChooseValidFaceModel.getAbsolutePath())) != null) {
            toygerPresenter5.n.put(a0.ASSET_FACE, fileContent2);
        }
        File fileChooseQualityFaceModel = ModelDownloadUtil.chooseQualityFaceModel(ToygerConfig.getInstance().getContext());
        if (fileChooseQualityFaceModel != null && (fileContent = MiscUtil.readFileContent(fileChooseQualityFaceModel.getAbsolutePath())) != null) {
            toygerPresenter5.n.put(a0.ASSET_QUALITY, fileContent);
        }
        toygerPresenter5.n.put("porting", "JRCloud");
        toygerPresenter5.n.put(a0.KEY_PUBLIC_KEY, MiscUtil.readAssetsFile(ToygerConfig.getInstance().getContext(), ToygerConst.TOYGER_PUBLIC_KEY_NAME));
        toygerPresenter5.n.put(a0.KEY_META_SERIALIZER, Integer.toString(1));
        toygerPresenter5.n.put(a0.KEY_PHOTINUS_CONFIG, Boolean.valueOf(toygerPresenter5.y));
        toygerPresenter5.n.put(a0.KEY_ENABLE_VIDEO_CAPTURE_CONFIG, Boolean.valueOf(ToygerConfig.getInstance().needVideoEvidence()));
        if (androidClientConfig != null) {
            toygerPresenter5.n.put(a0.KEY_LOCAL_MATCHING_COMMAND, androidClientConfig.getVerifyMode());
            toygerPresenter5.n.put(a0.KEY_ALGORITHM_CONFIG, androidClientConfig.getAlgorithm() != null ? androidClientConfig.getAlgorithm() : "");
            toygerPresenter5.n.put(a0.KEY_UPLOAD_CONFIG, androidClientConfig.getUpload() != null ? androidClientConfig.getUpload() : "");
        }
        this.c.i = WorkState.FACE_CAPTURING;
        this.b.onResult(Boolean.TRUE);
    }
}
