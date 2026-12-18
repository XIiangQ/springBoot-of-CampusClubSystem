package cn.edu.cdcas.config;

import cn.edu.cdcas.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/api/**", "/activities.html", "/activity-detail.html",
                        "/my-registrations.html", "/admin-*.html")
                .excludePathPatterns("/login.html", "/register.html",
                        "/api/auth/login", "/api/auth/register", "/upload/**", "/default.jpg");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 海报上传目录映射
        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:D:/cdcas-upload/", "classpath:/static/upload/");
    }
}