package cn.iocoder.yudao.module.social.auth.dto;

import lombok.Data;

@Data
public class SocialAuthLoginCommand {

    private String channel;
    private String sdkCode;
    private String deviceId;
    private String nickname;
    private String avatar;
    private Integer gender;
    private String platform;
    private String appVersion;
    private String osVersion;
    private String brand;
    private String model;
}
