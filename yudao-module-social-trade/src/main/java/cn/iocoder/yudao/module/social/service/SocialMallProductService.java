package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallProductDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialMallProductMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class SocialMallProductService {

    @Resource
    private SocialMallProductMapper mallProductMapper;

    public List<SocialMallProductDO> listOnline() {
        return mallProductMapper.selectOnline();
    }

    public PageResult<SocialMallProductDO> page(Integer pageNo, Integer pageSize, String productType, Integer status) {
        List<SocialMallProductDO> all = mallProductMapper.selectList();
        List<SocialMallProductDO> filtered = all.stream()
                .filter(item -> productType == null || productType.trim().isEmpty() || productType.equalsIgnoreCase(item.getProductType()))
                .filter(item -> status == null || Objects.equals(item.getStatus(), status))
                .collect(Collectors.toList());
        return paginate(filtered, pageNo, pageSize);
    }

    public Long create(SocialMallProductDO req) {
        mallProductMapper.insert(req);
        return req.getId();
    }

    public void update(SocialMallProductDO req) {
        mallProductMapper.updateById(req);
    }

    public SocialMallProductDO getByCode(String productCode) {
        return mallProductMapper.selectOne(SocialMallProductDO::getProductCode, productCode);
    }

    private <T> PageResult<T> paginate(List<T> all, Integer pageNo, Integer pageSize) {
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
        return new PageResult<>(all.subList(start, end), (long) all.size());
    }
}
