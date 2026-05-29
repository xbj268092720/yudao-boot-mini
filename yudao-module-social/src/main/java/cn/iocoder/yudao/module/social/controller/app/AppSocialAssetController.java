package cn.iocoder.yudao.module.social.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialActivityRewardDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserAssetDO;
import cn.iocoder.yudao.module.social.service.SocialActivityService;
import cn.iocoder.yudao.module.social.service.SocialUserAssetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 背包与活动")
@RestController
@RequestMapping("/social/assets")
public class AppSocialAssetController {

    @Resource
    private SocialUserAssetService userAssetService;
    @Resource
    private SocialActivityService activityService;

    @GetMapping("/list")
    @Operation(summary = "背包资产")
    public CommonResult<List<SocialUserAssetDO>> list() {
        return success(userAssetService.listByUserId(SecurityFrameworkUtils.getLoginUserId()));
    }

    @GetMapping("/rewards")
    @Operation(summary = "活动奖励记录")
    public CommonResult<List<SocialActivityRewardDO>> rewards(@RequestParam(value = "limit", defaultValue = "20") Integer limit) {
        return success(activityService.listRewards(SecurityFrameworkUtils.getLoginUserId(), limit));
    }
}
