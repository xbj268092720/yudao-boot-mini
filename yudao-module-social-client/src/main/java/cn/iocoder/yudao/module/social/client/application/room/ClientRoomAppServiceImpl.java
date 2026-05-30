package cn.iocoder.yudao.module.social.client.application.room;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRoomListItemRespVO;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRoomSnapshotRespVO;
import cn.iocoder.yudao.module.social.interaction.api.SocialChatFacade;
import cn.iocoder.yudao.module.social.interaction.api.dto.SocialChatMessageDTO;
import cn.iocoder.yudao.module.social.room.api.SocialRoomFacade;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomDTO;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomMemberDTO;
import cn.iocoder.yudao.module.social.room.api.dto.SocialSpaceTemplateDTO;
import cn.iocoder.yudao.module.social.user.api.SocialUserProfileFacade;
import cn.iocoder.yudao.module.social.user.api.dto.SocialUserProfileDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ClientRoomAppServiceImpl implements ClientRoomAppService {

    @Resource
    private SocialRoomFacade socialRoomFacade;
    @Resource
    private SocialUserProfileFacade socialUserProfileFacade;
    @Resource
    private SocialChatFacade socialChatFacade;

    @Override
    public List<AppClientRoomListItemRespVO> listRooms() {
        List<SocialRoomDTO> rooms = socialRoomFacade.listOnlineRooms();
        if (rooms == null || rooms.isEmpty()) {
            return Collections.emptyList();
        }
        Set<Long> ownerUserIds = rooms.stream().map(SocialRoomDTO::getOwnerUserId).filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> spaceTemplateIds = rooms.stream().map(SocialRoomDTO::getSpaceTemplateId).filter(Objects::nonNull).collect(Collectors.toSet());
        Map<Long, SocialUserProfileDTO> ownerProfiles = socialUserProfileFacade.getProfileMapByUserIds(ownerUserIds);
        Map<Long, SocialSpaceTemplateDTO> spaceMap = spaceTemplateIds.isEmpty()
                ? Collections.emptyMap()
                : socialRoomFacade.listSpaceTemplates(spaceTemplateIds).stream()
                .collect(Collectors.toMap(SocialSpaceTemplateDTO::getId, template -> template, (a, b) -> a));
        return rooms.stream().map(room -> {
            AppClientRoomListItemRespVO item = new AppClientRoomListItemRespVO();
            item.setRoomId(room.getId());
            item.setRoomName(room.getRoomName());
            item.setCoverUrl(room.getCoverUrl());
            item.setOwnerUserId(room.getOwnerUserId());
            SocialUserProfileDTO ownerProfile = ownerProfiles.get(room.getOwnerUserId());
            item.setOwnerNickname(ownerProfile == null ? null : ownerProfile.getNickname());
            item.setHostUserId(room.getHostUserId());
            item.setRoomStatus(Objects.equals(room.getStatus(), 1) ? "ONLINE" : "OFFLINE");
            item.setOnlineCount(socialRoomFacade.getOnlineCount(room.getId()));
            SocialSpaceTemplateDTO spaceTemplate = spaceMap.get(room.getSpaceTemplateId());
            item.setSpaceResourceId(spaceTemplate == null ? null : spaceTemplate.getResourceId());
            return item;
        }).collect(Collectors.toList());
    }

    @Override
    public AppClientRoomSnapshotRespVO enterRoom(Long roomId) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        boolean wasInRoom = socialRoomFacade.isUserInRoom(userId, roomId);
        socialRoomFacade.enterRoom(SecurityFrameworkUtils.getLoginUser(), roomId);
        AppClientRoomSnapshotRespVO snapshot = buildSnapshot(roomId);
        socialRoomFacade.pushSnapshot(userId, snapshot);
        if (!wasInRoom) {
            SocialUserProfileDTO joinedProfile = socialUserProfileFacade.getProfile(userId);
            String joinedNickname = joinedProfile == null ? ("用户" + userId) : joinedProfile.getNickname();
            String joinedRole = Objects.equals(userId, snapshot.getHostUserId()) ? "HOST" : "AUDIENCE";
            socialRoomFacade.broadcastMemberJoined(roomId, userId, joinedNickname, joinedRole);
        }
        return snapshot;
    }

    @Override
    public AppClientRoomSnapshotRespVO snapshot(Long roomId) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        socialRoomFacade.assertUserInRoom(userId, roomId);
        return buildSnapshot(roomId);
    }

    private AppClientRoomSnapshotRespVO buildSnapshot(Long roomId) {
        SocialRoomDTO room = socialRoomFacade.getRoom(roomId);

        List<SocialRoomMemberDTO> memberViews = socialRoomFacade.listRoomMemberViews(roomId);
        Set<Long> memberUserIds = memberViews.stream().map(SocialRoomMemberDTO::getUserId).collect(Collectors.toSet());
        Map<Long, SocialUserProfileDTO> profileMap = socialUserProfileFacade.getProfileMapByUserIds(memberUserIds);

        AppClientRoomSnapshotRespVO snapshot = new AppClientRoomSnapshotRespVO();
        snapshot.setRoomId(room.getId());
        snapshot.setRoomName(room.getRoomName());
        snapshot.setRoomStatus("ONLINE");
        snapshot.setOwnerUserId(room.getOwnerUserId());
        snapshot.setHostUserId(room.getHostUserId());
        snapshot.setOnlineCount(socialRoomFacade.getOnlineCount(roomId));
        snapshot.setSpace(buildSpace(room));
        snapshot.setMembers(buildMembers(room, memberViews, profileMap));
        snapshot.setSeats(buildSeats(roomId, profileMap));
        snapshot.setLatestMessages(buildMessages(roomId));
        snapshot.setServerTime(System.currentTimeMillis());
        snapshot.setVersion(socialRoomFacade.nextRoomVersion(roomId));
        return snapshot;
    }

    private AppClientRoomSnapshotRespVO.Space buildSpace(SocialRoomDTO room) {
        SocialSpaceTemplateDTO spaceTemplate = socialRoomFacade.getSpaceTemplate(room.getSpaceTemplateId());
        AppClientRoomSnapshotRespVO.Space space = new AppClientRoomSnapshotRespVO.Space();
        if (spaceTemplate == null) {
            space.setSpaceTemplateId(room.getSpaceTemplateId());
            space.setSeatLayout(Collections.emptyList());
            return space;
        }
        space.setSpaceTemplateId(spaceTemplate.getId());
        space.setResourceId(spaceTemplate.getResourceId());
        space.setResourceVersion(spaceTemplate.getResourceVersion());
        space.setSeatLayout(parseSeatLayout(spaceTemplate.getSeatLayoutJson()));
        return space;
    }

    private List<AppClientRoomSnapshotRespVO.Member> buildMembers(SocialRoomDTO room,
                                                                  List<SocialRoomMemberDTO> memberViews,
                                                                  Map<Long, SocialUserProfileDTO> profileMap) {
        List<AppClientRoomSnapshotRespVO.Member> members = new ArrayList<>();
        for (SocialRoomMemberDTO memberView : memberViews) {
            Long memberUserId = memberView.getUserId();
            SocialUserProfileDTO profile = profileMap.get(memberUserId);
            AppClientRoomSnapshotRespVO.Member member = new AppClientRoomSnapshotRespVO.Member();
            member.setUserId(memberUserId);
            member.setNickname(profile == null ? ("用户" + memberUserId) : profile.getNickname());
            member.setAvatar(profile == null ? null : profile.getAvatar());
            member.setAvatarCode(profile == null ? null : profile.getAvatarCode());
            member.setRole(Objects.equals(memberUserId, room.getHostUserId()) ? "HOST" : "AUDIENCE");
            member.setOnlineStatus("ONLINE");
            member.setJoinedAt(memberView.getJoinedAt());
            members.add(member);
        }
        return members;
    }

    private List<AppClientRoomSnapshotRespVO.Seat> buildSeats(Long roomId, Map<Long, SocialUserProfileDTO> profileMap) {
        return socialRoomFacade.listRoomSeats(roomId).stream().map(seat -> {
            AppClientRoomSnapshotRespVO.Seat item = new AppClientRoomSnapshotRespVO.Seat();
            item.setSeatNo(seat.getSeatNo());
            item.setSeatType(seat.getSeatType());
            item.setStatus(seat.getStatus());
            item.setUserId(seat.getUserId());
            SocialUserProfileDTO seatUser = seat.getUserId() == null ? null : profileMap.get(seat.getUserId());
            item.setNickname(seatUser == null ? null : seatUser.getNickname());
            item.setMuted(seat.getMuted());
            item.setLocked(false);
            item.setUpdatedAt(seat.getUpdatedAt());
            return item;
        }).collect(Collectors.toList());
    }

    private List<AppClientRoomSnapshotRespVO.Message> buildMessages(Long roomId) {
        List<SocialChatMessageDTO> latest = socialChatFacade.listLatest(roomId, 20);
        Collections.reverse(latest);
        return latest.stream().map(message -> {
            AppClientRoomSnapshotRespVO.Message item = new AppClientRoomSnapshotRespVO.Message();
            item.setMessageId(message.getMessageId());
            item.setRoomId(message.getRoomId());
            item.setSenderUserId(message.getSenderUserId());
            item.setSenderNickname(message.getSenderNickname());
            item.setMessageType(message.getMessageType());
            item.setContent(message.getContent());
            item.setCreatedAt(message.getCreatedAt() == null ? null
                    : message.getCreatedAt().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            return item;
        }).collect(Collectors.toList());
    }

    private List<AppClientRoomSnapshotRespVO.SeatLayoutItem> parseSeatLayout(String seatLayoutJson) {
        if (seatLayoutJson == null || seatLayoutJson.trim().isEmpty()) {
            return Collections.emptyList();
        }
        List<AppClientRoomSnapshotRespVO.SeatLayoutItem> list = JsonUtils.parseObjectQuietly(
                seatLayoutJson, new TypeReference<List<AppClientRoomSnapshotRespVO.SeatLayoutItem>>() {
                });
        return list == null ? Collections.emptyList() : list;
    }
}
