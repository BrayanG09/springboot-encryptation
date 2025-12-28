package hn.springboot.encryption.server.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

import hn.springboot.encryption.server.filters.DecryptionFilter;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<DecryptionFilter> decryption(
            DecryptionFilter filter) {

        FilterRegistrationBean<DecryptionFilter> reg = new FilterRegistrationBean<>();
        reg.setFilter(filter);
        reg.addUrlPatterns("/secure/*");
        reg.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return reg;
    }
}
