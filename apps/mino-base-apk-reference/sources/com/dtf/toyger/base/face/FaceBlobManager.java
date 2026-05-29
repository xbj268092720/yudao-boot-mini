package com.dtf.toyger.base.face;

import android.graphics.Rect;
import android.graphics.RectF;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.toyger.base.algorithm.TGFrame;
import faceverify.g0;
import faceverify.i0;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class FaceBlobManager extends g0<ToygerFaceInfo> {
    public static final int MONITOR_COMPRESS_RATE = 30;
    public static final int MONITOR_IMAGE_WIDTH = 160;
    public byte[] bestDepthImage;
    public byte[] bestIRImage;
    public byte[] bestLightImage;
    public String compressFormat;
    public float compressRate;
    public ToygerDepthInfo depthInfo;
    public int desireWidth;
    public TGFrame irFrame;
    public boolean isMirror;
    public boolean isNano;

    public FaceBlobManager() {
    }

    public static Rect convertFaceRegion(RectF rectF, int i, int i2, int i3, boolean z) {
        if (z) {
            float f = i;
            float f2 = i2;
            return new Rect((int) ((1.0f - rectF.right) * f), (int) (rectF.top * f2), (int) ((1.0f - rectF.left) * f), (int) (rectF.bottom * f2));
        }
        float f3 = i;
        float f4 = i2;
        return new Rect((int) (rectF.left * f3), (int) (rectF.top * f4), (int) (rectF.right * f3), (int) (rectF.bottom * f4));
    }

    public abstract void addMonitorImage(TGFrame tGFrame);

    public abstract Map<String, Object> generateBlob(Map<String, Object> map);

    @Override // faceverify.g0
    public abstract byte[] generateBlob(List<ToygerFaceInfo> list, Map<String, Object> map);

    public abstract byte[] generateFaceBlob(TGFrame tGFrame, ToygerFaceAttr toygerFaceAttr);

    public abstract byte[] generateLocalMatchingBlob(String str, byte[] bArr, byte[] bArr2, String str2);

    public String getBlobElemType(ToygerFaceInfo toygerFaceInfo) {
        if (toygerFaceInfo.frame.frameType == 0) {
            return g0.SUB_TYPE_PANO;
        }
        RecordService.getInstance().recordEvent(4, "ToygerFrameTypeError", RecordConst.LOG_ERR_MSG, String.valueOf(toygerFaceInfo.frame.frameType));
        return g0.SUB_TYPE_PANO;
    }

    public abstract byte[] getFileIdBlob(String str);

    @Override // faceverify.g0
    public byte[] getKey() {
        return this.crypto.b;
    }

    public abstract byte[] getMonitorBlob();

    @Override // faceverify.g0
    public abstract boolean isUTF8();

    public FaceBlobManager(ToygerFaceBlobConfig toygerFaceBlobConfig, boolean z) {
        this.config = toygerFaceBlobConfig;
        this.desireWidth = toygerFaceBlobConfig.desiredWidth;
        this.crypto = new i0(toygerFaceBlobConfig.pubkey, z);
    }
}
