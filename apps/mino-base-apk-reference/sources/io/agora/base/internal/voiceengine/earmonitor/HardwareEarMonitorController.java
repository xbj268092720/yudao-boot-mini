package io.agora.base.internal.voiceengine.earmonitor;

import io.agora.base.internal.Logging;
import io.agora.base.internal.voiceengine.BuildInfo;

/* loaded from: classes2.dex */
public class HardwareEarMonitorController implements HardwareEarMonitorListener {
    private static final String TAG = "HardwareEarMonitorController";
    private IHardwareEarMonitor mHardwareEarMonitor;
    private int mHardwareEarMonitorState = 0;
    private boolean mHardwareEarMonitorSupported = false;
    private int mVolume = 0;

    public HardwareEarMonitorController(boolean z) {
        this.mHardwareEarMonitor = null;
        if (!z) {
            Logging.w(TAG, "config to disable hw earmonitor success");
            return;
        }
        String deviceManufacturer = BuildInfo.getDeviceManufacturer();
        Logging.w(TAG, "device manufacturer is: " + deviceManufacturer);
        this.mHardwareEarMonitor = HardwareEarMonitorFactory.create(deviceManufacturer.trim().toLowerCase(), this);
    }

    public void initialize() {
        if (this.mHardwareEarMonitorState == 3) {
            Logging.w(TAG, "already initialized, ignore");
            return;
        }
        IHardwareEarMonitor iHardwareEarMonitor = this.mHardwareEarMonitor;
        if (iHardwareEarMonitor != null) {
            this.mHardwareEarMonitorState = 1;
            iHardwareEarMonitor.initialize();
        }
    }

    void setHardwareEarMonitor(IHardwareEarMonitor iHardwareEarMonitor) {
        this.mHardwareEarMonitor = iHardwareEarMonitor;
    }

    public boolean isHardwareEarMonitorSupported() {
        Logging.w(TAG, HardwareEarMonitorUtils.getDescriptionByState(this.mHardwareEarMonitorState));
        if (this.mHardwareEarMonitorState == 3) {
            return this.mHardwareEarMonitorSupported;
        }
        return false;
    }

    public int enableHardwareEarMonitor(boolean z) {
        IHardwareEarMonitor iHardwareEarMonitor = this.mHardwareEarMonitor;
        if (iHardwareEarMonitor == null) {
            return -7;
        }
        int iEnableHardwareEarMonitor = iHardwareEarMonitor.enableHardwareEarMonitor(z);
        if (iEnableHardwareEarMonitor == 0 && z) {
            int i = this.mVolume;
            setHardwareEarMonitorVolume(i - 1);
            setHardwareEarMonitorVolume(i);
        }
        return iEnableHardwareEarMonitor;
    }

    public int setHardwareEarMonitorVolume(int i) {
        IHardwareEarMonitor iHardwareEarMonitor = this.mHardwareEarMonitor;
        if (iHardwareEarMonitor == null) {
            return -7;
        }
        this.mVolume = i;
        return iHardwareEarMonitor.setHardwareEarMonitorVolume(i);
    }

    public void terminate() {
        IHardwareEarMonitor iHardwareEarMonitor = this.mHardwareEarMonitor;
        if (iHardwareEarMonitor != null) {
            iHardwareEarMonitor.destroy();
            this.mHardwareEarMonitor = null;
        }
    }

    @Override // io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorListener
    public void onInitResult(int i) {
        Logging.w(TAG, "onInitResult: " + i);
        this.mHardwareEarMonitorState = 3;
        if (i == 2) {
            this.mHardwareEarMonitorState = 2;
            this.mHardwareEarMonitorSupported = false;
        }
    }

    @Override // io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorListener
    public void onHardwareEarMonitorSupported(boolean z) {
        this.mHardwareEarMonitorSupported = z;
    }
}
