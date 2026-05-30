package cn.iocoder.yudao.module.social.ops.application;

import cn.iocoder.yudao.module.social.ops.api.SocialOpsFacade;
import cn.iocoder.yudao.module.social.service.SocialActivityService;
import cn.iocoder.yudao.module.social.service.SocialReportService;
import cn.iocoder.yudao.module.social.service.SocialRiskControlService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

@Service
public class SocialOpsFacadeImpl implements SocialOpsFacade {

    @Resource
    private SocialRiskControlService socialRiskControlService;
    @Resource
    private SocialReportService socialReportService;
    @Resource
    private SocialActivityService socialActivityService;

    @Override
    public void addBlacklist(Long userId) {
        socialRiskControlService.addBlacklist(userId);
    }

    @Override
    public void removeBlacklist(Long userId) {
        socialRiskControlService.removeBlacklist(userId);
    }

    @Override
    public Map<String, Object> summary() {
        return socialReportService.summary();
    }

    @Override
    public void grantRechargeReward(Long userId, String bizId, Long rewardAmount) {
        socialActivityService.grantRechargeReward(userId, bizId, rewardAmount);
    }
}
