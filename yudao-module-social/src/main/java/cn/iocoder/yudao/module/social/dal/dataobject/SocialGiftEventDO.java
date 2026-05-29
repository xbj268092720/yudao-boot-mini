package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_gift_event")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialGiftEventDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long roomId;
    private Long senderUserId;
    private String senderNickname;
    private Long receiverUserId;
    private String receiverNickname;
    private String giftCode;
    private String giftName;
    private Integer giftCount;
    private String assetStatus;
}
