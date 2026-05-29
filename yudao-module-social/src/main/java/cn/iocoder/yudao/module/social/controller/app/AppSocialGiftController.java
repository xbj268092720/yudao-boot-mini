package cn.iocoder.yudao.module.social.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.service.SocialGiftService;
import cn.iocoder.yudao.module.social.service.SocialRoomEventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 礼物")
@RestController
@RequestMapping("/social/gifts")
public class AppSocialGiftController {

    @Resource
    private SocialGiftService giftService;
    @Resource
    private SocialRoomEventService roomEventService;
    @Resource
    private cn.iocoder.yudao.module.social.service.SocialGiftCatalogService giftCatalogService;

    @GetMapping("/list")
    @Operation(summary = "礼物列表")
    public CommonResult<java.util.List<cn.iocoder.yudao.module.social.dal.dataobject.SocialGiftCatalogDO>> list() {
        return success(giftCatalogService.listOnline());
    }

    @PostMapping("/send")
    @Operation(summary = "发送最小礼物事件")
    public CommonResult<Long> sendGift(@RequestBody SendReq req) {
        SocialGiftService.GiftSendResult result = giftService.sendGift(SecurityFrameworkUtils.getLoginUserId(), req.roomId,
                req.receiverUserId, req.giftCode, req.giftName, req.giftCount);
        roomEventService.broadcastGift(req.roomId, result);
        return success(result.getEventId());
    }

    @Data
    public static class SendReq {
        private Long roomId;
        private Long receiverUserId;
        private String giftCode;
        private String giftName;
        private Integer giftCount;
    }
}
