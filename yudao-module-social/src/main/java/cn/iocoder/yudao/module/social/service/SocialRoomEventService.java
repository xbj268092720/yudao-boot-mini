package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.framework.common.enums.UserTypeEnum;
import cn.iocoder.yudao.framework.websocket.core.session.WebSocketSessionManager;
import cn.iocoder.yudao.module.infra.api.websocket.WebSocketSenderApi;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.socket.WebSocketSession;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;

@Service
public class SocialRoomEventService {

    @Resource
    private WebSocketSenderApi webSocketSenderApi;
    @Resource
    private SocialRoomService roomService;
    @Autowired
    private ObjectProvider<WebSocketSessionManager> webSocketSessionManagerProvider;

    public void pushSnapshot(Long userId, Object payload) {
        webSocketSenderApi.sendObject(UserTypeEnum.MEMBER.getValue(), userId, "social_room_snapshot", payload);
    }

    public void broadcastSeatChange(Long roomId, SocialSeatService.SeatChangeResult seatChangeResult) {
        if (seatChangeResult == null) {
            return;
        }
        long version = roomService.nextRoomVersion(roomId);
        Map<String, Object> seatPayload = new HashMap<>();
        seatPayload.put("seatNo", seatChangeResult.getSeatNo());
        seatPayload.put("seatType", seatChangeResult.getSeatType());
        seatPayload.put("status", seatChangeResult.getStatus());
        seatPayload.put("userId", seatChangeResult.getUserId());
        seatPayload.put("muted", seatChangeResult.getMuted());
        seatPayload.put("updatedAt", seatChangeResult.getUpdatedAt());

        Map<String, Object> payload = new HashMap<>();
        payload.put("roomId", roomId);
        payload.put("version", version);
        payload.put("changeType", seatChangeResult.getChangeType());
        payload.put("seat", seatPayload);
        broadcastToRoomMembers(roomId, "social_seat_changed", payload);
    }

    public void broadcastChat(Long roomId, SocialChatService.ChatSendResult result) {
        long version = roomService.nextRoomVersion(roomId);
        Map<String, Object> messagePayload = new HashMap<>();
        messagePayload.put("messageId", result.getMessageId());
        messagePayload.put("roomId", result.getRoomId());
        messagePayload.put("senderUserId", result.getSenderUserId());
        messagePayload.put("senderNickname", result.getSenderNickname());
        messagePayload.put("messageType", result.getMessageType());
        messagePayload.put("content", result.getContent());
        messagePayload.put("createdAt", result.getCreatedAt());

        Map<String, Object> payload = new HashMap<>();
        payload.put("roomId", roomId);
        payload.put("version", version);
        payload.put("message", messagePayload);
        broadcastToRoomMembers(roomId, "social_chat_message", payload);
    }

    public void broadcastGift(Long roomId, SocialGiftService.GiftSendResult result) {
        long version = roomService.nextRoomVersion(roomId);
        Map<String, Object> giftPayload = new HashMap<>();
        giftPayload.put("eventId", result.getEventId());
        giftPayload.put("roomId", result.getRoomId());
        giftPayload.put("senderUserId", result.getSenderUserId());
        giftPayload.put("senderNickname", result.getSenderNickname());
        giftPayload.put("receiverUserId", result.getReceiverUserId());
        giftPayload.put("receiverNickname", result.getReceiverNickname());
        giftPayload.put("giftCode", result.getGiftCode());
        giftPayload.put("giftName", result.getGiftName());
        giftPayload.put("giftCount", result.getGiftCount());
        giftPayload.put("createdAt", result.getCreatedAt());

        Map<String, Object> payload = new HashMap<>();
        payload.put("roomId", roomId);
        payload.put("version", version);
        payload.put("giftEvent", giftPayload);
        broadcastToRoomMembers(roomId, "social_gift_sent", payload);
        // phase-1 compatibility
        broadcastToRoomMembers(roomId, "social_gift_event", payload);
    }

    public void broadcastMemberLeft(Long roomId, Long userId, String leftReason) {
        long version = roomService.nextRoomVersion(roomId);
        Map<String, Object> payload = new HashMap<>();
        payload.put("roomId", roomId);
        payload.put("version", version);
        payload.put("userId", userId);
        payload.put("leftReason", leftReason);
        payload.put("leftAt", System.currentTimeMillis());
        broadcastToRoomMembers(roomId, "social_member_left", payload);
    }

    public void broadcastMemberJoined(Long roomId, Long userId, String nickname, String role) {
        long version = roomService.nextRoomVersion(roomId);
        Map<String, Object> member = new HashMap<>();
        member.put("userId", userId);
        member.put("nickname", nickname);
        member.put("role", role);
        member.put("onlineStatus", "ONLINE");
        member.put("joinedAt", System.currentTimeMillis());

        Map<String, Object> payload = new HashMap<>();
        payload.put("roomId", roomId);
        payload.put("version", version);
        payload.put("member", member);
        broadcastToRoomMembers(roomId, "social_member_joined", payload);
    }

    public void pushKickOut(Long roomId, Long userId, String reason) {
        long version = roomService.nextRoomVersion(roomId);
        Map<String, Object> payload = new HashMap<>();
        payload.put("roomId", roomId);
        payload.put("version", version);
        payload.put("userId", userId);
        payload.put("reason", reason);
        payload.put("kickedAt", System.currentTimeMillis());
        webSocketSenderApi.sendObject(UserTypeEnum.MEMBER.getValue(), userId, "social_kick_out", payload);
    }

    public void broadcastRoomClosed(Long roomId, String reason, Long operatorUserId) {
        long version = roomService.nextRoomVersion(roomId);
        Map<String, Object> payload = new HashMap<>();
        payload.put("roomId", roomId);
        payload.put("version", version);
        payload.put("reason", reason);
        payload.put("operatorUserId", operatorUserId);
        payload.put("closedAt", System.currentTimeMillis());
        broadcastToRoomMembers(roomId, "social_room_closed", payload);
    }

    private void broadcastToRoomMembers(Long roomId, String messageType, Object payload) {
        WebSocketSessionManager sessionManager = webSocketSessionManagerProvider.getIfAvailable();
        if (sessionManager != null) {
            Collection<WebSocketSession> sessions = sessionManager.getSessionList(UserTypeEnum.MEMBER.getValue());
            for (WebSocketSession session : sessions) {
                Object roomIdAttr = session.getAttributes().get("social_room_id");
                if (!Objects.equals(toLong(roomIdAttr), roomId)) {
                    continue;
                }
                webSocketSenderApi.sendObject(session.getId(), messageType, payload);
            }
            return;
        }
        roomService.getRoomMemberUserIds(roomId).forEach(userId ->
                webSocketSenderApi.sendObject(UserTypeEnum.MEMBER.getValue(), userId, messageType, payload));
    }

    private Long toLong(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        try {
            return Long.valueOf(value.toString());
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
