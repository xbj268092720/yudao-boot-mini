package cn.iocoder.yudao.module.social.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.social.service.SocialActivityService;
import lombok.Data;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social/activity")
public class AdminSocialActivityController {

    @Resource
    private SocialActivityService activityService;

    @PostMapping("/reward/grant")
    @PreAuthorize("@ss.hasPermission('social:activity:update')")
    public CommonResult<Boolean> grantRechargeReward(@Valid @RequestBody RewardReqVO req) {
        activityService.grantRechargeReward(req.userId, req.bizId, req.rewardAmount);
        return success(true);
    }

    @Data
    public static class RewardReqVO {
        @NotNull
        private Long userId;
        @NotNull
        private String bizId;
        private Long rewardAmount;
    }
}
