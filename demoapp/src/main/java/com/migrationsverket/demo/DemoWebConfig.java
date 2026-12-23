package com.migrationsverket.demo; 

import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DemoWebConfig {

    private static final Logger log = LoggerFactory.getLogger(DemoWebConfig.class);

    @Bean("demoFilter")
    public FilterRegistrationBean<Filter> demoFilter() {
        log.info("==========================================================");
        log.info(">>> [OPEN SOURCE] Skapar och registrerar bönan 'demoFilter'");
        log.info("==========================================================");

        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>();
        
        registration.setFilter((request, response, chain) -> {
            HttpServletRequest httpReq = (HttpServletRequest) request;
            HttpServletResponse httpRes = (HttpServletResponse) response;

            log.info(">>> [OPEN SOURCE FILTER] Fångade inkommande anrop: {} {}", 
                     httpReq.getMethod(), httpReq.getRequestURI());

            httpRes.setHeader("X-Active-Filter", "OpenSource-Default");
            
            chain.doFilter(request, response);
            
            log.info("<<< [OPEN SOURCE FILTER] Släppte igenom svar med status: {}", 
                     httpRes.getStatus());
        });
        
        registration.addUrlPatterns("/api/*");
        return registration;
    }
}
