package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserAssetDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialUserAssetMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SocialUserAssetService {

    @Resource
    private SocialUserAssetMapper userAssetMapper;

    public List<SocialUserAssetDO> listByUserId(Long userId) {
        return userAssetMapper.selectByUserId(userId);
    }

    public void grant(Long userId, String assetType, String assetCode, String assetName,
                      Integer quantity, LocalDateTime expireAt, String sourceBizType, String sourceBizId) {
        SocialUserAssetDO asset = new SocialUserAssetDO();
        asset.setUserId(userId);
        asset.setAssetType(assetType);
        asset.setAssetCode(assetCode);
        asset.setAssetName(assetName);
        asset.setQuantity(quantity == null || quantity < 1 ? 1 : quantity);
        asset.setExpireAt(expireAt);
        asset.setSourceBizType(sourceBizType);
        asset.setSourceBizId(sourceBizId);
        userAssetMapper.insert(asset);
    }
}
