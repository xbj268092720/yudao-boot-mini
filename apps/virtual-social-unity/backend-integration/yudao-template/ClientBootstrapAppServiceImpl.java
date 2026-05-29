package com.yudao.module.app.service.client;

import com.yudao.module.app.controller.app.client.vo.AppClientBootstrapPingRespVO;
import com.yudao.module.app.controller.app.client.vo.AppClientFeatureFlagsRespVO;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class ClientBootstrapAppServiceImpl implements ClientBootstrapAppService {

    @Override
    public AppClientBootstrapPingRespVO buildBootstrapPing(String clientVersion, String clientBuild) {
        AppClientFeatureFlagsRespVO featureFlags = new AppClientFeatureFlagsRespVO();
        featureFlags.setNativeOneKeyLogin(Boolean.FALSE);
        featureFlags.setWalletEnabled(Boolean.FALSE);

        AppClientBootstrapPingRespVO respVO = new AppClientBootstrapPingRespVO();
        respVO.setServerTime(OffsetDateTime.now().toString());
        respVO.setClientMinimumVersion("0.1.0");
        respVO.setResourcePackageVersion("2026-05-25-698");
        respVO.setReviewMode(Boolean.FALSE);
        respVO.setFeatureFlags(featureFlags);
        return respVO;
    }
}
