package io.github.eduoneproject.eduone.business.kernel.service;

/**
 * 用户认证锁服务
 * <p>认证失败次数属于高频运行态数据，存放在 Redis 中并通过过期时间自动解锁，不进入事件库</p>
 *
 * @author summerain0
 */
public interface UserAuthLockService {
    /**
     * 判断认证方式是否已锁定
     *
     * @param authId 认证ID
     * @return 是否已锁定
     */
    boolean isLocked(String authId);

    /**
     * 记录一次认证失败
     * <p>连续失败次数达到配置的最大失败次数时锁定，锁定时间为配置的锁定时间</p>
     *
     * @param authId 认证ID
     */
    void recordFailure(String authId);

    /**
     * 重置认证方式的连续失败次数并解除锁定
     *
     * @param authId 认证ID
     */
    void reset(String authId);
}
