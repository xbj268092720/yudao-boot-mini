package io.agora.base.internal.voiceengine.earmonitor;

/* loaded from: classes2.dex */
public class VivoHardwareEarMonitor extends GsaiHardwareEarMonitor {
    private static final String TAG = "VivoHardwareEarMonitor";

    @Override // io.agora.base.internal.voiceengine.earmonitor.GsaiHardwareEarMonitor
    protected int getMixerSoundType() {
        return 10;
    }

    public VivoHardwareEarMonitor(HardwareEarMonitorListener hardwareEarMonitorListener) {
        super(hardwareEarMonitorListener, TAG);
    }
}
