package cn.iocoder.yudao.module.social.user.api.dto;

import lombok.Data;

@Data
public class SocialAuthLoginRequest {

    private String deviceId;
    private String channel;
    private String sdkCode;
    private String nickname;
    private String avatar;
    private Integer gender;
    private String platform;
    private String appVersion;
    private String osVersion;
    private String brand;
    private String model;
}
