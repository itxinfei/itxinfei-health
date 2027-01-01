package com.itxinfei.health.health.appointment.service;

import com.itxinfei.health.common.mybatis.core.page.PageQuery;
import com.itxinfei.health.common.mybatis.core.page.TableDataInfo;
import com.itxinfei.health.health.appointment.domain.bo.CriticalHandleBo;
import com.itxinfei.health.health.appointment.domain.bo.CriticalQueryBo;
import com.itxinfei.health.health.appointment.domain.bo.CriticalRegisterBo;
import com.itxinfei.health.health.appointment.domain.vo.CriticalLogVo;

/**
 * 危急值服务（07 §3.2 / §3.2.1 / §5.5）
 *
 * @author itxinfei（心飞为你飞）
 */
public interface IHealthCriticalService {

    TableDataInfo<CriticalLogVo> queryPageList(CriticalQueryBo bo, PageQuery pageQuery);

    void register(Long reportId, CriticalRegisterBo bo);

    void handle(Long id, CriticalHandleBo bo);

}
