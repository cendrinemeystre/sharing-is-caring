package com.example.server.config;

import com.example.rest.config.RestControllerConfig;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.util.StreamUtils;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.resource.PathResourceResolver;
import org.springframework.web.servlet.resource.ResourceTransformer;
import org.springframework.web.servlet.resource.TransformedResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
public class SpringMvcConfig extends RestControllerConfig {
    private final ConfigProperties configProperties;

    public SpringMvcConfig(ConfigProperties configProperties) {
        this.configProperties = configProperties;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/ui/", "/ui/**")
                .addResourceLocations("classpath:/example-client/browser/")
                .resourceChain(true)
                .addResolver(getIndexHtmlResolver())
                .addTransformer(getIndexHtmlTransformer());
    }

    private PathResourceResolver getIndexHtmlResolver() {
        return new PathResourceResolver() {
            @Override
            protected Resource getResource(String resourcePath, Resource location) throws IOException {
                Resource resource = super.getResource(resourcePath, location);
                if (resource == null || resource.getFilename() == null || resourceIsIndexHtml(resource)) {
                    return new ClassPathResource("/example-client/browser/index.html");
                }
                return resource;
            }
        };
    }

    private ResourceTransformer getIndexHtmlTransformer() {
        return ((request, resource, transformerChain) -> {
            if (resource instanceof ClassPathResource && resourceIsIndexHtml(resource)) {
                String content = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8)
                        .replace("/example", request.getContextPath());
                return new TransformedResource(resource, content.getBytes(StandardCharsets.UTF_8));
            }
            return transformerChain.transform(request, resource);
        });
    }

    private boolean resourceIsIndexHtml(Resource resource) {
        return resource.getFilename() != null && resource.getFilename().endsWith("index.html");
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addRedirectViewController("/", "/ui/");
        registry.addRedirectViewController("/ui", "/ui/");
    }
}
