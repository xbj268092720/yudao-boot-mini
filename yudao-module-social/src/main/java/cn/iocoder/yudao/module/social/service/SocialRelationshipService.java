package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialRelationshipDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialRelationshipMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class SocialRelationshipService {

    @Resource
    private SocialRelationshipMapper relationshipMapper;

    @Transactional(rollbackFor = Exception.class)
    public SocialRelationshipDO follow(Long userId, Long targetUserId) {
        SocialRelationshipDO relation = getOrCreate(userId, targetUserId);
        relation.setFollowed(1);
        relationshipMapper.updateById(relation);
        return relation;
    }

    @Transactional(rollbackFor = Exception.class)
    public SocialRelationshipDO unfollow(Long userId, Long targetUserId) {
        SocialRelationshipDO relation = getOrCreate(userId, targetUserId);
        relation.setFollowed(0);
        relationshipMapper.updateById(relation);
        return relation;
    }

    @Transactional(rollbackFor = Exception.class)
    public void addIntimacy(Long userId, Long targetUserId, Long scoreDelta) {
        if (targetUserId == null || scoreDelta == null || scoreDelta <= 0) {
            return;
        }
        SocialRelationshipDO relation = getOrCreate(userId, targetUserId);
        Long current = relation.getIntimacyScore() == null ? 0L : relation.getIntimacyScore();
        relation.setIntimacyScore(current + scoreDelta);
        relationshipMapper.updateById(relation);
    }

    @Transactional(rollbackFor = Exception.class)
    public SocialRelationshipDO setGuard(Long userId, Long targetUserId, String status) {
        SocialRelationshipDO relation = getOrCreate(userId, targetUserId);
        relation.setGuardStatus(status == null ? "NONE" : status);
        relationshipMapper.updateById(relation);
        return relation;
    }

    @Transactional(rollbackFor = Exception.class)
    public SocialRelationshipDO setCp(Long userId, Long targetUserId, String status) {
        SocialRelationshipDO relation = getOrCreate(userId, targetUserId);
        relation.setCpStatus(status == null ? "NONE" : status);
        relationshipMapper.updateById(relation);
        return relation;
    }

    public List<SocialRelationshipDO> listByUserId(Long userId) {
        return relationshipMapper.selectByUserId(userId);
    }

    private SocialRelationshipDO getOrCreate(Long userId, Long targetUserId) {
        SocialRelationshipDO relation = relationshipMapper.selectByPair(userId, targetUserId);
        if (relation != null) {
            return relation;
        }
        SocialRelationshipDO created = new SocialRelationshipDO();
        created.setUserId(userId);
        created.setTargetUserId(targetUserId);
        created.setFollowed(0);
        created.setIntimacyScore(0L);
        created.setGuardStatus("NONE");
        created.setCpStatus("NONE");
        relationshipMapper.insert(created);
        return created;
    }
}
