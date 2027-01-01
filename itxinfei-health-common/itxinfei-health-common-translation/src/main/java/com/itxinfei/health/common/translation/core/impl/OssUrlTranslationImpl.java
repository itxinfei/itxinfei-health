package com.itxinfei.health.common.translation.core.impl;

import com.itxinfei.health.common.core.service.OssService;
import com.itxinfei.health.common.translation.annotation.TranslationType;
import com.itxinfei.health.common.translation.constant.TransConstant;
import com.itxinfei.health.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

/**
 * OSS翻译实现
 *
 * @author itxinfei（心飞为你飞）
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.OSS_ID_TO_URL)
public class OssUrlTranslationImpl implements TranslationInterface<String> {

    private final OssService ossService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String ids) {
            return ossService.selectUrlByIds(ids);
        } else if (key instanceof Long id) {
            return ossService.selectUrlByIds(id.toString());
        }
        return null;
    }
}
