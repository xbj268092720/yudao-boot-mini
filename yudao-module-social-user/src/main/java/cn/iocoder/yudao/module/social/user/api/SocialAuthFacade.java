package cn.iocoder.yudao.module.social.user.api;

import cn.iocoder.yudao.module.social.user.api.dto.SocialAuthLoginRequest;
import cn.iocoder.yudao.module.social.user.api.dto.SocialAuthLoginResponse;

public interface SocialAuthFacade {

    SocialAuthLoginResponse login(SocialAuthLoginRequest request);
}
