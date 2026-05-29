package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_chat_audit")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialChatAuditDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long messageId;
    private Long roomId;
    private Long senderUserId;
    private String content;
    private String auditStatus;
    private String rejectReason;
}

