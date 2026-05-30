package cn.iocoder.yudao.module.social.client.controller.app.vo;

import lombok.Data;

@Data
public class AppClientRtcJoinParamsRespVO {

    private String appId;
    private String roomId;
    private String userId;
    private String userName;
    private String token;
    private Boolean mock;
    private String vendor;
    private String channel;
    private Long expireAt;
}
