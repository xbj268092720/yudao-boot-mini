package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialSeatChangeRecordDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialSeatChangeRecordMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Map;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_HOST_SEAT_FORBIDDEN;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_SEAT_OCCUPIED;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_SEAT_NOT_FOUND;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_USER_NOT_ON_SEAT;

@Service
public class SocialSeatService {

    private static final int HOST_SEAT_NO = 0;
    private static final int MIN_SEAT_NO = 0;
    private static final int MAX_SEAT_NO = 8;

    private final Map<Long, UserSeatState> userSeatMap = new ConcurrentHashMap<>();
    private final Map<String, SeatState> seatStateMap = new ConcurrentHashMap<>();

    @Resource
    private SocialRoomService roomService;
    @Resource
    private SocialSeatChangeRecordMapper seatChangeRecordMapper;

    public SeatChangeResult takeSeat(Long userId, Long roomId, Integer seatNo) {
        roomService.assertUserInRoom(userId, roomId);
        validateSeatNo(seatNo);
        if (Objects.equals(seatNo, HOST_SEAT_NO)) {
            SocialRoomDO room = roomService.getRoom(roomId);
            if (!Objects.equals(room.getHostUserId(), userId)) {
                throw exception(SOCIAL_HOST_SEAT_FORBIDDEN);
            }
        }
        UserSeatState current = userSeatMap.get(userId);
        if (current != null && Objects.equals(current.getRoomId(), roomId) && Objects.equals(current.getSeatNo(), seatNo)) {
            SeatState currentState = seatStateMap.get(buildSeatKey(roomId, seatNo));
            long updatedAt = currentState == null ? System.currentTimeMillis() : currentState.getUpdatedAt();
            return SeatChangeResult.occupied("TAKE", roomId, seatNo, userId, current.getMuted(), userId, updatedAt);
        }
        String targetKey = buildSeatKey(roomId, seatNo);
        SeatState occupied = seatStateMap.get(targetKey);
        if (occupied != null && !Objects.equals(occupied.getUserId(), userId)) {
            throw exception(SOCIAL_SEAT_OCCUPIED);
        }

        if (current != null && Objects.equals(current.getRoomId(), roomId)) {
            seatStateMap.remove(buildSeatKey(roomId, current.getSeatNo()));
            insertSeatChangeRecord(roomId, current.getSeatNo(), userId, "LEAVE");
        }

        long updatedAt = System.currentTimeMillis();
        seatStateMap.put(targetKey, new SeatState(userId, false, updatedAt));
        userSeatMap.put(userId, new UserSeatState(roomId, seatNo, false));
        insertSeatChangeRecord(roomId, seatNo, userId, "TAKE");
        return SeatChangeResult.occupied("TAKE", roomId, seatNo, userId, false, userId, updatedAt);
    }

    public SeatChangeResult leaveSeat(Long userId, Long roomId) {
        UserSeatState current = userSeatMap.get(userId);
        if (current == null || !Objects.equals(current.getRoomId(), roomId)) {
            return null;
        }
        seatStateMap.remove(buildSeatKey(roomId, current.getSeatNo()));
        userSeatMap.remove(userId);
        insertSeatChangeRecord(roomId, current.getSeatNo(), userId, "LEAVE");
        return SeatChangeResult.free("LEAVE", roomId, current.getSeatNo(), userId);
    }

    public SeatChangeResult muteSeat(Long userId, Long roomId, Boolean muted) {
        roomService.assertUserInRoom(userId, roomId);
        UserSeatState current = userSeatMap.get(userId);
        if (current == null || !Objects.equals(current.getRoomId(), roomId)) {
            throw exception(SOCIAL_USER_NOT_ON_SEAT);
        }
        boolean targetMuted = Boolean.TRUE.equals(muted);
        current.setMuted(targetMuted);
        long updatedAt = System.currentTimeMillis();
        seatStateMap.put(buildSeatKey(roomId, current.getSeatNo()), new SeatState(userId, targetMuted, updatedAt));
        String changeType = targetMuted ? "MUTE" : "UNMUTE";
        insertSeatChangeRecord(roomId, current.getSeatNo(), userId, changeType);
        return SeatChangeResult.occupied(changeType, roomId, current.getSeatNo(), userId, targetMuted, userId, updatedAt);
    }

    public List<SeatChangeResult> listRoomSeats(Long roomId) {
        List<SeatChangeResult> seats = new ArrayList<>();
        if (roomId == null) {
            return seats;
        }
        for (int seatNo = MIN_SEAT_NO; seatNo <= MAX_SEAT_NO; seatNo++) {
            SeatState state = seatStateMap.get(buildSeatKey(roomId, seatNo));
            if (state == null) {
                seats.add(SeatChangeResult.free("SNAPSHOT", roomId, seatNo, null));
                continue;
            }
            seats.add(SeatChangeResult.occupied("SNAPSHOT", roomId, seatNo,
                    state.getUserId(), state.getMuted(), state.getUserId(), state.getUpdatedAt()));
        }
        return seats;
    }

    private void validateSeatNo(Integer seatNo) {
        if (seatNo == null || seatNo < MIN_SEAT_NO || seatNo > MAX_SEAT_NO) {
            throw exception(SOCIAL_SEAT_NOT_FOUND);
        }
    }

    private String buildSeatKey(Long roomId, Integer seatNo) {
        return roomId + ":" + seatNo;
    }

    private void insertSeatChangeRecord(Long roomId, Integer seatNo, Long userId, String changeType) {
        SocialSeatChangeRecordDO record = new SocialSeatChangeRecordDO();
        record.setRoomId(roomId);
        record.setSeatNo(seatNo);
        record.setUserId(userId);
        record.setChangeType(changeType);
        seatChangeRecordMapper.insert(record);
    }

    @Data
    @AllArgsConstructor
    private static class SeatState {
        private Long userId;
        private Boolean muted;
        private Long updatedAt;
    }

    @Data
    @AllArgsConstructor
    private static class UserSeatState {
        private Long roomId;
        private Integer seatNo;
        private Boolean muted;
    }

    @Data
    @AllArgsConstructor
    public static class SeatChangeResult {
        private String changeType;
        private Long roomId;
        private Integer seatNo;
        private String seatType;
        private String status;
        private Long userId;
        private Boolean muted;
        private Long actorUserId;
        private Long updatedAt;

        public static SeatChangeResult occupied(String changeType, Long roomId, Integer seatNo,
                                                Long userId, Boolean muted, Long actorUserId, Long updatedAt) {
            return new SeatChangeResult(changeType, roomId, seatNo, toSeatType(seatNo), "OCCUPIED",
                    userId, Boolean.TRUE.equals(muted), actorUserId, updatedAt);
        }

        public static SeatChangeResult free(String changeType, Long roomId, Integer seatNo, Long actorUserId) {
            return new SeatChangeResult(changeType, roomId, seatNo, toSeatType(seatNo), "FREE",
                    null, false, actorUserId, System.currentTimeMillis());
        }

        private static String toSeatType(Integer seatNo) {
            return Objects.equals(seatNo, HOST_SEAT_NO) ? "HOST" : "GUEST";
        }
    }
}
