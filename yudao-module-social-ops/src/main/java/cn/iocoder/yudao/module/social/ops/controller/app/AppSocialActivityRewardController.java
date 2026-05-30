package cn.iocoder.yudao.module.social.ops.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialActivityRewardDO;
import cn.iocoder.yudao.module.social.service.SocialActivityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 活动奖励")
@RestController
@RequestMapping("/social/assets")
public class AppSocialActivityRewardController {

    @Resource
    private SocialActivityService activityService;

    @GetMapping("/rewards")
    @Operation(summary = "活动奖励记录")
    public CommonResult<List<SocialActivityRewardDO>> rewards(@RequestParam(value = "limit", defaultValue = "20") Integer limit) {
        return success(activityService.listRewards(SecurityFrameworkUtils.getLoginUserId(), limit));
    }
}
