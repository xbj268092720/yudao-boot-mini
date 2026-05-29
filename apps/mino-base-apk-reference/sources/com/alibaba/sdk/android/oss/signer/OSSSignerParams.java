package com.alibaba.sdk.android.oss.signer;

import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class OSSSignerParams {
    private Set<String> additionalHeaderNames = new HashSet();
    private String cloudBoxId;
    private OSSCredentialProvider credentialProvider;
    private long expiration;
    private String product;
    private String region;
    private String resourcePath;

    public OSSSignerParams(String str, OSSCredentialProvider oSSCredentialProvider) {
        this.resourcePath = str;
        this.credentialProvider = oSSCredentialProvider;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public void setResourcePath(String str) {
        this.resourcePath = str;
    }

    public OSSCredentialProvider getCredentialProvider() {
        return this.credentialProvider;
    }

    public void setCredentialProvider(OSSCredentialProvider oSSCredentialProvider) {
        this.credentialProvider = oSSCredentialProvider;
    }

    public String getProduct() {
        return this.product;
    }

    public void setProduct(String str) {
        this.product = str;
    }

    public String getRegion() {
        return this.region;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public String getCloudBoxId() {
        return this.cloudBoxId;
    }

    public void setCloudBoxId(String str) {
        this.cloudBoxId = str;
    }

    public long getExpiration() {
        return this.expiration;
    }

    public void setExpiration(long j) {
        this.expiration = j;
    }

    public Set<String> getAdditionalHeaderNames() {
        return this.additionalHeaderNames;
    }

    public void setAdditionalHeaderNames(Set<String> set) {
        this.additionalHeaderNames = set;
    }
}
