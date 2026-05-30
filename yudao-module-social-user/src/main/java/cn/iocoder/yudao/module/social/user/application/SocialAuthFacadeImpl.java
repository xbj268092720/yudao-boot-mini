package cn.iocoder.yudao.module.social.user.application;

import cn.iocoder.yudao.module.social.auth.dto.SocialAuthLoginCommand;
import cn.iocoder.yudao.module.social.auth.dto.SocialAuthLoginResult;
import cn.iocoder.yudao.module.social.service.SocialAuthService;
import cn.iocoder.yudao.module.social.user.api.SocialAuthFacade;
import cn.iocoder.yudao.module.social.user.api.dto.SocialAuthLoginRequest;
import cn.iocoder.yudao.module.social.user.api.dto.SocialAuthLoginResponse;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SocialAuthFacadeImpl implements SocialAuthFacade {

    @Resource
    private SocialAuthService socialAuthService;

    @Override
    public SocialAuthLoginResponse login(SocialAuthLoginRequest request) {
        SocialAuthLoginCommand command = new SocialAuthLoginCommand();
        command.setDeviceId(request.getDeviceId());
        command.setChannel(request.getChannel());
        command.setSdkCode(request.getSdkCode());
        command.setNickname(request.getNickname());
        command.setAvatar(request.getAvatar());
        command.setGender(request.getGender());
        command.setPlatform(request.getPlatform());
        command.setAppVersion(request.getAppVersion());
        command.setOsVersion(request.getOsVersion());
        command.setBrand(request.getBrand());
        command.setModel(request.getModel());

        SocialAuthLoginResult result = socialAuthService.login(command);
        SocialAuthLoginResponse response = new SocialAuthLoginResponse();
        response.setUserId(result.getUserId());
        response.setNickname(result.getNickname());
        response.setAvatar(result.getAvatar());
        response.setGender(result.getGender());
        response.setAccessToken(result.getAccessToken());
        response.setRefreshToken(result.getRefreshToken());
        response.setExpiresTime(result.getExpiresTime());
        response.setNewUser(result.getNewUser());
        return response;
    }
}
