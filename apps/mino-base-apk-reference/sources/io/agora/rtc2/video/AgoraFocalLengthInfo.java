package io.agora.rtc2.video;

/* loaded from: classes2.dex */
public class AgoraFocalLengthInfo {
    public int cameraDirection;
    public int focalLengthType;

    public AgoraFocalLengthInfo(int cameraDirection, int focalLengthType) {
        this.cameraDirection = cameraDirection;
        this.focalLengthType = focalLengthType;
    }

    public String toString() {
        return "AgoraFocalLengthInfo{cameraDirection=" + this.cameraDirection + ", focalLengthType=" + this.focalLengthType + '}';
    }
}
