package io.github.eduoneproject.eduone.common.domain.scope;

import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;

/**
 * 可见数据范围
 *
 * @param type    可见数据范围类型
 * @param ownerId 所有者ID
 * @author summerain0
 */
public record ResourceScope(Type type, String ownerId) implements Serializable {
    public static final ResourceScope ALL = new ResourceScope(Type.ALL, null);
    public static final ResourceScope NONE = new ResourceScope(Type.NONE, null);

    /**
     * 构建全量可见范围
     *
     * @return 可见数据范围
     */
    public static ResourceScope all() {
        return ALL;
    }

    /**
     * 构建无可见数据范围
     *
     * @return 可见数据范围
     */
    public static ResourceScope none() {
        return NONE;
    }

    /**
     * 构建仅本人可见范围
     *
     * @param ownerId 所有者ID
     * @return 可见数据范围
     */
    public static ResourceScope self(String ownerId) {
        return new ResourceScope(Type.SELF, Objects.requireNonNull(ownerId, "范围主体不能为空"));
    }

    /**
     * 是否全量可见
     *
     * @return 是否全量可见
     */
    public boolean isAll() {
        return type == Type.ALL;
    }

    /**
     * 是否仅本人可见
     *
     * @return 是否仅本人可见
     */
    public boolean isSelf() {
        return type == Type.SELF;
    }

    /**
     * 是否无任何可见数据
     *
     * @return 是否无任何可见数据
     */
    public boolean isNone() {
        return type == Type.NONE;
    }

    /**
     * 可见数据范围类型
     */
    public enum Type {
        /**
         * 全量可见
         */
        ALL,

        /**
         * 仅本人可见
         */
        SELF,

        /**
         * 无任何可见数据
         */
        NONE;

        /**
         * 解析数据库中的范围值，无法识别时返回 null，由调用方决定拒绝策略
         */
        public static Type parse(String raw) {
            if (StringUtils.isBlank(raw)) {
                return null;
            }
            String normalized = raw.trim().toUpperCase(Locale.ROOT);
            for (Type type : values()) {
                if (type.name().equals(normalized)) {
                    return type;
                }
            }
            return null;
        }
    }
}
