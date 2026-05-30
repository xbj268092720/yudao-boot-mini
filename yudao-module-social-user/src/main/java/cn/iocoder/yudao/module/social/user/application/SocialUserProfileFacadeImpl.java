package cn.iocoder.yudao.module.social.user.application;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserProfileDO;
import cn.iocoder.yudao.module.social.service.SocialProfileService;
import cn.iocoder.yudao.module.social.user.api.SocialUserProfileFacade;
import cn.iocoder.yudao.module.social.user.api.dto.SocialUserProfileDTO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SocialUserProfileFacadeImpl implements SocialUserProfileFacade {

    @Resource
    private SocialProfileService socialProfileService;

    @Override
    public SocialUserProfileDTO getProfile(Long userId) {
        return toDto(socialProfileService.getProfile(userId));
    }

    @Override
    public String resolveNickname(Long userId) {
        return socialProfileService.resolveNickname(userId);
    }

    @Override
    public Map<Long, SocialUserProfileDTO> getProfileMapByUserIds(Collection<Long> userIds) {
        Map<Long, SocialUserProfileDO> profileMap = socialProfileService.getProfileMapByUserIds(userIds);
        if (profileMap == null || profileMap.isEmpty()) {
            return Collections.emptyMap();
        }
        return profileMap.values().stream()
                .map(this::toDto)
                .collect(Collectors.toMap(SocialUserProfileDTO::getUserId, profile -> profile, (a, b) -> a));
    }

    private SocialUserProfileDTO toDto(SocialUserProfileDO profile) {
        if (profile == null) {
            return null;
        }
        SocialUserProfileDTO dto = new SocialUserProfileDTO();
        dto.setUserId(profile.getUserId());
        dto.setNickname(profile.getNickname());
        dto.setAvatar(profile.getAvatar());
        dto.setAvatarCode(profile.getAvatarCode());
        dto.setGender(profile.getGender());
        return dto;
    }
}
