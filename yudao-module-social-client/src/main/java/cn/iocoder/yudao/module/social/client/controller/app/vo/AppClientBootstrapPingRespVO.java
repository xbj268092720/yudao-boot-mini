package cn.iocoder.yudao.module.social.client.controller.app.vo;

import lombok.Data;

@Data
public class AppClientBootstrapPingRespVO {

    private String serverTime;
    private String clientMinimumVersion;
    private String resourcePackageVersion;
    private Boolean reviewMode;
    private AppClientFeatureFlagsRespVO featureFlags;
}
