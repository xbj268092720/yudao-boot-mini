package cn.iocoder.yudao.module.social.client.controller.app.vo;

import lombok.Data;

@Data
public class AppClientAuthExchangeRespVO {

    private String accessToken;
    private String refreshToken;
    private Long expiresTime;
    private Boolean isNewUser;
    private AppClientProfileRespVO user;
}
