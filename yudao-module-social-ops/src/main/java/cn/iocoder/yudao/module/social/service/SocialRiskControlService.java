package cn.iocoder.yudao.module.social.service;

import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SocialRiskControlService {

    private final Set<Long> blacklist = ConcurrentHashMap.newKeySet();

    public boolean allowPayment(Long userId, Long amount) {
        return !blacklist.contains(userId) && amount != null && amount > 0 && amount <= 1_000_000L;
    }

    public void addBlacklist(Long userId) {
        if (userId != null) {
            blacklist.add(userId);
        }
    }

    public void removeBlacklist(Long userId) {
        if (userId != null) {
            blacklist.remove(userId);
        }
    }

    public boolean isBlacklisted(Long userId) {
        return userId != null && blacklist.contains(userId);
    }
}
