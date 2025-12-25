package com.github.gguangnian.retry.core;

/**
 * 定义用于向任意对象附加元数据和从任意对象访问元数据的通用接口
 */
public interface AttributeAccessor {

    /**
     * 将 {@code name} 定义的属性设置为提供的 {@code value}。
     * <p>如果{@code value}为{@code null}，则属性为 {@link #removeAttribute removed}。</p>
     * <p>应注意防止与其他内容重叠</p>
     *
     * @param name  唯一属性键
     * @param value 要附加的属性值
     */
    void setAttribute(String name, Object value);

    /**
     * 获取由{@code name}标识的属性的值。
     * <p>如果属性不存在，则返回 {@code null}。</p>
     *
     * @param name 唯一属性键
     * @return 属性的当前值（如果有）
     */
    Object getAttribute(String name);

    /**
     * 删除由{@code name}标识的属性并返回其值。
     * <p>如果没有找到{@code name}下的属性，则返回{@code null}。</p>
     *
     * @param name 唯一属性键
     * @return 属性的最后一个值（如果有）
     */
    Object removeAttribute(String name);

    /**
     * 如果 {@code name} 标识的属性存在，则返回 {@code true}。
     * <p>否则返回{@code false}。</p>
     *
     * @param name 唯一属性键
     */
    boolean hasAttribute(String name);
}
