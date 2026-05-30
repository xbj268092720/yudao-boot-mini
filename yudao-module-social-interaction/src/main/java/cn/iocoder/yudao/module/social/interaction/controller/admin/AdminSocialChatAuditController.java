package cn.iocoder.yudao.module.social.interaction.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialChatAuditDO;
import cn.iocoder.yudao.module.social.service.SocialChatAuditService;
import lombok.Data;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social/chat-audits")
public class AdminSocialChatAuditController {

    @Resource
    private SocialChatAuditService chatAuditService;

    @GetMapping("/page")
    @PreAuthorize("@ss.hasPermission('social:chat-audit:query')")
    public CommonResult<PageResult<SocialChatAuditDO>> page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                                            @RequestParam(value = "roomId", required = false) Long roomId,
                                                            @RequestParam(value = "auditStatus", required = false) String auditStatus) {
        return success(chatAuditService.page(pageNo, pageSize, roomId, auditStatus));
    }

    @PutMapping("/approve")
    @PreAuthorize("@ss.hasPermission('social:chat-audit:approve')")
    public CommonResult<Boolean> approve(@RequestBody IdReq req) {
        chatAuditService.approve(req.id);
        return success(true);
    }

    @PutMapping("/reject")
    @PreAuthorize("@ss.hasPermission('social:chat-audit:reject')")
    public CommonResult<Boolean> reject(@RequestBody RejectReq req) {
        chatAuditService.reject(req.id, req.reason);
        return success(true);
    }

    @Data
    public static class IdReq {
        private Long id;
    }

    @Data
    public static class RejectReq {
        private Long id;
        private String reason;
    }
}
