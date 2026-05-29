package cn.iocoder.yudao.module.social.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallOrderDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallProductDO;
import cn.iocoder.yudao.module.social.service.SocialMallOrderService;
import cn.iocoder.yudao.module.social.service.SocialMallProductService;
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
    private SocialMallProductService mallProductService;
    @Resource
    private SocialMallOrderService mallOrderService;

    @GetMapping("/products/page")
    @PreAuthorize("@ss.hasPermission('social:mall:query')")
    public CommonResult<PageResult<SocialMallProductDO>> page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                               @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                                               @RequestParam(value = "productType", required = false) String productType,
                                                               @RequestParam(value = "status", required = false) Integer status) {
        return success(mallProductService.page(pageNo, pageSize, productType, status));
    }

    @PostMapping("/products/create")
    @PreAuthorize("@ss.hasPermission('social:mall:create')")
    public CommonResult<Long> create(@Valid @RequestBody ProductReqVO req) {
        SocialMallProductDO data = new SocialMallProductDO();
        data.setProductType(req.getProductType());
        data.setProductCode(req.getProductCode());
        data.setProductName(req.getProductName());
        data.setCurrencyType(req.getCurrencyType());
        data.setPrice(req.getPrice());
        data.setStatus(req.getStatus());
        return success(mallProductService.create(data));
    }

    @PostMapping("/products/update")
    @PreAuthorize("@ss.hasPermission('social:mall:update')")
    public CommonResult<Boolean> update(@Valid @RequestBody ProductUpdateReqVO req) {
        SocialMallProductDO data = new SocialMallProductDO();
        data.setId(req.getId());
        data.setProductType(req.getProductType());
        data.setProductCode(req.getProductCode());
        data.setProductName(req.getProductName());
        data.setCurrencyType(req.getCurrencyType());
        data.setPrice(req.getPrice());
        data.setStatus(req.getStatus());
        mallProductService.update(data);
        return success(true);
    }

    @GetMapping("/orders/page")
    @PreAuthorize("@ss.hasPermission('social:mall:query')")
    public CommonResult<PageResult<SocialMallOrderDO>> orders(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                               @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        java.util.List<SocialMallOrderDO> all = mallOrderService.listRecent(500);
        int safePageNo = pageNo == null || pageNo < 1 ? 1 : pageNo;
        int safePageSize = pageSize == null || pageSize < 1 ? 10 : pageSize;
        int start = (safePageNo - 1) * safePageSize;
        if (start >= all.size()) {
            return success(new PageResult<>(java.util.Collections.emptyList(), (long) all.size()));
        }
        int end = Math.min(start + safePageSize, all.size());
        return success(new PageResult<>(all.subList(start, end), (long) all.size()));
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
