package cn.iocoder.yudao.module.social.user.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SocialAuthLoginResponse {

    private Long userId;
    private String nickname;
    private String avatar;
    private Integer gender;
    private String accessToken;
    private String refreshToken;
    private LocalDateTime expiresTime;
    private Boolean newUser;
}
