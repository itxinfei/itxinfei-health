package com.itxinfei.health.common.oss.exception;

import java.io.Serial;

/**
 * OSS异常类
 *
 * @author itxinfei（心飞为你飞）
 */
public class OssException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public OssException(String msg) {
        super(msg);
    }

}
