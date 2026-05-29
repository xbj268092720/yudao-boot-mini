package cn.iocoder.yudao.module.social.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialGiftCatalogDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialGiftEventDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialGiftEventMapper;
import cn.iocoder.yudao.module.social.service.SocialGiftCatalogService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/admin-api/social")
public class AdminSocialGiftController {

    @Resource
    private SocialGiftCatalogService giftCatalogService;
    @Resource
    private SocialGiftEventMapper giftEventMapper;

    @GetMapping("/gifts/page")
    @PreAuthorize("@ss.hasPermission('social:gift:query')")
    public CommonResult<PageResult<SocialGiftCatalogDO>> pageGifts(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                                    @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                                                    @RequestParam(value = "name", required = false) String name,
                                                                    @RequestParam(value = "status", required = false) Integer status) {
        return success(giftCatalogService.page(pageNo, pageSize, name, status));
    }

    @PostMapping("/gifts/create")
    @PreAuthorize("@ss.hasPermission('social:gift:create')")
    public CommonResult<Long> createGift(@RequestBody SocialGiftCatalogDO req) {
        return success(giftCatalogService.create(req));
    }

    @PutMapping("/gifts/update")
    @PreAuthorize("@ss.hasPermission('social:gift:update')")
    public CommonResult<Boolean> updateGift(@RequestBody SocialGiftCatalogDO req) {
        giftCatalogService.update(req);
        return success(true);
    }

    @GetMapping("/gift-records/page")
    @PreAuthorize("@ss.hasPermission('social:gift-record:query')")
    public CommonResult<PageResult<SocialGiftEventDO>> pageGiftRecords(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                                       @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return success(paginate(giftEventMapper.selectList(), pageNo, pageSize));
    }

    private <T> PageResult<T> paginate(java.util.List<T> all, Integer pageNo, Integer pageSize) {
        if (all == null || all.isEmpty()) {
            return new PageResult<>(java.util.Collections.emptyList(), 0L);
        }
        int safePageNo = pageNo == null || pageNo < 1 ? 1 : pageNo;
        int safePageSize = pageSize == null || pageSize < 1 ? 10 : pageSize;
        int start = (safePageNo - 1) * safePageSize;
        if (start >= all.size()) {
            return new PageResult<>(java.util.Collections.emptyList(), (long) all.size());
        }
        int end = Math.min(start + safePageSize, all.size());
        return new PageResult<>(all.subList(start, end), (long) all.size());
    }
}

