package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.framework.common.enums.UserTypeEnum;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.social.controller.app.vo.AppSocialAuthMockLoginReqVO;
import cn.iocoder.yudao.module.social.controller.app.vo.AppSocialAuthMockLoginRespVO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserProfileDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialUserProfileMapper;
import cn.iocoder.yudao.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;
import cn.iocoder.yudao.module.system.service.oauth2.OAuth2TokenService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SocialAuthService {

    private static final AtomicLong USER_ID_SEQ = new AtomicLong(10000L);

    @Resource
    private SocialUserProfileMapper profileMapper;
    @Resource
    private OAuth2TokenService oauth2TokenService;

    public AppSocialAuthMockLoginRespVO mockLogin(AppSocialAuthMockLoginReqVO reqVO) {
        SocialUserProfileDO profile = profileMapper.selectByDeviceId(reqVO.getDeviceId());
        if (profile == null) {
            profile = new SocialUserProfileDO();
            profile.setTenantId(1L);
            profile.setUserId(USER_ID_SEQ.incrementAndGet());
            profile.setDeviceId(reqVO.getDeviceId());
            profile.setNickname(reqVO.getNickname() == null ? "测试用户" : reqVO.getNickname());
            profile.setAvatar(reqVO.getAvatar() == null ? "default_avatar_01" : reqVO.getAvatar());
            profile.setAvatarCode("avatar_default");
            profile.setGender(reqVO.getGender() == null ? 0 : reqVO.getGender());
            profileMapper.insert(profile);
        }
        final SocialUserProfileDO loginProfile = profile;
        AtomicReference<OAuth2AccessTokenDO> tokenRef = new AtomicReference<>();
        TenantUtils.execute(loginProfile.getTenantId(), () -> tokenRef.set(
                oauth2TokenService.createAccessToken(loginProfile.getUserId(),
                        UserTypeEnum.MEMBER.getValue(), "social-godot-app", Collections.singletonList("social:app"))));
        OAuth2AccessTokenDO tokenDO = tokenRef.get();
        AppSocialAuthMockLoginRespVO respVO = new AppSocialAuthMockLoginRespVO();
        respVO.setAccessToken(tokenDO.getAccessToken());
        respVO.setRefreshToken(tokenDO.getRefreshToken());
        respVO.setExpiresTime(tokenDO.getExpiresTime());
        AppSocialAuthMockLoginRespVO.User user = new AppSocialAuthMockLoginRespVO.User();
        user.setUserId(profile.getUserId());
        user.setNickname(profile.getNickname());
        user.setAvatar(profile.getAvatar());
        user.setAvatarCode(profile.getAvatarCode());
        user.setGender(profile.getGender());
        respVO.setUser(user);
        return respVO;
    }
}
