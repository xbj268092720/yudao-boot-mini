package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserProfileDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialUserProfileMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SocialProfileService {

    @Resource
    private SocialUserProfileMapper profileMapper;

    public SocialUserProfileDO getProfile(Long userId) {
        return profileMapper.selectByUserId(userId);
    }

    public String resolveNickname(Long userId) {
        SocialUserProfileDO profile = profileMapper.selectByUserId(userId);
        if (profile == null || profile.getNickname() == null || profile.getNickname().trim().isEmpty()) {
            return "用户" + userId;
        }
        return profile.getNickname();
    }

    public Map<Long, SocialUserProfileDO> getProfileMapByUserIds(Collection<Long> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return Collections.emptyMap();
        }
        List<SocialUserProfileDO> list = profileMapper.selectByUserIds(userIds);
        return list.stream().collect(Collectors.toMap(SocialUserProfileDO::getUserId, profile -> profile, (a, b) -> a));
    }

    public void updateProfile(Long userId, String nickname, String avatar, String avatarCode, Integer gender) {
        SocialUserProfileDO profile = profileMapper.selectByUserId(userId);
        if (profile == null) {
            return;
        }
        if (nickname != null) {
            profile.setNickname(nickname);
        }
        if (avatar != null) {
            profile.setAvatar(avatar);
        }
        if (avatarCode != null) {
            profile.setAvatarCode(avatarCode);
        }
        if (gender != null) {
            profile.setGender(gender);
        }
        profileMapper.updateById(profile);
    }
}
