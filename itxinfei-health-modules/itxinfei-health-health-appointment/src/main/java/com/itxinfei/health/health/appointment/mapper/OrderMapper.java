package com.itxinfei.health.health.appointment.mapper;

import com.itxinfei.health.common.mybatis.core.mapper.BaseMapperPlus;
import com.itxinfei.health.health.appointment.domain.Order;

/**
 * 预约订单 数据层
 *
 * <p>本切片只用于套餐删除前的引用校验（08 §4.1 错误码 4001）。
 *
 * @author itxinfei（心飞为你飞）
 */
public interface OrderMapper extends BaseMapperPlus<Order, Order> {

}
