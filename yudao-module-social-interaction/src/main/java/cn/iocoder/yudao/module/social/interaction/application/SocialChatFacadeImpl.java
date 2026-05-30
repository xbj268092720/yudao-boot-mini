package cn.iocoder.yudao.module.social.interaction.application;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialChatMessageDO;
import cn.iocoder.yudao.module.social.interaction.api.SocialChatFacade;
import cn.iocoder.yudao.module.social.interaction.api.dto.SocialChatMessageDTO;
import cn.iocoder.yudao.module.social.service.SocialChatService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocialChatFacadeImpl implements SocialChatFacade {

    @Resource
    private SocialChatService socialChatService;

    @Override
    public List<SocialChatMessageDTO> listLatest(Long roomId, int size) {
        return socialChatService.listLatest(roomId, size).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private SocialChatMessageDTO toDto(SocialChatMessageDO message) {
        SocialChatMessageDTO dto = new SocialChatMessageDTO();
        dto.setMessageId(message.getId());
        dto.setRoomId(message.getRoomId());
        dto.setSenderUserId(message.getSenderUserId());
        dto.setSenderNickname(message.getSenderNickname());
        dto.setMessageType(message.getMessageType());
        dto.setContent(message.getContent());
        dto.setAuditStatus(message.getAuditStatus());
        dto.setCreatedAt(message.getCreateTime());
        return dto;
    }
}
