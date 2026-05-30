package cn.iocoder.yudao.module.social.client.application.bootstrap;

import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientBootstrapPingRespVO;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientFeatureFlagsRespVO;
import cn.iocoder.yudao.module.social.interaction.api.SocialFeatureToggleFacade;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Service
public class ClientBootstrapAppServiceImpl implements ClientBootstrapAppService {

    @Resource
    private SocialFeatureToggleFacade socialFeatureToggleFacade;

    @Value("${social.client.minimum-version:0.1.0}")
    private String clientMinimumVersion;

    @Value("${social.client.resource-package-version:2026-05-25-698}")
    private String resourcePackageVersion;

    @Value("${social.client.review-mode:false}")
    private boolean reviewMode;

    @Override
    public AppClientBootstrapPingRespVO buildBootstrapPing(String clientPlatform, String clientVersion, String clientBuild) {
        AppClientFeatureFlagsRespVO featureFlags = new AppClientFeatureFlagsRespVO();
        featureFlags.setNativeOneKeyLogin(Boolean.TRUE);
        featureFlags.setWalletEnabled(socialFeatureToggleFacade.isWalletEnabled());

        AppClientBootstrapPingRespVO respVO = new AppClientBootstrapPingRespVO();
        respVO.setServerTime(OffsetDateTime.now(ZoneOffset.ofHours(8)).toString());
        respVO.setClientMinimumVersion(clientMinimumVersion);
        respVO.setResourcePackageVersion(resourcePackageVersion);
        respVO.setReviewMode(reviewMode);
        respVO.setFeatureFlags(featureFlags);
        return respVO;
    }
}
