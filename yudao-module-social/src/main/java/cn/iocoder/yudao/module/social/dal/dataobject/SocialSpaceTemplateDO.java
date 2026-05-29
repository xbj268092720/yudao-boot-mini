package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_space_template")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialSpaceTemplateDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String resourceId;
    private String resourceVersion;
    private String seatLayoutJson;
    private String cameraConfigJson;
    private Integer status;
}
