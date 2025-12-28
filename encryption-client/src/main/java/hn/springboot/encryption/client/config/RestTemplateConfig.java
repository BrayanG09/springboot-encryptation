package hn.springboot.encryption.client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import hn.springboot.encryption.client.filters.EncryptionInterceptor;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate(EncryptionInterceptor interceptor) {
        RestTemplate rt = new RestTemplate();
        rt.getInterceptors().add(interceptor);
        return rt;
    }
}