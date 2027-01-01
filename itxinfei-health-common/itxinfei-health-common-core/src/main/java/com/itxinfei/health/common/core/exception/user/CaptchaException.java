package com.itxinfei.health.common.core.exception.user;

import java.io.Serial;

/**
 * 验证码错误异常类
 *
 * @author itxinfei（心飞为你飞）
 */
public class CaptchaException extends UserException {

    @Serial
    private static final long serialVersionUID = 1L;

    public CaptchaException() {
        super("user.jcaptcha.error");
    }
}
