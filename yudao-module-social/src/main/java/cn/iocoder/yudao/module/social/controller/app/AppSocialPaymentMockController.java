package cn.iocoder.yudao.module.social.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialPaymentOrderDO;
import cn.iocoder.yudao.module.social.service.SocialPaymentMockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - Mock 支付")
@RestController
@RequestMapping("/social/payment/mock")
public class AppSocialPaymentMockController {

    @Resource
    private SocialPaymentMockService paymentMockService;

    @PostMapping("/order")
    @Operation(summary = "创建 Mock 充值订单")
    public CommonResult<SocialPaymentMockService.CreateOrderResult> createOrder(@Valid @RequestBody CreateOrderReqVO req) {
        return success(paymentMockService.createOrder(SecurityFrameworkUtils.getLoginUserId(), req.currencyType, req.amount, req.idempotencyKey));
    }

    @GetMapping("/order")
    @Operation(summary = "查询 Mock 充值订单详情")
    public CommonResult<SocialPaymentOrderDO> getOrder(@RequestParam("orderNo") String orderNo) {
        return success(paymentMockService.getUserOrder(SecurityFrameworkUtils.getLoginUserId(), orderNo));
    }

    @Data
    public static class CreateOrderReqVO {
        private String currencyType;
        @Min(1)
        private Long amount;
        @NotBlank
        private String idempotencyKey;
    }
}
