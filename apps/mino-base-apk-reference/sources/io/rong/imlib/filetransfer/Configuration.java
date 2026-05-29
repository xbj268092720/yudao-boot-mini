package io.rong.imlib.filetransfer;

/* loaded from: classes2.dex */
public class Configuration {
    private final int connectTimeout;
    private final int readTimeout;

    private Configuration(Builder builder) {
        this.connectTimeout = builder.connectTimeout;
        this.readTimeout = builder.readTimeout;
    }

    protected int getConnectTimeout() {
        return this.connectTimeout;
    }

    protected int getReadTimeout() {
        return this.readTimeout;
    }

    public static class Builder {
        private int connectTimeout;
        private boolean isSelfCertificate;
        private int readTimeout;

        public Builder connectTimeout(int connectTimeout) {
            this.connectTimeout = connectTimeout;
            return this;
        }

        public Builder readTimeout(int readTimeout) {
            this.readTimeout = readTimeout;
            return this;
        }

        public Builder enableHttpsSelfCertificate(boolean isEnable) {
            this.isSelfCertificate = isEnable;
            return this;
        }

        public Configuration build() {
            return new Configuration(this);
        }

        public boolean isSelfCertificate() {
            return this.isSelfCertificate;
        }
    }
}
