package com.dtf.toyger.base.algorithm;

import java.util.List;

/* loaded from: classes.dex */
public class ToygerQualityConfig {
    public float blinkOpenness;
    public float blur_thresh;
    public List<Float> calibrationMaxRegion;
    public List<Float> calibrationMinRegion;
    public float calibrationStackTime;
    public int depthCollectCount;
    public float depthMinQuality;
    public int detectImageFormat;
    public boolean detectImageLight;
    public int detectMode;
    public int detect_face_num;
    public float eyeOcclusion;
    public float eyeOpenness;
    public float eye_openness_thresh;
    public float hat_thresh;
    public int img_light;
    public float light_thresh;
    public float maxGaussian;
    public float maxMotion;
    public float maxPitch;
    public float maxYaw;
    public int max_face_num;
    public float max_iod;
    public float minBrightness;
    public float minFaceWidth;
    public float minIntegrity;
    public float minPitch;
    public float minQuality;
    public float minYaw;
    public float min_iod;
    public float nearFarMaxStackTime;
    public float nearFarStackTime;
    public float occlusion_thresh;
    public float pitch_thresh;
    public float quality_mask_thresh;
    public float quality_thresh;
    public float roll_thresh;
    public int speed;
    public float stackTime;
    public List<Float> targetRegion;
    public List<Float> targetRegionTolerance;
    public float targetStackTime;
    public boolean uploadMultiFace;
    public float yaw_thresh;

    public ToygerQualityConfig() {
        this.img_light = 82;
        this.detectImageLight = false;
        this.uploadMultiFace = false;
        this.max_face_num = 0;
        this.detect_face_num = 1;
        this.speed = 100;
        this.quality_mask_thresh = 0.1f;
        this.hat_thresh = 0.9f;
        this.quality_thresh = 5.0f;
        this.pitch_thresh = 5.0f;
        this.yaw_thresh = 5.0f;
        this.roll_thresh = 5.0f;
        this.light_thresh = 15.0f;
        this.blur_thresh = 5.0f;
        this.occlusion_thresh = 5.0f;
        this.eye_openness_thresh = 0.25f;
        this.nearFarStackTime = 0.2f;
        this.nearFarMaxStackTime = 0.2f;
        this.calibrationStackTime = 0.2f;
        this.targetStackTime = 0.2f;
    }

    public ToygerQualityConfig(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, int i6, int i7) {
        this.quality_mask_thresh = 0.1f;
        this.hat_thresh = 0.9f;
        this.quality_thresh = 5.0f;
        this.pitch_thresh = 5.0f;
        this.yaw_thresh = 5.0f;
        this.roll_thresh = 5.0f;
        this.light_thresh = 15.0f;
        this.blur_thresh = 5.0f;
        this.occlusion_thresh = 5.0f;
        this.eye_openness_thresh = 0.25f;
        this.nearFarStackTime = 0.2f;
        this.nearFarMaxStackTime = 0.2f;
        this.calibrationStackTime = 0.2f;
        this.targetStackTime = 0.2f;
        this.minBrightness = f;
        this.minFaceWidth = f2;
        this.minIntegrity = f3;
        this.maxPitch = f4;
        this.maxYaw = f5;
        this.maxGaussian = f6;
        this.maxMotion = f7;
        this.minQuality = f8;
        this.stackTime = f9;
        this.min_iod = f10;
        this.max_iod = f11;
        this.blinkOpenness = f12;
        this.eyeOpenness = f13;
        this.eyeOcclusion = f14;
        this.minPitch = f15;
        this.minYaw = f16;
        this.depthCollectCount = i;
        this.depthMinQuality = f17;
        this.detectImageFormat = i2;
        this.detectMode = i3;
        this.img_light = i4;
        this.detectImageLight = z;
        this.uploadMultiFace = z2;
        this.max_face_num = i5;
        this.speed = i7;
        this.detect_face_num = i6;
    }
}
