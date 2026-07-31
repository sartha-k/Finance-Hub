package com.examly.springapp.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {

        return new Cloudinary(
            ObjectUtils.asMap(
                "cloud_name", "duuiibkdx",
                "api_key", "335959323467298",
                "api_secret", "f5U3mdCOYodc3bX_2Q9pqzyTwXs"
            )
        );
    }
}
