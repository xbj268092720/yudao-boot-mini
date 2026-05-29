package io.rong.common;

/* loaded from: classes2.dex */
public class FileInfo {
    private String name;
    private long size;
    private String type;

    public String getName() {
        String str = this.name;
        return str == null ? "" : str;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public String getType() {
        String str = this.type;
        return str == null ? "" : str;
    }

    public void setType(String type) {
        this.type = type;
    }
}
