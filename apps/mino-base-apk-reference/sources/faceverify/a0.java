package faceverify;

import android.content.Context;
import android.graphics.PointF;
import com.dtf.toyger.base.ToygerAttr;
import com.dtf.toyger.base.ToygerBiometricInfo;
import com.dtf.toyger.base.algorithm.IToygerDelegate;
import com.dtf.toyger.base.algorithm.TGDepthFrame;
import com.dtf.toyger.base.algorithm.TGFrame;
import com.dtf.toyger.base.face.ToygerFaceAlgorithmConfig;
import com.ypx.imagepicker.bean.ImageSet;
import faceverify.b0;
import faceverify.c0;
import faceverify.z;
import io.rong.push.common.PushConst;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class a0<C extends b0, State extends c0, Attr extends ToygerAttr, Info extends ToygerBiometricInfo, AlgorithmConfig extends z> implements IToygerDelegate<State, Attr, Info> {
    public static final String ASSET_DOC = "toyger.doc.dat";
    public static final String ASSET_FACE = "toyger.face.dat";
    public static final String ASSET_FACE_HIGH = "toyger.face.high.dat";
    public static final String ASSET_LICENSE = "toyger.license";
    public static final String ASSET_MOUTH = "toyger.mouth.dat";
    public static final String ASSET_QUALITY = "toyger.quality.dat";
    public static final String KEY_ALGORITHM_CONFIG = "algorithm";
    public static final String KEY_ASYNC_BLOB = "AsyncBlob";
    public static final String KEY_CAMERA_CONFIG = "camera_config";
    public static final String KEY_COLLECT_SIG = "collectInfoSig";
    public static final String KEY_COMPLETE_BLOB = "CompleteBlob";
    public static final String KEY_CONTENT_ATTR = "elementContentAttr";
    public static final String KEY_CONTENT_BITMAP = "elementContentBitmap";
    public static final String KEY_CONTENT_FACE_ATTR = "elementFaceAttr";
    public static final String KEY_CONTENT_MD5 = "elementContentMd5";
    public static final String KEY_CONTENT_SIG = "contentSig";
    public static final String KEY_DOC_FRAME_RECT = "docFrameRect";
    public static final String KEY_ELEMENT_CONTENT = "elementContent";
    public static final String KEY_ENABLE_ENCUP = "enableEncUp";
    public static final String KEY_ENABLE_VIDEO_CAPTURE_CONFIG = "enableVideoCapture";
    public static final String KEY_FACE_AREA = "faceArea";
    public static final String KEY_IFFA_MSG = "IFFAMsg";
    public static final String KEY_IS_MIRROR = "is_mirror";
    public static final String KEY_LOCAL_MATCHING_COMMAND = "LocalMatchingCommand";
    public static final String KEY_META_SERIALIZER = "meta_serializer";
    public static final String KEY_NINE_SHOT_BLOB = "NineShootBlob";
    public static final String KEY_PHOTINUS_CONFIG = "photinus";
    public static final String KEY_PREVIEW_TRACE = "previewTrace";
    public static final String KEY_PUBLIC_KEY = "pubkey";
    public static final String KEY_RES_9_CONTENT = "content";
    public static final String KEY_RES_9_IS_UTF8 = "isUTF8";
    public static final String KEY_RES_9_KEY = "key";
    public static final String KEY_ROTATE_TIMES = "rotateTimes";
    public static final String KEY_TOKEN = "TOKEN";
    public static final String KEY_UPLOAD_CONFIG = "upload";
    public static final String KEY_USER_ID = "USER_ID";
    public static final String P_TAG_ANDROID = "TOYGER_FLOW_ANDROID";
    public static final String P_TAG_NATIVE = "TOYGER_FLOW_NATIVE";
    public static final String TAG = "TOYGER_FLOW_ANDROID";
    public static final String TAG_NATIVE = "TOYGER_FLOW_NATIVE";
    public C mToygerCallback;

    public static boolean preLoad(Context context) {
        return false;
    }

    public abstract boolean config(Map<String, Object> map);

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public PointF handleAlignDepthPoint(PointF pointF) {
        return this.mToygerCallback.onAlignDepthPoint(pointF);
    }

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public abstract void handleCaptureCompleted(int i, List<Info> list, Map<String, Object> map);

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public void handleEventTriggered(int i, String str) {
        HashMap map;
        if (i != -16 && i != -15) {
            switch (i) {
                case -48:
                case -47:
                case -46:
                case -45:
                case -44:
                    map = new HashMap();
                    map.put(PushConst.MESSAGE, str);
                    break;
                default:
                    map = null;
                    break;
            }
        } else {
            map = new HashMap();
            if (str != null) {
                map.put(ToygerFaceAlgorithmConfig.DRAGONFLY_LIVENESS, str);
            } else {
                map.put(ToygerFaceAlgorithmConfig.DRAGONFLY_LIVENESS, ImageSet.ID_ALL_MEDIA);
            }
        }
        this.mToygerCallback.onEvent(i, map);
    }

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public abstract void handleInfoReady(TGFrame tGFrame, Attr attr);

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public abstract void handleLog(int i, HashMap<String, Object> map);

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public abstract void handleScanCompleted(int i, List<Info> list, Map<String, Object> map);

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public abstract void handleStateUpdated(State state, Attr attr);

    public abstract boolean init(Context context, C c, String str, String str2, Map<String, Object> map);

    public abstract boolean init(Context context, boolean z, C c);

    public abstract boolean processImage(List<TGFrame> list, TGDepthFrame tGDepthFrame);

    public abstract void release();

    public abstract void reset();

    public abstract void updateNativeState(int i, String str);
}
