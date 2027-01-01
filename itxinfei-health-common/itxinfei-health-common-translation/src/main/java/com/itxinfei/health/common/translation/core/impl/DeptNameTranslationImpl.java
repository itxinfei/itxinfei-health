package com.itxinfei.health.common.translation.core.impl;

import com.itxinfei.health.common.core.service.DeptService;
import com.itxinfei.health.common.translation.annotation.TranslationType;
import com.itxinfei.health.common.translation.constant.TransConstant;
import com.itxinfei.health.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

/**
 * 部门翻译实现
 *
 * @author itxinfei（心飞为你飞）
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.DEPT_ID_TO_NAME)
public class DeptNameTranslationImpl implements TranslationInterface<String> {

    private final DeptService deptService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String ids) {
            return deptService.selectDeptNameByIds(ids);
        } else if (key instanceof Long id) {
            return deptService.selectDeptNameByIds(id.toString());
        }
        return null;
    }
}
