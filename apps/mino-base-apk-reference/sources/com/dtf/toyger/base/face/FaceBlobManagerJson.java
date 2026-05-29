package com.dtf.toyger.base.face;

import android.util.Base64;
import com.alibaba.fastjson.JSON;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.network.model.FaceInfo;
import com.dtf.toyger.base.algorithm.TGFrame;
import faceverify.e0;
import faceverify.f0;
import faceverify.g0;
import faceverify.h0;
import faceverify.i0;
import faceverify.j0;
import io.rong.rtslog.RtsLogConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_zkfv_1tj;

/* loaded from: classes.dex */
public class FaceBlobManagerJson extends FaceBlobManager {
    private List<f0> mMonitorBlobElems;
    private ToygerFaceCallback toygerFaceCallback;

    static {
        java2jni_do_not_delete_this_library_zkfv_1tj.loadLibrary();
    }

    public FaceBlobManagerJson() {
    }

    private h0 deSerializerByteArray(String str) {
        if (str != null) {
            return (h0) JSON.parseObject(str, h0.class);
        }
        return null;
    }

    private void generateBlobInfoCache(FaceInfo faceInfo) {
        FaceDataFrameInfo.info_cache = i0.b(("" + faceInfo.rect.right + faceInfo.rect.left + faceInfo.rect.bottom + faceInfo.rect.top).getBytes());
    }

    private j0 generateMeta(List<ToygerFaceInfo> list, Map<String, Object> map, String str) {
        j0 j0Var = new j0();
        j0Var.type = g0.META_TYPE_FACE;
        j0Var.score = map;
        j0Var.serialize = 1;
        HashMap map2 = new HashMap();
        map2.put(g0.BLOB_ELEM_IMAGE_TYPE, "jpeg");
        HashMap map3 = new HashMap();
        SgomInfoManager.updateToken();
        map3.put(g0.BLOB_ELEM_IMAGE_HASHCODE, str);
        map2.put(g0.BLOB_ELEM_IMAGE_RUNTIMEINFO, map3);
        j0Var.collectInfo = map2;
        return j0Var;
    }

    @Override // com.dtf.toyger.base.face.FaceBlobManager
    public void addMonitorImage(TGFrame tGFrame) {
    }

    @Override // com.dtf.toyger.base.face.FaceBlobManager
    public native Map<String, Object> generateBlob(Map<String, Object> map);

    @Override // com.dtf.toyger.base.face.FaceBlobManager, faceverify.g0
    public native byte[] generateBlob(List<ToygerFaceInfo> list, Map<String, Object> map);

    @Override // com.dtf.toyger.base.face.FaceBlobManager
    public byte[] generateFaceBlob(TGFrame tGFrame, ToygerFaceAttr toygerFaceAttr) {
        return null;
    }

    public FaceInfo generateFaceInfo(ToygerFaceInfo toygerFaceInfo, boolean z) {
        FaceInfo faceInfo = new FaceInfo();
        TGFrame tGFrame = toygerFaceInfo.frame;
        int i = tGFrame.rotation % 180 == 0 ? tGFrame.width : tGFrame.height;
        int i2 = tGFrame.width;
        if (i == i2) {
            i2 = tGFrame.height;
        }
        int iIntValue = (i <= this.config.getDesiredWidth().intValue() || this.config.getDesiredWidth().intValue() <= 0) ? i : this.config.getDesiredWidth().intValue();
        faceInfo.rect = FaceBlobManager.convertFaceRegion(((ToygerFaceAttr) toygerFaceInfo.attr).region(), iIntValue, (int) ((iIntValue / i) * i2), toygerFaceInfo.frame.rotation, z);
        faceInfo.quality = ((ToygerFaceAttr) toygerFaceInfo.attr).quality();
        return faceInfo;
    }

    @Override // com.dtf.toyger.base.face.FaceBlobManager
    public byte[] generateLocalMatchingBlob(String str, byte[] bArr, byte[] bArr2, String str2) {
        String[] strArrSplit;
        j0 j0Var = new j0();
        j0Var.type = g0.META_TYPE_FACE;
        HashMap map = new HashMap(2);
        if (bArr2 != null) {
            map.put(g0.META_COLL_KEY_IMAGE_SIG, bArr2);
        }
        if (str != null) {
            map.put(g0.META_COLL_KEY_AUTH_INFO, str);
        }
        map.put(g0.BLOB_ELEM_IMAGE_TYPE, "jpeg");
        j0Var.collectInfo = map;
        j0Var.serialize = 1;
        ArrayList arrayList = new ArrayList();
        e0 e0Var = new e0();
        if (bArr != null) {
            FaceInfo faceInfo = new FaceInfo();
            if (str2 != null && (strArrSplit = str2.split(RtsLogConst.COMMA)) != null && strArrSplit.length != 4) {
                faceInfo.rect.left = Integer.parseInt(strArrSplit[0]);
                faceInfo.rect.top = Integer.parseInt(strArrSplit[1]);
                faceInfo.rect.right = Integer.parseInt(strArrSplit[2]);
                faceInfo.rect.bottom = Integer.parseInt(strArrSplit[3]);
            }
            f0 f0Var = new f0();
            f0Var.type = g0.BLOB_ELEM_TYPE_FACE;
            f0Var.subType = g0.SUB_TYPE_PANO;
            try {
                f0Var.content = Base64.encodeToString(bArr, 2);
            } catch (Throwable unused) {
            }
            f0Var.version = "1.0";
            f0Var.idx = 0;
            ArrayList arrayList2 = new ArrayList();
            f0Var.faceInfos = arrayList2;
            arrayList2.add(faceInfo);
            arrayList.add(f0Var);
        }
        e0Var.b = arrayList;
        e0Var.a = "1.0";
        h0 h0Var = new h0();
        h0Var.b = e0Var;
        h0Var.a = j0Var;
        return JSON.toJSONString(h0Var).getBytes();
    }

    @Override // com.dtf.toyger.base.face.FaceBlobManager
    public byte[] getFileIdBlob(String str) {
        HashMap map = new HashMap();
        map.put("fileid", str);
        j0 j0VarGenerateMeta = generateMeta(null, map, "getFileIdBlob");
        h0 h0Var = new h0();
        h0Var.a = j0VarGenerateMeta;
        h0Var.b = new e0();
        return JSON.toJSONString(h0Var).getBytes();
    }

    @Override // com.dtf.toyger.base.face.FaceBlobManager
    public byte[] getMonitorBlob() {
        List<f0> list = this.mMonitorBlobElems;
        byte[] bytes = null;
        if (list != null && !list.isEmpty()) {
            j0 j0VarGenerateMeta = generateMeta(null, null, "monitorPNG");
            e0 e0Var = new e0();
            e0Var.b = this.mMonitorBlobElems;
            e0Var.a = "1.0";
            h0 h0Var = new h0();
            h0Var.b = e0Var;
            h0Var.a = j0VarGenerateMeta;
            synchronized (this) {
                bytes = JSON.toJSONString(h0Var).getBytes();
            }
        }
        return bytes;
    }

    @Override // com.dtf.toyger.base.face.FaceBlobManager, faceverify.g0
    public boolean isUTF8() {
        return true;
    }

    public FaceBlobManagerJson(ToygerFaceBlobConfig toygerFaceBlobConfig, boolean z, ToygerFaceCallback toygerFaceCallback) {
        super(toygerFaceBlobConfig, z);
        this.toygerFaceCallback = toygerFaceCallback;
    }
}
