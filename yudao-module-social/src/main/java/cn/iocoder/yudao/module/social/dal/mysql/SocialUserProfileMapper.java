package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserProfileDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SocialUserProfileMapper extends BaseMapperX<SocialUserProfileDO> {

    default SocialUserProfileDO selectByDeviceId(String deviceId) {
        return selectOne(SocialUserProfileDO::getDeviceId, deviceId);
    }

    default SocialUserProfileDO selectByUserId(Long userId) {
        return selectOne(SocialUserProfileDO::getUserId, userId);
    }

    default List<SocialUserProfileDO> selectByUserIds(Collection<Long> userIds) {
        return selectList(SocialUserProfileDO::getUserId, userIds);
    }
}
