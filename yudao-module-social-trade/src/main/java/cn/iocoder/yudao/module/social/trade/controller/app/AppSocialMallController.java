package cn.iocoder.yudao.module.social.trade.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallProductDO;
import cn.iocoder.yudao.module.social.service.SocialMallOrderService;
import cn.iocoder.yudao.module.social.service.SocialMallProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 商城")
@RestController
@RequestMapping("/social/mall")
public class AppSocialMallController {

    @Resource
    private SocialMallProductService mallProductService;
    @Resource
    private SocialMallOrderService mallOrderService;

    @GetMapping("/products")
    @Operation(summary = "商城商品列表")
    public CommonResult<List<SocialMallProductDO>> products() {
        return success(mallProductService.listOnline());
    }

    @PostMapping("/orders")
    @Operation(summary = "商城下单")
    public CommonResult<SocialMallOrderService.CreateOrderResult> createOrder(@Valid @RequestBody CreateOrderReqVO req) {
        return success(mallOrderService.createOrder(SecurityFrameworkUtils.getLoginUserId(), req.productCode, req.quantity, req.idempotencyKey));
    }

    @Data
    public static class CreateOrderReqVO {
        @NotBlank
        private String productCode;
        private Integer quantity;
        @NotBlank
        private String idempotencyKey;
    }
}
