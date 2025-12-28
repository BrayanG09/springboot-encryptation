package hn.springboot.encryption.server.crypto;

import com.nimbusds.jose.JWEObject;
import com.nimbusds.jose.crypto.RSADecrypter;

import lombok.RequiredArgsConstructor;

import java.security.interfaces.RSAPrivateKey;

@RequiredArgsConstructor
public class JweDecryptService {
    private final RSAPrivateKey privateKey;

    /**
     * Desencripta un mensaje JWE (JSON Web Encryption) utilizando una clave privada RSA.
     * 
     * @param encrypted la cadena JWE encriptada que será desencriptada
     * @return la carga útil (payload) desencriptada como una cadena de texto
     * @throws Exception si ocurre un error durante el análisis o desencriptación del objeto JWE
     * 
     * @see JWEObject
     * @see RSADecrypter
     */
    public String decrypt(String encrypted) throws Exception {
        JWEObject jweObject = JWEObject.parse(encrypted);
        jweObject.decrypt(new RSADecrypter(privateKey));
        return jweObject.getPayload().toString();
    }
}
