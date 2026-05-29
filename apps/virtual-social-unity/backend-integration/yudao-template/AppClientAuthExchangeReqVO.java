package com.yudao.module.app.controller.app.client.vo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AppClientAuthExchangeReqVO {

    @NotBlank(message = "channel cannot be blank")
    private String channel;

    @NotBlank(message = "sdkCode cannot be blank")
    private String sdkCode;

    @NotBlank(message = "deviceId cannot be blank")
    private String deviceId;

    @Valid
    private AppClientDeviceInfoReqVO deviceInfo;
}
