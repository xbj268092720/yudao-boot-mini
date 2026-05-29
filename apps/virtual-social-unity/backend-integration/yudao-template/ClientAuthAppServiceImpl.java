package com.yudao.module.app.service.client;

import com.yudao.module.app.controller.app.client.vo.AppClientAuthExchangeReqVO;
import com.yudao.module.app.controller.app.client.vo.AppClientAuthExchangeRespVO;
import com.yudao.module.app.controller.app.client.vo.AppClientProfileRespVO;
import org.springframework.stereotype.Service;

@Service
public class ClientAuthAppServiceImpl implements ClientAuthAppService {

    @Override
    public AppClientAuthExchangeRespVO exchangeLogin(AppClientAuthExchangeReqVO reqVO) {
        AppClientProfileRespVO user = new AppClientProfileRespVO();
        user.setId(10001L);
        user.setNickname("guest-demo");
        user.setAvatar("");
        user.setGender(0);

        AppClientAuthExchangeRespVO respVO = new AppClientAuthExchangeRespVO();
        respVO.setAccessToken("demo-access-token");
        respVO.setRefreshToken("demo-refresh-token");
        respVO.setExpiresTime(1717000000L);
        respVO.setIsNewUser(Boolean.FALSE);
        respVO.setUser(user);
        return respVO;
    }
}
