package cn.iocoder.yudao.module.social.room.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialSpaceTemplateDO;
import cn.iocoder.yudao.module.social.service.SocialAdminConfigService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 空间模板")
@RestController
@RequestMapping("/admin-api/social/space-templates")
public class AdminSocialSpaceTemplateController {

    @Resource
    private SocialAdminConfigService adminConfigService;

    @GetMapping("/page")
    @PreAuthorize("@ss.hasPermission('social:space-template:query')")
    public CommonResult<PageResult<SocialSpaceTemplateDO>> page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return success(adminConfigService.pageSpaceTemplates(pageNo, pageSize));
    }

    @PostMapping("/create")
    @PreAuthorize("@ss.hasPermission('social:space-template:create')")
    public CommonResult<Long> create(@RequestBody SocialSpaceTemplateDO req) {
        return success(adminConfigService.createSpaceTemplate(req));
    }

    @PutMapping("/update")
    @PreAuthorize("@ss.hasPermission('social:space-template:update')")
    public CommonResult<Boolean> update(@RequestBody SocialSpaceTemplateDO req) {
        adminConfigService.updateSpaceTemplate(req);
        return success(true);
    }
}
