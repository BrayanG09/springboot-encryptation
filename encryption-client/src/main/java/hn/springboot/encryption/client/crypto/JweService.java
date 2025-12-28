package hn.springboot.encryption.client.crypto;

import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.JWEObject;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.RSAEncrypter;

import lombok.RequiredArgsConstructor;

import java.security.interfaces.RSAPublicKey;

@RequiredArgsConstructor
public class JweService {
    private final RSAPublicKey receiverPublicKey;

    /**
     * Encripta un payload firmado utilizando el algoritmo RSA-OAEP con clave pública del receptor.
     * 
     * Este método toma un payload previamente firmado y lo encripta usando JWE (JSON Web Encryption).
     * El proceso utiliza los siguientes algoritmos:
     * - Algoritmo de encriptación de clave: RSA-OAEP con SHA-256
     * - Algoritmo de encriptación de contenido: AES-256 en modo GCM
     * 
     * @param signedPayload el payload ya firmado (JWS) que se desea encriptar
     * @return una cadena que representa el objeto JWE serializado en formato compacto,
     *         conteniendo el encabezado, clave encriptada, IV y etiqueta de autenticación
     * @throws Exception si ocurre un error durante el proceso de encriptación,
     *         incluyendo errores relacionados con la clave pública o problemas de serialización
     * 
     * @see JWEObject
     * @see JWEHeader
     * @see RSAEncrypter
     */
    public String encrypt(String signedPayload) throws Exception {
        JWEHeader header = new JWEHeader(
                JWEAlgorithm.RSA_OAEP_256,
                EncryptionMethod.A256GCM
        );

        JWEObject jweObject = new JWEObject(header, new Payload(signedPayload));
        jweObject.encrypt(new RSAEncrypter(receiverPublicKey));

        return jweObject.serialize();
    }
}

