package hn.springboot.encryption.client.crypto;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.RSASSASigner;

import lombok.RequiredArgsConstructor;

import java.security.interfaces.RSAPrivateKey;

@RequiredArgsConstructor
public class JwsService {
    private final RSAPrivateKey privateKey;

    /**
     * Firma un payload JSON utilizando el algoritmo RSA con SHA-256 con clave privada del emisor.
     * 
     * Este método crea un objeto JWS (JSON Web Signature) con el payload proporcionado,
     * lo firma usando la clave privada RSA y retorna la serialización del objeto firmado.
     * 
     * @param jsonPayload el contenido JSON a ser firmado. No debe ser nulo.
     * @return una cadena que representa el JWS serializado en formato compacto
     *         (header.payload.signature)
     * @throws Exception si ocurre un error durante el proceso de firma, incluyendo
     *                   errores relacionados con la clave privada o la serialización
     */
    public String sign(String jsonPayload) throws Exception {
        JWSHeader header = new JWSHeader(JWSAlgorithm.RS256);
        JWSObject jwsObject = new JWSObject(header, new Payload(jsonPayload));

        jwsObject.sign(new RSASSASigner(privateKey));
        return jwsObject.serialize();
    }
}

