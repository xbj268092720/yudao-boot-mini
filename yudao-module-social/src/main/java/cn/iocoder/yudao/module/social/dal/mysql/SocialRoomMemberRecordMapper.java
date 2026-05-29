package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomMemberRecordDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SocialRoomMemberRecordMapper extends BaseMapperX<SocialRoomMemberRecordDO> {

    default SocialRoomMemberRecordDO selectLatestUnclosed(Long roomId, Long userId) {
        return selectOne(new LambdaQueryWrapperX<SocialRoomMemberRecordDO>()
                .eq(SocialRoomMemberRecordDO::getRoomId, roomId)
                .eq(SocialRoomMemberRecordDO::getUserId, userId)
                .isNull(SocialRoomMemberRecordDO::getLeaveTime)
                .orderByDesc(SocialRoomMemberRecordDO::getId)
                .last("LIMIT 1"));
    }
}
