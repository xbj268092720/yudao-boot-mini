package io.agora.rtc2.video;

/* loaded from: classes2.dex */
public class FilterEffectOptions {
    public String path;
    public float strength;

    public FilterEffectOptions() {
        this.path = "";
        this.strength = 0.5f;
    }

    public FilterEffectOptions(String path, float strength) {
        this.path = path;
        this.strength = strength;
    }
}
