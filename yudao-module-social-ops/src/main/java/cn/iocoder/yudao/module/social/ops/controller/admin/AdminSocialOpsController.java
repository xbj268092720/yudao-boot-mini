package cn.iocoder.yudao.module.social.ops.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.social.ops.api.SocialOpsFacade;
import lombok.Data;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social/ops")
public class AdminSocialOpsController {

    @Resource
    private SocialOpsFacade socialOpsFacade;

    @PostMapping("/risk/blacklist/add")
    @PreAuthorize("@ss.hasPermission('social:ops:update')")
    public CommonResult<Boolean> addBlacklist(@Valid @RequestBody UserReqVO req) {
        socialOpsFacade.addBlacklist(req.getUserId());
        return success(true);
    }

    @PostMapping("/risk/blacklist/remove")
    @PreAuthorize("@ss.hasPermission('social:ops:update')")
    public CommonResult<Boolean> removeBlacklist(@Valid @RequestBody UserReqVO req) {
        socialOpsFacade.removeBlacklist(req.getUserId());
        return success(true);
    }

    @GetMapping("/report/summary")
    @PreAuthorize("@ss.hasPermission('social:ops:query')")
    public CommonResult<Map<String, Object>> summary() {
        return success(socialOpsFacade.summary());
    }

    @Data
    public static class UserReqVO {
        @NotNull
        private Long userId;
    }
}
