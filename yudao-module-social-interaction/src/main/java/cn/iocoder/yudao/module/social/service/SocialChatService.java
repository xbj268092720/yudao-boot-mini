package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialChatMessageDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialChatMessageMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_CHAT_CONTENT_INVALID;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_CHAT_RATE_LIMITED;

@Service
public class SocialChatService {

    @Resource
    private SocialChatMessageMapper chatMessageMapper;
    @Resource
    private SocialRoomService roomService;
    @Resource
    private SocialProfileService profileService;
    @Resource
    private SocialChatAuditService chatAuditService;
    @Resource
    private SocialFeatureToggleService featureToggleService;
    @Resource
    private SocialRateLimitService rateLimitService;

    public ChatSendResult send(Long userId, Long roomId, String content) {
        roomService.assertUserInRoom(userId, roomId);
        if (!rateLimitService.allow("chat:" + userId + ":" + roomId, 1, 1000)) {
            throw exception(SOCIAL_CHAT_RATE_LIMITED);
        }
        if (content == null || content.trim().isEmpty() || content.length() > 500) {
            throw exception(SOCIAL_CHAT_CONTENT_INVALID);
        }
        String senderNickname = profileService.resolveNickname(userId);
        SocialChatMessageDO message = new SocialChatMessageDO();
        message.setRoomId(roomId);
        message.setSenderUserId(userId);
        message.setSenderNickname(senderNickname);
        message.setMessageType("TEXT");
        message.setContent(content.trim());
        message.setAuditStatus(featureToggleService.isChatAuditEnabled() ? "PENDING" : "PASS");
        chatMessageMapper.insert(message);
        if (featureToggleService.isChatAuditEnabled()) {
            chatAuditService.createPending(message.getId(), roomId, userId, message.getContent());
        }
        return new ChatSendResult(
                message.getId(),
                roomId,
                userId,
                senderNickname,
                message.getMessageType(),
                message.getContent(),
                System.currentTimeMillis()
        );
    }

    public List<SocialChatMessageDO> listLatest(Long roomId, int size) {
        if (roomId == null || size <= 0) {
            return Collections.emptyList();
        }
        return chatMessageMapper.selectLatestByRoomId(roomId, size);
    }

    @Data
    @AllArgsConstructor
    public static class ChatSendResult {
        private Long messageId;
        private Long roomId;
        private Long senderUserId;
        private String senderNickname;
        private String messageType;
        private String content;
        private Long createdAt;
    }
}
