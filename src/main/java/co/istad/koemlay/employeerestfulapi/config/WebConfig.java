package co.istad.koemlay.employeerestfulapi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

public class WebConfig implements WebMvcConfigurer {

    @Value("${spring.media.client-url}")
    private String clientUrl;

    @Value("${spring.media.location}")
    private String mediaLocation;
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler(clientUrl + "/**")
                .addResourceLocations("file:" +  mediaLocation);

    }
}
