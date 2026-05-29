package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserAssetDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialUserAssetMapper extends BaseMapperX<SocialUserAssetDO> {

    default List<SocialUserAssetDO> selectByUserId(Long userId) {
        return selectList(new LambdaQueryWrapperX<SocialUserAssetDO>()
                .eq(SocialUserAssetDO::getUserId, userId)
                .orderByDesc(SocialUserAssetDO::getId));
    }
}
