package faceverify;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.ToygerPresenter;
import com.dtf.face.camera.CameraData;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.photinus.VideoEncoderHelper;
import com.dtf.face.utils.FileUtil;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.StringUtil;
import com.dtf.toyger.base.face.ToygerFaceInfo;
import com.dtf.toyger.base.face.ToygerPairFaceInfo;
import io.rong.imlib.model.PrivateSliceUploadInfo;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class i {
    public ToygerFaceInfo a;
    public j l;
    public int b = 0;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public long f = -1;
    public long g = -1;
    public List<h> h = null;
    public List<h> i = null;
    public List<h> j = null;
    public boolean k = false;
    public boolean m = false;
    public int n = 0;

    public final void a() {
        h next;
        List<ToygerPairFaceInfo> list;
        boolean booleanValue;
        RecordService.getInstance().recordEvent(4, "CaptureMaker", "status", "buildVideoInner");
        if (this.m) {
            return;
        }
        ToygerFaceInfo toygerFaceInfo = this.a;
        if (toygerFaceInfo != null && (list = toygerFaceInfo.videoFrames) != null && this.n < list.size()) {
            ToygerPairFaceInfo toygerPairFaceInfo = this.a.videoFrames.get(this.n);
            String strValueOf = (toygerPairFaceInfo == null || TextUtils.isEmpty(toygerPairFaceInfo.key)) ? String.valueOf(System.currentTimeMillis()) : toygerPairFaceInfo.key;
            RecordService.getInstance().recordEvent(4, "CaptureMaker", "status", "make", "action", strValueOf);
            String str = "full_PhotinusLiveness".equals(strValueOf) ? "photinusVideoFileId" : "multipic_" + strValueOf + "_video";
            try {
                if (this.h == null) {
                    synchronized (this) {
                        if (this.h == null) {
                            this.h = new CopyOnWriteArrayList();
                        }
                    }
                }
                if (this.k) {
                    booleanValue = false;
                } else {
                    try {
                        booleanValue = ToygerConfig.getInstance().getAndroidClientConfig().getCaptureConfig(this.b).getJSONObject(toygerPairFaceInfo.key).getBooleanValue("videoEvidence");
                        try {
                            this.k = booleanValue;
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                    }
                }
                String str2 = booleanValue ? ToygerConst.TOYGER_VERIFY_VIDEO_NAME_NO_EXT : str;
                new l(a(toygerPairFaceInfo.faceInfos), str2, new a(str2, booleanValue, str)).b();
                return;
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "CaptureMaker", RecordConst.LOG_ERR_TYPE, "buildVideoInner", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th), "fileName", str);
                this.n++;
                a();
                return;
            }
        }
        this.g = System.currentTimeMillis();
        RecordService.getInstance().recordEvent(4, "CaptureMaker", "status", TtmlNode.END, "cost", String.valueOf(this.g - this.f));
        j jVar = this.l;
        if (jVar != null) {
            ToygerPresenter.d dVar = (ToygerPresenter.d) jVar;
            ToygerPresenter toygerPresenter = ToygerPresenter.this;
            e eVar = toygerPresenter.f;
            i iVar = toygerPresenter.d;
            iVar.getClass();
            ArrayList arrayList = new ArrayList();
            try {
                List<h> listB = iVar.b();
                iVar.i = listB;
                if (listB != null) {
                    for (h hVar : listB) {
                        if (hVar.i) {
                            arrayList.add(hVar.h);
                        }
                    }
                }
            } catch (Throwable th2) {
                RecordService.getInstance().recordException(th2);
                arrayList.clear();
            }
            RecordService.getInstance().recordEvent(4, "CaptureMaker", "msg", "getOptionalFaceInfo-" + arrayList.size());
            eVar.g = arrayList;
            ToygerPresenter toygerPresenter2 = ToygerPresenter.this;
            e eVar2 = toygerPresenter2.f;
            i iVar2 = toygerPresenter2.d;
            iVar2.getClass();
            HashMap map = new HashMap();
            try {
                List<h> listB2 = iVar2.b();
                iVar2.i = listB2;
                if (listB2 != null) {
                    for (h hVar2 : listB2) {
                        if ("equipmentLiveness_pic".equals(hVar2.c)) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(hVar2.h);
                            map.put("equipmentLiveness", arrayList2);
                        }
                    }
                }
            } catch (Throwable th3) {
                RecordService.getInstance().recordException(th3);
                map.clear();
            }
            eVar2.p = map;
            List<h> list2 = ToygerPresenter.this.d.h;
            if (list2 != null) {
                try {
                    Iterator<h> it = list2.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (next.i) {
                            break;
                        }
                    }
                } catch (Throwable th4) {
                    RecordService.getInstance().recordException(th4);
                }
                next = null;
            } else {
                next = null;
            }
            if (next != null) {
                ToygerPresenter.this.f.i = next.e;
            }
            i iVar3 = ToygerPresenter.this.d;
            iVar3.getClass();
            JSONObject jSONObject = new JSONObject();
            List<h> list3 = iVar3.h;
            if (list3 != null) {
                for (h hVar3 : list3) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("w", (Object) Integer.valueOf(iVar3.c % 180 == 0 ? iVar3.d : iVar3.e));
                        jSONObject2.put("h", (Object) Integer.valueOf(iVar3.c % 180 == 0 ? iVar3.e : iVar3.d));
                        jSONObject2.put("size", (Object) Integer.valueOf(hVar3.k));
                        jSONObject2.put("type", (Object) null);
                        String jSONString = jSONObject2.toJSONString();
                        jSONObject.put(hVar3.c, (Object) hVar3.b);
                        if (!TextUtils.isEmpty(hVar3.d)) {
                            jSONObject.put(hVar3.d, (Object) hVar3.b);
                            jSONObject.put(hVar3.d + "_info", (Object) jSONString);
                        }
                        jSONObject.put(hVar3.c + "_info", (Object) jSONString);
                    } catch (Throwable th5) {
                        RecordService.getInstance().recordException(th5);
                    }
                }
            }
            iVar3.c();
            List<h> list4 = iVar3.j;
            if (list4 != null) {
                for (h hVar4 : list4) {
                    try {
                        jSONObject.put(hVar4.c, (Object) hVar4.b);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("size", (Object) Integer.valueOf(hVar4.g.length));
                        jSONObject.put(hVar4.c + "_info", (Object) jSONObject3.toJSONString());
                        Map<String, String> map2 = hVar4.j;
                        if (map2 != null && !StringUtil.isNullorEmpty(map2.get("colours"))) {
                            jSONObject.put("photinus_colours", (Object) map2.get("colours"));
                        }
                    } catch (Throwable th6) {
                        RecordService.getInstance().recordException(th6);
                    }
                }
            }
            dVar.a.onSuccess(jSONObject.toString());
        }
    }

    public List<h> b() {
        ToygerFaceInfo toygerFaceInfo;
        List<ToygerPairFaceInfo> list;
        if (this.i == null && (toygerFaceInfo = this.a) != null && (list = toygerFaceInfo.pictures) != null && list.size() > 0) {
            if (this.i == null) {
                synchronized (this) {
                    if (this.i == null) {
                        this.i = new CopyOnWriteArrayList();
                    }
                }
            }
            AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
            JSONObject captureConfig = androidClientConfig != null ? androidClientConfig.getCaptureConfig(this.b) : null;
            RecordService.getInstance().recordEvent(4, "CaptureMaker", "msg", "GetAllFaceInfo-" + this.a.pictures.size());
            for (ToygerPairFaceInfo toygerPairFaceInfo : this.a.pictures) {
                if (toygerPairFaceInfo.faceInfos != null) {
                    JSONObject jSONObject = captureConfig != null ? captureConfig.getJSONObject(toygerPairFaceInfo.key) : null;
                    List arrayList = jSONObject != null ? (List) MiscUtil.json2Object(jSONObject.getString("pictureToApp"), List.class) : new ArrayList();
                    for (int i = 0; i < toygerPairFaceInfo.faceInfos.size(); i++) {
                        h hVar = new h();
                        hVar.a = toygerPairFaceInfo.key;
                        hVar.g = toygerPairFaceInfo.faceInfos.get(i).encryptFrame.data;
                        hVar.j = toygerPairFaceInfo.faceInfos.get(i).extras;
                        if ("equipmentLiveness_pic".equals(toygerPairFaceInfo.key) || "nearfar_far_pic".equals(toygerPairFaceInfo.key) || "nearfar_near_pic".equals(toygerPairFaceInfo.key)) {
                            hVar.c = toygerPairFaceInfo.key;
                            hVar.h = toygerPairFaceInfo.faceInfos.get(i).jpegFrame.data;
                        } else {
                            hVar.c = "multipic_" + toygerPairFaceInfo.key + "_pic_" + i;
                            if (i < arrayList.size() && ((Boolean) arrayList.get(i)).booleanValue()) {
                                hVar.i = true;
                                hVar.h = toygerPairFaceInfo.faceInfos.get(i).jpegFrame.data;
                            }
                        }
                        this.i.add(hVar);
                    }
                }
            }
        }
        return this.i;
    }

    public List<h> c() {
        ToygerFaceInfo toygerFaceInfo;
        if (this.j == null && (toygerFaceInfo = this.a) != null && toygerFaceInfo.extras != null) {
            this.j = new ArrayList();
            for (Map.Entry<String, String> entry : this.a.extras.entrySet()) {
                if (entry.getKey().startsWith("full_meta_")) {
                    try {
                        h hVar = new h();
                        String key = entry.getKey();
                        hVar.a = key;
                        hVar.c = key;
                        hVar.g = entry.getValue().getBytes();
                        if ("full_meta_PhotinusLiveness".equals(entry.getKey())) {
                            HashMap map = new HashMap();
                            JSONObject object = JSONObject.parseObject(entry.getValue());
                            map.put("colours", object.getString("colours"));
                            object.remove("colours");
                            hVar.c = "photinusMetadataFileId";
                            hVar.g = object.toJSONString().getBytes();
                            hVar.j = map;
                        }
                        hVar.b = MiscUtil.getMd5(hVar.g);
                        hVar.e = Uri.withAppendedPath(VideoEncoderHelper.getVideoStorePathUri(ToygerConfig.getInstance().getContext()), hVar.c + PrivateSliceUploadInfo.FILE_SUFFIX).getPath();
                        FileUtil.writeContentToFile(new File(hVar.e), new String(hVar.g));
                        this.j.add(hVar);
                    } catch (Throwable th) {
                        RecordService.getInstance().recordException(th);
                    }
                }
            }
        }
        return this.j;
    }

    public class a implements k {
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ String c;

        public a(String str, boolean z, String str2) {
            this.a = str;
            this.b = z;
            this.c = str2;
        }

        @Override // faceverify.k
        public void a(String str, String str2) {
            h hVar = new h();
            hVar.f = true;
            i iVar = i.this;
            hVar.a = iVar.a.videoFrames.get(iVar.n).key;
            hVar.c = this.a;
            hVar.e = str;
            hVar.i = this.b;
            hVar.k = (int) FileUtil.getFileSize(new File(str));
            hVar.b = str2;
            if (this.b) {
                hVar.d = this.c;
            }
            i.this.h.add(hVar);
            i iVar2 = i.this;
            iVar2.n++;
            iVar2.a();
        }

        @Override // faceverify.k
        public void a() {
            h hVar = new h();
            hVar.f = false;
            i iVar = i.this;
            hVar.a = iVar.a.videoFrames.get(iVar.n).key;
            hVar.c = this.a;
            String str = this.c;
            hVar.d = str;
            boolean z = this.b;
            hVar.i = z;
            hVar.e = "";
            hVar.b = "";
            if (z) {
                hVar.d = str;
            }
            i.this.h.add(hVar);
            i iVar2 = i.this;
            iVar2.n++;
            iVar2.a();
        }
    }

    public static CopyOnWriteArrayList<CameraData> a(List<ToygerFaceInfo> list) {
        CopyOnWriteArrayList<CameraData> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (ToygerFaceInfo toygerFaceInfo : list) {
            CameraData cameraData = new CameraData();
            cameraData.setColorData(ByteBuffer.wrap(toygerFaceInfo.frame.data));
            cameraData.setPreviewWidth(toygerFaceInfo.frame.width);
            cameraData.setPreviewHeight(toygerFaceInfo.frame.height);
            cameraData.setRotateAngle(toygerFaceInfo.frame.rotation);
            copyOnWriteArrayList.add(cameraData);
        }
        return copyOnWriteArrayList;
    }
}
