package cn.iocoder.yudao.module.social.trade.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.trade.api.SocialGiftTradeFacade;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftCatalogDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftSendCommand;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 礼物")
@RestController
@RequestMapping("/social/gifts")
public class AppSocialGiftController {

    @Resource
    private SocialGiftTradeFacade socialGiftTradeFacade;

    @GetMapping("/list")
    @Operation(summary = "礼物列表")
    public CommonResult<List<SocialGiftCatalogDTO>> list() {
        return success(socialGiftTradeFacade.listOnlineGifts());
    }

    @PostMapping("/send")
    @Operation(summary = "发送最小礼物事件")
    public CommonResult<Long> sendGift(@RequestBody SendReq req) {
        SocialGiftSendCommand command = new SocialGiftSendCommand();
        command.setUserId(SecurityFrameworkUtils.getLoginUserId());
        command.setRoomId(req.getRoomId());
        command.setReceiverUserId(req.getReceiverUserId());
        command.setGiftCode(req.getGiftCode());
        command.setGiftName(req.getGiftName());
        command.setGiftCount(req.getGiftCount());
        return success(socialGiftTradeFacade.sendGift(command));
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
