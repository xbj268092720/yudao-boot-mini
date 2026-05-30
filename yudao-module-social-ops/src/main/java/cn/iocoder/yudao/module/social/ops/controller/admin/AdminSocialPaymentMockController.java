package cn.iocoder.yudao.module.social.ops.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.ops.api.SocialPaymentOpsFacade;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentCallbackResponse;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentOrderDTO;
import lombok.Data;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social/payment/mock")
public class AdminSocialPaymentMockController {

    @Resource
    private SocialPaymentOpsFacade socialPaymentOpsFacade;

    @GetMapping("/orders/page")
    @PreAuthorize("@ss.hasPermission('social:payment-mock:query')")
    public CommonResult<PageResult<SocialPaymentOrderDTO>> page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return success(socialPaymentOpsFacade.pageOrders(pageNo, pageSize));
    }

    @PostMapping("/callback")
    @PreAuthorize("@ss.hasPermission('social:payment-mock:update')")
    public CommonResult<SocialPaymentCallbackResponse> callback(@Valid @RequestBody CallbackReqVO req) {
        return success(socialPaymentOpsFacade.callback(req.getOrderNo(), req.getProviderOrderId(), req.getStatus(), req.getFailReason()));
    }

    @Data
    public static class CallbackReqVO {
        @NotBlank
        private String orderNo;
        @NotBlank
        private String providerOrderId;
        @NotBlank
        private String status;
        private String failReason;
    }
}
