package cn.iocoder.yudao.module.social.controller.app.vo;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AppSocialAuthMockLoginReqVO {

    @NotBlank(message = "deviceId 不能为空")
    private String deviceId;
    private String nickname;
    private String avatar;
    private Integer gender;
}
