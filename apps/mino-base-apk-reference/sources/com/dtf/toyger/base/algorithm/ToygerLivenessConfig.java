package com.dtf.toyger.base.algorithm;

/* loaded from: classes.dex */
public class ToygerLivenessConfig {
    public float batLivenessThreshold;
    public boolean checkFaceBeforeNanocut;
    public String collection;
    public String detectCombinations;
    public float dragonflyMax;
    public float dragonflyMin;
    public int dragonflyRetryLimit;
    public boolean enableSonar;
    public float eye_blink_threshold;
    public float eye_occlusion_threshold;
    public boolean fppPreProcess;
    public float geminiMax;
    public float geminiMin;
    public float lipMotion;
    public String livenessCombinations;
    public String photinus_colours;
    public String retryLivenessCombinations;

    public ToygerLivenessConfig() {
        this.batLivenessThreshold = 0.5f;
        this.dragonflyMin = 0.0f;
        this.dragonflyMax = 0.5f;
        this.geminiMin = 0.0f;
        this.geminiMax = 0.0f;
        this.eye_occlusion_threshold = 0.8f;
        this.eye_blink_threshold = 0.2f;
        this.fppPreProcess = false;
        this.checkFaceBeforeNanocut = false;
        this.enableSonar = false;
        this.dragonflyRetryLimit = 0;
        this.lipMotion = 0.15f;
        this.photinus_colours = "";
    }

    public ToygerLivenessConfig(String str, float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6) {
        this.eye_occlusion_threshold = 0.8f;
        this.eye_blink_threshold = 0.2f;
        this.enableSonar = false;
        this.dragonflyRetryLimit = 0;
        this.photinus_colours = "";
        this.livenessCombinations = str;
        this.batLivenessThreshold = f;
        this.dragonflyMin = f2;
        this.dragonflyMax = f3;
        this.geminiMin = f4;
        this.geminiMax = f5;
        this.fppPreProcess = z;
        this.checkFaceBeforeNanocut = z2;
        this.lipMotion = f6;
    }
}
