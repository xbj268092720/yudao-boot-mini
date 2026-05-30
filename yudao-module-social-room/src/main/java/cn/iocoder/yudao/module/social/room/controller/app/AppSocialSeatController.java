package cn.iocoder.yudao.module.social.room.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.service.SocialRoomEventService;
import cn.iocoder.yudao.module.social.service.SocialSeatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 麦位")
@RestController
@RequestMapping("/social/rooms/{roomId}/seats")
public class AppSocialSeatController {

    @Resource
    private SocialSeatService seatService;
    @Resource
    private SocialRoomEventService roomEventService;

    @PostMapping("/{seatNo}/take")
    @Operation(summary = "上麦")
    public CommonResult<Boolean> take(@PathVariable Long roomId, @PathVariable Integer seatNo) {
        SocialSeatService.SeatChangeResult result = seatService.takeSeat(SecurityFrameworkUtils.getLoginUserId(), roomId, seatNo);
        roomEventService.broadcastSeatChange(roomId, result);
        return success(true);
    }

    @PostMapping("/mine/leave")
    @Operation(summary = "下麦")
    public CommonResult<Boolean> leave(@PathVariable Long roomId) {
        SocialSeatService.SeatChangeResult result = seatService.leaveSeat(SecurityFrameworkUtils.getLoginUserId(), roomId);
        roomEventService.broadcastSeatChange(roomId, result);
        return success(true);
    }

    @PostMapping("/mine/mute")
    @Operation(summary = "开麦/闭麦")
    public CommonResult<Boolean> mute(@PathVariable Long roomId, @RequestBody MuteReq req) {
        SocialSeatService.SeatChangeResult result = seatService.muteSeat(SecurityFrameworkUtils.getLoginUserId(), roomId, req.muted);
        roomEventService.broadcastSeatChange(roomId, result);
        return success(true);
    }

    @Data
    public static class MuteReq {
        private Boolean muted;
    }
}
