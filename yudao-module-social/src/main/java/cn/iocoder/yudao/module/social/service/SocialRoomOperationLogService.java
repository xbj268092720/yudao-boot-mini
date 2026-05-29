package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomOperationLogDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialRoomOperationLogMapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class SocialRoomOperationLogService {

    @Resource
    private SocialRoomOperationLogMapper operationLogMapper;

    public void create(Long roomId, Long operatorUserId, Long targetUserId, String operationType, String reason) {
        SocialRoomOperationLogDO log = new SocialRoomOperationLogDO();
        log.setRoomId(roomId);
        log.setOperatorUserId(operatorUserId);
        log.setTargetUserId(targetUserId);
        log.setOperationType(operationType);
        log.setReason(reason);
        operationLogMapper.insert(log);
    }

    public PageResult<SocialRoomOperationLogDO> page(Integer pageNo, Integer pageSize, Long roomId, String operationType) {
        List<SocialRoomOperationLogDO> all = operationLogMapper.selectList();
        List<SocialRoomOperationLogDO> filtered = all.stream()
                .filter(item -> roomId == null || Objects.equals(item.getRoomId(), roomId))
                .filter(item -> operationType == null || operationType.trim().isEmpty()
                        || Objects.equals(item.getOperationType(), operationType.trim()))
                .collect(Collectors.toList());
        return paginate(filtered, pageNo, pageSize);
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
