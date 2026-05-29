package io.rong.imlib.filetransfer.upload;

import io.rong.imlib.filetransfer.FtConst;

/* loaded from: classes2.dex */
public class FilePlatformInfo implements Comparable<FilePlatformInfo> {
    private String host;
    private String priority;
    private FtConst.ServiceType type;

    public FilePlatformInfo(String host, String priority, FtConst.ServiceType type) {
        this.type = type;
        this.host = host;
        this.priority = priority;
    }

    public FtConst.ServiceType getType() {
        return this.type;
    }

    public void setType(FtConst.ServiceType type) {
        this.type = type;
    }

    public String getHost() {
        return this.host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getPriority() {
        return this.priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    @Override // java.lang.Comparable
    public int compareTo(FilePlatformInfo o) {
        return this.priority.compareTo(o.priority);
    }
}
