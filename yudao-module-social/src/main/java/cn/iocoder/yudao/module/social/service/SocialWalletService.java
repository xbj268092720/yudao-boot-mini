package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialWalletAccountDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialWalletRecordDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialWalletAccountMapper;
import cn.iocoder.yudao.module.social.dal.mysql.SocialWalletRecordMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_BALANCE_NOT_ENOUGH;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_ORDER_DUPLICATED;

@Service
public class SocialWalletService {

    @Resource
    private SocialWalletAccountMapper walletAccountMapper;
    @Resource
    private SocialWalletRecordMapper walletRecordMapper;

    public SocialWalletAccountDO getOrCreateAccount(Long userId) {
        SocialWalletAccountDO account = walletAccountMapper.selectByUserId(userId);
        if (account != null) {
            return account;
        }
        SocialWalletAccountDO created = new SocialWalletAccountDO();
        created.setUserId(userId);
        created.setCandyBalance(0L);
        created.setDiamondBalance(0L);
        created.setVersion(0L);
        walletAccountMapper.insert(created);
        return created;
    }

    public List<SocialWalletRecordDO> listRecords(Long userId, Integer limit) {
        return walletRecordMapper.selectByUserId(userId, limit);
    }

    @Transactional(rollbackFor = Exception.class)
    public SocialWalletAccountDO credit(Long userId, String currencyType, Long amount,
                                        String bizType, String bizId, String idempotencyKey, String remark) {
        return change(userId, currencyType, amount, bizType, bizId, idempotencyKey, remark);
    }

    @Transactional(rollbackFor = Exception.class)
    public SocialWalletAccountDO debit(Long userId, String currencyType, Long amount,
                                       String bizType, String bizId, String idempotencyKey, String remark) {
        return change(userId, currencyType, -amount, bizType, bizId, idempotencyKey, remark);
    }

    private SocialWalletAccountDO change(Long userId, String currencyType, Long delta,
                                         String bizType, String bizId, String idempotencyKey, String remark) {
        if (idempotencyKey != null && !idempotencyKey.isEmpty()) {
            SocialWalletRecordDO existed = walletRecordMapper.selectByUserIdAndIdempotencyKey(userId, idempotencyKey);
            if (existed != null) {
                return getOrCreateAccount(userId);
            }
        }

        for (int i = 0; i < 3; i++) {
            SocialWalletAccountDO account = getOrCreateAccount(userId);
            Long current = getBalance(account, currencyType);
            Long next = current + delta;
            if (next < 0) {
                throw exception(SOCIAL_BALANCE_NOT_ENOUGH);
            }
            SocialWalletAccountDO updating = new SocialWalletAccountDO();
            updating.setId(account.getId());
            updating.setVersion(account.getVersion() == null ? 1L : account.getVersion() + 1);
            if ("DIAMOND".equalsIgnoreCase(currencyType)) {
                updating.setDiamondBalance(next);
            } else {
                updating.setCandyBalance(next);
            }
            int rows = walletAccountMapper.update(updating, new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SocialWalletAccountDO>()
                    .eq(SocialWalletAccountDO::getId, account.getId())
                    .eq(SocialWalletAccountDO::getVersion, account.getVersion()));
            if (rows == 0) {
                continue;
            }
            SocialWalletRecordDO record = new SocialWalletRecordDO();
            record.setUserId(userId);
            record.setCurrencyType(currencyType);
            record.setRecordType(delta >= 0 ? "CREDIT" : "DEBIT");
            record.setAmount(Math.abs(delta));
            record.setBalanceAfter(next);
            record.setBizType(bizType);
            record.setBizId(bizId);
            record.setIdempotencyKey(idempotencyKey);
            record.setRemark(remark);
            walletRecordMapper.insert(record);
            return walletAccountMapper.selectById(account.getId());
        }
        throw exception(SOCIAL_ORDER_DUPLICATED);
    }

    private static Long getBalance(SocialWalletAccountDO account, String currencyType) {
        if ("DIAMOND".equalsIgnoreCase(currencyType)) {
            return account.getDiamondBalance() == null ? 0L : account.getDiamondBalance();
        }
        return account.getCandyBalance() == null ? 0L : account.getCandyBalance();
    }

    private static void setBalance(SocialWalletAccountDO account, String currencyType, Long next) {
        if ("DIAMOND".equalsIgnoreCase(currencyType)) {
            account.setDiamondBalance(next);
            return;
        }
        account.setCandyBalance(next);
    }
}
