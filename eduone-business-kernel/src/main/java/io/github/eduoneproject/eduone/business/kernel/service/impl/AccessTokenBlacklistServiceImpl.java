package io.github.eduoneproject.eduone.business.kernel.service.impl;

import io.github.eduoneproject.eduone.business.common.config.ExpirationConfig;
import io.github.eduoneproject.eduone.business.common.support.RedisCache;
import io.github.eduoneproject.eduone.business.kernel.service.AccessTokenBlacklistService;
import io.github.eduoneproject.eduone.business.kernel.service.model.AccessTokenJwtPayload;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.OffsetDateTime;

/**
 * 访问令牌黑名单服务实现
 *
 * @author summerain0
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class AccessTokenBlacklistServiceImpl implements AccessTokenBlacklistService {
    /**
     * 访问令牌黑名单缓存键前缀
     */
    private static final String TOKEN_KEY_PREFIX = "auth:token:blacklist:token:";

    /**
     * 会话黑名单缓存键前缀
     */
    private static final String SESSION_KEY_PREFIX = "auth:token:blacklist:session:";

    private final RedisCache redisCache;
    private final ExpirationConfig expirationConfig;

    @Override
    public void blacklistToken(AccessTokenJwtPayload payload) {
        if (payload == null || StringUtils.isBlank(payload.getTokenId()) || payload.getExpirationTime() == null) {
            return;
        }
        // 黑名单只需保留到令牌自然过期，避免 Redis 中产生无效数据
        Duration duration = Duration.between(OffsetDateTime.now(), payload.getExpirationTime());
        if (duration.isNegative() || duration.getSeconds() <= 0) {
            return;
        }
        redisCache.setCacheObject(getTokenKey(payload.getTokenId()), "1", duration);
    }

    @Override
    public void blacklistSession(String sessionId) {
        if (StringUtils.isBlank(sessionId)) {
            return;
        }
        Duration duration = expirationConfig.getAccessToken();
        if (duration == null || duration.isNegative() || duration.getSeconds() <= 0) {
            return;
        }
        // 会话过期后不会再签发新的访问令牌，缓存保留一个访问令牌过期时间即可覆盖该会话下的所有访问令牌
        redisCache.setCacheObject(getSessionKey(sessionId), "1", duration);
    }

    @Override
    public boolean isBlacklisted(AccessTokenJwtPayload payload) {
        if (payload == null) {
            return false;
        }
        if (StringUtils.isNotBlank(payload.getTokenId()) && redisCache.existsKey(getTokenKey(payload.getTokenId()))) {
            return true;
        }
        return StringUtils.isNotBlank(payload.getSessionId()) && redisCache.existsKey(getSessionKey(payload.getSessionId()));
    }

    /**
     * 获取访问令牌黑名单缓存键
     *
     * @param tokenId 令牌ID
     * @return 缓存键
     */
    private String getTokenKey(String tokenId) {
        return TOKEN_KEY_PREFIX + tokenId;
    }

    /**
     * 获取会话黑名单缓存键
     *
     * @param sessionId 会话ID
     * @return 缓存键
     */
    private String getSessionKey(String sessionId) {
        return SESSION_KEY_PREFIX + sessionId;
    }
}
