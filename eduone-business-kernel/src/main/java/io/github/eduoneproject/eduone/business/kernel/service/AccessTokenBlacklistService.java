package io.github.eduoneproject.eduone.business.kernel.service;

import io.github.eduoneproject.eduone.business.kernel.service.model.AccessTokenJwtPayload;

/**
 * 访问令牌黑名单服务
 *
 * @author summerain0
 */
public interface AccessTokenBlacklistService {
    /**
     * 将访问令牌加入黑名单
     *
     * @param payload 访问令牌载体
     */
    void blacklistToken(AccessTokenJwtPayload payload);

    /**
     * 将会话下的所有访问令牌加入黑名单
     *
     * @param sessionId 会话ID
     */
    void blacklistSession(String sessionId);

    /**
     * 判断访问令牌是否已被加入黑名单
     *
     * @param payload 访问令牌载体
     * @return 是否在黑名单中
     */
    boolean isBlacklisted(AccessTokenJwtPayload payload);
}
