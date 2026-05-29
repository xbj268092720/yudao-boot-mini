package cn.iocoder.yudao.module.social.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialPaymentOrderDO;
import cn.iocoder.yudao.module.social.service.SocialPaymentMockService;
import lombok.Data;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social/payment/mock")
public class AdminSocialPaymentMockController {

    @Resource
    private SocialPaymentMockService paymentMockService;

    @GetMapping("/orders/page")
    @PreAuthorize("@ss.hasPermission('social:payment-mock:query')")
    public CommonResult<PageResult<SocialPaymentOrderDO>> page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return success(paginate(paymentMockService.listRecent(200), pageNo, pageSize));
    }

    @PostMapping("/callback")
    @PreAuthorize("@ss.hasPermission('social:payment-mock:update')")
    public CommonResult<SocialPaymentMockService.CallbackResult> callback(@Valid @RequestBody CallbackReqVO req) {
        return success(paymentMockService.callback(req.orderNo, req.providerOrderId, req.status, req.failReason));
    }

    private <T> PageResult<T> paginate(List<T> all, Integer pageNo, Integer pageSize) {
        if (all == null || all.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        int safePageNo = pageNo == null || pageNo < 1 ? 1 : pageNo;
        int safePageSize = pageSize == null || pageSize < 1 ? 10 : pageSize;
        int start = (safePageNo - 1) * safePageSize;
        if (start >= all.size()) {
            return new PageResult<>(Collections.emptyList(), (long) all.size());
        }
        int end = Math.min(start + safePageSize, all.size());
        return new PageResult<>(all.subList(start, end), (long) all.size());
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
