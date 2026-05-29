package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_room_template")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialRoomTemplateDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private Integer hostSeatCount;
    private Integer guestSeatCount;
    private Boolean guestClickTake;
    private Long defaultSpaceTemplateId;
    private Integer status;
}
