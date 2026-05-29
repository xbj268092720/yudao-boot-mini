package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_relationship")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialRelationshipDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long targetUserId;
    private Integer followed;
    private Long intimacyScore;
    private String guardStatus;
    private String cpStatus;
}
