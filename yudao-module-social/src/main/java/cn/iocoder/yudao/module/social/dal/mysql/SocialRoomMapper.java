package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialRoomMapper extends BaseMapperX<SocialRoomDO> {

    default List<SocialRoomDO> selectOnlineList() {
        return selectList(SocialRoomDO::getStatus, 1);
    }
}
