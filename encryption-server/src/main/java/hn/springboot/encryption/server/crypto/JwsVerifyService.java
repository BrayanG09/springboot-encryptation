package hn.springboot.encryption.server.crypto;

import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.crypto.RSASSAVerifier;

import lombok.RequiredArgsConstructor;

import java.security.interfaces.RSAPublicKey;

@RequiredArgsConstructor
public class JwsVerifyService {
    private final RSAPublicKey senderPublicKey;

    /**
     * Verifica la firma de un payload JWS (JSON Web Signature) utilizando la clave pública del remitente.
     *
     * @param signedPayload el payload firmado en formato JWS que será verificado
     * @return el contenido del payload sin firmar como una cadena de texto
     * @throws SecurityException si la firma JWS no es válida
     * @throws Exception si ocurre un error durante el análisis o verificación del JWS
     */
    public String verify(String signedPayload) throws Exception {
        JWSObject jwsObject = JWSObject.parse(signedPayload);

        boolean valid = jwsObject.verify(
                new RSASSAVerifier(senderPublicKey)
        );

        if (!valid) {
            throw new SecurityException("Firma JWS inválida");
        }

        return jwsObject.getPayload().toString();
    }
}

