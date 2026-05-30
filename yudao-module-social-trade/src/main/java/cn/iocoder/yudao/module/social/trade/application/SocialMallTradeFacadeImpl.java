package cn.iocoder.yudao.module.social.trade.application;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallOrderDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallProductDO;
import cn.iocoder.yudao.module.social.service.SocialMallOrderService;
import cn.iocoder.yudao.module.social.service.SocialMallProductService;
import cn.iocoder.yudao.module.social.trade.api.SocialMallTradeFacade;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallOrderDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallProductDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallProductUpsertRequest;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocialMallTradeFacadeImpl implements SocialMallTradeFacade {

    @Resource
    private SocialMallProductService socialMallProductService;
    @Resource
    private SocialMallOrderService socialMallOrderService;

    @Override
    public PageResult<SocialMallProductDTO> pageProducts(Integer pageNo, Integer pageSize, String productType, Integer status) {
        PageResult<SocialMallProductDO> result = socialMallProductService.page(pageNo, pageSize, productType, status);
        return new PageResult<>(result.getList().stream().map(this::toProductDto).collect(Collectors.toList()), result.getTotal());
    }

    @Override
    public Long createProduct(SocialMallProductUpsertRequest request) {
        SocialMallProductDO data = new SocialMallProductDO();
        data.setProductType(request.getProductType());
        data.setProductCode(request.getProductCode());
        data.setProductName(request.getProductName());
        data.setCurrencyType(request.getCurrencyType());
        data.setPrice(request.getPrice());
        data.setStatus(request.getStatus());
        return socialMallProductService.create(data);
    }

    @Override
    public void updateProduct(SocialMallProductUpsertRequest request) {
        SocialMallProductDO data = new SocialMallProductDO();
        data.setId(request.getId());
        data.setProductType(request.getProductType());
        data.setProductCode(request.getProductCode());
        data.setProductName(request.getProductName());
        data.setCurrencyType(request.getCurrencyType());
        data.setPrice(request.getPrice());
        data.setStatus(request.getStatus());
        socialMallProductService.update(data);
    }

    @Override
    public PageResult<SocialMallOrderDTO> pageOrders(Integer pageNo, Integer pageSize) {
        List<SocialMallOrderDO> all = socialMallOrderService.listRecent(500);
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
        return new PageResult<>(all.subList(start, end).stream().map(this::toOrderDto).collect(Collectors.toList()), (long) all.size());
    }

    private SocialMallProductDTO toProductDto(SocialMallProductDO data) {
        SocialMallProductDTO dto = new SocialMallProductDTO();
        dto.setId(data.getId());
        dto.setProductType(data.getProductType());
        dto.setProductCode(data.getProductCode());
        dto.setProductName(data.getProductName());
        dto.setCurrencyType(data.getCurrencyType());
        dto.setPrice(data.getPrice());
        dto.setStatus(data.getStatus());
        return dto;
    }

    private SocialMallOrderDTO toOrderDto(SocialMallOrderDO data) {
        SocialMallOrderDTO dto = new SocialMallOrderDTO();
        dto.setId(data.getId());
        dto.setOrderNo(data.getOrderNo());
        dto.setUserId(data.getUserId());
        dto.setProductId(data.getProductId());
        dto.setProductCode(data.getProductCode());
        dto.setProductName(data.getProductName());
        dto.setCurrencyType(data.getCurrencyType());
        dto.setAmount(data.getAmount());
        dto.setQuantity(data.getQuantity());
        dto.setStatus(data.getStatus());
        dto.setIdempotencyKey(data.getIdempotencyKey());
        dto.setCreateTime(data.getCreateTime());
        return dto;
    }
}
