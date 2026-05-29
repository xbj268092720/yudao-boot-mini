package cn.iocoder.yudao.module.social.controller.app;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialChatMessageDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialSpaceTemplateDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserProfileDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialSpaceTemplateMapper;
import cn.iocoder.yudao.module.social.service.SocialChatService;
import cn.iocoder.yudao.module.social.service.SocialProfileService;
import cn.iocoder.yudao.module.social.service.SocialRoomEventService;
import cn.iocoder.yudao.module.social.service.SocialRoomService;
import cn.iocoder.yudao.module.social.service.SocialSeatService;
import com.fasterxml.jackson.core.type.TypeReference;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 社交房间")
@RestController
@RequestMapping("/social/rooms")
@Validated
public class AppSocialRoomController {

    @Resource
    private SocialRoomService roomService;
    @Resource
    private SocialSeatService seatService;
    @Resource
    private SocialRoomEventService roomEventService;
    @Resource
    private SocialProfileService profileService;
    @Resource
    private SocialChatService chatService;
    @Resource
    private SocialSpaceTemplateMapper spaceTemplateMapper;

    @GetMapping("")
    @Operation(summary = "房间列表")
    public CommonResult<List<SocialRoomDO>> listRooms() {
        List<SocialRoomDO> rooms = roomService.listOnlineRooms();
        enrichRooms(rooms);
        return success(rooms);
    }

    @GetMapping("/{roomId}")
    @Operation(summary = "房间详情")
    public CommonResult<SocialRoomDO> getRoom(@PathVariable("roomId") Long roomId) {
        SocialRoomDO room = roomService.getRoom(roomId);
        Map<Long, SocialUserProfileDO> ownerProfiles = room.getOwnerUserId() == null
                ? Collections.emptyMap()
                : profileService.getProfileMapByUserIds(Collections.singleton(room.getOwnerUserId()));
        enrichRoom(room, ownerProfiles,
                room.getSpaceTemplateId() == null ? Collections.emptyMap() : Collections.singletonMap(room.getSpaceTemplateId(), spaceTemplateMapper.selectById(room.getSpaceTemplateId())));
        return success(room);
    }

    @PostMapping("/{roomId}/enter")
    @Operation(summary = "进入房间")
    public CommonResult<Map<String, Object>> enterRoom(@PathVariable("roomId") Long roomId) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        boolean wasInRoom = roomService.isUserInRoom(userId, roomId);
        roomService.enterRoom(SecurityFrameworkUtils.getLoginUser(), roomId);
        SocialRoomDO room = roomService.getRoom(roomId);

        List<SocialRoomService.RoomMemberView> memberViews = roomService.listRoomMemberViews(roomId);
        Set<Long> memberUserIds = memberViews.stream().map(SocialRoomService.RoomMemberView::getUserId).collect(Collectors.toSet());
        Map<Long, SocialUserProfileDO> profileMap = profileService.getProfileMapByUserIds(memberUserIds);

        List<Map<String, Object>> members = new ArrayList<>();
        for (SocialRoomService.RoomMemberView memberView : memberViews) {
            Long memberUserId = memberView.getUserId();
            SocialUserProfileDO profile = profileMap.get(memberUserId);
            Map<String, Object> member = new HashMap<>();
            member.put("userId", memberUserId);
            member.put("nickname", profile == null ? ("用户" + memberUserId) : profile.getNickname());
            member.put("avatar", profile == null ? null : profile.getAvatar());
            member.put("avatarCode", profile == null ? null : profile.getAvatarCode());
            member.put("role", memberUserId.equals(room.getHostUserId()) ? "HOST" : "AUDIENCE");
            member.put("onlineStatus", "ONLINE");
            member.put("joinedAt", memberView.getJoinedAt());
            members.add(member);
        }

        List<Map<String, Object>> seats = seatService.listRoomSeats(roomId).stream().map(seat -> {
            Map<String, Object> item = new HashMap<>();
            item.put("seatNo", seat.getSeatNo());
            item.put("seatType", seat.getSeatType());
            item.put("status", seat.getStatus());
            item.put("userId", seat.getUserId());
            SocialUserProfileDO seatUser = seat.getUserId() == null ? null : profileMap.get(seat.getUserId());
            item.put("nickname", seatUser == null ? null : seatUser.getNickname());
            item.put("muted", seat.getMuted());
            item.put("locked", false);
            item.put("updatedAt", seat.getUpdatedAt());
            return item;
        }).collect(Collectors.toList());

        List<SocialChatMessageDO> latest = chatService.listLatest(roomId, 20);
        Collections.reverse(latest);
        List<Map<String, Object>> latestMessages = latest.stream().map(message -> {
            Map<String, Object> item = new HashMap<>();
            item.put("messageId", message.getId());
            item.put("roomId", message.getRoomId());
            item.put("senderUserId", message.getSenderUserId());
            item.put("senderNickname", message.getSenderNickname());
            item.put("messageType", message.getMessageType());
            item.put("content", message.getContent());
            item.put("createdAt", message.getCreateTime() == null ? null : message.getCreateTime().atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli());
            return item;
        }).collect(Collectors.toList());

