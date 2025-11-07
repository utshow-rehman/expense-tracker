package com.expensetracker.expense_tracker.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

/**
 * CORS (Cross-Origin Resource Sharing) Configuration
 * 
 * This configuration allows the backend API to be accessed from web browsers
 * running on different origins (domains/ports).
 * 
 * Industry Best Practices:
 * - Origins are configurable via application.properties
 * - Explicit allowed methods, headers, and exposed headers
 * - Credentials support for authenticated requests
 * - Preflight cache optimization (maxAge)
 */
@Configuration
public class CorsConfig {

    @Value("${cors.allowed-origins}")
    private String[] allowedOrigins;

    @Value("${cors.allowed-methods:GET,POST,PUT,DELETE,PATCH,OPTIONS}")
    private String[] allowedMethods;

    @Value("${cors.allowed-headers:*}")
    private String[] allowedHeaders;

    @Value("${cors.exposed-headers:Authorization,Content-Type}")
    private String[] exposedHeaders;

    @Value("${cors.allow-credentials:true}")
    private boolean allowCredentials;

    @Value("${cors.max-age:3600}")
    private long maxAge;

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();

        // Allow credentials (cookies, authorization headers)
        config.setAllowCredentials(allowCredentials);

        // Allowed origins (frontend URLs)
        config.setAllowedOrigins(Arrays.asList(allowedOrigins));

        // Allowed HTTP methods
        config.setAllowedMethods(Arrays.asList(allowedMethods));

        // Allowed request headers
        if (allowedHeaders.length == 1 && "*".equals(allowedHeaders[0])) {
            config.addAllowedHeader("*");
        } else {
            config.setAllowedHeaders(Arrays.asList(allowedHeaders));
        }

        // Exposed response headers (headers that browser can access)
        config.setExposedHeaders(Arrays.asList(exposedHeaders));

        // How long the response from a pre-flight request can be cached (in seconds)
        config.setMaxAge(maxAge);

        // Apply CORS configuration to all endpoints
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}

