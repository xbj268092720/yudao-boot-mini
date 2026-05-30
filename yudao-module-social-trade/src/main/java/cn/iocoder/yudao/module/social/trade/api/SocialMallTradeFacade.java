package cn.iocoder.yudao.module.social.trade.api;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallOrderDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallProductDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialMallProductUpsertRequest;

public interface SocialMallTradeFacade {

    PageResult<SocialMallProductDTO> pageProducts(Integer pageNo, Integer pageSize, String productType, Integer status);

    Long createProduct(SocialMallProductUpsertRequest request);

    void updateProduct(SocialMallProductUpsertRequest request);

    PageResult<SocialMallOrderDTO> pageOrders(Integer pageNo, Integer pageSize);
}
