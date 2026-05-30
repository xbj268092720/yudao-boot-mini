package cn.iocoder.yudao.module.social.room.application;

import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialSpaceTemplateDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialSpaceTemplateMapper;
import cn.iocoder.yudao.module.social.room.api.SocialRoomFacade;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomDTO;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomMemberDTO;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomSeatDTO;
import cn.iocoder.yudao.module.social.room.api.dto.SocialSpaceTemplateDTO;
import cn.iocoder.yudao.module.social.service.SocialRoomEventService;
import cn.iocoder.yudao.module.social.service.SocialRoomService;
import cn.iocoder.yudao.module.social.service.SocialSeatService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocialRoomFacadeImpl implements SocialRoomFacade {

    @Resource
    private SocialRoomService socialRoomService;
    @Resource
    private SocialSeatService socialSeatService;
    @Resource
    private SocialSpaceTemplateMapper socialSpaceTemplateMapper;
    @Resource
    private SocialRoomEventService socialRoomEventService;

    @Override
    public List<SocialRoomDTO> listOnlineRooms() {
        return socialRoomService.listOnlineRooms().stream().map(this::toRoomDto).collect(Collectors.toList());
    }

    @Override
    public SocialRoomDTO getRoom(Long roomId) {
        return toRoomDto(socialRoomService.getRoom(roomId));
    }

    @Override
    public void enterRoom(LoginUser loginUser, Long roomId) {
        socialRoomService.enterRoom(loginUser, roomId);
    }

    @Override
    public void assertUserInRoom(Long userId, Long roomId) {
        socialRoomService.assertUserInRoom(userId, roomId);
    }

    @Override
    public boolean isUserInRoom(Long userId, Long roomId) {
        return socialRoomService.isUserInRoom(userId, roomId);
    }

    @Override
    public long getOnlineCount(Long roomId) {
        return socialRoomService.getOnlineCount(roomId);
    }

    @Override
    public long nextRoomVersion(Long roomId) {
        return socialRoomService.nextRoomVersion(roomId);
    }

    @Override
    public List<SocialRoomMemberDTO> listRoomMemberViews(Long roomId) {
        return socialRoomService.listRoomMemberViews(roomId).stream()
                .map(this::toMemberDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SocialRoomSeatDTO> listRoomSeats(Long roomId) {
        return socialSeatService.listRoomSeats(roomId).stream()
                .map(this::toSeatDto)
                .collect(Collectors.toList());
    }

    @Override
    public SocialSpaceTemplateDTO getSpaceTemplate(Long spaceTemplateId) {
        return toSpaceTemplateDto(spaceTemplateId == null ? null : socialSpaceTemplateMapper.selectById(spaceTemplateId));
    }

    @Override
    public List<SocialSpaceTemplateDTO> listSpaceTemplates(Iterable<Long> ids) {
        if (ids == null) {
            return Collections.emptyList();
        }
        return socialSpaceTemplateMapper.selectList(SocialSpaceTemplateDO::getId, ids).stream()
                .map(this::toSpaceTemplateDto)
                .collect(Collectors.toList());
    }

    @Override
    public void pushSnapshot(Long userId, Object snapshot) {
        socialRoomEventService.pushSnapshot(userId, snapshot);
    }

    @Override
    public void broadcastMemberJoined(Long roomId, Long userId, String nickname, String role) {
        socialRoomEventService.broadcastMemberJoined(roomId, userId, nickname, role);
    }

    private SocialRoomDTO toRoomDto(SocialRoomDO room) {
        if (room == null) {
            return null;
        }
        SocialRoomDTO dto = new SocialRoomDTO();
        dto.setId(room.getId());
        dto.setRoomName(room.getRoomName());
        dto.setCoverUrl(room.getCoverUrl());
        dto.setOwnerUserId(room.getOwnerUserId());
        dto.setHostUserId(room.getHostUserId());
        dto.setRoomTemplateId(room.getRoomTemplateId());
        dto.setSpaceTemplateId(room.getSpaceTemplateId());
        dto.setStatus(room.getStatus());
        dto.setRecommendWeight(room.getRecommendWeight());
        return dto;
    }

    private SocialRoomMemberDTO toMemberDto(SocialRoomService.RoomMemberView memberView) {
        SocialRoomMemberDTO dto = new SocialRoomMemberDTO();
        dto.setUserId(memberView.getUserId());
        dto.setJoinedAt(memberView.getJoinedAt());
        return dto;
    }

    private SocialRoomSeatDTO toSeatDto(SocialSeatService.SeatChangeResult seat) {
        SocialRoomSeatDTO dto = new SocialRoomSeatDTO();
        dto.setChangeType(seat.getChangeType());
        dto.setRoomId(seat.getRoomId());
        dto.setSeatNo(seat.getSeatNo());
        dto.setSeatType(seat.getSeatType());
        dto.setStatus(seat.getStatus());
        dto.setUserId(seat.getUserId());
        dto.setMuted(seat.getMuted());
        dto.setActorUserId(seat.getActorUserId());
        dto.setUpdatedAt(seat.getUpdatedAt());
        return dto;
    }

    private SocialSpaceTemplateDTO toSpaceTemplateDto(SocialSpaceTemplateDO template) {
        if (template == null) {
            return null;
        }
        SocialSpaceTemplateDTO dto = new SocialSpaceTemplateDTO();
        dto.setId(template.getId());
        dto.setName(template.getName());
        dto.setResourceId(template.getResourceId());
        dto.setResourceVersion(template.getResourceVersion());
        dto.setSeatLayoutJson(template.getSeatLayoutJson());
        dto.setCameraConfigJson(template.getCameraConfigJson());
        dto.setStatus(template.getStatus());
        return dto;
    }
}
