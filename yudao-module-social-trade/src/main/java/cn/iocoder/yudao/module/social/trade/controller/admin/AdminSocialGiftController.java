package cn.iocoder.yudao.module.social.trade.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.trade.api.SocialGiftTradeFacade;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftCatalogDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftCatalogUpsertRequest;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftEventDTO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social")
public class AdminSocialGiftController {

    @Resource
    private SocialGiftTradeFacade socialGiftTradeFacade;

    @GetMapping("/gifts/page")
    @PreAuthorize("@ss.hasPermission('social:gift:query')")
    public CommonResult<PageResult<SocialGiftCatalogDTO>> pageGifts(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                                    @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                                                    @RequestParam(value = "name", required = false) String name,
                                                                    @RequestParam(value = "status", required = false) Integer status) {
        return success(socialGiftTradeFacade.pageGifts(pageNo, pageSize, name, status));
    }

    @PostMapping("/gifts/create")
    @PreAuthorize("@ss.hasPermission('social:gift:create')")
    public CommonResult<Long> createGift(@RequestBody SocialGiftCatalogUpsertRequest req) {
        return success(socialGiftTradeFacade.createGift(req));
    }

    @PutMapping("/gifts/update")
    @PreAuthorize("@ss.hasPermission('social:gift:update')")
    public CommonResult<Boolean> updateGift(@RequestBody SocialGiftCatalogUpsertRequest req) {
        socialGiftTradeFacade.updateGift(req);
        return success(true);
    }

    @GetMapping("/gift-records/page")
    @PreAuthorize("@ss.hasPermission('social:gift-record:query')")
    public CommonResult<PageResult<SocialGiftEventDTO>> pageGiftRecords(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                                        @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return success(socialGiftTradeFacade.pageGiftRecords(pageNo, pageSize));
    }
}
