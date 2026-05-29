package cn.iocoder.yudao.module.social.websocket;

import cn.iocoder.yudao.framework.websocket.core.listener.WebSocketMessageListener;
import cn.iocoder.yudao.module.social.message.SocialRoomUnsubscribeMessage;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

@Component
public class SocialRoomUnsubscribeListener implements WebSocketMessageListener<SocialRoomUnsubscribeMessage> {

    @Override
    public void onMessage(WebSocketSession session, SocialRoomUnsubscribeMessage message) {
        session.getAttributes().remove("social_room_id");
        session.getAttributes().remove("social_user_id");
    }

    @Override
    public String getType() {
        return "social_room_unsubscribe";
    }
}
