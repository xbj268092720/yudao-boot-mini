package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_room")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialRoomDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String roomName;
    private String coverUrl;
    private Long ownerUserId;
    private Long hostUserId;
    private Long roomTemplateId;
    private Long spaceTemplateId;
    private Integer status;
    private Integer recommendWeight;

    @TableField(exist = false)
    private Long onlineCount;
    @TableField(exist = false)
    private String ownerNickname;
    @TableField(exist = false)
    private String roomStatus;
    @TableField(exist = false)
    private String spaceResourceId;
}
