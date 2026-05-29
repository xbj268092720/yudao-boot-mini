package cn.iocoder.yudao.module.social.controller.app.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppSocialAuthMockLoginRespVO {
    private String accessToken;
    private String refreshToken;
    private LocalDateTime expiresTime;
    private User user;

    @Data
    public static class User {
        private Long userId;
        private String nickname;
        private String avatar;
        private String avatarCode;
        private Integer gender;
    }
}
