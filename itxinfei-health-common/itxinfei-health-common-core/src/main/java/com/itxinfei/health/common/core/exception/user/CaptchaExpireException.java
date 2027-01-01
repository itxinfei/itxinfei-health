package com.itxinfei.health.common.core.exception.user;

import java.io.Serial;

/**
 * 验证码失效异常类
 *
 * @author itxinfei（心飞为你飞）
 */
public class CaptchaExpireException extends UserException {

    @Serial
    private static final long serialVersionUID = 1L;

    public CaptchaExpireException() {
        super("user.jcaptcha.expire");
    }
}
