package com.board.neo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 모든 URL
                .allowedOrigins("http://localhost:3000") // 허용할 origin
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}

/**
 *
 * @Configuration
 * public class WebConfig {
 *
 *     @Bean
 *     public WebMvcConfigurer corsConfigurer() {
 *         return new WebMvcConfigurer() {
 *             @Override
 *             public void addCorsMappings(CorsRegistry registry) {
 *                 registry.addMapping("/**")
 *                         .allowedOrigins("http://localhost:3000")
 *                         .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
 *                         .allowedHeaders("*")
 *                         .allowCredentials(true);
 *             }
 *         };
 *     }
 * }
 *
 */