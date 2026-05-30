package cn.iocoder.yudao.module.social.user.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRelationshipDO;
import cn.iocoder.yudao.module.social.service.SocialRelationshipService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 关系链")
@RestController
@RequestMapping("/social/relationship")
public class AppSocialRelationshipController {

    @Resource
    private SocialRelationshipService relationshipService;

    @PostMapping("/follow")
    @Operation(summary = "关注")
    public CommonResult<SocialRelationshipDO> follow(@Valid @RequestBody TargetReqVO req) {
        return success(relationshipService.follow(SecurityFrameworkUtils.getLoginUserId(), req.targetUserId));
    }

    @PostMapping("/unfollow")
    @Operation(summary = "取消关注")
    public CommonResult<SocialRelationshipDO> unfollow(@Valid @RequestBody TargetReqVO req) {
        return success(relationshipService.unfollow(SecurityFrameworkUtils.getLoginUserId(), req.targetUserId));
    }

    @GetMapping("/list")
    @Operation(summary = "关系列表")
    public CommonResult<List<SocialRelationshipDO>> list() {
        return success(relationshipService.listByUserId(SecurityFrameworkUtils.getLoginUserId()));
    }

    @Data
    public static class TargetReqVO {
        @NotNull
        private Long targetUserId;
    }
}
