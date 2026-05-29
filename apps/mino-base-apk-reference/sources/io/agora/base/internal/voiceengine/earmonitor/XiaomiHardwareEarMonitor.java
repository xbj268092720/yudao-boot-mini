package io.agora.base.internal.voiceengine.earmonitor;

/* loaded from: classes2.dex */
public class XiaomiHardwareEarMonitor extends GsaiHardwareEarMonitor {
    private static final String TAG = "XiaomiHardwareEarMonitor";

    @Override // io.agora.base.internal.voiceengine.earmonitor.GsaiHardwareEarMonitor
    protected int getMixerSoundType() {
        return 3;
    }

    public XiaomiHardwareEarMonitor(HardwareEarMonitorListener hardwareEarMonitorListener) {
        super(hardwareEarMonitorListener, TAG);
    }
}
