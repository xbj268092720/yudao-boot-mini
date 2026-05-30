package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallOrderDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallProductDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialMallOrderMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.UUID;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.*;

@Service
public class SocialMallOrderService {

    @Resource
    private SocialMallOrderMapper mallOrderMapper;
    @Resource
    private SocialMallProductService mallProductService;
    @Resource
    private SocialWalletService walletService;
    @Resource
    private SocialUserAssetService userAssetService;

    @Transactional(rollbackFor = Exception.class)
    public CreateOrderResult createOrder(Long userId, String productCode, Integer quantity, String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.trim().isEmpty()) {
            throw exception(SOCIAL_IDEMPOTENCY_CONFLICT);
        }
        SocialMallOrderDO existing = mallOrderMapper.selectByUserIdAndIdempotencyKey(userId, idempotencyKey);
        if (existing != null) {
            return toResult(existing);
        }
        SocialMallProductDO product = mallProductService.getByCode(productCode);
        if (product == null || !Integer.valueOf(1).equals(product.getStatus())) {
            throw exception(SOCIAL_PAYMENT_ORDER_NOT_FOUND);
        }
        int finalQty = quantity == null || quantity < 1 ? 1 : quantity;
        long totalAmount = product.getPrice() * finalQty;

        SocialMallOrderDO order = new SocialMallOrderDO();
        order.setOrderNo("MALL" + System.currentTimeMillis() + Math.abs(UUID.randomUUID().hashCode() % 10000));
        order.setUserId(userId);
        order.setProductId(product.getId());
        order.setProductCode(product.getProductCode());
        order.setProductName(product.getProductName());
        order.setCurrencyType(product.getCurrencyType() == null ? "DIAMOND" : product.getCurrencyType().toUpperCase());
        order.setAmount(totalAmount);
        order.setQuantity(finalQty);
        order.setStatus("PENDING");
        order.setIdempotencyKey(idempotencyKey);
        mallOrderMapper.insert(order);

        walletService.debit(userId, order.getCurrencyType(), totalAmount,
                "MALL_ORDER", order.getOrderNo(), idempotencyKey, "mall purchase debit");
        userAssetService.grant(userId, product.getProductType(), product.getProductCode(), product.getProductName(),
                finalQty, null, "MALL_ORDER", order.getOrderNo());
        order.setStatus("SUCCESS");
        mallOrderMapper.updateById(order);
        return toResult(order);
    }

    public List<SocialMallOrderDO> listRecent(Integer limit) {
        return mallOrderMapper.selectRecent(limit);
    }

    private static CreateOrderResult toResult(SocialMallOrderDO order) {
        return new CreateOrderResult(order.getOrderNo(), order.getStatus(), order.getCurrencyType(), order.getAmount(), order.getQuantity());
    }

    @Data
    @AllArgsConstructor
    public static class CreateOrderResult {
        private String orderNo;
        private String status;
        private String currencyType;
        private Long amount;
        private Integer quantity;
    }
}
