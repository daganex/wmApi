package com.wm.api.common.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

/** 스웨거 설정 */
@Configuration
@OpenAPIDefinition(info = @Info(title = "Workout Memory API", version = "1"))
public class SwaggerConfig {

}
