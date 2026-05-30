package cn.iocoder.yudao.module.social.auth.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SocialAuthLoginResult {

    private String accessToken;
    private String refreshToken;
    private LocalDateTime expiresTime;
    private Boolean newUser;
    private Long userId;
    private String nickname;
    private String avatar;
    private String avatarCode;
    private Integer gender;
}
