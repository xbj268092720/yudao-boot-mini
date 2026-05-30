package cn.iocoder.yudao.module.social.ops.api;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentCallbackResponse;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentCreateOrderResponse;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentOrderDTO;

public interface SocialPaymentOpsFacade {

    SocialPaymentCreateOrderResponse createOrder(Long userId, String currencyType, Long amount, String idempotencyKey);

    SocialPaymentOrderDTO getUserOrder(Long userId, String orderNo);

    PageResult<SocialPaymentOrderDTO> pageOrders(Integer pageNo, Integer pageSize);

    SocialPaymentCallbackResponse callback(String orderNo, String providerOrderId, String status, String failReason);
}
