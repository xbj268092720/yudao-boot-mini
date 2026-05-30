package cn.iocoder.yudao.module.social.trade.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.trade.api.SocialMallTradeFacade;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallOrderDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallProductDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallProductUpsertRequest;
import lombok.Data;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social/mall")
public class AdminSocialMallController {

    @Resource
    private SocialMallTradeFacade socialMallTradeFacade;

    @GetMapping("/products/page")
    @PreAuthorize("@ss.hasPermission('social:mall:query')")
    public CommonResult<PageResult<SocialMallProductDTO>> page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                               @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                                               @RequestParam(value = "productType", required = false) String productType,
                                                               @RequestParam(value = "status", required = false) Integer status) {
        return success(socialMallTradeFacade.pageProducts(pageNo, pageSize, productType, status));
    }

    @PostMapping("/products/create")
    @PreAuthorize("@ss.hasPermission('social:mall:create')")
    public CommonResult<Long> create(@Valid @RequestBody ProductReqVO req) {
        return success(socialMallTradeFacade.createProduct(toRequest(req, null)));
    }

    @PostMapping("/products/update")
    @PreAuthorize("@ss.hasPermission('social:mall:update')")
    public CommonResult<Boolean> update(@Valid @RequestBody ProductUpdateReqVO req) {
        socialMallTradeFacade.updateProduct(toRequest(req, req.getId()));
        return success(true);
    }

    @GetMapping("/orders/page")
    @PreAuthorize("@ss.hasPermission('social:mall:query')")
    public CommonResult<PageResult<SocialMallOrderDTO>> orders(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                               @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return success(socialMallTradeFacade.pageOrders(pageNo, pageSize));
    }

    private SocialMallProductUpsertRequest toRequest(ProductReqVO req, Long id) {
        SocialMallProductUpsertRequest request = new SocialMallProductUpsertRequest();
        request.setId(id);
        request.setProductType(req.getProductType());
        request.setProductCode(req.getProductCode());
        request.setProductName(req.getProductName());
        request.setCurrencyType(req.getCurrencyType());
        request.setPrice(req.getPrice());
        request.setStatus(req.getStatus());
        return request;
    }

    @Data
    public static class ProductReqVO {
        @NotBlank
        private String productType;
        @NotBlank
        private String productCode;
        @NotBlank
        private String productName;
        @NotBlank
        private String currencyType;
        private Long price;
        private Integer status;
    }

    @Data
    public static class ProductUpdateReqVO extends ProductReqVO {
        private Long id;
    }
}
