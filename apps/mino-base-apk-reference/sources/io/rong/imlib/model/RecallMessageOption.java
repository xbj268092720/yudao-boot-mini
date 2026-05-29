package io.rong.imlib.model;

/* loaded from: classes3.dex */
public class RecallMessageOption {
    private boolean disableNotification;
    private boolean isAdmin;
    private boolean isDelete;

    public RecallMessageOption(boolean isDelete, boolean isAdmin, boolean disableNotification) {
        this.isDelete = isDelete;
        this.isAdmin = isAdmin;
        this.disableNotification = disableNotification;
    }

    public boolean isDelete() {
        return this.isDelete;
    }

    public boolean isAdmin() {
        return this.isAdmin;
    }

    public boolean isDisableNotification() {
        return this.disableNotification;
    }
}
