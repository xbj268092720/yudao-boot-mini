package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.framework.common.enums.UserTypeEnum;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomMemberRecordDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialRoomMapper;
import cn.iocoder.yudao.module.social.dal.mysql.SocialRoomMemberRecordMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_AUTH_REQUIRED;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_ROOM_NOT_FOUND;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_ROOM_NOT_ONLINE;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_USER_ALREADY_IN_OTHER_ROOM;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_USER_NOT_IN_ROOM;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_USER_TYPE_INVALID;

@Service
public class SocialRoomService {

    private final Map<Long, Long> userRoomMap = new ConcurrentHashMap<>();
    private final Map<Long, Long> userJoinAtMap = new ConcurrentHashMap<>();
    private final Map<Long, AtomicLong> roomVersionMap = new ConcurrentHashMap<>();

    @Resource
    private SocialRoomMapper roomMapper;
    @Resource
    private SocialRoomMemberRecordMapper roomMemberRecordMapper;

    public List<SocialRoomDO> listOnlineRooms() {
        return roomMapper.selectOnlineList();
    }

    public SocialRoomDO getRoom(Long roomId) {
        SocialRoomDO room = roomMapper.selectById(roomId);
        if (room == null) {
            throw exception(SOCIAL_ROOM_NOT_FOUND);
        }
        return room;
    }

    public void enterRoom(LoginUser loginUser, Long roomId) {
        validateLoginUser(loginUser);
        SocialRoomDO room = getRoom(roomId);
        if (!Objects.equals(room.getStatus(), 1)) {
            throw exception(SOCIAL_ROOM_NOT_ONLINE);
        }
        Long userId = loginUser.getId();
        Long current = userRoomMap.get(userId);
        if (current != null && !Objects.equals(current, roomId)) {
            throw exception(SOCIAL_USER_ALREADY_IN_OTHER_ROOM);
        }
        long now = System.currentTimeMillis();
        userRoomMap.put(userId, roomId);
        userJoinAtMap.putIfAbsent(userId, now);
        if (!Objects.equals(current, roomId)) {
            SocialRoomMemberRecordDO record = new SocialRoomMemberRecordDO();
            record.setRoomId(roomId);
            record.setUserId(userId);
            record.setJoinTime(LocalDateTime.now());
            roomMemberRecordMapper.insert(record);
        }
    }

    public void leaveRoom(LoginUser loginUser, Long roomId) {
        validateLoginUser(loginUser);
        forceLeaveUser(roomId, loginUser.getId(), "LEAVE");
    }

    public boolean forceLeaveUser(Long roomId, Long userId, String leaveReason) {
        if (userId == null || roomId == null) {
            return false;
        }
        Long current = userRoomMap.get(userId);
        if (current == null) {
            return false;
        }
        if (!Objects.equals(current, roomId)) {
            throw exception(SOCIAL_USER_NOT_IN_ROOM);
        }
        userRoomMap.remove(userId);
        userJoinAtMap.remove(userId);
        SocialRoomMemberRecordDO record = roomMemberRecordMapper.selectLatestUnclosed(roomId, userId);
        if (record != null) {
            record.setLeaveTime(LocalDateTime.now());
            record.setLeaveReason(leaveReason);
            roomMemberRecordMapper.updateById(record);
        }
        return true;
    }

    public Set<Long> closeRoomAndGetMembers(Long roomId) {
        SocialRoomDO room = getRoom(roomId);
        if (!Objects.equals(room.getStatus(), 0)) {
            room.setStatus(0);
            roomMapper.updateById(room);
        }
        return getRoomMemberUserIds(roomId);
    }

    public void assertUserInRoom(Long userId, Long roomId) {
        if (userId == null) {
            throw exception(SOCIAL_AUTH_REQUIRED);
        }
        if (!isUserInRoom(userId, roomId)) {
            throw exception(SOCIAL_USER_NOT_IN_ROOM);
        }
    }

    public boolean isUserInRoom(Long userId, Long roomId) {
        if (userId == null || roomId == null) {
            return false;
        }
        return Objects.equals(userRoomMap.get(userId), roomId);
    }

    public Long getCurrentRoomId(Long userId) {
        return userId == null ? null : userRoomMap.get(userId);
    }

    public Set<Long> getRoomMemberUserIds(Long roomId) {
        if (roomId == null) {
            return Collections.emptySet();
        }
        return userRoomMap.entrySet().stream()
                .filter(entry -> Objects.equals(entry.getValue(), roomId))
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
    }

    public long getOnlineCount(Long roomId) {
        return getRoomMemberUserIds(roomId).size();
    }

    public long nextRoomVersion(Long roomId) {
        return roomVersionMap.computeIfAbsent(roomId, key -> new AtomicLong(0)).incrementAndGet();
    }

    public List<RoomMemberView> listRoomMemberViews(Long roomId) {
        return getRoomMemberUserIds(roomId).stream()
                .map(userId -> new RoomMemberView(userId, userJoinAtMap.getOrDefault(userId, System.currentTimeMillis())))
                .collect(Collectors.toList());
    }

    private void validateLoginUser(LoginUser loginUser) {
        if (loginUser == null) {
            throw exception(SOCIAL_AUTH_REQUIRED);
        }
        if (!Objects.equals(loginUser.getUserType(), UserTypeEnum.MEMBER.getValue())) {
            throw exception(SOCIAL_USER_TYPE_INVALID);
        }
    }

    @Data
    @AllArgsConstructor
    public static class RoomMemberView {
        private Long userId;
        private Long joinedAt;
    }
}
