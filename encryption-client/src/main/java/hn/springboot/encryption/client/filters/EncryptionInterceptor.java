package hn.springboot.encryption.client.filters;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.support.HttpRequestWrapper;
import org.springframework.stereotype.Component;

import hn.springboot.encryption.client.crypto.JweService;
import hn.springboot.encryption.client.crypto.JwsService;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class EncryptionInterceptor implements ClientHttpRequestInterceptor {
    private final JwsService jwsService;
    private final JweService jweService;

    @Override
    public ClientHttpResponse intercept(
            HttpRequest request,
            byte[] body,
            ClientHttpRequestExecution execution) throws IOException {

        try {
            String originalPayload = new String(body, StandardCharsets.UTF_8);
            
            // (1) Firmar el payload
            String signed = jwsService.sign(originalPayload);

            // (2) Encriptar un payload firmado utilizando el algoritmo RSA-OAEP con clave pública del receptor.
            String encrypted = jweService.encrypt(signed);

            byte[] encryptedBytes = encrypted.getBytes(StandardCharsets.UTF_8);

            // (3) Envolver la solicitud original para proporcionar el cuerpo encriptado
            HttpRequest wrapped = new HttpRequestWrapper(request) {
                @Override
                public HttpHeaders getHeaders() {
                    HttpHeaders headers = new HttpHeaders();
                    headers.putAll(super.getHeaders());
                    headers.setContentType(MediaType.TEXT_PLAIN);
                    headers.setContentLength(encryptedBytes.length);
                    return headers;
                }
            };

            return execution.execute(
                    wrapped,
                    encryptedBytes
            );

        } catch (Exception e) {
            throw new IOException("Error encrypting request", e);
        }
    }
}

