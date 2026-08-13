package com.haier.voice.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis配置类
 * Created by lishicheng on 2021/12/27.
 */
@Configuration
@MapperScan("com.haier.voice.mbg.mapper")
public class MyBatisConfig {
}
