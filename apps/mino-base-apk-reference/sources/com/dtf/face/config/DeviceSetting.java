package com.dtf.face.config;

import com.alibaba.fastjson.annotation.JSONField;
import io.agora.rtc2.Constants;

/* loaded from: classes.dex */
public class DeviceSetting {

    @JSONField(name = "displayAuto")
    public boolean displayAuto = true;

    @JSONField(name = "displayAngle")
    public int displayAngle = 90;

    @JSONField(name = "cameraAuto")
    public boolean cameraAuto = true;

    @JSONField(name = "cameraID")
    public int cameraID = 1;

    @JSONField(name = "algorithmAuto")
    public boolean algorithmAuto = true;

    @JSONField(name = "algorithmAngle")
    public int algorithmAngle = Constants.VIDEO_ORIENTATION_270;

    @JSONField(name = "widthAuto")
    public boolean widthAuto = true;

    @JSONField(name = "width")
    public int width = 640;

    @JSONField(name = "height")
    public int height = 480;

    @JSONField(name = "zoom")
    public int zoom = 0;

    @JSONField(name = "maxApiLevel")
    public int maxApiLevel = 100;

    @JSONField(name = "minApiLevel")
    public int minApiLevel = 0;

    @JSONField(name = "isp")
    public boolean isp = false;

    @JSONField(name = "slir")
    public boolean slir = false;

    public int getAlgorithmAngle() {
        return this.algorithmAngle;
    }

    public int getCameraID() {
        return this.cameraID;
    }

    public int getDisplayAngle() {
        return this.displayAngle;
    }

    public int getHeight() {
        return this.height;
    }

    public int getMaxApiLevel() {
        return this.maxApiLevel;
    }

    public int getMinApiLevel() {
        return this.minApiLevel;
    }

    public int getWidth() {
        return this.width;
    }

    public int getZoom() {
        return this.zoom;
    }

    public boolean isAlgorithmAuto() {
        return this.algorithmAuto;
    }

    public boolean isCameraAuto() {
        return this.cameraAuto;
    }

    public boolean isDisplayAuto() {
        return this.displayAuto;
    }

    public boolean isIsp() {
        return this.isp;
    }

    public boolean isSlir() {
        return this.slir;
    }

    public boolean isWidthAuto() {
        return this.widthAuto;
    }

    public void setAlgorithmAngle(int i) {
        this.algorithmAngle = i;
    }

    public void setAlgorithmAuto(boolean z) {
        this.algorithmAuto = z;
    }

    public void setCameraAuto(boolean z) {
        this.cameraAuto = z;
    }

    public void setCameraID(int i) {
        this.cameraID = i;
    }

    public void setDisplayAngle(int i) {
        this.displayAngle = i;
    }

    public void setDisplayAuto(boolean z) {
        this.displayAuto = z;
    }

    public DeviceSetting setHeight(int i) {
        this.height = i;
        return this;
    }

    public void setIsp(boolean z) {
        this.isp = z;
    }

    public void setMaxApiLevel(int i) {
        this.maxApiLevel = i;
    }

    public void setMinApiLevel(int i) {
        this.minApiLevel = i;
    }

    public void setSlir(boolean z) {
        this.slir = z;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setWidthAuto(boolean z) {
        this.widthAuto = z;
    }

    public void setZoom(int i) {
        this.zoom = i;
    }
}
