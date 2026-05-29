package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallProductDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialMallProductMapper extends BaseMapperX<SocialMallProductDO> {

    default List<SocialMallProductDO> selectOnline() {
        return selectList(new LambdaQueryWrapperX<SocialMallProductDO>()
                .eq(SocialMallProductDO::getStatus, 1)
                .orderByDesc(SocialMallProductDO::getId));
    }
}
