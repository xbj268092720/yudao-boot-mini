package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@TableName("social_user_asset")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialUserAssetDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String assetType;
    private String assetCode;
    private String assetName;
    private Integer quantity;
    private LocalDateTime expireAt;
    private String sourceBizType;
    private String sourceBizId;
}
