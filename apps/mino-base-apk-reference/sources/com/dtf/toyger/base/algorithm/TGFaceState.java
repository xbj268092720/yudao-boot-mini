package com.dtf.toyger.base.algorithm;

/* loaded from: classes.dex */
public class TGFaceState {
    public static final int TG_MESSAGE_BAD_BRIGHTNESS = 8;
    public static final int TG_MESSAGE_BAD_EYE_OPENNESS = 10;
    public static final int TG_MESSAGE_BAD_PITCH = 5;
    public static final int TG_MESSAGE_BAD_QUALITY = 9;
    public static final int TG_MESSAGE_BAD_ROLL = 20;
    public static final int TG_MESSAGE_BAD_YAW = 6;
    public static final int TG_MESSAGE_BLINK_OPENNESS = 11;
    public static final int TG_MESSAGE_DEPTH_DAMAGE = 13;
    public static final int TG_MESSAGE_DISTANCE_TOO_CLOSE = 3;
    public static final int TG_MESSAGE_DISTANCE_TOO_FAR = 2;
    public static final int TG_MESSAGE_FACE_NOT_IN_CENTER = 4;
    public static final int TG_MESSAGE_FACE_TOO_MORE = 19;
    public static final int TG_MESSAGE_HAT = 22;
    public static final int TG_MESSAGE_IMAGE_PERFECT = 0;
    public static final int TG_MESSAGE_IS_MOVING = 7;
    public static final int TG_MESSAGE_LEFT_YAW_GUIDE = 14;
    public static final int TG_MESSAGE_LIP_MOVE_GUIDE = 17;
    public static final int TG_MESSAGE_MASK = 21;
    public static final int TG_MESSAGE_MOUTH_OPEN_GUIDE = 16;
    public static final int TG_MESSAGE_NO_FACE = 1;
    public static final int TG_MESSAGE_OCCLUSION = 23;
    public static final int TG_MESSAGE_PHOTINUS_GUIDE = 18;
    public static final int TG_MESSAGE_QUALITY_ERROR = 24;
    public static final int TG_MESSAGE_RIGHT_YAW_GUIDE = 15;
    public static final int TG_MESSAGE_STACK_TIME = 12;
    public static final int TG_Message_Calibrate_Too_Close = 28;
    public static final int TG_Message_Calibrate_Too_Far = 27;
    public static final int TG_Message_Face_Not_In_Position = 30;
    public static final int TG_Message_NearFar_Collect = 29;
    public static final int TG_Message_Target_Too_Close = 26;
    public static final int TG_Message_Target_Too_Far = 25;
    public static final int TG_STATIC_MESSAGE_BLINK_LIVENESS = 1;
    public static final int TG_STATIC_MESSAGE_EQUIPMENT_LIVENESS = 8;
    public static final int TG_STATIC_MESSAGE_LEFT_YAW_LIVENESS = 2;
    public static final int TG_STATIC_MESSAGE_LIP_MOVEMENT_LIVENESS = 5;
    public static final int TG_STATIC_MESSAGE_MOUTH_OPEN_LIVENESS = 4;
    public static final int TG_STATIC_MESSAGE_NEARFAR_LIVENESS = 7;
    public static final int TG_STATIC_MESSAGE_NOLIVENESS = 0;
    public static final int TG_STATIC_MESSAGE_PHOTINUS_LIVENESS = 6;
    public static final int TG_STATIC_MESSAGE_RIGHT_YAW_LIVENESS = 3;

    @Deprecated
    public int brightness;

    @Deprecated
    public int distance;

    @Deprecated
    public boolean faceInCenter;

    @Deprecated
    public int goodPitch;

    @Deprecated
    public boolean goodQuality;

    @Deprecated
    public int goodYaw;

    @Deprecated
    public boolean hasFace;

    @Deprecated
    public boolean isMoving;
    public int messageCode;
    public float progress;
    public int staticMessage;
    public float targetFaceRegion;

    public TGFaceState() {
    }

    public TGFaceState(float f, int i) {
        this.progress = f;
        this.messageCode = i;
    }

    @Deprecated
    public TGFaceState(boolean z, int i, int i2, boolean z2, int i3, int i4, boolean z3, boolean z4, float f) {
        this.hasFace = z;
        this.brightness = i;
        this.distance = i2;
        this.faceInCenter = z2;
        this.goodPitch = i3;
        this.goodYaw = i4;
        this.isMoving = z3;
        this.goodQuality = z4;
        this.progress = f;
    }
}
