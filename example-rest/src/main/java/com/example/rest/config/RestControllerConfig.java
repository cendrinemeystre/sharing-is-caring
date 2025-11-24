package com.example.rest.config;

import com.example.rest.protectedapi.ProtectedApiPath;
import com.example.rest.publicapi.PublicApiPath;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@ComponentScan
public class RestControllerConfig implements WebMvcConfigurer {
    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.addPathPrefix(ProtectedApiPath.PATH_PREFIX,
                (clazz) -> clazz.getPackageName().startsWith(ProtectedApiPath.class.getPackageName()));
        configurer.addPathPrefix(PublicApiPath.PATH_PREFIX,
                (clazz) -> clazz.getPackageName().startsWith(PublicApiPath.class.getPackageName()));
        configurer.getPatternParserOrDefault().setMatchOptionalTrailingSeparator(false);
    }
}
