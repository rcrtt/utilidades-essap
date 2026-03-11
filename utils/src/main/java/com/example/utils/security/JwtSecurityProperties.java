package com.example.utils.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "jwt.security")
public class JwtSecurityProperties {
    private List<PublicRoute> publicRoutes = new ArrayList<>();

    @Data
    public static class PublicRoute {
        private String method;
        private String path;
    }
}
