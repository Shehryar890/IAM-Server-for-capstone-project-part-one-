package com.example.IAM_SERVER.Logging;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
public class LoggingFilterConfiguration {

    @Bean
    public FilterRegistrationBean<RequestCorrelationFilter>
    requestCorrelationFilterRegistration() {

        FilterRegistrationBean<RequestCorrelationFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new RequestCorrelationFilter());

        registration.addUrlPatterns("/*");

        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);

        registration.setName("requestCorrelationFilter");

        return registration;
    }
}