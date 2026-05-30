package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallOrderDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialPaymentOrderDO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SocialReportService {

    @Resource
    private SocialPaymentMockService paymentMockService;
    @Resource
    private SocialMallOrderService mallOrderService;

    public Map<String, Object> summary() {
        List<SocialPaymentOrderDO> payments = paymentMockService.listRecent(500);
        List<SocialMallOrderDO> mallOrders = mallOrderService.listRecent(500);
        long successPayCount = payments.stream().filter(o -> "SUCCESS".equals(o.getStatus())).count();
        long successPayAmount = payments.stream().filter(o -> "SUCCESS".equals(o.getStatus())).mapToLong(o -> o.getAmount() == null ? 0L : o.getAmount()).sum();
        long mallAmount = mallOrders.stream().filter(o -> "SUCCESS".equals(o.getStatus())).mapToLong(o -> o.getAmount() == null ? 0L : o.getAmount()).sum();
        Map<String, Object> data = new HashMap<>();
        data.put("paySuccessCount", successPayCount);
        data.put("paySuccessAmount", successPayAmount);
        data.put("mallOrderCount", mallOrders.size());
        data.put("mallSuccessAmount", mallAmount);
        data.put("arppu", successPayCount == 0 ? 0 : (double) successPayAmount / successPayCount);
        return data;
    }
}
