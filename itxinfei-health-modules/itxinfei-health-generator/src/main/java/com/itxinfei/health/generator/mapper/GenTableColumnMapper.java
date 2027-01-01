package com.itxinfei.health.generator.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.itxinfei.health.common.mybatis.core.mapper.BaseMapperPlus;
import com.itxinfei.health.generator.domain.GenTableColumn;

/**
 * 业务字段 数据层
 *
 * @author itxinfei（心飞为你飞）
 */
@InterceptorIgnore(dataPermission = "true", tenantLine = "true")
public interface GenTableColumnMapper extends BaseMapperPlus<GenTableColumn, GenTableColumn> {

}
