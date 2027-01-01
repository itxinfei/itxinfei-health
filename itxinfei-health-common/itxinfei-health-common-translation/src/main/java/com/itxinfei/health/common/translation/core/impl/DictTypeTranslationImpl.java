package com.itxinfei.health.common.translation.core.impl;

import com.itxinfei.health.common.core.service.DictService;
import com.itxinfei.health.common.core.utils.StringUtils;
import com.itxinfei.health.common.translation.annotation.TranslationType;
import com.itxinfei.health.common.translation.constant.TransConstant;
import com.itxinfei.health.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

/**
 * 字典翻译实现
 *
 * @author itxinfei（心飞为你飞）
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.DICT_TYPE_TO_LABEL)
public class DictTypeTranslationImpl implements TranslationInterface<String> {

    private final DictService dictService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String dictValue && StringUtils.isNotBlank(other)) {
            return dictService.getDictLabel(other, dictValue);
        }
        return null;
    }
}
