package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialGiftEventDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialGiftEventMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_GIFT_FEATURE_DISABLED;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_GIFT_RATE_LIMITED;

@Service
public class SocialGiftService {

    @Resource
    private SocialGiftEventMapper giftEventMapper;
    @Resource
    private SocialRoomService roomService;
    @Resource
    private SocialProfileService profileService;
    @Resource
    private SocialFeatureToggleService featureToggleService;
    @Resource
    private SocialRateLimitService rateLimitService;
    @Resource
    private SocialMallProductService mallProductService;
    @Resource
    private SocialMallOrderService mallOrderService;
    @Resource
    private SocialRelationshipService relationshipService;

    public GiftSendResult sendGift(Long userId, Long roomId, Long receiverUserId, String giftCode, String giftName, Integer giftCount) {
        if (!featureToggleService.isGiftEnabled()) {
            throw exception(SOCIAL_GIFT_FEATURE_DISABLED);
        }
        if (!rateLimitService.allow("gift:" + userId + ":" + roomId, 3, 1000)) {
            throw exception(SOCIAL_GIFT_RATE_LIMITED);
        }
        roomService.assertUserInRoom(userId, roomId);
        String senderNickname = profileService.resolveNickname(userId);
        String receiverNickname = receiverUserId == null ? null : profileService.resolveNickname(receiverUserId);
        SocialGiftEventDO event = new SocialGiftEventDO();
        event.setRoomId(roomId);
        event.setSenderUserId(userId);
        event.setSenderNickname(senderNickname);
        event.setReceiverUserId(receiverUserId);
        event.setReceiverNickname(receiverNickname);
        event.setGiftCode(giftCode == null ? "test_flower" : giftCode);
        event.setGiftName(giftName == null ? "测试鲜花" : giftName);
        int finalGiftCount = giftCount == null || giftCount <= 0 ? 1 : giftCount;
        event.setGiftCount(finalGiftCount);
        event.setAssetStatus("MOCK");
        cn.iocoder.yudao.module.social.dal.dataobject.SocialMallProductDO mallProduct = mallProductService.getByCode(event.getGiftCode());
        if (mallProduct != null && Integer.valueOf(1).equals(mallProduct.getStatus())) {
            mallOrderService.createOrder(userId, mallProduct.getProductCode(), finalGiftCount, "GIFT_" + roomId + "_" + userId + "_" + System.nanoTime());
        }
        relationshipService.addIntimacy(userId, receiverUserId, (long) finalGiftCount);
        giftEventMapper.insert(event);
        return new GiftSendResult(
                event.getId(),
                roomId,
                userId,
                senderNickname,
                receiverUserId,
                receiverNickname,
                event.getGiftCode(),
                event.getGiftName(),
                finalGiftCount,
                System.currentTimeMillis()
        );
    }

    @Data
    @AllArgsConstructor
    public static class GiftSendResult {
        private Long eventId;
        private Long roomId;
        private Long senderUserId;
        private String senderNickname;
        private Long receiverUserId;
        private String receiverNickname;
        private String giftCode;
        private String giftName;
        private Integer giftCount;
        private Long createdAt;
    }
}
