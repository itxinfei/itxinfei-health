package com.itxinfei.health.common.translation.core.impl;

import cn.hutool.core.convert.Convert;
import com.itxinfei.health.common.core.service.UserService;
import com.itxinfei.health.common.translation.annotation.TranslationType;
import com.itxinfei.health.common.translation.constant.TransConstant;
import com.itxinfei.health.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

/**
 * 用户名翻译实现
 *
 * @author itxinfei（心飞为你飞）
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.USER_ID_TO_NAME)
public class UserNameTranslationImpl implements TranslationInterface<String> {

    private final UserService userService;

    @Override
    public String translation(Object key, String other) {
        return userService.selectUserNameById(Convert.toLong(key));
    }
}
