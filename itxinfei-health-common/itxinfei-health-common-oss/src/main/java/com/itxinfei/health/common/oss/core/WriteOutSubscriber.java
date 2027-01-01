package com.itxinfei.health.common.oss.core;

import java.io.IOException;

/**
 * 写出订阅器
 *
 * @author itxinfei（心飞为你飞）
 */
@FunctionalInterface
public interface WriteOutSubscriber<T> {

    void writeTo(T out) throws IOException;

}
