package cn.iocoder.yudao.module.social.room.api;

import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomDTO;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomMemberDTO;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomSeatDTO;
import cn.iocoder.yudao.module.social.room.api.dto.SocialSpaceTemplateDTO;

import java.util.List;

public interface SocialRoomFacade {

    List<SocialRoomDTO> listOnlineRooms();

    SocialRoomDTO getRoom(Long roomId);

    void enterRoom(LoginUser loginUser, Long roomId);

    void assertUserInRoom(Long userId, Long roomId);

    boolean isUserInRoom(Long userId, Long roomId);

    long getOnlineCount(Long roomId);

    long nextRoomVersion(Long roomId);

    List<SocialRoomMemberDTO> listRoomMemberViews(Long roomId);

    List<SocialRoomSeatDTO> listRoomSeats(Long roomId);

    SocialSpaceTemplateDTO getSpaceTemplate(Long spaceTemplateId);

    List<SocialSpaceTemplateDTO> listSpaceTemplates(Iterable<Long> ids);

    void pushSnapshot(Long userId, Object snapshot);

    void broadcastMemberJoined(Long roomId, Long userId, String nickname, String role);
}
