package com.itxinfei.health.common.social.config;

import me.zhyd.oauth.cache.AuthStateCache;
import com.itxinfei.health.common.social.config.properties.SocialProperties;
import com.itxinfei.health.common.social.utils.AuthRedisStateCache;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * Social 配置属性
 * @author itxinfei（心飞为你飞）
 */
@AutoConfiguration
@EnableConfigurationProperties(SocialProperties.class)
public class SocialAutoConfiguration {

    @Bean
    public AuthStateCache authStateCache() {
        return new AuthRedisStateCache();
    }

}
