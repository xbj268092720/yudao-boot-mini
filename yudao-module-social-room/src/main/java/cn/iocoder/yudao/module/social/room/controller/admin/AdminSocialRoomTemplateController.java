package cn.iocoder.yudao.module.social.room.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomTemplateDO;
import cn.iocoder.yudao.module.social.service.SocialAdminConfigService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 房间模板")
@RestController
@RequestMapping("/admin-api/social/room-templates")
public class AdminSocialRoomTemplateController {

    @Resource
    private SocialAdminConfigService adminConfigService;

    @GetMapping("/page")
    @PreAuthorize("@ss.hasPermission('social:room-template:query')")
    public CommonResult<PageResult<SocialRoomTemplateDO>> page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                               @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return success(adminConfigService.pageRoomTemplates(pageNo, pageSize));
    }

    @PostMapping("/create")
    @PreAuthorize("@ss.hasPermission('social:room-template:create')")
    public CommonResult<Long> create(@RequestBody SocialRoomTemplateDO req) {
        return success(adminConfigService.createRoomTemplate(req));
    }

    @PutMapping("/update")
    @PreAuthorize("@ss.hasPermission('social:room-template:update')")
    public CommonResult<Boolean> update(@RequestBody SocialRoomTemplateDO req) {
        adminConfigService.updateRoomTemplate(req);
        return success(true);
    }

    @DeleteMapping("/delete")
    @PreAuthorize("@ss.hasPermission('social:room-template:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        adminConfigService.deleteRoomTemplate(id);
        return success(true);
    }
}
