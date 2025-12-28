package hn.springboot.encryption.client.crypto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import hn.springboot.encryption.client.utils.KeyUtils;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

@Component
public class KeyProvider {

    private final RSAPrivateKey signingPrivateKey;
    private final RSAPublicKey encryptionPublicKey;

    public KeyProvider(
            @Value("${crypto.signing.private-key-path}") String signingPrivateKeyPath,
            @Value("${crypto.encryption.public-key-path}") String encryptionPublicKeyPath
    ) throws Exception {

        this.signingPrivateKey =
                KeyUtils.loadPrivateKey(signingPrivateKeyPath);

        this.encryptionPublicKey =
                KeyUtils.loadPublicKey(encryptionPublicKeyPath);
    }

    public RSAPrivateKey getSigningPrivateKey() {
        return signingPrivateKey;
    }

    public RSAPublicKey getEncryptionPublicKey() {
        return encryptionPublicKey;
    }
}

