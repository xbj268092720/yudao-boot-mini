package cn.iocoder.yudao.module.social.websocket;

import cn.iocoder.yudao.framework.websocket.core.listener.WebSocketMessageListener;
import cn.iocoder.yudao.framework.websocket.core.util.WebSocketFrameworkUtils;
import cn.iocoder.yudao.module.social.message.SocialRoomSubscribeMessage;
import cn.iocoder.yudao.module.social.service.SocialRoomService;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

import javax.annotation.Resource;

@Component
public class SocialRoomSubscribeListener implements WebSocketMessageListener<SocialRoomSubscribeMessage> {

    @Resource
    private SocialRoomService roomService;

    @Override
    public void onMessage(WebSocketSession session, SocialRoomSubscribeMessage message) {
        Long userId = WebSocketFrameworkUtils.getLoginUserId(session);
        Long roomId = message.getRoomId();
        roomService.assertUserInRoom(userId, roomId);
        session.getAttributes().put("social_room_id", message.getRoomId());
        session.getAttributes().put("social_user_id", userId);
    }

    @Override
    public String getType() {
        return "social_room_subscribe";
    }
}
