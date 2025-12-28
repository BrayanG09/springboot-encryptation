package hn.springboot.encryption.client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import hn.springboot.encryption.client.crypto.JweService;
import hn.springboot.encryption.client.crypto.JwsService;
import hn.springboot.encryption.client.crypto.KeyProvider;

@Configuration
public class CryptoConfiguration {

    @Bean
    public JwsService jwsService(KeyProvider keyProvider) {
        return new JwsService(
                keyProvider.getSigningPrivateKey()
        );
    }

    @Bean
    public JweService jweService(KeyProvider keyProvider) {
        return new JweService(
                keyProvider.getEncryptionPublicKey()
        );
    }
}
