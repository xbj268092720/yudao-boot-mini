package com.dtf.toyger.base.algorithm;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public class TGFaceAttr {
    public float blur_score;
    public float brightness;
    public float confidence;
    public String currentAction;
    public float deepLiveness;
    public float depthQuality;
    public short distance;
    public boolean eyeBlink;
    public boolean eyeOpen;
    public int faceCount;
    public int faceId;
    public RectF faceRegion;
    public float faceinfo_quality_score;
    public float gaussian;
    public float good_light_score;
    public boolean hasFace;
    public float hat_score;
    public int index;
    public float integrity;
    public float iodRatio;
    public boolean isBlur_ok;
    public boolean isHat;
    public boolean isMask;
    public boolean isOcclusion_ok;
    public boolean isPitch_ok;
    public boolean isRoll_ok;
    public boolean isYaw_ok;
    public float[] keypts10;
    public float leftEyeBlinkRatio;
    public float leftEyeBlinkRatioMax;
    public float leftEyeBlinkRatioMin;
    public float leftEyeOcclusionScore;
    public int light_status;
    public boolean lipMovement;
    public float mask_score;
    public float motion;
    public float occlusion_score;
    public int otherFaceCount;
    public float[] otherFacePos;
    public float pitch;
    public float pitch_score;
    public float quality;
    public int quality_status;
    public float rightEyeBlinkRatio;
    public float rightEyeBlinkRatioMax;
    public float rightEyeBlinkRatioMin;
    public float rightEyeOcclusionScore;
    public float roll;
    public float roll_score;
    public boolean userNewQuality;
    public float yaw;
    public float yaw_score;

    public TGFaceAttr() {
        this.faceId = -1;
        this.depthQuality = -1.0f;
        this.userNewQuality = false;
        this.faceRegion = new RectF();
    }

    public void setCurrentAction(String str) {
        this.currentAction = str;
    }

    public String toString() {
        StringBuilder sbAppend = new StringBuilder("{\"1\":\"").append(this.currentAction).append("\",\"2\":\"").append(this.hasFace).append("\",\"3\":\"").append(this.faceId).append("\",\"4\":\"").append(this.eyeBlink).append("\",\"5\":\"").append(this.eyeOpen).append("\",\"6\":\"").append(this.faceRegion).append("\",\"7\":\"").append(this.quality).append("\",\"8\":\"").append(this.yaw).append("\",\"9\":\"").append(this.pitch).append("\",\"10\":\"").append(this.gaussian).append("\",\"11\":\"").append(this.motion).append("\",\"12\":\"").append(this.brightness).append("\",\"13\":\"").append(this.integrity).append("\",\"14\":\"").append(this.leftEyeBlinkRatio).append("\",\"15\":\"").append(this.leftEyeBlinkRatioMin).append("\",\"16\":\"").append(this.leftEyeBlinkRatioMax).append("\",\"17\":\"").append(this.rightEyeBlinkRatio).append("\",\"18\":\"").append(this.leftEyeOcclusionScore).append("\",\"19\":\"").append(this.rightEyeBlinkRatioMin).append("\",\"20\":\"").append(this.rightEyeBlinkRatioMax).append("\",\"21\":\"").append(this.rightEyeOcclusionScore).append("\",\"22\":\"").append((int) this.distance).append("\",\"23\":\"").append(Arrays.toString(this.keypts10)).append("\",\"24\":\"").append(this.confidence).append("\",\"25\":\"").append(this.roll).append("\",\"26\":\"").append(this.iodRatio).append("\",\"27\":\"").append(this.deepLiveness).append("\",\"28\":\"").append(this.depthQuality).append("\",\"29\":\"").append(this.faceCount).append("\",\"30\":\"");
        float[] fArr = this.otherFacePos;
        return sbAppend.append(fArr == null ? "null" : Arrays.toString(fArr)).append("\",\"31\":\"").append(this.otherFaceCount).append("\",\"32\":\"").append(this.lipMovement).append("\",\"33\":\"").append(this.userNewQuality).append("\",\"34\":\"").append(this.mask_score).append("\",\"35\":\"").append(this.hat_score).append("\",\"36\":\"").append(this.faceinfo_quality_score).append("\",\"37\":\"").append(this.blur_score).append("\",\"38\":\"").append(this.good_light_score).append("\",\"39\":\"").append(this.occlusion_score).append("\",\"40\":\"").append(this.pitch_score).append("\",\"41\":\"").append(this.yaw_score).append("\",\"42\":\"").append(this.roll_score).append("\",\"43\":\"").append(this.isHat).append("\",\"44\":\"").append(this.isMask).append("\",\"45\":\"").append(this.isBlur_ok).append("\",\"46\":\"").append(this.isOcclusion_ok).append("\",\"47\":\"").append(this.isPitch_ok).append("\",\"48\":\"").append(this.isYaw_ok).append("\",\"49\":\"").append(this.isRoll_ok).append("\",\"50\":\"").append(this.light_status).append("\",\"51\":\"").append(this.quality_status).append("\"}").toString();
    }

    public TGFaceAttr(boolean z, int i, boolean z2, boolean z3, RectF rectF, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, short s, float[] fArr, float f14, float f15, float f16, float f17, float f18) {
        this.userNewQuality = false;
        this.hasFace = z;
        this.eyeOpen = z3;
        this.faceId = i;
        this.eyeBlink = z2;
        this.faceRegion = rectF;
        this.quality = f;
        this.yaw = f2;
        this.pitch = f3;
        this.gaussian = f4;
        this.motion = f5;
        this.brightness = f6;
        this.integrity = f7;
        this.leftEyeBlinkRatio = f8;
        this.leftEyeBlinkRatioMin = f9;
        this.leftEyeBlinkRatioMax = f10;
        this.rightEyeBlinkRatio = f11;
        this.rightEyeBlinkRatioMin = f12;
        this.rightEyeBlinkRatioMax = f13;
        this.distance = s;
        this.keypts10 = fArr;
        this.confidence = f14;
        this.roll = f15;
        this.iodRatio = f16;
        this.deepLiveness = f17;
        this.depthQuality = f18;
        this.faceCount = 0;
        this.otherFaceCount = 0;
        this.otherFacePos = null;
    }

    public TGFaceAttr(TGFaceAttr tGFaceAttr) {
        this.faceId = -1;
        this.depthQuality = -1.0f;
        this.userNewQuality = false;
        if (tGFaceAttr != null) {
            this.hasFace = tGFaceAttr.hasFace;
            this.faceId = tGFaceAttr.faceId;
            this.eyeOpen = tGFaceAttr.eyeOpen;
            this.eyeBlink = tGFaceAttr.eyeBlink;
            this.faceRegion = new RectF(tGFaceAttr.faceRegion);
            this.quality = tGFaceAttr.quality;
            this.yaw = tGFaceAttr.yaw;
            this.pitch = tGFaceAttr.pitch;
            this.gaussian = tGFaceAttr.gaussian;
            this.motion = tGFaceAttr.motion;
            this.brightness = tGFaceAttr.brightness;
            this.integrity = tGFaceAttr.integrity;
            this.leftEyeBlinkRatio = tGFaceAttr.leftEyeBlinkRatio;
            this.leftEyeBlinkRatioMin = tGFaceAttr.leftEyeBlinkRatioMin;
            this.leftEyeBlinkRatioMax = tGFaceAttr.leftEyeBlinkRatioMax;
            this.leftEyeOcclusionScore = tGFaceAttr.leftEyeOcclusionScore;
            this.rightEyeBlinkRatio = tGFaceAttr.rightEyeBlinkRatio;
            this.rightEyeBlinkRatioMin = tGFaceAttr.rightEyeBlinkRatioMin;
            this.rightEyeBlinkRatioMax = tGFaceAttr.rightEyeBlinkRatioMax;
            this.rightEyeOcclusionScore = tGFaceAttr.rightEyeOcclusionScore;
            this.distance = tGFaceAttr.distance;
            this.keypts10 = tGFaceAttr.keypts10;
            this.confidence = tGFaceAttr.confidence;
            this.roll = tGFaceAttr.roll;
            this.iodRatio = tGFaceAttr.iodRatio;
            this.deepLiveness = tGFaceAttr.deepLiveness;
            this.depthQuality = tGFaceAttr.depthQuality;
            this.faceCount = tGFaceAttr.faceCount;
            this.otherFaceCount = tGFaceAttr.otherFaceCount;
            this.lipMovement = tGFaceAttr.lipMovement;
            this.index = tGFaceAttr.index;
            float[] fArr = tGFaceAttr.otherFacePos;
            if (fArr != null) {
                int length = fArr.length;
                float[] fArr2 = new float[length];
                this.otherFacePos = fArr2;
                System.arraycopy(tGFaceAttr.otherFacePos, 0, fArr2, 0, length);
            }
            this.userNewQuality = tGFaceAttr.userNewQuality;
            this.mask_score = tGFaceAttr.mask_score;
            this.hat_score = tGFaceAttr.hat_score;
            this.faceinfo_quality_score = tGFaceAttr.faceinfo_quality_score;
            this.blur_score = tGFaceAttr.blur_score;
            this.good_light_score = tGFaceAttr.good_light_score;
            this.occlusion_score = tGFaceAttr.occlusion_score;
            this.pitch_score = tGFaceAttr.pitch_score;
            this.yaw_score = tGFaceAttr.yaw_score;
            this.roll_score = tGFaceAttr.roll_score;
            this.isHat = tGFaceAttr.isHat;
            this.isMask = tGFaceAttr.isMask;
            this.isBlur_ok = tGFaceAttr.isBlur_ok;
            this.isOcclusion_ok = tGFaceAttr.isOcclusion_ok;
            this.isPitch_ok = tGFaceAttr.isPitch_ok;
            this.isYaw_ok = tGFaceAttr.isYaw_ok;
            this.isRoll_ok = tGFaceAttr.isRoll_ok;
            this.light_status = tGFaceAttr.light_status;
            this.quality_status = tGFaceAttr.quality_status;
        }
    }
}
