package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialActivityRewardDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialActivityRewardMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class SocialActivityService {

    @Resource
    private SocialActivityRewardMapper activityRewardMapper;
    @Resource
    private SocialWalletService walletService;

    @Transactional(rollbackFor = Exception.class)
    public void grantRechargeReward(Long userId, String bizId, Long rewardAmount) {
        long amount = rewardAmount == null || rewardAmount <= 0 ? 10L : rewardAmount;
        walletService.credit(userId, "DIAMOND", amount, "ACTIVITY_REWARD", bizId, "ACT_RECHARGE_" + bizId, "first recharge reward");
        SocialActivityRewardDO reward = new SocialActivityRewardDO();
        reward.setUserId(userId);
        reward.setActivityType("FIRST_RECHARGE");
        reward.setRewardCurrencyType("DIAMOND");
        reward.setRewardAmount(amount);
        reward.setBizId(bizId);
        activityRewardMapper.insert(reward);
    }

    public List<SocialActivityRewardDO> listRewards(Long userId, Integer limit) {
        return activityRewardMapper.selectByUserId(userId, limit);
    }
}
