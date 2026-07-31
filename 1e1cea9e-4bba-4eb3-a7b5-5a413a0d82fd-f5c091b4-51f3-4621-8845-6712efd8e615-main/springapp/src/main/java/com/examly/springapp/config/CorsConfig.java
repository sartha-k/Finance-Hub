package com.examly.springapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.addAllowedOriginPattern("*");// all origins allowed for now
        configuration.addAllowedHeader("*");//all headers are allowed
        configuration.addAllowedMethod("*");//this means all methods like put,post,get etc are allowed
        configuration.setAllowCredentials(true);// this means allowes sending cookies,session id and jwt tokens

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);// this means all routes have these rules 

        return new CorsFilter(source);
    }
}

