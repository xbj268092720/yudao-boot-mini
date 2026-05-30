package cn.iocoder.yudao.module.social.client.controller.app.vo;

import lombok.Data;

@Data
public class AppClientDeviceInfoReqVO {

    private String platform;
    private String appVersion;
    private String osVersion;
    private String brand;
    private String model;
}
