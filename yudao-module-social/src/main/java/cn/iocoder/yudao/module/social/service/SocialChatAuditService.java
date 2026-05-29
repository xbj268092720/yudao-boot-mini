package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialChatAuditDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialChatAuditMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class SocialChatAuditService {

    @Resource
    private SocialChatAuditMapper chatAuditMapper;

    public void createPending(Long messageId, Long roomId, Long senderUserId, String content) {
        SocialChatAuditDO audit = new SocialChatAuditDO();
        audit.setMessageId(messageId);
        audit.setRoomId(roomId);
        audit.setSenderUserId(senderUserId);
        audit.setContent(content);
        audit.setAuditStatus("PENDING");
        chatAuditMapper.insert(audit);
    }

    public PageResult<SocialChatAuditDO> page(Integer pageNo, Integer pageSize, Long roomId, String auditStatus) {
        List<SocialChatAuditDO> all = chatAuditMapper.selectList();
        List<SocialChatAuditDO> filtered = all.stream()
                .filter(item -> roomId == null || Objects.equals(item.getRoomId(), roomId))
                .filter(item -> auditStatus == null || auditStatus.trim().isEmpty() || Objects.equals(item.getAuditStatus(), auditStatus.trim()))
                .collect(Collectors.toList());
        return paginate(filtered, pageNo, pageSize);
    }

    public void approve(Long id) {
        SocialChatAuditDO audit = chatAuditMapper.selectById(id);
        if (audit == null) {
            return;
        }
        audit.setAuditStatus("APPROVED");
        audit.setRejectReason(null);
        chatAuditMapper.updateById(audit);
    }

    public void reject(Long id, String reason) {
        SocialChatAuditDO audit = chatAuditMapper.selectById(id);
        if (audit == null) {
            return;
        }
        audit.setAuditStatus("REJECTED");
        audit.setRejectReason(reason);
        chatAuditMapper.updateById(audit);
    }

    private <T> PageResult<T> paginate(List<T> all, Integer pageNo, Integer pageSize) {
        if (all == null || all.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        int safePageNo = pageNo == null || pageNo < 1 ? 1 : pageNo;
        int safePageSize = pageSize == null || pageSize < 1 ? 10 : pageSize;
        int start = (safePageNo - 1) * safePageSize;
        if (start >= all.size()) {
            return new PageResult<>(Collections.emptyList(), (long) all.size());
        }
        int end = Math.min(start + safePageSize, all.size());
        return new PageResult<>(all.subList(start, end), (long) all.size());
    }
}

