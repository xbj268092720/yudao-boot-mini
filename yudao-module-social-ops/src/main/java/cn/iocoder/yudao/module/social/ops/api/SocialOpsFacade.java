package cn.iocoder.yudao.module.social.ops.api;

import java.util.Map;

public interface SocialOpsFacade {

    void addBlacklist(Long userId);

    void removeBlacklist(Long userId);

    Map<String, Object> summary();

    void grantRechargeReward(Long userId, String bizId, Long rewardAmount);
}
