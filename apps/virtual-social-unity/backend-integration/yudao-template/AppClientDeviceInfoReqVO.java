package com.yudao.module.app.controller.app.client.vo;

import lombok.Data;

@Data
public class AppClientDeviceInfoReqVO {

    private String platform;
    private String appVersion;
    private String osVersion;
    private String brand;
    private String model;
}
