package cn.iocoder.yudao.module.social.client.controller.app.vo;

import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

@Data
public class AppClientAuthExchangeReqVO {

    @NotBlank(message = "channel 不能为空")
    private String channel;

    @NotBlank(message = "sdkCode 不能为空")
    private String sdkCode;

    @NotBlank(message = "deviceId 不能为空")
    private String deviceId;

    @Valid
    private AppClientDeviceInfoReqVO deviceInfo;
}
