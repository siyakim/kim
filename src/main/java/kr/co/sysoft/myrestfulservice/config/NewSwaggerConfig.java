package kr.co.sysoft.myrestfulservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@OpenAPIDefinition(
        info=@Info(title="My RESTful Api 명세서!",
        description = "Spring Boot 로 만드는 My RESTful Api 명세서입니다.",
        version = "v1.0.0")
)

@Configuration
@RequiredArgsConstructor
public class NewSwaggerConfig {
    @Bean
    public GroupedOpenApi customTestOpenAPI() {
        String[] paths = {"/users/**", "/admin/**"};
        return GroupedOpenApi.builder().group("일반사용자와 관리자를 위한 user 도메인에 대한 api").pathsToMatch(paths).build();
    }
}
