package com.dtf.toyger.base.face;

import com.dtf.toyger.base.algorithm.TGFaceState;
import faceverify.c0;

/* loaded from: classes.dex */
public class ToygerFaceState extends TGFaceState implements c0 {
    public ToygerFaceState() {
    }

    public int brightness() {
        return this.brightness;
    }

    public int distance() {
        return this.distance;
    }

    public int getMessageCode() {
        return this.messageCode;
    }

    public float getProgress() {
        return this.progress;
    }

    public int getStaticMessage() {
        return this.staticMessage;
    }

    @Deprecated
    public int goodPitch() {
        return this.goodPitch;
    }

    @Deprecated
    public int goodYaw() {
        return this.goodYaw;
    }

    public boolean hasTarget() {
        return this.hasFace;
    }

    public boolean isGoodQuality() {
        return this.goodQuality;
    }

    public boolean isInCenter() {
        return this.faceInCenter;
    }

    public boolean isMoving() {
        return this.isMoving;
    }

    public ToygerFaceState(TGFaceState tGFaceState) {
        this.hasFace = tGFaceState.hasFace;
        this.brightness = tGFaceState.brightness;
        this.distance = tGFaceState.distance;
        this.faceInCenter = tGFaceState.faceInCenter;
        this.goodPitch = tGFaceState.goodPitch;
        this.goodYaw = tGFaceState.goodYaw;
        this.isMoving = tGFaceState.isMoving;
        this.goodQuality = tGFaceState.goodQuality;
        this.progress = tGFaceState.progress;
        this.messageCode = tGFaceState.messageCode;
        this.staticMessage = tGFaceState.staticMessage;
        this.targetFaceRegion = tGFaceState.targetFaceRegion;
    }
}
