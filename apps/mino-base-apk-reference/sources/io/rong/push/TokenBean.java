package io.rong.push;

/* loaded from: classes3.dex */
public class TokenBean {
    private boolean report;
    private String token;
    private PushType type;

    public TokenBean(PushType type, String token) {
        this.type = type;
        this.token = token;
        this.report = false;
    }

    public TokenBean(PushType type, String token, boolean report) {
        this.type = type;
        this.token = token;
        this.report = report;
    }

    public PushType getType() {
        return this.type;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
        this.report = false;
    }

    public boolean isReport() {
        return this.report;
    }

    public void updateReport() {
        this.report = true;
    }
}
