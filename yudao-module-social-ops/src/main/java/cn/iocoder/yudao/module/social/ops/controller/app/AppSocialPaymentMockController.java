package cn.iocoder.yudao.module.social.ops.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.ops.api.SocialPaymentOpsFacade;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentCreateOrderResponse;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentOrderDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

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
    private SocialPaymentOpsFacade socialPaymentOpsFacade;

    @PostMapping("/order")
    @Operation(summary = "创建 Mock 充值订单")
    public CommonResult<SocialPaymentCreateOrderResponse> createOrder(@Valid @RequestBody CreateOrderReqVO req) {
        return success(socialPaymentOpsFacade.createOrder(SecurityFrameworkUtils.getLoginUserId(),
                req.getCurrencyType(), req.getAmount(), req.getIdempotencyKey()));
    }

    @GetMapping("/order")
    @Operation(summary = "查询 Mock 充值订单详情")
    public CommonResult<SocialPaymentOrderDTO> getOrder(@RequestParam("orderNo") String orderNo) {
        return success(socialPaymentOpsFacade.getUserOrder(SecurityFrameworkUtils.getLoginUserId(), orderNo));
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
