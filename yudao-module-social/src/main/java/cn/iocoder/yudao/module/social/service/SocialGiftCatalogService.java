package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialGiftCatalogDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialGiftCatalogMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class SocialGiftCatalogService {

    @Resource
    private SocialGiftCatalogMapper giftCatalogMapper;

    public PageResult<SocialGiftCatalogDO> page(Integer pageNo, Integer pageSize, String name, Integer status) {
        List<SocialGiftCatalogDO> all = giftCatalogMapper.selectList();
        List<SocialGiftCatalogDO> filtered = all.stream()
                .filter(item -> name == null || name.trim().isEmpty() || (item.getName() != null && item.getName().contains(name.trim())))
                .filter(item -> status == null || Objects.equals(item.getStatus(), status))
                .collect(Collectors.toList());
        return paginate(filtered, pageNo, pageSize);
    }

    public List<SocialGiftCatalogDO> listOnline() {
        return giftCatalogMapper.selectList().stream()
                .filter(item -> Objects.equals(item.getStatus(), 1))
                .collect(Collectors.toList());
    }

    public Long create(SocialGiftCatalogDO req) {
        giftCatalogMapper.insert(req);
        return req.getId();
    }

    public void update(SocialGiftCatalogDO req) {
        giftCatalogMapper.updateById(req);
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