        SocialSpaceTemplateDO spaceTemplate = room.getSpaceTemplateId() == null ? null : spaceTemplateMapper.selectById(room.getSpaceTemplateId());
        Map<String, Object> space = new HashMap<>();
        if (spaceTemplate != null) {
            space.put("spaceTemplateId", spaceTemplate.getId());
            space.put("resourceId", spaceTemplate.getResourceId());
            space.put("resourceVersion", spaceTemplate.getResourceVersion());
            space.put("seatLayout", parseSeatLayout(spaceTemplate.getSeatLayoutJson()));
        } else {
            space.put("spaceTemplateId", room.getSpaceTemplateId());
            space.put("resourceId", null);
            space.put("resourceVersion", null);
            space.put("seatLayout", Collections.emptyList());
        }

        Map<String, Object> snapshot = new HashMap<>();
        snapshot.put("roomId", room.getId());
        snapshot.put("roomName", room.getRoomName());
        snapshot.put("roomStatus", "ONLINE");
        snapshot.put("ownerUserId", room.getOwnerUserId());
        snapshot.put("hostUserId", room.getHostUserId());
        snapshot.put("onlineCount", roomService.getOnlineCount(roomId));
        snapshot.put("space", space);
        snapshot.put("members", members);
        snapshot.put("seats", seats);
        snapshot.put("latestMessages", latestMessages);
        snapshot.put("serverTime", System.currentTimeMillis());
        snapshot.put("version", roomService.nextRoomVersion(roomId));
        roomEventService.pushSnapshot(userId, snapshot);
        if (!wasInRoom) {
            SocialUserProfileDO joinedProfile = profileMap.get(userId);
            String joinedNickname = joinedProfile == null ? ("用户" + userId) : joinedProfile.getNickname();
            String joinedRole = userId.equals(room.getHostUserId()) ? "HOST" : "AUDIENCE";
            roomEventService.broadcastMemberJoined(roomId, userId, joinedNickname, joinedRole);
        }
        return success(snapshot);
    }

    @GetMapping("/{roomId}/snapshot")
    @Operation(summary = "房间快照")
    public CommonResult<Map<String, Object>> snapshot(@PathVariable("roomId") Long roomId) {
        return enterRoom(roomId);
    }

    @PostMapping("/{roomId}/leave")
    @Operation(summary = "离开房间")
    public CommonResult<Boolean> leaveRoom(@PathVariable("roomId") Long roomId) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        SocialSeatService.SeatChangeResult result = seatService.leaveSeat(userId, roomId);
        roomEventService.broadcastSeatChange(roomId, result);
        roomService.leaveRoom(SecurityFrameworkUtils.getLoginUser(), roomId);
        roomEventService.broadcastMemberLeft(roomId, userId, "LEAVE");
        return success(true);
    }

    private void enrichRooms(List<SocialRoomDO> rooms) {
        if (rooms == null || rooms.isEmpty()) {
            return;
        }
        Set<Long> ownerUserIds = rooms.stream().map(SocialRoomDO::getOwnerUserId).filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> spaceTemplateIds = rooms.stream().map(SocialRoomDO::getSpaceTemplateId).filter(Objects::nonNull).collect(Collectors.toSet());
        Map<Long, SocialUserProfileDO> ownerProfiles = profileService.getProfileMapByUserIds(ownerUserIds);
        Map<Long, SocialSpaceTemplateDO> spaceMap = spaceTemplateIds.isEmpty()
                ? Collections.emptyMap()
                : spaceTemplateMapper.selectList(SocialSpaceTemplateDO::getId, spaceTemplateIds).stream()
                .collect(Collectors.toMap(SocialSpaceTemplateDO::getId, template -> template, (a, b) -> a));
        for (SocialRoomDO room : rooms) {
            enrichRoom(room, ownerProfiles, spaceMap);
        }
    }

    private void enrichRoom(SocialRoomDO room, Map<Long, SocialUserProfileDO> ownerProfiles,
                            Map<Long, SocialSpaceTemplateDO> spaceMap) {
        if (room == null) {
            return;
        }
        room.setOnlineCount(roomService.getOnlineCount(room.getId()));
        room.setRoomStatus(Objects.equals(room.getStatus(), 1) ? "ONLINE" : "OFFLINE");
        SocialUserProfileDO ownerProfile = ownerProfiles.get(room.getOwnerUserId());
        room.setOwnerNickname(ownerProfile == null ? null : ownerProfile.getNickname());
        SocialSpaceTemplateDO spaceTemplate = spaceMap.get(room.getSpaceTemplateId());
        room.setSpaceResourceId(spaceTemplate == null ? null : spaceTemplate.getResourceId());
    }

    private List<Map<String, Object>> parseSeatLayout(String seatLayoutJson) {
        if (seatLayoutJson == null || seatLayoutJson.trim().isEmpty()) {
            return Collections.emptyList();
        }
        List<Map<String, Object>> list = JsonUtils.parseObjectQuietly(seatLayoutJson, new TypeReference<List<Map<String, Object>>>() {
        });
        return list == null ? Collections.emptyList() : list;
    }
}
