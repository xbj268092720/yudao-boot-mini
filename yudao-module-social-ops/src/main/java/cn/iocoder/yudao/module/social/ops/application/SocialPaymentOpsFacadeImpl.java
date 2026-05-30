package cn.iocoder.yudao.module.social.ops.application;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialPaymentOrderDO;
import cn.iocoder.yudao.module.social.ops.api.SocialPaymentOpsFacade;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentCallbackResponse;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentCreateOrderResponse;
import cn.iocoder.yudao.module.social.ops.api.dto.SocialPaymentOrderDTO;
import cn.iocoder.yudao.module.social.service.SocialPaymentMockService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocialPaymentOpsFacadeImpl implements SocialPaymentOpsFacade {

    @Resource
    private SocialPaymentMockService socialPaymentMockService;

    @Override
    public SocialPaymentCreateOrderResponse createOrder(Long userId, String currencyType, Long amount, String idempotencyKey) {
        SocialPaymentMockService.CreateOrderResult result =
                socialPaymentMockService.createOrder(userId, currencyType, amount, idempotencyKey);
        SocialPaymentCreateOrderResponse response = new SocialPaymentCreateOrderResponse();
        response.setOrderNo(result.getOrderNo());
        response.setStatus(result.getStatus());
        response.setProvider(result.getProvider());
        response.setAmount(result.getAmount());
        response.setCurrencyType(result.getCurrencyType());
        return response;
    }

    @Override
    public SocialPaymentOrderDTO getUserOrder(Long userId, String orderNo) {
        return toDto(socialPaymentMockService.getUserOrder(userId, orderNo));
    }

    @Override
    public PageResult<SocialPaymentOrderDTO> pageOrders(Integer pageNo, Integer pageSize) {
        List<SocialPaymentOrderDO> all = socialPaymentMockService.listRecent(200);
        if (all == null || all.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        int safePageNo = pageNo == null || pageNo < 1 ? 1 : pageNo;
        int safePageSize = pageSize == null || pageSize < 1 ? 10 : pageSize;
        int start = (safePageNo - 1) * safePageSize;
        if (start >= all.size()) {
            return new PageResult<>(Collections.emptyList(), (long) all.size());
        }
        int end = Math.min(start + safePageSize, all.size());
        return new PageResult<>(all.subList(start, end).stream().map(this::toDto).collect(Collectors.toList()), (long) all.size());
    }

    @Override
    public SocialPaymentCallbackResponse callback(String orderNo, String providerOrderId, String status, String failReason) {
        SocialPaymentMockService.CallbackResult result =
                socialPaymentMockService.callback(orderNo, providerOrderId, status, failReason);
        SocialPaymentCallbackResponse response = new SocialPaymentCallbackResponse();
        response.setOrderNo(result.getOrderNo());
        response.setStatus(result.getStatus());
        response.setProviderOrderId(result.getProviderOrderId());
        response.setUpdated(result.isUpdated());
        return response;
    }

    private SocialPaymentOrderDTO toDto(SocialPaymentOrderDO data) {
        SocialPaymentOrderDTO dto = new SocialPaymentOrderDTO();
        dto.setId(data.getId());
        dto.setOrderNo(data.getOrderNo());
        dto.setUserId(data.getUserId());
        dto.setCurrencyType(data.getCurrencyType());
        dto.setAmount(data.getAmount());
        dto.setProvider(data.getProvider());
        dto.setStatus(data.getStatus());
        dto.setIdempotencyKey(data.getIdempotencyKey());
        dto.setProviderOrderId(data.getProviderOrderId());
        dto.setPaidAt(data.getPaidAt());
        dto.setFailReason(data.getFailReason());
        dto.setCreateTime(data.getCreateTime());
        return dto;
    }
}
