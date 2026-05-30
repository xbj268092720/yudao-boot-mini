package cn.iocoder.yudao.module.social.user.api.dto;

import lombok.Data;

@Data
public class SocialUserProfileDTO {

    private Long userId;
    private String nickname;
    private String avatar;
    private String avatarCode;
    private Integer gender;
}
