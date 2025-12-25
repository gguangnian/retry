package com.github.gguangnian.retry.core;

import com.google.common.base.Preconditions;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 支持{@link AttributeAccessor AttributeAccessors}类，提供
 * 所有方法的基本实现。由子类扩展。
 *
 * <p>{@link Serializable} 如果子类和所有属性值都是 {@link Serializable}。
 */
public abstract class AttributeAccessorSupport implements AttributeAccessor, Serializable {

    /**
     * 字符串键和对象值的映射。
     */
    private final Map<String, Object> attributes = new LinkedHashMap<>();

    @Override
    public void setAttribute(String name, Object value) {
        Preconditions.checkNotNull(name, "Name must not be null");
        if (Objects.nonNull(value)) {
            this.attributes.put(name, value);
        } else {
            removeAttribute(name);
        }
    }

    @Override
    public Object getAttribute(String name) {
        Preconditions.checkNotNull(name, "Name must not be null");
        return this.attributes.get(name);
    }

    @Override
    public Object removeAttribute(String name) {
        Preconditions.checkNotNull(name, "Name must not be null");
        return this.attributes.remove(name);
    }

    @Override
    public boolean hasAttribute(String name) {
        Preconditions.checkNotNull(name, "Name must not be null");
        return this.attributes.containsKey(name);
    }

    @Override
    public boolean equals(Object other) {
        return (this == other || (other instanceof AttributeAccessorSupport &&
                this.attributes.equals(((AttributeAccessorSupport) other).attributes)));
    }

    @Override
    public int hashCode() {
        return this.attributes.hashCode();
    }

}
