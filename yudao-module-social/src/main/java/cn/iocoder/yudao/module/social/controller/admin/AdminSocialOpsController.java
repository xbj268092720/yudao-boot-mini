package cn.iocoder.yudao.module.social.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.social.service.SocialReportService;
import cn.iocoder.yudao.module.social.service.SocialRiskControlService;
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
    private SocialRiskControlService riskControlService;
    @Resource
    private SocialReportService reportService;

    @PostMapping("/risk/blacklist/add")
    @PreAuthorize("@ss.hasPermission('social:ops:update')")
    public CommonResult<Boolean> addBlacklist(@Valid @RequestBody UserReqVO req) {
        riskControlService.addBlacklist(req.userId);
        return success(true);
    }

    @PostMapping("/risk/blacklist/remove")
    @PreAuthorize("@ss.hasPermission('social:ops:update')")
    public CommonResult<Boolean> removeBlacklist(@Valid @RequestBody UserReqVO req) {
        riskControlService.removeBlacklist(req.userId);
        return success(true);
    }

    @GetMapping("/report/summary")
    @PreAuthorize("@ss.hasPermission('social:ops:query')")
    public CommonResult<Map<String, Object>> summary() {
        return success(reportService.summary());
    }

    @Data
    public static class UserReqVO {
        @NotNull
        private Long userId;
    }
}
