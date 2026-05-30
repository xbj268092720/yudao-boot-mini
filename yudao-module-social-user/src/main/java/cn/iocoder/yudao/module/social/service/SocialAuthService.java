package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.framework.common.enums.UserTypeEnum;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.social.auth.dto.SocialAuthLoginCommand;
import cn.iocoder.yudao.module.social.auth.dto.SocialAuthLoginResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserProfileDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialUserProfileMapper;
import cn.iocoder.yudao.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;
import cn.iocoder.yudao.module.system.service.oauth2.OAuth2TokenService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class SocialAuthService {

    private static final AtomicLong USER_ID_SEQ = new AtomicLong(10000L);

    @Resource
    private SocialUserProfileMapper profileMapper;
    @Resource
    private OAuth2TokenService oauth2TokenService;

    public SocialAuthLoginResult login(SocialAuthLoginCommand command) {
        SocialUserProfileDO profile = profileMapper.selectByDeviceId(command.getDeviceId());
        boolean isNewUser = false;
        if (profile == null) {
            isNewUser = true;
            profile = new SocialUserProfileDO();
            profile.setTenantId(1L);
            profile.setUserId(USER_ID_SEQ.incrementAndGet());
            profile.setDeviceId(command.getDeviceId());
            profile.setNickname(command.getNickname() == null ? "测试用户" : command.getNickname());
            profile.setAvatar(command.getAvatar() == null ? "default_avatar_01" : command.getAvatar());
            profile.setAvatarCode("avatar_default");
            profile.setGender(command.getGender() == null ? 0 : command.getGender());
            profileMapper.insert(profile);
        }
        final SocialUserProfileDO loginProfile = profile;
        AtomicReference<OAuth2AccessTokenDO> tokenRef = new AtomicReference<>();
        TenantUtils.execute(loginProfile.getTenantId(), () -> tokenRef.set(
                oauth2TokenService.createAccessToken(loginProfile.getUserId(),
                        UserTypeEnum.MEMBER.getValue(), "social-godot-app", Collections.singletonList("social:app"))));
        OAuth2AccessTokenDO tokenDO = tokenRef.get();

        SocialAuthLoginResult result = new SocialAuthLoginResult();
        result.setAccessToken(tokenDO.getAccessToken());
        result.setRefreshToken(tokenDO.getRefreshToken());
        result.setExpiresTime(tokenDO.getExpiresTime());
        result.setNewUser(isNewUser);
        result.setUserId(loginProfile.getUserId());
        result.setNickname(loginProfile.getNickname());
        result.setAvatar(loginProfile.getAvatar());
        result.setAvatarCode(loginProfile.getAvatarCode());
        result.setGender(loginProfile.getGender());
        return result;
    }
}
