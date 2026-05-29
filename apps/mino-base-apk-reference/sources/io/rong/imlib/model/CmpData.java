package io.rong.imlib.model;

/* loaded from: classes3.dex */
public class CmpData {
    public String addr;
    public int protocol;
    public boolean race = false;
    public int weight;

    public CmpData() {
    }

    public CmpData(String addr, int protocol, int weight) {
        this.addr = addr;
        this.protocol = protocol;
        this.weight = weight;
    }

    public String toString() {
        return "CmpData{addr='" + this.addr + "', protocol=" + this.protocol + ", weight=" + this.weight + ", race=" + this.race + '}';
    }
}
