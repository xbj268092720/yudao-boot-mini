package cn.iocoder.yudao.module.social.user.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRelationshipDO;
import cn.iocoder.yudao.module.social.service.SocialRelationshipService;
import lombok.Data;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social/relationship")
public class AdminSocialRelationshipController {

    @Resource
    private SocialRelationshipService relationshipService;

    @GetMapping("/list")
    @PreAuthorize("@ss.hasPermission('social:relationship:query')")
    public CommonResult<List<SocialRelationshipDO>> list(@RequestParam("userId") Long userId) {
        return success(relationshipService.listByUserId(userId));
    }

    @PostMapping("/guard")
    @PreAuthorize("@ss.hasPermission('social:relationship:update')")
    public CommonResult<SocialRelationshipDO> guard(@Valid @RequestBody ChangeReqVO req) {
        return success(relationshipService.setGuard(req.userId, req.targetUserId, req.status));
    }

    @PostMapping("/cp")
    @PreAuthorize("@ss.hasPermission('social:relationship:update')")
    public CommonResult<SocialRelationshipDO> cp(@Valid @RequestBody ChangeReqVO req) {
        return success(relationshipService.setCp(req.userId, req.targetUserId, req.status));
    }

    @Data
    public static class ChangeReqVO {
        @NotNull
        private Long userId;
        @NotNull
        private Long targetUserId;
        @NotNull
        private String status;
    }
}
