package com.example.utils.security;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class EnvConfig implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        loadEnvFile(environment, ".env");

        String activeProfile = environment.getProperty("spring.profiles.active");

        if (activeProfile != null && !activeProfile.isEmpty()) {
            loadEnvFile(environment, ".env." + activeProfile);
        }

        validateCriticalProperties(environment);
    }

    private void loadEnvFile(ConfigurableEnvironment environment, String fileName) {
        Dotenv dotenv = Dotenv.configure()
                .directory("./")
                .filename(fileName)
                .ignoreIfMalformed()
                .ignoreIfMissing()
                .load();

        Map<String, Object> dotEnvMap = new HashMap<>();
        for (DotenvEntry entry: dotenv.entries()) {
            dotEnvMap.put(entry.getKey(), entry.getValue());
        }

        if (!dotEnvMap.isEmpty()) {
            environment.getPropertySources()
                    .addFirst(new MapPropertySource("dotenvProperties-" + fileName, dotEnvMap));
        }


    }

    private void validateCriticalProperties(ConfigurableEnvironment env) {
        String dbUrl = env.getProperty("SPRING_DATASOURCE_URL");
        if (dbUrl == null || dbUrl.isEmpty()) {
            log.warn("[Config] SPRING_DATASOURCE_URL no detectada. Verifique sus archivos .env o variables de entorno.");
        }

        if (env.getProperty("JWT_PUBLIC_KEY_PATH") == null) {
            log.error("[Config] JWT_PUBLIC_KEY_PATH es obligatoria para la seguridad.");
        }
    }

}