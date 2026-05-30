package cn.iocoder.yudao.module.social.interaction.application;

import cn.iocoder.yudao.module.social.interaction.api.SocialFeatureToggleFacade;
import cn.iocoder.yudao.module.social.service.SocialFeatureToggleService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SocialFeatureToggleFacadeImpl implements SocialFeatureToggleFacade {

    @Resource
    private SocialFeatureToggleService socialFeatureToggleService;

    @Override
    public boolean isRtcRealEnabled() {
        return socialFeatureToggleService.isRtcRealEnabled();
    }

    @Override
    public boolean isWalletEnabled() {
        return socialFeatureToggleService.isWalletEnabled();
    }
}
