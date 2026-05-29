package cn.iocoder.yudao.module.social.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomOperationLogDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomDO;
import cn.iocoder.yudao.module.social.service.SocialAdminConfigService;
import cn.iocoder.yudao.module.social.service.SocialRoomEventService;
import cn.iocoder.yudao.module.social.service.SocialFeatureToggleService;
import cn.iocoder.yudao.module.social.service.SocialRoomOperationLogService;
import cn.iocoder.yudao.module.social.service.SocialRoomService;
import cn.iocoder.yudao.module.social.service.SocialSeatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_ROOM_OPERATION_DISABLED;

@Tag(name = "管理后台 - 社交房间")
@RestController
@RequestMapping("/admin-api/social/rooms")
public class AdminSocialRoomController {

    @Resource
    private SocialRoomService roomService;
    @Resource
    private SocialAdminConfigService adminConfigService;
    @Resource
    private SocialRoomEventService roomEventService;
    @Resource
    private SocialSeatService seatService;
    @Resource
    private SocialFeatureToggleService featureToggleService;
    @Resource
    private SocialRoomOperationLogService operationLogService;

    @GetMapping("/page")
    @Operation(summary = "分页")
    @PreAuthorize("@ss.hasPermission('social:room:query')")
    public CommonResult<PageResult<SocialRoomDO>> page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                                       @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return success(adminConfigService.pageRooms(pageNo, pageSize));
    }

    @GetMapping("/runtime-overview")
    @Operation(summary = "房间运行态总览")
    @PreAuthorize("@ss.hasPermission('social:room:query')")
    public CommonResult<Map<String, Object>> runtimeOverview() {
        java.util.List<SocialRoomDO> rooms = roomService.listOnlineRooms();
        Map<String, Object> data = new HashMap<>();
        data.put("onlineRoomCount", rooms.size());
        data.put("onlineMemberCount", rooms.stream().mapToLong(room -> roomService.getOnlineCount(room.getId())).sum());
        data.put("seatOccupiedCount", rooms.stream().mapToLong(room -> seatService.listRoomSeats(room.getId()).stream()
                .filter(seat -> "OCCUPIED".equals(seat.getStatus())).count()).sum());
        return success(data);
    }

    @GetMapping("/operation-logs/page")
    @Operation(summary = "房间干预日志分页")
    @PreAuthorize("@ss.hasPermission('social:room:operation')")
    public CommonResult<PageResult<SocialRoomOperationLogDO>> operationLogPage(
            @RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "roomId", required = false) Long roomId,
            @RequestParam(value = "operationType", required = false) String operationType) {
        return success(operationLogService.page(pageNo, pageSize, roomId, operationType));
    }

    @PostMapping("/create")
    @PreAuthorize("@ss.hasPermission('social:room:create')")
    public CommonResult<Long> create(@RequestBody SocialRoomDO req) {
        return success(adminConfigService.createRoom(req));
    }

    @PutMapping("/update")
    @PreAuthorize("@ss.hasPermission('social:room:update')")
    public CommonResult<Boolean> update(@RequestBody SocialRoomDO req) {
        adminConfigService.updateRoom(req);
        return success(true);
    }

    @PutMapping("/update-status")
    @PreAuthorize("@ss.hasPermission('social:room:update-status')")
    public CommonResult<Boolean> updateStatus(@RequestParam("id") Long id, @RequestParam("status") Integer status) {
        SocialRoomDO room = roomService.getRoom(id);
        room.setStatus(status);
        adminConfigService.updateRoom(room);
        return success(true);
    }

    @PutMapping("/set-owner")
    @PreAuthorize("@ss.hasPermission('social:room:set-owner')")
    public CommonResult<Boolean> setOwner(@RequestParam("id") Long id, @RequestParam("ownerUserId") Long ownerUserId) {
        SocialRoomDO room = roomService.getRoom(id);
        room.setOwnerUserId(ownerUserId);
        adminConfigService.updateRoom(room);
        return success(true);
    }

    @PutMapping("/set-host")
    @PreAuthorize("@ss.hasPermission('social:room:set-host')")
    public CommonResult<Boolean> setHost(@RequestParam("id") Long id, @RequestParam("hostUserId") Long hostUserId) {
        SocialRoomDO room = roomService.getRoom(id);
        room.setHostUserId(hostUserId);
        adminConfigService.updateRoom(room);
        return success(true);
    }

    @PutMapping("/kick-out")
    @PreAuthorize("@ss.hasPermission('social:room:kick-out')")
    public CommonResult<Boolean> kickOut(@RequestParam("id") Long id,
                                         @RequestParam("userId") Long userId,
                                         @RequestParam(value = "reason", defaultValue = "KICK_OUT") String reason) {
        ensureOperationEnabled();
        Long operatorUserId = SecurityFrameworkUtils.getLoginUserId();
        operationLogService.create(id, operatorUserId, userId, "KICK_OUT", reason);
        SocialSeatService.SeatChangeResult seatResult = seatService.leaveSeat(userId, id);
        roomEventService.broadcastSeatChange(id, seatResult);
        boolean left = roomService.forceLeaveUser(id, userId, reason);
        if (!left) {
            return success(true);
        }
        roomEventService.pushKickOut(id, userId, reason);
        roomEventService.broadcastMemberLeft(id, userId, reason);
        return success(true);
    }

    @PutMapping("/close")
    @PreAuthorize("@ss.hasPermission('social:room:close')")
    public CommonResult<Boolean> closeRoom(@RequestParam(value = "roomId", required = false) Long roomId,
                                           @RequestParam(value = "id", required = false) Long id,
                                           @RequestParam(value = "reason", defaultValue = "CLOSED_BY_ADMIN") String reason) {
        ensureOperationEnabled();
        Long targetRoomId = roomId != null ? roomId : id;
        if (targetRoomId == null) {
            return success(false);
        }
        Long operatorUserId = SecurityFrameworkUtils.getLoginUserId();
        operationLogService.create(targetRoomId, operatorUserId, null, "CLOSE_ROOM", reason);
        roomEventService.broadcastRoomClosed(targetRoomId, reason, operatorUserId);
        roomService.closeRoomAndGetMembers(targetRoomId).forEach(memberUserId -> {
            SocialSeatService.SeatChangeResult seatResult = seatService.leaveSeat(memberUserId, targetRoomId);
            roomEventService.broadcastSeatChange(targetRoomId, seatResult);
            roomService.forceLeaveUser(targetRoomId, memberUserId, "ROOM_CLOSED");
            roomEventService.broadcastMemberLeft(targetRoomId, memberUserId, "ROOM_CLOSED");
        });
        return success(true);
    }

    @PutMapping("/kick-user")
    @PreAuthorize("@ss.hasPermission('social:room:kick-out')")
    public CommonResult<Boolean> kickUser(@RequestParam("roomId") Long roomId,
                                          @RequestParam("userId") Long userId,
                                          @RequestParam(value = "reason", defaultValue = "KICK_OUT") String reason) {
        return kickOut(roomId, userId, reason);
    }

    @PutMapping("/lock-seat")
    @PreAuthorize("@ss.hasPermission('social:room:lock-seat')")
    public CommonResult<Boolean> lockSeat(@RequestBody LockSeatReq req) {
        ensureOperationEnabled();
        Long operatorUserId = SecurityFrameworkUtils.getLoginUserId();
        operationLogService.create(req.roomId, operatorUserId, null, Boolean.TRUE.equals(req.locked) ? "LOCK_SEAT" : "UNLOCK_SEAT", req.reason);
        roomEventService.broadcastSeatChange(req.roomId, SocialSeatService.SeatChangeResult.free(
                req.locked ? "LOCK" : "UNLOCK", req.roomId, req.seatNo, operatorUserId));
        return success(true);
    }

    @PutMapping("/force-mute")
    @PreAuthorize("@ss.hasPermission('social:room:force-mute')")
    public CommonResult<Boolean> forceMute(@RequestBody ForceMuteReq req) {
        ensureOperationEnabled();
        Long operatorUserId = SecurityFrameworkUtils.getLoginUserId();
        operationLogService.create(req.roomId, operatorUserId, null, Boolean.TRUE.equals(req.muted) ? "FORCE_MUTE" : "FORCE_UNMUTE", req.reason);
        roomEventService.broadcastSeatChange(req.roomId, SocialSeatService.SeatChangeResult.occupied(
                req.muted ? "FORCE_MUTE" : "FORCE_UNMUTE", req.roomId, req.seatNo, null, req.muted,
                operatorUserId, System.currentTimeMillis()));
        return success(true);
    }

    private void ensureOperationEnabled() {
        if (!featureToggleService.isRoomOperationEnabled()) {
            throw exception(SOCIAL_ROOM_OPERATION_DISABLED);
        }
    }

    @lombok.Data
    public static class LockSeatReq {
        private Long roomId;
        private Integer seatNo;
        private Boolean locked;
        private String reason;
    }

    @lombok.Data
    public static class ForceMuteReq {
        private Long roomId;
        private Integer seatNo;
        private Boolean muted;
        private String reason;
    }
}
