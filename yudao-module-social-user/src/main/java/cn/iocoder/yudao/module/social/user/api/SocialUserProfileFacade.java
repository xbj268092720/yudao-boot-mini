package cn.iocoder.yudao.module.social.user.api;

import cn.iocoder.yudao.module.social.user.api.dto.SocialUserProfileDTO;

import java.util.Collection;
import java.util.Map;

public interface SocialUserProfileFacade {

    SocialUserProfileDTO getProfile(Long userId);

    String resolveNickname(Long userId);

    Map<Long, SocialUserProfileDTO> getProfileMapByUserIds(Collection<Long> userIds);
}
