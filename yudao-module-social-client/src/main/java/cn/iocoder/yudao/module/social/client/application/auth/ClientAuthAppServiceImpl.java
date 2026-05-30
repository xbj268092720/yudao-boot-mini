package cn.iocoder.yudao.module.social.client.application.auth;

import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientAuthExchangeReqVO;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientAuthExchangeRespVO;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientProfileRespVO;
import cn.iocoder.yudao.module.social.user.api.SocialAuthFacade;
import cn.iocoder.yudao.module.social.user.api.dto.SocialAuthLoginRequest;
import cn.iocoder.yudao.module.social.user.api.dto.SocialAuthLoginResponse;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.ZoneId;

@Service
public class ClientAuthAppServiceImpl implements ClientAuthAppService {

    @Resource
    private SocialAuthFacade socialAuthFacade;

    @Override
    public AppClientAuthExchangeRespVO exchangeLogin(AppClientAuthExchangeReqVO reqVO) {
        SocialAuthLoginRequest request = new SocialAuthLoginRequest();
        request.setDeviceId(reqVO.getDeviceId());
        request.setChannel(reqVO.getChannel());
        request.setSdkCode(reqVO.getSdkCode());
        request.setNickname(null);
        request.setAvatar(null);
        request.setGender(null);
        if (reqVO.getDeviceInfo() != null) {
            request.setPlatform(reqVO.getDeviceInfo().getPlatform());
            request.setAppVersion(reqVO.getDeviceInfo().getAppVersion());
            request.setOsVersion(reqVO.getDeviceInfo().getOsVersion());
            request.setBrand(reqVO.getDeviceInfo().getBrand());
            request.setModel(reqVO.getDeviceInfo().getModel());
        }

        SocialAuthLoginResponse result = socialAuthFacade.login(request);

        AppClientProfileRespVO profile = new AppClientProfileRespVO();
        profile.setId(result.getUserId());
        profile.setNickname(result.getNickname());
        profile.setAvatar(result.getAvatar());
        profile.setGender(result.getGender());

        AppClientAuthExchangeRespVO respVO = new AppClientAuthExchangeRespVO();
        respVO.setAccessToken(result.getAccessToken());
        respVO.setRefreshToken(result.getRefreshToken());
        respVO.setExpiresTime(result.getExpiresTime() == null ? null
                : result.getExpiresTime().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        respVO.setIsNewUser(result.getNewUser());
        respVO.setUser(profile);
        return respVO;
    }
}
