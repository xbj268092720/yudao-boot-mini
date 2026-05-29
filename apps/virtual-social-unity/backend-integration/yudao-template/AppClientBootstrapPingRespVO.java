package com.yudao.module.app.controller.app.client.vo;

import lombok.Data;

@Data
public class AppClientBootstrapPingRespVO {

    private String serverTime;
    private String clientMinimumVersion;
    private String resourcePackageVersion;
    private Boolean reviewMode;
    private AppClientFeatureFlagsRespVO featureFlags;
}
