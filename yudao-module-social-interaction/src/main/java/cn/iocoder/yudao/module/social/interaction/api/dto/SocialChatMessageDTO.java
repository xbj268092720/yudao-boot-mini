package cn.iocoder.yudao.module.social.interaction.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SocialChatMessageDTO {

    private Long messageId;
    private Long roomId;
    private Long senderUserId;
    private String senderNickname;
    private String messageType;
    private String content;
    private String auditStatus;
    private LocalDateTime createdAt;
}
