package cn.iocoder.yudao.module.social.client.controller.compat;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomDO;
import cn.iocoder.yudao.module.social.service.SocialFeatureToggleService;
import cn.iocoder.yudao.module.social.service.SocialProfileService;
import cn.iocoder.yudao.module.social.service.SocialRoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_RTC_PARAMS_UNAVAILABLE;

@Tag(name = "用户 App - RTC")
@RestController
@RequestMapping("/social")
public class AppSocialRtcController {

    @Resource
    private SocialRoomService roomService;
    @Resource
    private SocialProfileService profileService;
    @Resource
    private SocialFeatureToggleService featureToggleService;

    @GetMapping("/rtc/join-params")
    @Operation(summary = "获取 RTC 入房参数（Mock 主路径 + Real 预集成）")
    public CommonResult<Map<String, Object>> joinParams(@RequestParam("roomId") Long roomId) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        roomService.assertUserInRoom(userId, roomId);
        SocialRoomDO room = roomService.getRoom(roomId);
        if (room.getStatus() == null || room.getStatus() != 1) {
            throw exception(SOCIAL_RTC_PARAMS_UNAVAILABLE);
        }
        Map<String, Object> data = new HashMap<>();
        boolean realEnabled = featureToggleService.isRtcRealEnabled();
        data.put("appId", realEnabled ? "zego-real-app-id" : "mock-app-id");
        data.put("roomId", "social-room-" + roomId);
        data.put("userId", String.valueOf(userId));
        data.put("userName", profileService.resolveNickname(userId));
        data.put("token", realEnabled ? "real-token-placeholder" : "mock-token");
        data.put("mock", !realEnabled);
        data.put("vendor", "ZEGO");
        data.put("channel", realEnabled ? "REAL" : "MOCK");
        data.put("expireAt", System.currentTimeMillis() + 3_600_000L);
        return success(data);
    }

    @GetMapping("/rooms/{roomId}/rtc/join-params")
    @Operation(summary = "获取 RTC 入房参数（兼容旧路径）")
    public CommonResult<Map<String, Object>> joinParamsCompat(@PathVariable Long roomId) {
        return joinParams(roomId);
    }
}
