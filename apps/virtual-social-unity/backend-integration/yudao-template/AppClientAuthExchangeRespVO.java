package com.yudao.module.app.controller.app.client.vo;

import lombok.Data;

@Data
public class AppClientAuthExchangeRespVO {

    private String accessToken;
    private String refreshToken;
    private Long expiresTime;
    private Boolean isNewUser;
    private AppClientProfileRespVO user;
}
