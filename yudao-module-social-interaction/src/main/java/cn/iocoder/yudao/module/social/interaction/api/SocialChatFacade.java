package cn.iocoder.yudao.module.social.interaction.api;

import cn.iocoder.yudao.module.social.interaction.api.dto.SocialChatMessageDTO;

import java.util.List;

public interface SocialChatFacade {

    List<SocialChatMessageDTO> listLatest(Long roomId, int size);
}
