package hn.springboot.encryption.server.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import hn.springboot.encryption.server.crypto.JweDecryptService;
import hn.springboot.encryption.server.crypto.JwsVerifyService;
import hn.springboot.encryption.server.crypto.KeyProvider;


@Configuration
public class CryptoConfiguration {

    @Bean
    public JweDecryptService jweDecryptService(KeyProvider keyProvider) {
        return new JweDecryptService(
                keyProvider.getSigningPrivateKey()
        );
    }

    @Bean
    public JwsVerifyService jwsVerifyService(KeyProvider keyProvider) {
        return new JwsVerifyService(
                keyProvider.getEncryptionPublicKey()
        );
    }
}
