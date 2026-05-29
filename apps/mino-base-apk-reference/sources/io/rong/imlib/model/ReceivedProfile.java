package io.rong.imlib.model;

/* loaded from: classes3.dex */
public final class ReceivedProfile {
    private boolean hasPackage;
    private int left;
    private boolean offline;

    public ReceivedProfile(int left, boolean hasPackage, boolean offline) {
        this.left = left;
        this.hasPackage = hasPackage;
        this.offline = offline;
    }

    public int getLeft() {
        return this.left;
    }

    public boolean hasPackage() {
        return this.hasPackage;
    }

    public boolean isOffline() {
        return this.offline;
    }
}
