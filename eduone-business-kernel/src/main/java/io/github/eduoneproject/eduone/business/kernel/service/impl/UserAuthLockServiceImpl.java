package io.github.eduoneproject.eduone.business.kernel.service.impl;

import io.github.eduoneproject.eduone.business.common.config.AuthLockConfig;
import io.github.eduoneproject.eduone.business.common.support.RedisCache;
import io.github.eduoneproject.eduone.business.kernel.service.UserAuthLockService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 用户认证锁服务实现
 *
 * @author summerain0
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UserAuthLockServiceImpl implements UserAuthLockService {
    /**
     * 认证失败次数缓存键前缀
     */
    private static final String FAIL_COUNT_KEY_PREFIX = "auth:fail:";

    private final RedisCache redisCache;
    private final AuthLockConfig authLockConfig;

    @Override
    public boolean isLocked(String authId) {
        if (StringUtils.isBlank(authId) || authLockConfig.getMaxFailCount() <= 0) {
            return false;
        }
        return redisCache.getCounterObject(getFailCountKey(authId)) >= authLockConfig.getMaxFailCount();
    }

    @Override
    public void recordFailure(String authId) {
        if (StringUtils.isBlank(authId) || authLockConfig.getMaxFailCount() <= 0) {
            return;
        }
        Long failCount = redisCache.incrementCacheObject(getFailCountKey(authId), authLockConfig.getDuration());
        if (failCount != null && failCount >= authLockConfig.getMaxFailCount()) {
            log.warn("用户认证连续失败次数达到上限，认证方式已锁定，authId={}, failCount={}", authId, failCount);
        }
    }

    @Override
    public void reset(String authId) {
        if (StringUtils.isBlank(authId)) {
            return;
        }
        redisCache.deleteCacheObject(getFailCountKey(authId));
    }

    /**
     * 获取认证失败次数缓存键
     *
     * @param authId 认证ID
     * @return 缓存键
     */
    private String getFailCountKey(String authId) {
        return FAIL_COUNT_KEY_PREFIX + authId;
    }
}
