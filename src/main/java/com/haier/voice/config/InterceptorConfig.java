package com.haier.voice.config;

import com.haier.voice.interceptor.UserInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 拦截器的配置
 * Created by lishicheng on 2024/7/12
 */
@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
    @Bean
    public UserInterceptor userInterceptor() {
        return new UserInterceptor();
    }

    /**
     * 重写addInterceptors()实现拦截器
     * 配置：要拦截的路径以及不拦截的路径
     * @param registry 注册对象
     * @author lishicheng
     * @date 2024/7/12 13:47
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册Interceptor拦截器(Interceptor这个类是我们自己写的拦截器类)
        InterceptorRegistration registration = registry.addInterceptor(userInterceptor());
        // addPathPatterns()方法添加拦截的路径
//        registration.addPathPatterns("/**");
        // excludePathPatterns()方法添加不拦截的路径
    }
}
