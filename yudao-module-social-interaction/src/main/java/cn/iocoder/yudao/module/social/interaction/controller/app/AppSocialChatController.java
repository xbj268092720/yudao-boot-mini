package cn.iocoder.yudao.module.social.interaction.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.service.SocialChatService;
import cn.iocoder.yudao.module.social.service.SocialRoomEventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 聊天")
@RestController
@RequestMapping("/social/chat")
public class AppSocialChatController {

    @Resource
    private SocialChatService chatService;
    @Resource
    private SocialRoomEventService roomEventService;

    @PostMapping("/send")
    @Operation(summary = "发送消息")
    public CommonResult<Long> send(@Valid @RequestBody SendReq req) {
        SocialChatService.ChatSendResult result = chatService.send(SecurityFrameworkUtils.getLoginUserId(), req.roomId, req.content);
        roomEventService.broadcastChat(req.roomId, new SocialRoomEventService.ChatBroadcast(
                result.getMessageId(),
                result.getRoomId(),
                result.getSenderUserId(),
                result.getSenderNickname(),
                result.getMessageType(),
                result.getContent(),
                result.getCreatedAt()));
        return success(result.getMessageId());
    }

    @Data
    public static class SendReq {
        private Long roomId;
        @NotBlank
        private String content;
    }
}
